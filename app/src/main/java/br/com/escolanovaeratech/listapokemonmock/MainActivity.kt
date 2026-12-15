package br.com.escolanovaeratech.listapokemonmock

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.recyclerview.widget.RecyclerView
import br.com.escolanovaeratech.listapokemonmock.adapter.PokemonAdapter
import br.com.escolanovaeratech.listapokemonmock.data.PokemonMock

class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //get recyclerview by Id
        val rvPokemon = findViewById<RecyclerView>(R.id.rvPokemon)
        //defined the list layout inside activity_main.xml
        applyWindowInsets(rvPokemon)

        //create adapter
        val adapter = PokemonAdapter( onClickListener = { clickedPokemon ->
            val intent = DetailActivity.createIntent(this, clickedPokemon.id)
            startActivity(intent)
        })

        //connect recyclerview with adapter
        rvPokemon.adapter =  adapter

        //get mock (fake data) list
        val pokemons = PokemonMock.pokemons

        //submit list
        adapter.submitList(pokemons)
    }


    private fun applyWindowInsets(recyclerView: RecyclerView){
        ViewCompat.setOnApplyWindowInsetsListener(recyclerView) {
            view, insets->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.updatePadding(
                top = recyclerView.paddingTop + bars.top,
                bottom = recyclerView.paddingBottom + bars.bottom
            )
            insets

        }

    }

}
