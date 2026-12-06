package com.jawnnypoo.geotune.dialog

import android.content.Context
import android.support.v7.app.AppCompatDialog
import android.view.View
import android.widget.EditText
import com.jawnnypoo.geotune.R

class EditNameDialog(context: Context) : AppCompatDialog(context) {

    private var listener: ((name: String) -> Unit)? = null

    private val textName by lazy { requireNotNull(findViewById<EditText>(R.id.textName)) }

    init {
        setContentView(R.layout.dialog_edit_name)
        textName.setOnEditorActionListener { _, _, _ ->
            returnName()
            true
        }
        requireNotNull(findViewById<View>(R.id.done)).setOnClickListener {
            returnName()
        }
    }

    fun returnName() {
        listener?.invoke(textName.text.toString())
    }

    fun setOnEditNameListener(listener: (name: String) -> Unit) {
        this.listener = listener
    }

    fun setName(name: String?) {
        textName.append(name)
    }
}
