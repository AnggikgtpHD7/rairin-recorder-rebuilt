package rairin.recorder.rebuilt.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val content = TextView(this).apply {
            text = getString(rairin.recorder.rebuilt.R.string.scaffold_status)
            textSize = 18f
            setPadding(32, 32, 32, 32)
        }

        setContentView(content)
    }
}
