package br.com.escolanovaeratech.listapokemonmock

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.core.widget.doOnTextChanged
import androidx.recyclerview.widget.RecyclerView
import br.com.escolanovaeratech.listapokemonmock.adapter.PokemonAdapter
import br.com.escolanovaeratech.listapokemonmock.data.PokemonMock

class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //get views by ID
        val rvPokemon = findViewById<RecyclerView>(R.id.rvPokemon)
        val header = findViewById<ConstraintLayout>(R.id.header)

        //defined the list layout inside activity_main.xml
        applyWindowInsets(header,rvPokemon)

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

        val edtInputSearch = findViewById<EditText>(R.id.inputSearch)
        edtInputSearch.doOnTextChanged { text, _, _, _ ->
            val filteredPokemons = if(text.isNullOrBlank()) {
                PokemonMock.pokemons
            } else {
                PokemonMock.pokemons.filter { pokemon ->
                    pokemon.name.contains(text, ignoreCase = true)
                }
            }
            adapter.submitList(filteredPokemons)
        }
    }


    private fun applyWindowInsets(header: ConstraintLayout, recyclerView: RecyclerView){
        ViewCompat.setOnApplyWindowInsetsListener(header) {
            view, insets->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val headerPadding = header.paddingTop
            val recyclerViewPadding = recyclerView.paddingBottom
            view.updatePadding(
                top = headerPadding + bars.top,
                bottom = recyclerViewPadding + bars.bottom
            )
            insets

        }

    }

}
