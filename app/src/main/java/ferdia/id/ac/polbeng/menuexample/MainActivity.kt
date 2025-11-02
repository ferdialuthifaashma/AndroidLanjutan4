package ferdia.id.ac.polbeng.menuexample

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import ferdia.id.ac.polbeng.menuexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.myToolbar)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.menuFile -> showMessage("File menu")
            R.id.menuEdit -> showMessage("Edit menu")
            R.id.menuHelp -> showMessage("Help menu")
            R.id.menuExit -> showMessage("Exit")
        }
        return super.onOptionsItemSelected(item)
    }

    private fun showMessage(msg: String) {
        Snackbar.make(binding.rootLayout, msg, Snackbar.LENGTH_SHORT).show()
    }
}
