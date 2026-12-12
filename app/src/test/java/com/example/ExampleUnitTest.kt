package com.example

import com.example.data.ExerciseCatalog
import com.example.model.AnimationType
import com.example.model.MuscleGroup
import com.example.ui.screens.formatSecondsMMSS
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun catalog_covers_all_muscle_groups_and_animation_types() {
        MuscleGroup.entries.forEach { muscle ->
            assertTrue(
                "Missing exercises for ${muscle.displayName}",
                ExerciseCatalog.exercises.any { it.muscleGroup == muscle }
            )
        }
        AnimationType.entries.forEach { anim ->
            assertTrue(
                "Missing exercise for animation ${anim.name}",
                ExerciseCatalog.exercises.any { it.animationType == anim }
            )
        }
        ExerciseCatalog.routines.forEach { routine ->
            routine.exerciseIds.forEach { id ->
                assertNotNull(
                    "Routine ${routine.id} references unknown exercise $id",
                    ExerciseCatalog.getExerciseById(id)
                )
            }
        }
    }

    @Test
    fun timer_formatting_is_mm_ss() {
        assertEquals("01:30", formatSecondsMMSS(90))
        assertEquals("00:05", formatSecondsMMSS(5))
        assertEquals("02:00", formatSecondsMMSS(120))
        assertEquals("00:00", formatSecondsMMSS(-3))
    }
}
