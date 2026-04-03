<template>
  <div class="filter-box">
    <button
      :class="{ active: modelValue === 'all' }"
      @click="$emit('update:modelValue', 'all')"
    >
      全部
    </button>
    <button
      :class="{ active: modelValue === 'done' }"
      @click="$emit('update:modelValue', 'done')"
    >
      已完成
    </button>
    <button
      :class="{ active: modelValue === 'undone' }"
      @click="$emit('update:modelValue', 'undone')"
    >
      未完成
    </button>
  </div>
</template>

<script setup>
defineProps({
  modelValue: {
    type: String,
    required: true
  }
})

defineEmits(['update:modelValue'])
</script>