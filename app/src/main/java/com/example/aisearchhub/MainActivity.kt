package com.example.aisearchhub

import android.annotation.SuppressLint
import android.os.Bundle
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView
    private lateinit var searchInput: EditText

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize UI Elements
        webView = findViewById(R.id.webView)
        searchInput = findViewById(R.id.searchInput)
        val btnChatGPT: Button = findViewById(R.id.btnChatGPT)
        val btnGemini: Button = findViewById(R.id.btnGemini)
        val btnDeepSeek: Button = findViewById(R.id.btnDeepSeek)
        val btnGrok: Button = findViewById(R.id.btnGrok)

        // Enable JavaScript for better AI chatbot support
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                view?.loadUrl(request?.url.toString())
                return true
            }
        }

        // Load Default AI Page
        webView.loadUrl("https://chat.openai.com/")  // Default AI page (ChatGPT)

        // Set Click Listeners for AI Selection
        btnChatGPT.setOnClickListener {
            webView.loadUrl("https://chat.openai.com/")
        }

        btnGemini.setOnClickListener {
            webView.loadUrl("https://gemini.google.com/")
        }

        btnDeepSeek.setOnClickListener {
            webView.loadUrl("https://deepseek.com/")
        }

        btnGrok.setOnClickListener {
            webView.loadUrl("https://x.ai/")
        }
    }

    // Handle back button to navigate inside WebView instead of exiting app
    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
