package com.a3dsinuptdirection.input

import android.view.KeyEvent
import android.view.MotionEvent

class ControllerState {

    var buttons: Int = 0
    var circleX: Short = 0
    var circleY: Short = 0

    companion object {
        const val A = 0x0001
        const val B = 0x0002
        const val START = 0x0010
        const val SELECT = 0x0020
    }

    fun onKeyDown(keyCode: Int) {
        when (keyCode) {
            KeyEvent.KEYCODE_BUTTON_A -> buttons = buttons or A
            KeyEvent.KEYCODE_BUTTON_B -> buttons = buttons or B
            KeyEvent.KEYCODE_BUTTON_START -> buttons = buttons or START
            KeyEvent.KEYCODE_BUTTON_SELECT -> buttons = buttons or SELECT
        }
    }

    fun onKeyUp(keyCode: Int) {
        when (keyCode) {
            KeyEvent.KEYCODE_BUTTON_A -> buttons = buttons and A.inv()
            KeyEvent.KEYCODE_BUTTON_B -> buttons = buttons and B.inv()
            KeyEvent.KEYCODE_BUTTON_START -> buttons = buttons and START.inv()
            KeyEvent.KEYCODE_BUTTON_SELECT -> buttons = buttons and SELECT.inv()
        }
    }

    fun onMotion(event: MotionEvent) {
        val x = event.getAxisValue(MotionEvent.AXIS_X)
        val y = event.getAxisValue(MotionEvent.AXIS_Y)
        circleX = (x * 32767).toInt().toShort()
        circleY = (y * 32767).toInt().toShort()
    }
}
