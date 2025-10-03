package com.example.viewsplayground

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.viewsplayground.flowerList.FlowerListViewModel
import com.example.viewsplayground.gallery.GalleryAdapter
import com.example.viewsplayground.gallery.GalleryItemDecoration
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ShopFragment : Fragment(R.layout.shop_fragment) {
    private val viewModel: FlowerListViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.gallery_view)
        val layoutManager = GridLayoutManager(requireActivity(), 4)
        recyclerView.setLayoutManager(layoutManager)

        val pagingAdapter = GalleryAdapter { flower ->
            val bundle = bundleOf("flower_id" to flower.id.toString())
            findNavController().navigate(R.id.navigate_to_detail, bundle)
        }
        recyclerView.adapter = pagingAdapter
        recyclerView.addItemDecoration(GalleryItemDecoration())

        viewLifecycleOwner.lifecycleScope.launch {
            //STARTED时执行，STOPPED时停止
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.flow.collectLatest { pagingData ->
                    pagingAdapter.submitData(pagingData)
                }
            }
        }
    }
}