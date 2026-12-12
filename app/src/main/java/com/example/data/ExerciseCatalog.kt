package com.example.data

import com.example.model.AnimationType
import com.example.model.DifficultyLevel
import com.example.model.EquipmentType
import com.example.model.Exercise
import com.example.model.MuscleGroup
import com.example.model.WorkoutRoutine

object ExerciseCatalog {

    val exercises: List<Exercise> = listOf(
        // ==================== PECHO ====================
        Exercise(
            id = "bench_press_barbell",
            name = "Press de Banca con Barra",
            muscleGroup = MuscleGroup.CHEST,
            secondaryMuscles = listOf("Deltoides anterior", "Tríceps"),
            equipment = EquipmentType.BARBELL,
            difficulty = DifficultyLevel.INTERMEDIATE,
            animationType = AnimationType.BENCH_PRESS_BARBELL,
            summary = "Ejercicio rey de empuje horizontal para desarrollar fuerza y masa en todo el pectoral.",
            executionSteps = listOf(
                "Acuéstate en el banco plano con los ojos alineados bajo la barra y los pies firmes en el suelo.",
                "Realiza retracción escapular (junta los omóplatos atrás y abajo) y mantén un ligero arco lumbar natural.",
                "Sujeta la barra algo más ancho que tus hombros y desciende de forma controlada hasta rozar la parte media-baja del pecho.",
                "Empuja la barra en diagonal ligera hacia arriba y atrás hasta extender los codos sin perder la tensión pectoral."
            ),
            breathingCue = "Inhala y bloquea el core antes de bajar; exhala al superar el punto más difícil del empuje.",
            tempo = "3-1-1-0",
            commonMistakes = listOf(
                "Abrir los codos a 90° en forma de T (mantenlos a 45°-60° respecto al torso).",
                "Rebotar la barra sobre el esternón en lugar de hacer una pausa controlada.",
                "Despegar los glúteos del banco durante el empuje."
            ),
            recommendedSets = "4 series",
            recommendedReps = "6 – 10 reps",
            recommendedRestSeconds = 120,
            recommendedWorkSeconds = 40
        ),
        Exercise(
            id = "incline_press_dumbbell",
            name = "Press Inclinado con Mancuernas",
            muscleGroup = MuscleGroup.CHEST,
            secondaryMuscles = listOf("Deltoides anterior", "Tríceps"),
            equipment = EquipmentType.DUMBBELL,
            difficulty = DifficultyLevel.BEGINNER,
            animationType = AnimationType.INCLINE_PRESS_DUMBBELL,
            summary = "Enfoca la porción clavicular (superior) del pectoral con mayor rango de movimiento libre.",
            executionSteps = listOf(
                "Ajusta el banco a una inclinación de 30° a 45° y apoya firme espalda y cabeza.",
                "Eleva las mancuernas sobre el pecho superior con las palmas mirando hacia adelante.",
                "Baja las mancuernas abriendo los codos a ~45° hasta sentir un estiramiento profundo en el pecho alto.",
                "Empuja convergiendo suavemente las mancuernas hacia arriba sin chocarlas entre sí."
            ),
            breathingCue = "Inhala al descender en 3 segundos; exhala al empujar arriba.",
            tempo = "3-0-1-1",
            commonMistakes = listOf(
                "Usar una inclinación excesiva (>45°) que traslada el trabajo al hombro.",
                "Dejar caer los codos por debajo de la línea de seguridad del hombro sin control."
            ),
            recommendedSets = "3 – 4 series",
            recommendedReps = "8 – 12 reps",
            recommendedRestSeconds = 90,
            recommendedWorkSeconds = 40
        ),
        Exercise(
            id = "cable_chest_fly",
            name = "Aperturas en Polea Alta",
            muscleGroup = MuscleGroup.CHEST,
            secondaryMuscles = listOf("Deltoides anterior", "Core"),
            equipment = EquipmentType.CABLE,
            difficulty = DifficultyLevel.BEGINNER,
            animationType = AnimationType.CABLE_CHEST_FLY,
            summary = "Aislamiento con tensión constante para definir la línea esternal e inferior del pectoral.",
            executionSteps = listOf(
                "Coloca las poleas por encima de la altura de tus hombros y da un paso adelante en posición escalonada.",
                "Inclina ligeramente el torso y mantén una semiflexión fija en los codos (~15°).",
                "Junta las manos al frente dibujando un abrazo amplio hacia la altura del ombligo o esternón.",
                "Aprieta el pectoral 1 segundo al cruzar o juntar los agarres y regresa abriendo con control."
            ),
            breathingCue = "Exhala al juntar las manos al centro; inhala al abrir los brazos.",
            tempo = "2-1-2-1",
            commonMistakes = listOf(
                "Convertir el movimiento en un press doblando y estirando los codos.",
                "Dejar que los hombros se adelanten al final de la fase excéntrica."
            ),
            recommendedSets = "3 series",
            recommendedReps = "12 – 15 reps",
            recommendedRestSeconds = 60,
            recommendedWorkSeconds = 45
        ),
        Exercise(
            id = "chest_dips",
            name = "Fondos en Paralelas (Pecho)",
            muscleGroup = MuscleGroup.CHEST,
            secondaryMuscles = listOf("Tríceps", "Deltoides anterior"),
            equipment = EquipmentType.BODYWEIGHT,
            difficulty = DifficultyLevel.INTERMEDIATE,
            animationType = AnimationType.CHEST_DIPS,
            summary = "Movimiento compuesto de peso corporal ideal para el pectoral inferior y fuerza de empuje.",
            executionSteps = listOf(
                "Sujeta las barras paralelas, bloquea los brazos y deprime los hombros lejos de las orejas.",
                "Inclina el torso hacia adelante ~25°–30° y flexiona ligeramente las rodillas detrás de ti.",
                "Desciende controlando hasta que los hombros queden apenas por debajo de los codos.",
                "Empuja con fuerza manteniendo la inclinación frontal para maximizar el estímulo pectoral."
            ),
            breathingCue = "Inhala durante la bajada; exhala con potencia al subir.",
            tempo = "3-1-1-0",
            commonMistakes = listOf(
                "Encoger los hombros hacia las orejas en la parte baja.",
                "Mantener el torso totalmente vertical (eso enfatiza tríceps en lugar de pecho)."
            ),
            recommendedSets = "3 – 4 series",
            recommendedReps = "8 – 12 reps",
            recommendedRestSeconds = 90,
            recommendedWorkSeconds = 35
        ),

        // ==================== ESPALDA ====================
        Exercise(
            id = "pull_up",
            name = "Dominadas Pronas",
            muscleGroup = MuscleGroup.BACK,
            secondaryMuscles = listOf("Bíceps", "Romboides", "Core"),
            equipment = EquipmentType.BODYWEIGHT,
            difficulty = DifficultyLevel.ADVANCED,
            animationType = AnimationType.PULL_UP,
            summary = "Ejercicio fundamental de tracción vertical para construir amplitud dorsal en forma de V.",
            executionSteps = listOf(
                "Agarra la barra con las palmas al frente (prono) algo más ancho que los hombros.",
                "Inicia el movimiento deprimiendo las escápulas antes de doblar los codos.",
                "Tira llevando el pecho hacia la barra y los codos hacia abajo y atrás.",
                "Desciende hasta estirar casi por completo los brazos sin balancear las piernas."
            ),
            breathingCue = "Exhala al subir hacia la barra; inhala al descender controlado.",
            tempo = "2-1-2-1",
            commonMistakes = listOf(
                "Impulsarse con patadas de piernas o balanceo excesivo (kipping).",
                "No completar el rango de recorrido abajo o encoger los hombros arriba."
            ),
            recommendedSets = "4 series",
            recommendedReps = "6 – 10 reps",
            recommendedRestSeconds = 120,
            recommendedWorkSeconds = 35
        ),
        Exercise(
            id = "barbell_row",
            name = "Remo con Barra",
            muscleGroup = MuscleGroup.BACK,
            secondaryMuscles = listOf("Trapecio medio", "Erectores espinales", "Bíceps"),
            equipment = EquipmentType.BARBELL,
            difficulty = DifficultyLevel.INTERMEDIATE,
            animationType = AnimationType.BARBELL_ROW,
            summary = "Constructor de densidad y grosor para espalda media, dorsales y estabilidad lumbar.",
            executionSteps = listOf(
                "Ponte de pie con pies al ancho de caderas, flexiona rodillas y realiza bisagra de cadera hasta inclinar el torso ~45°.",
                "Mantén la columna neutra, abdomen firme y agarra la barra al ancho de los hombros.",
                "Tira de la barra hacia el ombligo o parte baja del esternón guiando el movimiento con los codos.",
                "Aprieta la espalda 1 segundo arriba y baja la barra manteniendo el ángulo del torso."
            ),
            breathingCue = "Inhala abajo fijando el abdomen; exhala al llevar la barra al torso.",
            tempo = "2-1-1-1",
            commonMistakes = listOf(
                "Redondear la zona lumbar por exceso de peso.",
                "Usar impulso de espalda baja levantando el torso en cada repetición."
            ),
            recommendedSets = "4 series",
            recommendedReps = "8 – 10 reps",
            recommendedRestSeconds = 90,
            recommendedWorkSeconds = 40
        ),
        Exercise(
            id = "lat_pulldown",
            name = "Jalón al Pecho en Polea",
            muscleGroup = MuscleGroup.BACK,
            secondaryMuscles = listOf("Bíceps", "Redondo mayor", "Romboides"),
            equipment = EquipmentType.CABLE,
            difficulty = DifficultyLevel.BEGINNER,
            animationType = AnimationType.LAT_PULLDOWN,
            summary = "Alternativa guiada y progresiva a las dominadas para aislar el dorsal ancho.",
            executionSteps = listOf(
                "Fija los muslos bajo los rodillos acolchados y sujeta la barra ancha en agarre prono.",
                "Inclina el torso unos 10°–15° hacia atrás sacando el pecho.",
                "Tira de la barra hacia la parte superior del pecho llevando los codos hacia tus caderas.",
                "Controla el retorno hasta estirar por completo los dorsales arriba sin soltar la tensión."
            ),
            breathingCue = "Exhala mientras jalas la barra al pecho; inhala en la subida lenta.",
            tempo = "2-1-1-1",
            commonMistakes = listOf(
                "Llevar la barra detrás de la nuca forzando la articulación del hombro.",
                "Balancearse hacia atrás casi hasta quedar horizontal."
            ),
            recommendedSets = "3 – 4 series",
            recommendedReps = "10 – 12 reps",
            recommendedRestSeconds = 75,
            recommendedWorkSeconds = 40
        ),
        Exercise(
            id = "seated_cable_row",
            name = "Remo Sentado en Polea Baja",
            muscleGroup = MuscleGroup.BACK,
            secondaryMuscles = listOf("Romboides", "Trapecio", "Bíceps"),
            equipment = EquipmentType.CABLE,
            difficulty = DifficultyLevel.BEGINNER,
            animationType = AnimationType.SEATED_CABLE_ROW,
            summary = "Tracción horizontal guiada ideal para trabajar dorsales bajos y retracción escapular.",
            executionSteps = listOf(
                "Apoya los pies en la plataforma con rodillas ligeramente flexionadas y espalda erguida.",
                "Toma el agarre en V con brazos extendidos sintiendo la proacción controlada de escápulas.",
                "Tira hacia el abdomen pegando los codos a los costados y juntando los omóplatos atrás.",
                "Extiende los brazos hacia adelante de manera controlada sin encorvar la espalda baja."
            ),
            breathingCue = "Exhala al acercar el agarre al abdomen; inhala al extender adelante.",
            tempo = "2-1-2-1",
            commonMistakes = listOf(
                "Encorvar la espalda lumbar al estirar hacia adelante.",
                "Subir los hombros hacia el cuello en lugar de tirar con la espalda media."
            ),
            recommendedSets = "3 series",
            recommendedReps = "10 – 12 reps",
            recommendedRestSeconds = 75,
            recommendedWorkSeconds = 40
        ),

        // ==================== HOMBROS ====================
        Exercise(
            id = "overhead_press",
            name = "Press Militar con Barra",
            muscleGroup = MuscleGroup.SHOULDERS,
            secondaryMuscles = listOf("Tríceps", "Pectoral superior", "Core"),
            equipment = EquipmentType.BARBELL,
            difficulty = DifficultyLevel.INTERMEDIATE,
            animationType = AnimationType.OVERHEAD_PRESS,
            summary = "Empuje vertical estricto que desarrolla deltoides fuertes, estabilidad central y tríceps.",
            executionSteps = listOf(
                "Colócate de pie con glúteos y abdomen contraídos; apoya la barra sobre las clavículas.",
                "Agarra la barra justo por fuera del ancho de los hombros con codos ligeramente adelantados.",
                "Empuja la barra en línea recta hacia arriba apartando ligeramente la barbilla y metiendo la cabeza al pasar la barra.",
                "Bloquea sobre la coronilla y desciende con control hasta el pecho superior."
            ),
            breathingCue = "Inhala y aprieta el abdomen abajo; exhala al empujar sobre la cabeza.",
            tempo = "2-0-1-1",
            commonMistakes = listOf(
                "Hiperextender la espalda baja por falta de activación en glúteos y abdomen.",
                "Empujar la barra hacia adelante en lugar de verticalmente sobre el centro de gravedad."
            ),
            recommendedSets = "4 series",
            recommendedReps = "6 – 10 reps",
            recommendedRestSeconds = 105,
            recommendedWorkSeconds = 35
        ),
        Exercise(
            id = "lateral_raise",
            name = "Elevaciones Laterales con Mancuernas",
            muscleGroup = MuscleGroup.SHOULDERS,
            secondaryMuscles = listOf("Trapecio superior"),
            equipment = EquipmentType.DUMBBELL,
            difficulty = DifficultyLevel.BEGINNER,
            animationType = AnimationType.LATERAL_RAISE,
            summary = "El ejercicio clave para ensanchar los hombros trabajando la cabeza lateral del deltoides.",
            executionSteps = listOf(
                "De pie, sostén dos mancuernas ligeras-moderadas a los lados o ligeramente delante de los muslos.",
                "Inclina el torso apenas 5°–10° adelante y mantén codos semiflexionados.",
                "Eleva los brazos hacia los lados en el plano escapular (~30° adelante) hasta la altura de los hombros.",
                "Baja lentamente resistiendo la gravedad sin dejar caer el peso."
            ),
            breathingCue = "Exhala al elevar las mancuernas; inhala en la bajada controlada.",
            tempo = "2-1-2-0",
            commonMistakes = listOf(
                "Usar demasiado peso y balancear el cuerpo para subir las mancuernas.",
                "Rotar excesivamente hacia abajo el pulgar (mantén la mano neutra para cuidar el manguito)."
            ),
            recommendedSets = "3 – 4 series",
            recommendedReps = "12 – 15 reps",
            recommendedRestSeconds = 60,
            recommendedWorkSeconds = 40
        ),
        Exercise(
            id = "face_pull",
            name = "Face Pull en Polea",
            muscleGroup = MuscleGroup.SHOULDERS,
            secondaryMuscles = listOf("Trapecio medio/inferior", "Manguito rotador"),
            equipment = EquipmentType.CABLE,
            difficulty = DifficultyLevel.BEGINNER,
            animationType = AnimationType.FACE_PULL,
            summary = "Fundamental para el deltoides posterior, la salud del hombro y una postura erguida.",
            executionSteps = listOf(
                "Ajusta la polea a la altura de tu rostro y utiliza el agarre de cuerda doble.",
                "Retrocede un par de pasos para generar tensión y coloca un pie adelantado para estabilidad.",
                "Tira de la cuerda hacia tu frente separando las manos y rotando externamente los hombros (pose de doble bíceps).",
                "Mantén 1 segundo la contracción trasera y regresa con control."
            ),
            breathingCue = "Exhala al llevar la cuerda hacia el rostro; inhala al extender.",
            tempo = "2-1-2-1",
            commonMistakes = listOf(
                "Tirar hacia el pecho en lugar de hacia la frente con codos altos.",
                "Usar tanto peso que pierdas la rotación externa final."
            ),
            recommendedSets = "3 series",
            recommendedReps = "15 – 20 reps",
            recommendedRestSeconds = 60,
            recommendedWorkSeconds = 40
        ),

        // ==================== BÍCEPS ====================
        Exercise(
            id = "barbell_curl",
            name = "Curl de Bíceps con Barra",
            muscleGroup = MuscleGroup.BICEPS,
            secondaryMuscles = listOf("Braquial", "Antebrazo"),
            equipment = EquipmentType.BARBELL,
            difficulty = DifficultyLevel.BEGINNER,
            animationType = AnimationType.BARBELL_CURL,
            summary = "Clásico de sobrecarga progresiva para las dos cabezas del bíceps braquial.",
            executionSteps = listOf(
                "De pie con pies al ancho de hombros, sujeta la barra en agarre supino (palmas arriba).",
                "Pega los codos a los costados del torso y activa el abdomen para evitar balanceos.",
                "Flexiona los codos elevando la barra en arco hacia los hombros sin adelantar demasiado los codos.",
                "Aprieta el bíceps arriba y baja en 2–3 segundos hasta extender casi por completo."
            ),
            breathingCue = "Exhala al subir la barra; inhala en el descenso lento.",
            tempo = "3-1-1-0",
            commonMistakes = listOf(
                "Balancear la cadera y espalda baja para iniciar la subida.",
                "Acortar el movimiento sin bajar los brazos por completo."
            ),
            recommendedSets = "3 – 4 series",
            recommendedReps = "8 – 12 reps",
            recommendedRestSeconds = 60,
            recommendedWorkSeconds = 35
        ),
        Exercise(
            id = "hammer_curl",
            name = "Curl Martillo con Mancuernas",
            muscleGroup = MuscleGroup.BICEPS,
            secondaryMuscles = listOf("Braquiorradial", "Braquial anterior"),
            equipment = EquipmentType.DUMBBELL,
            difficulty = DifficultyLevel.BEGINNER,
            animationType = AnimationType.HAMMER_CURL,
            summary = "Agarre neutro que desarrolla el grosor del brazo, el braquial y el antebrazo.",
            executionSteps = listOf(
                "Sostén las mancuernas a los costados con las palmas enfrentadas hacia tus muslos.",
                "Manteniendo los codos fijos junto al cuerpo, flexiona ambos brazos o de forma alterna.",
                "Lleva la mancuerna hacia el hombro manteniendo el pulgar apuntando hacia arriba.",
                "Desciende de forma controlada manteniendo la muñeca firme y recta."
            ),
            breathingCue = "Exhala durante la flexión; inhala al bajar.",
            tempo = "2-1-2-0",
            commonMistakes = listOf(
                "Girar la muñeca a supinación perdiendo el agarre neutro.",
                "Subir los codos hacia adelante quitando tensión al braquial."
            ),
            recommendedSets = "3 series",
            recommendedReps = "10 – 12 reps",
            recommendedRestSeconds = 60,
            recommendedWorkSeconds = 40
        ),

        // ==================== TRÍCEPS ====================
        Exercise(
            id = "triceps_pushdown",
            name = "Extensión de Tríceps en Polea",
            muscleGroup = MuscleGroup.TRICEPS,
            secondaryMuscles = listOf("Ancóneo", "Core"),
            equipment = EquipmentType.CABLE,
            difficulty = DifficultyLevel.BEGINNER,
            animationType = AnimationType.TRICEPS_PUSHDOWN,
            summary = "Aislamiento preciso y seguro con tensión constante para las cabezas lateral y medial.",
            executionSteps = listOf(
                "Coloca una barra recta o cuerda en polea alta y pega los codos a tus costados.",
                "Inclina levemente el torso adelante (10°) para dejar espacio al recorrido.",
                "Extiende los codos empujando el agarre hacia abajo hasta bloquear por completo los brazos.",
                "Regresa subiendo solo los antebrazos hasta superar los 90° sin despegar los codos."
            ),
            breathingCue = "Exhala al extender hacia abajo; inhala al subir los antebrazos.",
            tempo = "2-1-1-1",
            commonMistakes = listOf(
                "Mover los codos hacia adelante y atrás convirtiéndolo en un pullover.",
                "Encorvar los hombros sobre la barra."
            ),
            recommendedSets = "3 – 4 series",
            recommendedReps = "12 – 15 reps",
            recommendedRestSeconds = 60,
            recommendedWorkSeconds = 35
        ),
        Exercise(
            id = "skull_crusher",
            name = "Press Francés en Banco",
            muscleGroup = MuscleGroup.TRICEPS,
            secondaryMuscles = listOf("Cabeza larga del tríceps"),
            equipment = EquipmentType.BARBELL,
            difficulty = DifficultyLevel.INTERMEDIATE,
            animationType = AnimationType.SKULL_CRUSHER,
            summary = "Estiramiento profundo bajo carga para desarrollar volumen en la cabeza larga del tríceps.",
            executionSteps = listOf(
                "Acuéstate en banco plano sosteniendo la barra Z sobre el pecho con brazos inclinados ligeramente atrás (~100°).",
                "Manteniendo los brazos superiores quietos, flexiona solo los codos bajando la barra detrás de la frente.",
                "Siente el estiramiento del tríceps en el punto bajo sin abrir los codos hacia los lados.",
                "Extiende los codos volviendo a la posición inicial con control."
            ),
            breathingCue = "Inhala al bajar detrás de la cabeza; exhala al extender arriba.",
            tempo = "3-1-1-0",
            commonMistakes = listOf(
                "Abrir los codos hacia afuera en exceso sobrecargando la articulación.",
                "Bajar directamente hacia la nariz con demasiado peso sin control."
            ),
            recommendedSets = "3 series",
            recommendedReps = "8 – 12 reps",
            recommendedRestSeconds = 75,
            recommendedWorkSeconds = 40
        ),

        // ==================== PIERNAS Y GLÚTEOS ====================
        Exercise(
            id = "barbell_squat",
            name = "Sentadilla Libre con Barra",
            muscleGroup = MuscleGroup.LEGS,
            secondaryMuscles = listOf("Glúteos", "Isquiotibiales", "Core", "Erectores"),
            equipment = EquipmentType.BARBELL,
            difficulty = DifficultyLevel.ADVANCED,
            animationType = AnimationType.BARBELL_SQUAT,
            summary = "El ejercicio global más completo para cuádriceps, glúteos, core y fuerza del tren inferior.",
            executionSteps = listOf(
                "Coloca la barra sobre los trapecios superiores, pies al ancho de hombros y puntas levemente hacia afuera.",
                "Inhala profundo llenando el abdomen (bracing) y desbloquea simultáneamente cadera y rodillas.",
                "Desciende hasta que la cadera rompa el paralelo manteniendo las rodillas alineadas con las puntas de los pies.",
                "Empuja el suelo con todo el pie y sube manteniendo el pecho firme y la barra vertical."
            ),
            breathingCue = "Inhala antes de bajar sosteniendo la presión abdominal; exhala al finalizar la subida.",
            tempo = "3-1-1-0",
            commonMistakes = listOf(
                "Colapsar las rodillas hacia adentro (valgo) al subir.",
                "Levantar los talones del suelo o redondear la zona lumbar abajo."
            ),
            recommendedSets = "4 series",
            recommendedReps = "5 – 8 reps",
            recommendedRestSeconds = 150,
            recommendedWorkSeconds = 45
        ),
        Exercise(
            id = "leg_press",
            name = "Prensa de Piernas 45°",
            muscleGroup = MuscleGroup.LEGS,
            secondaryMuscles = listOf("Glúteo mayor", "Aductores"),
            equipment = EquipmentType.MACHINE,
            difficulty = DifficultyLevel.BEGINNER,
            animationType = AnimationType.LEG_PRESS,
            summary = "Permite sobrecargar cuádriceps y glúteos con máxima estabilidad de espalda.",
            executionSteps = listOf(
                "Siéntate apoyando totalmente espalda y glúteos en el respaldo; coloca los pies al centro-bajo de la plataforma.",
                "Libera los seguros y desciende la plataforma doblando las rodillas hacia el pecho sin despegar el sacro.",
                "Frena justo antes de que la cadera se redondee en el asiento.",
                "Empuja con talones y mediopié sin hiperextender violentamente las rodillas arriba."
            ),
            breathingCue = "Inhala al bajar el carro; exhala durante el empuje.",
            tempo = "3-1-1-0",
            commonMistakes = listOf(
                "Bloquear las rodillas en hiperextensión al final del empuje.",
                "Despegar los glúteos del asiento por bajar demasiado."
            ),
            recommendedSets = "4 series",
            recommendedReps = "10 – 12 reps",
            recommendedRestSeconds = 105,
            recommendedWorkSeconds = 45
        ),
        Exercise(
            id = "romanian_deadlift",
            name = "Peso Muerto Rumano",
            muscleGroup = MuscleGroup.LEGS,
            secondaryMuscles = listOf("Isquiotibiales", "Glúteos", "Espalda baja"),
            equipment = EquipmentType.BARBELL,
            difficulty = DifficultyLevel.INTERMEDIATE,
            animationType = AnimationType.ROMANIAN_DEADLIFT,
            summary = "Bisagra de cadera esencial para fortalecer isquiotibiales y toda la cadena posterior.",
            executionSteps = listOf(
                "De pie con la barra pegada a los muslos, desbloquea levemente las rodillas (~15° fijos).",
                "Empuja la cadera hacia atrás manteniendo la espalda completamente recta y la barra rozando las piernas.",
                "Desciende hasta debajo de las rodillas (donde termina tu movilidad de cadera sin curvar la espalda).",
                "Contrae glúteos e isquios empujando la cadera hacia adelante para volver a la vertical."
            ),
            breathingCue = "Inhala arriba, mantén la presión al bajar y exhala al completar la extensión.",
            tempo = "3-1-1-0",
            commonMistakes = listOf(
                "Alejar la barra del cuerpo cargando tensión en la lumbar.",
                "Flexionar demasiado las rodillas convirtiéndolo en una sentadilla."
            ),
            recommendedSets = "3 – 4 series",
            recommendedReps = "8 – 10 reps",
            recommendedRestSeconds = 120,
            recommendedWorkSeconds = 40
        ),
        Exercise(
            id = "hip_thrust",
            name = "Hip Thrust con Barra",
            muscleGroup = MuscleGroup.GLUTES,
            secondaryMuscles = listOf("Isquiotibiales", "Cuádriceps", "Core"),
            equipment = EquipmentType.BARBELL,
            difficulty = DifficultyLevel.BEGINNER,
            animationType = AnimationType.HIP_THRUST,
            summary = "El ejercicio con mayor activación directa del glúteo mayor en extensión completa de cadera.",
            executionSteps = listOf(
                "Apoya la parte inferior de los omóplatos en el borde del banco y coloca la barra acolchada sobre la cadera.",
                "Coloca los pies de modo que las tibias queden verticales (90°) en la parte alta del movimiento.",
                "Empuja a través de los talones elevando la pelvis hasta alinear hombros, cadera y rodillas.",
                "Sostén 1–2 segundos arriba con retroversión pélvica y mirada al frente, luego baja controlado."
            ),
            breathingCue = "Inhala abajo; exhala fuerte al bloquear la cadera arriba.",
            tempo = "2-2-1-0",
            commonMistakes = listOf(
                "Arquear la espalda baja arriba en lugar de apretar glúteos y abdomen.",
                "Colocar los pies demasiado cerca o demasiado lejos del banco."
            ),
            recommendedSets = "4 series",
            recommendedReps = "8 – 12 reps",
            recommendedRestSeconds = 90,
            recommendedWorkSeconds = 40
        ),
        Exercise(
            id = "calf_raise",
            name = "Elevación de Talones (Gemelos)",
            muscleGroup = MuscleGroup.LEGS,
            secondaryMuscles = listOf("Sóleo", "Estabilizadores de tobillo"),
            equipment = EquipmentType.MACHINE,
            difficulty = DifficultyLevel.BEGINNER,
            animationType = AnimationType.CALF_RAISE,
            summary = "Trabajo completo del gastrocnemio y sóleo aprovechando pausa en estiramiento y contracción.",
            executionSteps = listOf(
                "Apoya las puntas de los pies sobre un escalón o plataforma de máquina con talones libres.",
                "Desciende los talones al máximo sintiendo el estiramiento del gemelo durante 1–2 segundos.",
                "Impúlsate hacia arriba elevando los talones todo lo posible sobre los metatarsos.",
                "Haz una pausa de 1 segundo arriba antes de volver a descender lentamente."
            ),
            breathingCue = "Inhala al estirar abajo; exhala al subir a puntillas.",
            tempo = "2-2-1-1",
            commonMistakes = listOf(
                "Rebotar rápido aprovechando la elasticidad del tendón de Aquiles sin trabajar el músculo."
            ),
            recommendedSets = "4 series",
            recommendedReps = "12 – 20 reps",
            recommendedRestSeconds = 45,
            recommendedWorkSeconds = 40
        ),

        // ==================== CORE Y ABDOMEN ====================
        Exercise(
            id = "cable_crunch",
            name = "Crunch Abdominal en Polea Alta",
            muscleGroup = MuscleGroup.CORE,
            secondaryMuscles = listOf("Oblicuos"),
            equipment = EquipmentType.CABLE,
            difficulty = DifficultyLevel.INTERMEDIATE,
            animationType = AnimationType.CABLE_CRUNCH,
            summary = "Flexión espinal con carga progresiva para hipertrofiar el recto abdominal.",
            executionSteps = listOf(
                "Arrodíllate frente a una polea alta sujetando la cuerda a los lados de la cabeza o frente.",
                "Fija la cadera inmóvil (no te sientes sobre los talones durante la bajada).",
                "Enrolla la columna llevando las costillas hacia la pelvis y los codos hacia los muslos.",
                "Aprieta el abdomen 1 segundo abajo y desenrolla vértebra a vértebra sin perder tensión."
            ),
            breathingCue = "Exhala todo el aire al contraer abajo; inhala al subir.",
            tempo = "2-1-2-0",
            commonMistakes = listOf(
                "Doblar únicamente la cadera manteniendo la espalda recta (eso trabaja psoas, no abdomen)."
            ),
            recommendedSets = "3 – 4 series",
            recommendedReps = "12 – 15 reps",
            recommendedRestSeconds = 60,
            recommendedWorkSeconds = 40
        ),
        Exercise(
            id = "hanging_leg_raise",
            name = "Elevación de Piernas Colgado",
            muscleGroup = MuscleGroup.CORE,
            secondaryMuscles = listOf("Flexores de cadera", "Antebrazos"),
            equipment = EquipmentType.BODYWEIGHT,
            difficulty = DifficultyLevel.ADVANCED,
            animationType = AnimationType.HANGING_LEG_RAISE,
            summary = "Movimiento exigente para la porción inferior del abdomen y control pélvico.",
            executionSteps = listOf(
                "Cuélgate de una barra fija con brazos estirados y hombros ligeramente activos.",
                "Evita el balanceo iniciando la subida con una inclinación de la pelvis hacia arriba.",
                "Eleva las rodillas al pecho o las piernas rectas hacia la barra enroscando el pubis.",
                "Desciende lentamente frenando cualquier péndulo."
            ),
            breathingCue = "Exhala al elevar las piernas y enrollar la pelvis; inhala al bajar.",
            tempo = "2-1-2-0",
            commonMistakes = listOf(
                "Subir solo hasta 90° sin enroscar la pelvis hacia arriba.",
                "Balancearse usando impulso de espalda."
            ),
            recommendedSets = "3 series",
            recommendedReps = "8 – 15 reps",
            recommendedRestSeconds = 60,
            recommendedWorkSeconds = 35
        ),
        Exercise(
            id = "plank_hold",
            name = "Plancha Abdominal Isométrica",
            muscleGroup = MuscleGroup.CORE,
            secondaryMuscles = listOf("Transverso", "Glúteos", "Serrato anterior"),
            equipment = EquipmentType.BODYWEIGHT,
            difficulty = DifficultyLevel.BEGINNER,
            animationType = AnimationType.PLANK_HOLD,
            summary = "Entrenamiento de estabilidad anti-extensión para proteger la columna bajo cualquier carga.",
            executionSteps = listOf(
                "Apoya los antebrazos bajo los hombros y las puntas de los pies atrás formando una línea recta.",
                "Aprieta con fuerza glúteos y cuádriceps y realiza una ligera retroversión pélvica.",
                "Empuja el suelo con los codos activando el abdomen como si esperaras un golpe suave.",
                "Mantén la posición respirando de forma rítmica sin dejar caer la cadera."
            ),
            breathingCue = "Respiración nasal controlada y constante mientras mantienes la tensión.",
            tempo = "Isométrico",
            commonMistakes = listOf(
                "Hundir la zona lumbar o levantar demasiado los glúteos en pico.",
                "Contener la respiración bloqueando el diafragma."
            ),
            recommendedSets = "3 – 4 series",
            recommendedReps = "30 – 60 seg",
            recommendedRestSeconds = 45,
            recommendedWorkSeconds = 45
        ),
        Exercise(
            id = "ab_wheel_rollout",
            name = "Rueda Abdominal (Rollout)",
            muscleGroup = MuscleGroup.CORE,
            secondaryMuscles = listOf("Dorsales", "Hombros", "Oblicuos"),
            equipment = EquipmentType.BODYWEIGHT,
            difficulty = DifficultyLevel.INTERMEDIATE,
            animationType = AnimationType.AB_WHEEL_ROLLOUT,
            summary = "Desafío intenso de anti-extensión dinámica para todo el cinturón abdominal.",
            executionSteps = listOf(
                "Arrodíllate sobre una colchoneta sujetando la rueda abdominal con brazos estirados.",
                "Redondea ligeramente la parte baja de la espalda (retroversión pélvica) antes de salir.",
                "Rueda hacia adelante extendiendo cadera y hombros hasta donde mantengas el control sin arquear.",
                "Regresa tirando con el abdomen y los dorsales hasta volver sobre tus rodillas."
            ),
            breathingCue = "Inhala al extender hacia adelante; exhala al recoger hacia atrás.",
            tempo = "3-1-2-0",
            commonMistakes = listOf(
                "Dejar caer la zona lumbar al llegar al punto máximo de extensión."
            ),
            recommendedSets = "3 series",
            recommendedReps = "8 – 12 reps",
            recommendedRestSeconds = 60,
            recommendedWorkSeconds = 35
        )
    )

