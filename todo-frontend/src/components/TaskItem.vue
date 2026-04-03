<template>
  <li class="task-item">
    <template v-if="isEditing">
      <div class="task-main">
        <input
          :value="editingTitle"
          class="edit-input"
          @input="handleInput"
          @keyup.enter="emitSave"
          placeholder="输入新的任务标题"
        />

        <div class="task-time">
          <small>创建时间：{{ formatDateTime(task.createdAt) }}</small>
          <small>更新时间：{{ formatDateTime(task.updatedAt) }}</small>
        </div>
      </div>

      <div class="actions">
        <button @click="emitSave">保存</button>
        <button @click="$emit('cancel-edit')">取消</button>
      </div>
    </template>

    <template v-else>
      <div class="task-main">
        <span :class="{ done: task.done }" class="task-title">
          {{ task.title }}
        </span>

        <div class="task-time">
          <small>创建时间：{{ formatDateTime(task.createdAt) }}</small>
          <small>更新时间：{{ formatDateTime(task.updatedAt) }}</small>
        </div>
      </div>

      <div class="actions">
        <button @click="$emit('start-edit', task)">编辑</button>
        <button @click="$emit('toggle-task', task)">
          {{ task.done ? '设为未完成' : '设为完成' }}
        </button>
        <button @click="$emit('remove-task', task.id)">删除</button>
      </div>
    </template>
  </li>
</template>

<script setup>
const props = defineProps({
  task: {
    type: Object,
    required: true
  },
  isEditing: {
    type: Boolean,
    required: true
  },
  editingTitle: {
    type: String,
    required: true
  }
})

const emit = defineEmits([
  'start-edit',
  'cancel-edit',
  'save-edit',
  'update:editingTitle',
  'toggle-task',
  'remove-task'
])

const handleInput = (event) => {
  emit('update:editingTitle', event.target.value)
}

const emitSave = () => {
  emit('save-edit', props.task)
}

const formatDateTime = (dateTimeString) => {
  if (!dateTimeString) return ''

  const date = new Date(dateTimeString)
  if (Number.isNaN(date.getTime())) {
    return dateTimeString
  }

  return date.toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit',
    second: '2-digit'
  })
}
</script>