package com.example.porrtfolioapp

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent
import android.net.Uri
import android.content.ActivityNotFoundException
import android.widget.Toast
import com.example.porrtfolioapp.Adapter.SkillsAdapter
import com.example.porrtfolioapp.Modelclass.Skill

class MainActivity : AppCompatActivity() {

    private lateinit var skillsRecyclerView: RecyclerView
    private lateinit var skillsAdapter: SkillsAdapter

    private val resumeUrl =
        "https://drive.google.com/file/d/1WuWMcuWXnV0b-lwqzursRT-62zS8RDbP/view"

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ✅ Removed Drawer Layout Code
        val githubIcon = findViewById<ImageView>(R.id.githubIcon)
        githubIcon.setOnClickListener {
            val intent = Intent(this, Github::class.java)
            startActivity(intent)
        }
        // ✅ Resume Button Click
        val resumeButton = findViewById<Button>(R.id.resumeButton)
        resumeButton.setOnClickListener {
            openResumeLink(resumeUrl)
        }

        // 📞 Let's Talk button
        val letsTalkButton = findViewById<Button>(R.id.lets)
        letsTalkButton.setOnClickListener {
            openDialer("8667339043")
        }

        // 📧 Mail button
        val mailButton = findViewById<ImageView>(R.id.mailIcon)
        mailButton.setOnClickListener {
            openEmail(
                to = arrayOf("sudalairaja04@gmail.com"),
                subject = "",
                body = ""
            )
        }

        // 📱 WhatsApp
        val whatsappIcon = findViewById<ImageView>(R.id.whatappIcon)
        whatsappIcon.setOnClickListener {
            openWhatsApp(
                phoneNumber = "918667339043",
                message = ""
            )
        }

        // 📂 Projects Tab
        val profileImage = findViewById<TextView>(R.id.projectsTab)
        profileImage.setOnClickListener {
            val intent = Intent(this, project::class.java)
            startActivity(intent)
        }

        // ℹ️ About Tab
        val AboutTab = findViewById<TextView>(R.id.aboutTab)
        AboutTab.setOnClickListener {
            val intent = Intent(this, About::class.java)
            startActivity(intent)
        }

        // 🔗 LinkedIn
        val linkedinIcon = findViewById<ImageView>(R.id.linkedinIcon)
        linkedinIcon.setOnClickListener {
            openLinkedIn("sudalai-raja-32a709182")
        }

        // 🎯 Skills RecyclerView
        skillsRecyclerView = findViewById(R.id.skillsRecyclerView)
        val skillsList = listOf(
            Skill("☕ Java"),
            Skill("🟣 Kotlin"),
            Skill("💙 Flutter"),
            Skill("🔥 Firebase"),
            Skill("🔄 Retrofit"),
            Skill("🗺️ Google Maps API"),
            Skill("🖼️ XML UI Design"),
            Skill("📲 Play Store "),
            Skill("🔑 App Signing"),
            Skill("🌍 Git / GitHub")
        )

        skillsAdapter = SkillsAdapter(skillsList)
        skillsRecyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        skillsRecyclerView.adapter = skillsAdapter
    }

    // ✅ Open Resume
    private fun openResumeLink(url: String) {
        val uri = Uri.parse(url)
        val chromeIntent = Intent(Intent.ACTION_VIEW, uri).apply {
            `package` = "com.android.chrome"
        }
        try {
            startActivity(chromeIntent)
        } catch (e: ActivityNotFoundException) {
            startActivity(Intent(Intent.ACTION_VIEW, uri))
        }
    }

    // 📞 Dialer
    private fun openDialer(phoneNumber: String) {
        val dialIntent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$phoneNumber")
        }
        startActivity(dialIntent)
    }

    // 📧 Email
    private fun openEmail(to: Array<String>, subject: String?, body: String?) {
        val uri = Uri.parse("mailto:")
        val intent = Intent(Intent.ACTION_SENDTO, uri).apply {
            putExtra(Intent.EXTRA_EMAIL, to)
            if (!subject.isNullOrEmpty()) putExtra(Intent.EXTRA_SUBJECT, subject)
            if (!body.isNullOrEmpty()) putExtra(Intent.EXTRA_TEXT, body)
        }
        startActivity(Intent.createChooser(intent, "Send email via"))
    }

    // 📱 WhatsApp
    private fun openWhatsApp(phoneNumber: String, message: String) {
        val uri = Uri.parse("https://wa.me/$phoneNumber?text=${Uri.encode(message)}")
        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            setPackage("com.whatsapp")
        }
        startActivity(intent)
    }


    // 🔗 LinkedIn
    private fun openLinkedIn(linkedInId: String) {
        val appUri = Uri.parse("linkedin://in/$linkedInId")
        val webUri = Uri.parse("https://www.linkedin.com/in/$linkedInId")

        val appIntent = Intent(Intent.ACTION_VIEW, appUri).apply {
            setPackage("com.linkedin.android")
        }
        try {
            startActivity(appIntent)
        } catch (e: ActivityNotFoundException) {
            startActivity(Intent(Intent.ACTION_VIEW, webUri))
        }
    }
}
