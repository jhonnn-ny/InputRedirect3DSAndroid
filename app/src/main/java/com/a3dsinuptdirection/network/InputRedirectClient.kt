package com.a3dsinuptdirection.network

import java.io.DataOutputStream
import java.net.Socket

class InputRedirectClient {

    private var socket: Socket? = null
    private var output: DataOutputStream? = null

    fun connect(ip: String, port: Int) {
        socket = Socket(ip, port)
        output = DataOutputStream(socket!!.getOutputStream())
    }

    fun send(buttons: Int, x: Short, y: Short) {
        output?.apply {
            writeInt(buttons)
            writeShort(x.toInt())
            writeShort(y.toInt())
            flush()
        }
    }

    fun disconnect() {
        output?.close()
        socket?.close()
    }
}
