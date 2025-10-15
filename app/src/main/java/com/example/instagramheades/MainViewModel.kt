package com.example.instagramheades

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlin.random.Random

class MainViewModel : ViewModel() {

    private val initialList = mutableListOf<InstModel>().apply {
        repeat(50) {
            add(
                InstModel(
                    id = it,
                    title = "Title $it",
                    isFollowed = Random.nextBoolean()
                )
            )
        }
    }


    private val _models = MutableStateFlow(initialList)
    val models: StateFlow<List<InstModel>> = _models

    fun changeFollowingStatus(model: InstModel) {
        val modifiedList = _models.value.toMutableList()
        modifiedList.replaceAll {
            if (it == model) {
                it.copy(isFollowed = !it.isFollowed)
            } else {
                it
            }
        }
        _models.value = modifiedList
    }

    fun deleteModel(model: InstModel) {
        val modifiedList = _models.value.toMutableList()
        modifiedList.remove(model)
        _models.value = modifiedList
    }

}