    val routines: List<WorkoutRoutine> = listOf(
        WorkoutRoutine(
            id = "full_body_360",
            title = "Cuerpo Completo 360°",
            subtitle = "Fuerza global y técnica esencial en una sesión",
            level = DifficultyLevel.INTERMEDIATE,
            durationMinutes = 55,
            goal = "Hipertrofia y fuerza general",
            exerciseIds = listOf(
                "barbell_squat",
                "bench_press_barbell",
                "barbell_row",
                "overhead_press",
                "romanian_deadlift",
                "plank_hold"
            )
        ),
        WorkoutRoutine(
            id = "push_power",
            title = "Día de Empuje (Push)",
            subtitle = "Pecho, deltoides y tríceps con tensión completa",
            level = DifficultyLevel.INTERMEDIATE,
            durationMinutes = 50,
            goal = "Volumen tren superior anterior",
            exerciseIds = listOf(
                "bench_press_barbell",
                "incline_press_dumbbell",
                "overhead_press",
                "lateral_raise",
                "cable_chest_fly",
                "triceps_pushdown"
            )
        ),
        WorkoutRoutine(
            id = "pull_width",
            title = "Día de Tirón (Pull)",
            subtitle = "Espalda amplia, postura y bíceps definidos",
            level = DifficultyLevel.INTERMEDIATE,
            durationMinutes = 50,
            goal = "Amplitud dorsal y tracción",
            exerciseIds = listOf(
                "pull_up",
                "barbell_row",
                "lat_pulldown",
                "face_pull",
                "barbell_curl",
                "hammer_curl"
            )
        ),
        WorkoutRoutine(
            id = "lower_core",
            title = "Piernas, Glúteos y Core",
            subtitle = "Potencia de tren inferior y estabilidad abdominal",
            level = DifficultyLevel.BEGINNER,
            durationMinutes = 50,
            goal = "Tren inferior y zona media",
            exerciseIds = listOf(
                "leg_press",
                "romanian_deadlift",
                "hip_thrust",
                "calf_raise",
                "cable_crunch",
                "ab_wheel_rollout"
            )
        )
    )

    fun getExerciseById(id: String): Exercise? = exercises.find { it.id == id }
}
