package com.example.recipeapp


import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import java.lang.Error

class CategoryViewModel : ViewModel(){

    private val _categoriesResponse= mutableStateOf(recipeState())
    val categoriesState: State<recipeState> = _categoriesResponse

    init {
        fetchingCategories()
    }
    private fun fetchingCategories(){
        viewModelScope.launch {
            try{
                val response= recipeService.getCategories()
                _categoriesResponse.value=_categoriesResponse.value.copy(
                    list = response.categories,
                    loading = false
                )
            }catch(e: Exception) {
                // Log the full exception to Logcat
                Log.e("CategoryViewModel", "Fetch failed", e)

                _categoriesResponse.value = _categoriesResponse.value.copy(
                    loading = false,
                    error = "Error ${e.message} in fetching data "
                )
            }
        }
    }


    data class recipeState(
        val loading:Boolean=true,
        val list: List<Category> = emptyList(),
        val error: String?=null
    ){}
}