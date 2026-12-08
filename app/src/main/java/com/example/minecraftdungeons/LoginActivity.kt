package com.example.minecraftdungeons

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.microsoft.identity.client.*
import com.microsoft.identity.client.callback.AuthenticationCallback
import com.microsoft.identity.client.callback.IMultipleAccountApplicationCreatedListener
import com.microsoft.identity.client.exception.MsalException

class LoginActivity : AppCompatActivity() {

    private lateinit var msalClient: IMultipleAccountPublicClientApplication
    private lateinit var loginBtn: Button
    private lateinit var statusTxt: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        loginBtn = findViewById(R.id.btnSignIn)
        statusTxt = findViewById(R.id.txtStatus)

        // Initialize MSAL asynchronously
        PublicClientApplication.createMultipleAccountPublicClientApplication(
            this,
            R.raw.msal_config,
            object : IPublicClientApplication.IMultipleAccountApplicationCreatedListener {
                override fun onCreated(application: IMultipleAccountPublicClientApplication) {
                    msalClient = application
                }

                override fun onError(exception: MsalException) {
                    statusTxt.text = "MSAL init error: ${exception.message}"
                }
            }
        )

        loginBtn.setOnClickListener {
            val params = AcquireTokenParameters.Builder()
                .startAuthorizationFromActivity(this)
                .withScopes(listOf("User.Read"))
                .withCallback(object : AuthenticationCallback {
                    override fun onCancel() {
                        statusTxt.text = "Login cancelled"
                    }

                    override fun onError(exception: MsalException) {
                        statusTxt.text = "Login error: ${exception.message}"
                    }

                    override fun onSuccess(authenticationResult: IAuthenticationResult) {
                        statusTxt.text = "Signed in as ${authenticationResult.account.username}"
                        startActivity(Intent(this@LoginActivity, SaveActivity::class.java))
                        finish()
                    }
                })
                .build()
            msalClient.acquireToken(params)
        }
    }
}