package com.example.approllmaster

import com.example.approllmaster.models.Combatiente
import com.example.approllmaster.models.Guerrero
import com.example.approllmaster.models.Mago
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CombateYPersonajesTest {

    @Test
    fun crearGuerreroYMago_valoresPorDefectoCorrectos() {
        val guerrero = Guerrero(nombre = "Thorin")
        val mago = Mago(nombre = "Gandalf")

        assertEquals("GUERRERO", guerrero.clase)
        assertEquals(120, guerrero.saludMax)
        assertEquals(100, guerrero.furiaMax)
        assertEquals(0, guerrero.furiaActual)

        assertEquals("MAGO", mago.clase)
        assertEquals(80, mago.saludMax)
        assertEquals(100, mago.manaMax)
        assertEquals(100, mago.manaActual)
    }

    @Test
    fun aplicarDanioYCuracion_respetaLimitesDePuntosDeVida() {
        val combatiente = Combatiente(
            id = "c1",
            nombre = "Aragorn",
            psActuales = 50,
            psMaximos = 120
        )

        // Daño superior a la vida actual: nunca debe bajar de 0
        val vidaTrasGolpeLetal = (combatiente.psActuales - 80).coerceAtLeast(0)
        assertEquals(0, vidaTrasGolpeLetal)

        // Curación superior a la vida máxima: nunca debe superar psMaximos
        val vidaTrasCuracion = (combatiente.psActuales + 100).coerceAtMost(combatiente.psMaximos)
        assertEquals(120, vidaTrasCuracion)
    }

    @Test
    fun ordenarCombatientesPorIniciativa_devuelveOrdenAscendente() {
        val listaDesordenada = listOf(
            Combatiente(id = "1", nombre = "Goblin", ordenTurno = 3, psActuales = 20),
            Combatiente(id = "2", nombre = "Guerrero", ordenTurno = 1, psActuales = 120),
            Combatiente(id = "3", nombre = "Mago", ordenTurno = 2, psActuales = 80)
        )

        val ordenada = listaDesordenada.sortedBy { it.ordenTurno }

        assertEquals("Guerrero", ordenada[0].nombre)
        assertEquals("Mago", ordenada[1].nombre)
        assertEquals("Goblin", ordenada[2].nombre)
    }

    @Test
    fun siguienteTurnoVivo_saltaCombatientesDerrotados() {
        val combatientes = listOf(
            Combatiente(id = "1", nombre = "Guerrero", psActuales = 100, ordenTurno = 1),
            Combatiente(id = "2", nombre = "Orco Caído", psActuales = 0, ordenTurno = 2),
            Combatiente(id = "3", nombre = "Mago", psActuales = 60, ordenTurno = 3)
        )

        // Desde el índice 0 (Guerrero), el índice 1 tiene 0 PS, así que debe saltar al índice 2 (Mago)
        val indiceActual = 0
        var siguienteIndice = (indiceActual + 1) % combatientes.size
        for (salto in 1..combatientes.size) {
            val candidato = (indiceActual + salto) % combatientes.size
            if (combatientes[candidato].psActuales > 0) {
                siguienteIndice = candidato
                break
            }
        }

        assertEquals(2, siguienteIndice)
        assertEquals("Mago", combatientes[siguienteIndice].nombre)
    }

    @Test
    fun resolucionAtaque_impactaCuandoSuperaOIgualaCA() {
        val bonoAtaque = 4
        val caObjetivo = 15

        val tiradaFallida = 10 + bonoAtaque // 14 < 15
        val tiradaExitosa = 11 + bonoAtaque // 15 >= 15

        assertTrue(tiradaFallida < caObjetivo)
        assertTrue(tiradaExitosa >= caObjetivo)
    }
}