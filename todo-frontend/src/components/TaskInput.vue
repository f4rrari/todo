<template>
  <div class="add-box">
    <input
      :value="modelValue"
      @input="$emit('update:modelValue', $event.target.value)"
      @keyup.enter="$emit('submit')"
      placeholder="输入新任务"
    />
    <button @click="$emit('submit')">新增</button>
  </div>
</template>

<script setup>
defineProps({
  modelValue: {
    type: String,
    required: true
  }
})

defineEmits(['update:modelValue', 'submit'])
</script>