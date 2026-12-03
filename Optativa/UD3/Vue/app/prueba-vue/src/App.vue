<script setup>
import { ref } from 'vue'

const nombre = ref('Jose')
const anioActual = ref(2026)

const precioBase = ref(100)
const iva = ref(21)

const coche = ref({
  marca: 'Toyota',
  modelo:'Corolla',
  kilometros: 45000
})
</script>

<template>
  <main class="ejercicio">
    <section>
      <h2>1.Saludo y año</h2>
      <p>Hola, soy {{ Álvaro }} y estamos en {{ anioActual }}.</p>
    </section>

    <section>
      <h2>2.Operacion directa</h2>
      <p>Precio Base: {{ precioBase }} $</p>
      <p>IVA: {{ iva }} %</p>
      <p>Precio con IVA: {{ precioBase + (precioBase * iva) / 100 }} $</p>
    </section>

    <section>
      <h2>3.Acceso a un objeto</h2>
      <p>Marca: {{ coche.marca }}</p>
      <p>Modelo: {{ coche.modelo }}</p>
      <p>kilometros: {{ coche.kilometros }}</p>
    </section>
  </main>
</template>

<style scoped>
.ejercicio {
  max-width: 600px;
  margin: 40px auto;
  font-family: system-ui, sans-serif;
  display: flex;
  flex-direction: column;
  gap: 24px;
}

section {
  padding: 16px;
  border: 1px solid #ddd;
  border-radius: 8px;
}
</style>