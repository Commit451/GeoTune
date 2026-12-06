package com.jawnnypoo.geotune.dialog

import android.content.Context
import android.support.v7.app.AppCompatDialog
import android.view.View
import com.jawnnypoo.geotune.R

class ChooseUriDialog(context: Context) : AppCompatDialog(context) {

    private var listener: ((uriChoice: UriChoice) -> Unit)? = null

    init {
        setContentView(R.layout.dialog_choose_uri)
        requireNotNull(findViewById<View>(R.id.rootNotification)).setOnClickListener {
            listener?.invoke(UriChoice.NOTIFICATION)
        }
        requireNotNull(findViewById<View>(R.id.rootMedia)).setOnClickListener {
            listener?.invoke(UriChoice.MEDIA)
        }
    }

    fun setOnUriChoiceMadeListener(listener: (uriChoice: UriChoice) -> Unit) {
        this.listener = listener
    }

    enum class UriChoice {
        NOTIFICATION, MEDIA
    }
}
