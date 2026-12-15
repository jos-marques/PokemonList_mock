package br.com.escolanovaeratech.listapokemonmock

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.com.escolanovaeratech.listapokemonmock.data.PokemonMock

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }

        //get data from previous screen
        val pokemonId = intent.getIntExtra(EXTRA_POKEMON_ID, 0)
        //get from view
        val textId = findViewById<TextView>(R.id.txtPokemonId)

        val pokemonModel =  PokemonMock.findById(pokemonId)
        textId.text = pokemonModel?.name
    }

    companion object { //safer way to pass data between screens
        private const val EXTRA_POKEMON_ID = "POKEMON_ID"

        fun createIntent(context: Context, pokemonId: Int): Intent {
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra("POKEMON_ID", pokemonId)
            return intent
        }
    }
}