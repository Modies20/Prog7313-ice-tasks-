package com.example.natureexplorer

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NatureAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            setHomeAsUpIndicator(R.drawable.ic_menu_black_24dp)
        }

        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.nav_view)

        setupRecyclerView()
        setupNavigationDrawer()
    }

    private fun setupRecyclerView() {
        val natureItems = listOf(
            NatureItem(R.drawable.nature_placeholder, "Majestic Mountains",
                "Experience the breathtaking views of mountain ranges with snow-capped peaks and pristine valleys."),
            NatureItem(R.drawable.nature_placeholder, "Serene Forests",
                "Walk through ancient forests filled with towering trees, wildlife, and peaceful streams."),
            NatureItem(R.drawable.nature_placeholder, "Beautiful Beaches",
                "Relax on golden sandy beaches with crystal clear waters and stunning sunsets."),
            NatureItem(R.drawable.nature_placeholder, "Waterfalls",
                "Discover magnificent waterfalls cascading down rocky cliffs into crystal pools."),
            NatureItem(R.drawable.nature_placeholder, "Desert Landscapes",
                "Explore vast desert landscapes with unique rock formations and stunning sunsets.")
        )

        recyclerView = findViewById(R.id.recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = NatureAdapter(natureItems) { item ->
            // Explicit intent with data passing
            val intent = Intent(this, DetailsActivity::class.java).apply {
                putExtra("image_res", item.imageResId)
                putExtra("title", item.title)
                putExtra("description", item.description)
            }
            startActivity(intent)
        }
        recyclerView.adapter = adapter
    }

    private fun setupNavigationDrawer() {
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    // Already on home
                    drawerLayout.closeDrawer(GravityCompat.START)
                    Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_gallery -> {
                    // Explicit intent to Gallery Activity with data
                    val natureItems = getNatureItemsForGallery()
                    val intent = Intent(this, GalleryActivity::class.java).apply {
                        putExtra("nature_items", ArrayList(natureItems))
                    }
                    startActivity(intent)
                    drawerLayout.closeDrawer(GravityCompat.START)
                    true
                }
                R.id.nav_favorites -> {
                    Toast.makeText(this, "Favorites - Coming Soon", Toast.LENGTH_SHORT).show()
                    drawerLayout.closeDrawer(GravityCompat.START)
                    true
                }
                R.id.nav_settings -> {
                    showSettingsDialog()
                    drawerLayout.closeDrawer(GravityCompat.START)
                    true
                }
                R.id.nav_website -> {
                    // IMPLICIT INTENT 1: Open Website
                    openWebsite()
                    drawerLayout.closeDrawer(GravityCompat.START)
                    true
                }
                R.id.nav_email -> {
                    // IMPLICIT INTENT 2: Send Email
                    sendEmail()
                    drawerLayout.closeDrawer(GravityCompat.START)
                    true
                }
                else -> false
            }
        }
    }

    private fun getNatureItemsForGallery(): List<NatureItem> {
        return listOf(
            NatureItem(R.drawable.nature_placeholder, "Mountain Peak", "Snow-capped mountain peak at sunrise"),
            NatureItem(R.drawable.nature_placeholder, "Forest Path", "Misty morning forest trail"),
            NatureItem(R.drawable.nature_placeholder, "Ocean View", "Pacific ocean coastal view"),
            NatureItem(R.drawable.nature_placeholder, "Sunset", "Beautiful golden hour sunset")
        )
    }

    // IMPLICIT INTENT 1: Open Website
    private fun openWebsite() {
        val websiteUrl = "https://www.nationalgeographic.com/environment"
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(websiteUrl))

        // Check if there's an app to handle this intent
        if (intent.resolveActivity(packageManager) != null) {
            startActivity(intent)
            Toast.makeText(this, "Opening website...", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "No browser app found", Toast.LENGTH_SHORT).show()
        }
    }

    // IMPLICIT INTENT 2: Send Email
    private fun sendEmail() {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:") // Only email apps handle this
            putExtra(Intent.EXTRA_EMAIL, arrayOf("nature@explorer.com"))
            putExtra(Intent.EXTRA_SUBJECT, "Nature Explorer Feedback")
            putExtra(Intent.EXTRA_TEXT, "I love the Nature Explorer app!")
        }

        if (intent.resolveActivity(packageManager) != null) {
            startActivity(intent)
        } else {
            Toast.makeText(this, "No email app found", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showSettingsDialog() {
        Toast.makeText(this, "Settings - Coming Soon", Toast.LENGTH_SHORT).show()
    }

    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                drawerLayout.openDrawer(GravityCompat.START)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}