package com.example.testfilms

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.testfilms.databinding.ActivityMainBinding
import com.example.testfilms.data.Film
import com.google.android.material.appbar.MaterialToolbar
import androidx.core.graphics.drawable.DrawableCompat

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        //ну оооочень замудренная схема чтобы выводилось название фильма в навбар
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController
        appBarConfiguration = AppBarConfiguration(navController.graph)
        setupActionBarWithNavController(navController, appBarConfiguration)
        binding.toolbar.navigationIcon?.setTint(getColor(R.color.background))

        window.statusBarColor = ContextCompat.getColor(this, R.color.colorPrimaryVariant)

        navController.addOnDestinationChangedListener { _, destination, arguments ->
            if (destination.id == R.id.filmDetailFragment) {
                val film = arguments?.getParcelable<Film>("film")
                supportActionBar?.title = film?.localizedName ?: "Фильм"
            }
            else {
                supportActionBar?.title = destination.label
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}