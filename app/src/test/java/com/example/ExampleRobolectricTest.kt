package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.ExerciseCatalog
import com.example.model.MuscleGroup
import com.example.ui.screens.formatSecondsMMSS
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read app name from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("AtlasGym", appName)
    }

    @Test
    fun `catalog covers every muscle group and routine references exist`() {
        MuscleGroup.entries.forEach { muscle ->
            assertTrue(
                "Missing exercises for ${muscle.displayName}",
                ExerciseCatalog.exercises.any { it.muscleGroup == muscle }
            )
        }
        ExerciseCatalog.routines.forEach { routine ->
            routine.exerciseIds.forEach { id ->
                assertNotNull("Routine ${routine.id} references unknown $id", ExerciseCatalog.getExerciseById(id))
            }
        }
    }

    @Test
    fun `timer formatting produces MM SS`() {
        assertEquals("01:30", formatSecondsMMSS(90))
        assertEquals("00:05", formatSecondsMMSS(5))
        assertEquals("00:00", formatSecondsMMSS(-3))
    }
}
