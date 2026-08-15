package com.example.bridge

object DevDbg {
    var configFlags: Int = 0
    var logAction: ((String) -> Unit)? = null

    fun configure(flags: Int, action: ((String) -> Unit)? = null) {
        configFlags = flags
        logAction = action
    }

    fun log(flag: Int, function: String, message: String) {
        if ((flag and configFlags) != 0) logAction?.invoke("$function: $message")
    }

    fun log(flag: Int, message: String) {
        if ((flag and configFlags) != 0) logAction?.invoke(message)
    }

    fun log(function: String, message: String) {
        logAction?.invoke("$function: $message")
    }

    fun log(message: String) {
        logAction?.invoke(message)
    }
}