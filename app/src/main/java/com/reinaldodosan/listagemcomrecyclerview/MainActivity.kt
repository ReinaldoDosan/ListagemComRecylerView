package com.reinaldodosan.listagemcomrecyclerview
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.reinaldodosan.listagemcomrecyclerview.databinding.ActivityMainBinding
import kotlin.getValue


class MainActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)

    }

    private var adapter = ProdutoAdapter()


    // Criação da lista


    private val produtos = listOf(
        Produto(id = 1, R.drawable.img1, titulo = "TV LG LEd 29 Polegadas", preco = "R$ 1.200,90"),
        Produto(id = 2, R.drawable.img2, titulo = "TV LG LEd 29 Polegadas", preco = "R$ 1.200,90"),
        Produto(id = 3, R.drawable.img3, titulo = "TV LG LEd 29 Polegadas", preco = "R$ 1.200,90"),
        Produto(id = 4, R.drawable.img4, titulo = "TV LG LEd 29 Polegadas", preco = "R$ 1.200,90"),
        Produto(id = 5, R.drawable.img5, titulo = "TV LG LEd 29 Polegadas", preco = "R$ 1.200,90"),
        Produto(id = 6, R.drawable.img6, titulo = "TV LG LEd 29 Polegadas", preco = "R$ 1.200,90"),

        )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)

        adapter = ProdutoAdapter()
        adapter.configurarLista( listaParamentro = produtos)

        binding.rvProduto.adapter = adapter // no código de Jamiltom tem rvProdutos

    }
}