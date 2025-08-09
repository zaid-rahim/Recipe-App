package com.example.recipeapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImagePainter.State.Empty.painter
import coil.compose.rememberAsyncImagePainter

@Composable
fun RecipeScreen(){
    val recipeVeiwModel:CategoryViewModel= viewModel()
    val veiwState by recipeVeiwModel.categoriesState
    Box(modifier = Modifier.fillMaxSize())
    when{
        veiwState.loading->{
            CircularProgressIndicator()
        }
        veiwState.error!=null ->{
            Text("Eroor In Loading Check Your Internet Connection ${veiwState.error}")
        }
        else->{

            CategoryScreen(categories = veiwState.list)
        }
    }
}
@Composable
fun CategoryScreen(categories:List<Category>){
    LazyVerticalGrid(GridCells.Fixed(2),Modifier.fillMaxSize(),
    ){
        items(categories){
                category->
            CategoryItem(category =category)
        }
    }
}
@Composable
fun CategoryItem(category: Category){
    Column (
        modifier = Modifier.padding(8.dp).fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(painter= rememberAsyncImagePainter(category.strCategoryThumb),
            contentDescription="",
            modifier = Modifier.fillMaxSize().aspectRatio(1f)
        )
        Text(text = category.strCategory,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color=Color.Black,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}
