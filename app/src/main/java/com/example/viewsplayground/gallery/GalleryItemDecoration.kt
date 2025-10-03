package com.example.viewsplayground.gallery

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView

class GalleryItemDecoration : RecyclerView.ItemDecoration() {
    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        super.getItemOffsets(outRect, view, parent, state)
        outRect.left = 12
        outRect.right = 12
        outRect.bottom = 12
        outRect.top = 12
        if (parent.getChildAdapterPosition(view) % 4 == 0) {
            outRect.left = 0
        }
        if (parent.getChildAdapterPosition(view) % 3 == 0) {
            outRect.right = 0
        }
        if (parent.getChildAdapterPosition(view) > 3) {
            outRect.top = 12
        }
    }
}