package com.example.feedbackdemo.feedback

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable

const val FEEDBACK_ROUTE = "feedback"

fun NavGraphBuilder.feedbackScreen() {
    composable(route = FEEDBACK_ROUTE) {
        FeedBackScreen()
    }
}