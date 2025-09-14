package com.example.i221409

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // --- Top bar buttons ---
        val btnCamera: ImageButton = findViewById(R.id.btnCamera)
        val btnDM: ImageButton = findViewById(R.id.btnDM)
        val btnOptions: ImageButton = findViewById(R.id.btnOptions)

        btnCamera.setOnClickListener {
            Toast.makeText(this, "Camera clicked", Toast.LENGTH_SHORT).show()
        }
        btnDM.setOnClickListener {
            Toast.makeText(this, "Direct Message clicked", Toast.LENGTH_SHORT).show()
        }
        btnOptions.setOnClickListener {
            Toast.makeText(this, "Options clicked", Toast.LENGTH_SHORT).show()
        }

        // --- Post actions ---
        val btnSave: ImageButton = findViewById(R.id.btnSave)
        btnSave.setOnClickListener {
            Toast.makeText(this, "Post saved", Toast.LENGTH_SHORT).show()
        }

        val likeButton: ImageButton = findViewById(R.id.navLike) // from bottom bar
        likeButton.setOnClickListener {
            Toast.makeText(this, "Like button tapped", Toast.LENGTH_SHORT).show()
        }

        // --- Story interactions ---
        val storyContainers = listOf(
            findViewById<FrameLayout>(R.id.story1Container),
            findViewById<FrameLayout>(R.id.story2Container),
            findViewById<FrameLayout>(R.id.story3Container),
            findViewById<FrameLayout>(R.id.story4Container),
            findViewById<FrameLayout>(R.id.story5Container)
        )

        storyContainers.forEach { container ->
            container?.setOnClickListener {
                container.foreground = ContextCompat.getDrawable(this, R.drawable.story_border_grey)
                Toast.makeText(this, "Story opened", Toast.LENGTH_SHORT).show()
            }
        }

        // --- Bottom nav buttons ---
        val navHome: ImageButton = findViewById(R.id.navHome)
        val navSearch: ImageButton = findViewById(R.id.navSearch)
        val navCreate: ImageButton = findViewById(R.id.navCreate)
        val navProfileContainer: FrameLayout = findViewById(R.id.navProfileContainer)

        navHome.setOnClickListener {
            Toast.makeText(this, "Home selected", Toast.LENGTH_SHORT).show()
        }
        navSearch.setOnClickListener {
            Toast.makeText(this, "Search selected", Toast.LENGTH_SHORT).show()
        }
        navCreate.setOnClickListener {
            Toast.makeText(this, "Create selected", Toast.LENGTH_SHORT).show()
        }
        navProfileContainer.setOnClickListener {
            navProfileContainer.foreground =
                ContextCompat.getDrawable(this, R.drawable.profile_border_active)
            Toast.makeText(this, "Profile selected", Toast.LENGTH_SHORT).show()
        }
    }
}
