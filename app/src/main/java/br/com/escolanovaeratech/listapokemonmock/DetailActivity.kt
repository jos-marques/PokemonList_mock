package br.com.escolanovaeratech.listapokemonmock

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.com.escolanovaeratech.listapokemonmock.data.PokemonMock
import org.w3c.dom.Text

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
        val pokemonId = intent.getIntExtra(EXTRA_POKEMON_ID, 1000)

        val pokemonModel =  PokemonMock.findById(pokemonId)

        findViewById<ImageButton>(R.id.backButton).setOnClickListener {
            finish()
        }

        //get from view
        val imgPokemon = findViewById<ImageView>(R.id.imgPokemon)
        val txtNumberId = findViewById<TextView>(R.id.txtNumber)
        val txtName = findViewById<TextView>(R.id.txtName)
        val txtDescription = findViewById<TextView>(R.id.txtDescription)
        val height = findViewById<TextView>(R.id.txtHeight)
        val weight = findViewById<TextView>(R.id.txtWeight)
        val main = findViewById<ConstraintLayout>(R.id.main)

        val typesContainer = findViewById<LinearLayout>(R.id.typesContainer)

        //update info if pokemon exists
        if(pokemonModel != null) {
            imgPokemon.setImageResource(pokemonModel.imageRes)
            txtNumberId.text = pokemonModel.id.toString()
            txtName.text = pokemonModel.name
            txtDescription.text = pokemonModel.description
            height.text = pokemonModel.heightMeters.toString()
            weight.text = pokemonModel.weightKg.toString()

            //get main color
            val typeFirst  = pokemonModel.types.first()
            val headerColor = ContextCompat.getColor(this, typeFirst.headerColorRes)
            main.background = main.background.mutate().also { it.setTint(headerColor)}

            //bind types
            typesContainer.removeAllViews()
            val inflater = LayoutInflater.from(this)
            pokemonModel.types.forEach{ type ->
                val chip = inflater.inflate(R.layout.view_detail_type_chip, typesContainer, false) as TextView
                chip.text = type.displayName
                val typeColor = ContextCompat.getColor(this, type.colorRes)
                chip.background = chip.background.mutate().also {it.setTint(typeColor)}
                typesContainer.addView(chip)
            }
        }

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