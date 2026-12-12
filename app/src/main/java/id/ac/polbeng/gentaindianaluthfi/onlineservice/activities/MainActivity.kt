package id.ac.polbeng.gentaindianaluthfi.onlineservice.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.bumptech.glide.Glide
import com.google.android.material.navigation.NavigationView
import id.ac.polbeng.gentaindianaluthfi.onlineservice.R
import id.ac.polbeng.gentaindianaluthfi.onlineservice.databinding.ActivityMainBinding
import id.ac.polbeng.gentaindianaluthfi.onlineservice.databinding.NavHeaderBinding
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.Config
import id.ac.polbeng.gentaindianaluthfi.onlineservice.helpers.SessionHandler
import id.ac.polbeng.gentaindianaluthfi.onlineservice.models.User

class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding
    private lateinit var session: SessionHandler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        session = SessionHandler(applicationContext)
        if (!session.isLoggedIn()) {
            loadLoginActivity()
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.appBarMain.toolbar)

        val drawerLayout: DrawerLayout = binding.drawerLayout
        val navView: NavigationView = binding.navView
        val navController = findNavController(R.id.nav_host_fragment_content_main)

        appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.nav_home, R.id.nav_user_services, R.id.nav_user_profile
            ), drawerLayout
        )
        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)

        navView.menu.findItem(R.id.nav_logout).setOnMenuItemClickListener { menuItem ->
            drawerLayout.closeDrawers()
            logoutDialog()
            true
        }

        val user: User? = session.getUser()
        if (user != null) {
            val headerView = navView.getHeaderView(0)
            val headerBinding = NavHeaderBinding.bind(headerView)
            headerBinding.tvName.text = user.nama
            headerBinding.tvEmail.text = user.email
            if (!user.gambar.isNullOrEmpty()) {
                val url = Config.PROFILE_IMAGE_URL + user.gambar
                Glide.with(applicationContext)
                    .load(url)
                    .into(headerBinding.ivUser)
            }
        }
    }

    private fun logoutDialog() {
        val alertDialogBuilder = AlertDialog.Builder(this)
        alertDialogBuilder.setTitle("Logout")
        alertDialogBuilder.setMessage("Apakah anda yakin ingin keluar aplikasi?")
            .setCancelable(false)
            .setPositiveButton("Ya") { dialog, id ->
                session.removeUser()
                loadLoginActivity()
            }
            .setNegativeButton("Tidak") { dialog, id ->
                dialog.cancel()
            }
        val alertDialog = alertDialogBuilder.create()
        alertDialog.show()
    }

    private fun loadLoginActivity() {
        val intent = Intent(applicationContext, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }
}
