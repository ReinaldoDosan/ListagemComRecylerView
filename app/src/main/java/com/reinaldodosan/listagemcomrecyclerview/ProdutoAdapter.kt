package com.reinaldodosan.listagemcomrecyclerview

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.reinaldodosan.listagemcomrecyclerview.databinding.ItemRvProdutoBinding

class ProdutoAdapter : RecyclerView.Adapter<ProdutoAdapter.ProdutoViewHolder>() {

    private var produtos = listOf<Produto>()

    fun configurarLista( listaParamentro: List<Produto>) {
        produtos = listaParamentro
        notifyDataSetChanged()
    }


    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int  // p0 = parent, p1 = viewType
    ): ProdutoViewHolder {

        val layoutInflater = LayoutInflater.from( parent.context )
        val binding = ItemRvProdutoBinding.inflate( layoutInflater, parent, false )  // 4:19:36
        return ProdutoViewHolder( binding ) // estancionou a viewHolder agora precisa criar a view
    }

    override fun onBindViewHolder(
        holder: ProdutoViewHolder, position: Int // p0 = holder, p1 = position
    ) {
        TODO("Not yet implemented")
    }

    override fun getItemCount(): Int {
        return produtos.size

    }

    class ProdutoViewHolder(
        val binding: ItemRvProdutoBinding
    ) : RecyclerView.ViewHolder(binding.root)


}