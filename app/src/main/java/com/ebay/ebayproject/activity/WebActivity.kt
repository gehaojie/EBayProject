package com.ebay.ebayproject.activity

import android.os.Bundle
import android.util.Log
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import com.ebay.ebayproject.databinding.ActivityWebBinding

class WebActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWebBinding
    private var lng: String = ""
    private var lat: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("eBay", "onCreate")

        binding = ActivityWebBinding.inflate(layoutInflater)
        setContentView(binding.root)

        lng = intent.getStringExtra("lng") ?: ""
        lat = intent.getStringExtra("lat") ?: ""
        Log.d("eBay", "lng $lng  lat $lat")

        setupWeb()
        loadUrl()
    }

    private fun loadUrl() {
        val url = "https://api.map.baidu.com/marker?location=$lat,$lng&title=map&output=html"
        binding.webView.setInitialScale(1)
        binding.webView.loadUrl(url)
    }


    private fun setupWeb() {
        binding.webView.apply {
            settings.javaScriptEnabled = true
            settings.useWideViewPort = true

            settings.setSupportZoom(false)
            settings.domStorageEnabled = true
            settings.databaseEnabled = true
            settings.cacheMode = android.webkit.WebSettings.LOAD_DEFAULT
            settings.layoutAlgorithm = android.webkit.WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING
            settings.mixedContentMode = android.webkit.WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
            settings.setRenderPriority(android.webkit.WebSettings.RenderPriority.HIGH)

            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(view: WebView?, request: android.webkit.WebResourceRequest?): Boolean {
                    val url = request?.url.toString()
                    Log.d("eBay", "shouldOverrideUrlLoading: $url")
                    view?.loadUrl(url)
                    return true
                }

                override fun onPageStarted(view: WebView?, url: String?, favicon: android.graphics.Bitmap?) {
                    super.onPageStarted(view, url, favicon)
                    Log.d("eBay", "onPageStarted: $url")
                }

                override fun onPageFinished(view: WebView?, url: String?) {
                    super.onPageFinished(view, url)
                    Log.d("eBay", "onPageFinished: $url")
                    Log.d("eBay", "页面标题: ${view?.title}")
                    binding.webView.zoomBy(0.1f)
                }

                override fun onReceivedError(
                    view: WebView?,
                    request: android.webkit.WebResourceRequest?,
                    error: android.webkit.WebResourceError?
                ) {
                    super.onReceivedError(view, request, error)
                    Log.e("eBay", "onReceivedError: ${error?.errorCode} - ${error?.description}")
                }
            }

        }
    }


    override fun onDestroy() {
        super.onDestroy()
        binding.webView.destroy()
    }

}