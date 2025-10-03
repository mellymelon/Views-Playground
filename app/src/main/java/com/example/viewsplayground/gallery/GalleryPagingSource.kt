package com.example.viewsplayground.gallery

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.viewsplayground.R
import com.example.viewsplayground.data.Flower
import com.example.viewsplayground.data.FlowerRepository
import java.util.UUID

class GalleryPagingSource(val flowerRepository: FlowerRepository) : PagingSource<UUID, Flower>() {
    override fun getRefreshKey(state: PagingState<UUID, Flower>): UUID? {
        return null
    }

    override suspend fun load(params: LoadParams<UUID>): LoadResult<UUID, Flower> {
        val list = listOf(
            Flower(
                id = UUID.randomUUID(),
                name = "Rose",
                image = R.drawable.rose,
                description = ""
            ),
            Flower(
                id = UUID.randomUUID(),
                name = "Freesia",
                image = R.drawable.freesia,
                description = ""
            ),
            Flower(
                id = UUID.randomUUID(),
                name = "Lily",
                image = R.drawable.lily,
                description = ""
            ),
            Flower(
                id = UUID.randomUUID(),
                name = "Sunflower",
                image = R.drawable.sunflower,
                description = ""
            ),
            Flower(
                id = UUID.randomUUID(),
                name = "Peony",
                image = R.drawable.peony,
                description = ""
            ),
            Flower(
                id = UUID.randomUUID(),
                name = "Daisy",
                image = R.drawable.daisy,
                description = ""
            ),
            Flower(
                id = UUID.randomUUID(),
                name = "Lilac",
                image = R.drawable.lilac,
                description = ""
            ),
            Flower(
                id = UUID.randomUUID(),
                name = "Marigold",
                image = R.drawable.marigold,
                description = ""
            ),
            Flower(
                id = UUID.randomUUID(),
                name = "Poppy",
                image = R.drawable.poppy,
                description = ""
            ),
            Flower(
                id = UUID.randomUUID(),
                name = "Daffodil",
                image = R.drawable.daffodil,
                description = ""
            ),
            Flower(
                id = UUID.randomUUID(),
                name = "Dahlia",
                image = R.drawable.dahlia,
                description = ""
            ),
            Flower(
                id = UUID.randomUUID(),
                name = "Tulip",
                image = R.drawable.tulip,
                description = ""
            )
        )
        /*flowerRepository.getFlowers().collect { flowers ->
            list = flowers
        }*/
        return LoadResult.Page(list, null, list.lastOrNull()?.id)
    }
}