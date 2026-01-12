package com.a3dsinuptdirection

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.a3dsinuptdirection.input.ControllerState
import com.a3dsinuptdirection.network.InputRedirectClient
import kotlin.concurrent.thread

class MainActivity : AppCompatActivity() {

    private lateinit var client: InputRedirectClient
    private val controllerState = ControllerState()

    private lateinit var editIp: EditText
    private lateinit var editPort: EditText
    private lateinit var btnConnect: Button
    private lateinit var textStatus: TextView

    private var connected = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        client = InputRedirectClient()

        editIp = findViewById(R.id.editIp)
        editPort = findViewById(R.id.editPort)
        btnConnect = findViewById(R.id.btnConnect)
        textStatus = findViewById(R.id.textStatus)

        btnConnect.setOnClickListener {
            if (!connected) {
                connect()
            } else {
                disconnect()
            }
        }
    }

    private fun connect() {
        val ip = editIp.text.toString()
        val port = editPort.text.toString().toInt()

        thread {
            try {
                client.connect(ip, port)
                connected = true

                runOnUiThread {
                    textStatus.text = "Conectado"
                    btnConnect.text = "Desconectar"
                }

                startSendLoop()

            } catch (e: Exception) {
                runOnUiThread {
                    textStatus.text = "Erro ao conectar"
                }
            }
        }
    }

    private fun disconnect() {
        client.disconnect()
        connected = false

        textStatus.text = "Desconectado"
        btnConnect.text = "Conectar"
    }

    private fun startSendLoop() {
        thread {
            while (connected) {
                client.send(
                    controllerState.buttons,
                    controllerState.circleX,
                    controllerState.circleY
                )
                Thread.sleep(16) // ~60 FPS
            }
        }
    }

    // ===== INPUT =====

    override fun onKeyDown(keyCode: Int, event: android.view.KeyEvent): Boolean {
        controllerState.onKeyDown(keyCode)
        return true
    }

    override fun onKeyUp(keyCode: Int, event: android.view.KeyEvent): Boolean {
        controllerState.onKeyUp(keyCode)
        return true
    }

    override fun onGenericMotionEvent(event: android.view.MotionEvent): Boolean {
        controllerState.onMotion(event)
        return true
    }
}
