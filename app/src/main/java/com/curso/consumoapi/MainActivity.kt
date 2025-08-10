package com.curso.consumoapi

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.bumptech.glide.Glide
import org.json.JSONObject

class MainActivity : AppCompatActivity() {

    // Layouts
    lateinit var datos_usuario: LinearLayout
    lateinit var formulario: LinearLayout

    // Inputs
    lateinit var txt_correo: EditText
    lateinit var txt_contrasena: EditText

    // TextViews
    lateinit var tv_nombre: TextView
    lateinit var tv_usuario: TextView
    lateinit var tv_correo: TextView
    lateinit var tv_genero: TextView

    // Imagen
    lateinit var imageView: ImageView

    // Botón logout
    lateinit var btn_logout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar vistas
        formulario = findViewById(R.id.formulario)
        datos_usuario = findViewById(R.id.datos_usuarios)
        txt_correo = findViewById(R.id.txt_correo)
        txt_contrasena = findViewById(R.id.txt_contrasena)

        tv_nombre = findViewById(R.id.tv_nombre)
        tv_usuario = findViewById(R.id.tv_usuario)
        tv_correo = findViewById(R.id.tv_correo)
        tv_genero = findViewById(R.id.tv_genero)

        imageView = findViewById(R.id.imageView2)
        btn_logout = findViewById(R.id.button)

        // Estado inicial
        formulario.visibility = View.VISIBLE
        datos_usuario.visibility = View.GONE

        // Botón cerrar sesión
        btn_logout.setOnClickListener {
            logout()
        }
    }

    fun login(v: View) {
        val queue = Volley.newRequestQueue(this)
        val url = "https://dummyjson.com/auth/login"

        val parametros = JSONObject()
        parametros.put("username", txt_correo.text.toString())
        parametros.put("password", txt_contrasena.text.toString())

        // Verificar los parámetros que se están enviando
        Log.d("LOGIN_PARAMS", parametros.toString())

        val peticion = JsonObjectRequest(
            Request.Method.POST,
            url,
            parametros,
            Response.Listener { response ->
                Log.d("LOGIN_SUCCESS", response.toString())

                // Mostrar datos
                formulario.visibility = View.GONE
                datos_usuario.visibility = View.VISIBLE

                tv_nombre.text = "${response.getString("firstName")} ${response.getString("lastName")}"
                tv_usuario.text = response.getString("username")
                tv_correo.text = response.getString("email")
                tv_genero.text = response.getString("gender")

                // Cargar imagen con Glide
                val imgUrl = response.getString("image")
                Glide.with(this)
                    .load(imgUrl)
                    .into(imageView)
            },
            Response.ErrorListener { error ->
                Log.e("LOGIN_ERROR", error.toString())
                Toast.makeText(this, "Error en login. Verifica tus datos.", Toast.LENGTH_SHORT).show()
            }
        )

        queue.add(peticion)
    }

    fun logout() {
        formulario.visibility = View.VISIBLE
        datos_usuario.visibility = View.GONE

        // Limpiar campos
        txt_correo.text.clear()
        txt_contrasena.text.clear()
        tv_nombre.text = ""
        tv_usuario.text = ""
        tv_correo.text = ""
        tv_genero.text = ""
        imageView.setImageDrawable(null)
    }
}
