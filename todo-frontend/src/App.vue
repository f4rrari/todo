<template>
  <div class="container">
    <h1>任务管理器</h1>

    <TaskInput
      v-model="newTaskTitle"
      @submit="addTask"
    />

    <TaskFilter v-model="filterStatus" />

    <ul class="task-list">
      <TaskItem
        v-for="task in filteredTasks"
        :key="task.id"
        :task="task"
        :is-editing="editingTaskId === task.id"
        :editing-title="editingTitle"
        @start-edit="startEdit"
        @cancel-edit="cancelEdit"
        @save-edit="saveEdit"
        @update:editingTitle="editingTitle = $event"
        @toggle-task="toggleTask"
        @remove-task="removeTask"
      />
    </ul>

    <p v-if="filteredTasks.length === 0" class="empty-text">
      当前筛选条件下没有任务。
    </p>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { getTasks, createTask, updateTask, deleteTask } from './api/task'
import TaskItem from './components/TaskItem.vue'
import TaskInput from './components/TaskInput.vue'
import TaskFilter from './components/TaskFilter.vue'

const tasks = ref([])
const newTaskTitle = ref('')

const editingTaskId = ref(null)
const editingTitle = ref('')

const filterStatus = ref('all')

const filteredTasks = computed(() => {
  let result = []

  if (filterStatus.value === 'done') {
    result = tasks.value.filter(task => task.done)
  } else if (filterStatus.value === 'undone') {
    result = tasks.value.filter(task => !task.done)
  } else {
    result = tasks.value
  }

  return result.slice().sort((a, b) => {
    return new Date(b.updatedAt) - new Date(a.updatedAt)
  })
})

const fetchTasks = async () => {
  try {
    const response = await getTasks()
    tasks.value = response.data
  } catch (error) {
    console.error('获取任务失败:', error)
  }
}

const addTask = async () => {
  const title = newTaskTitle.value.trim()
  if (!title) return

  try {
    await createTask(title)
    newTaskTitle.value = ''
    await fetchTasks()
  } catch (error) {
    console.error('新增任务失败:', error)
  }
}

const toggleTask = async (task) => {
  try {
    await updateTask(task.id, {
      done: !task.done
    })
    await fetchTasks()
  } catch (error) {
    console.error('更新任务状态失败:', error)
  }
}

const removeTask = async (id) => {
  try {
    await deleteTask(id)
    await fetchTasks()
  } catch (error) {
    console.error('删除任务失败:', error)
  }
}

const startEdit = (task) => {
  editingTaskId.value = task.id
  editingTitle.value = task.title
}

const cancelEdit = () => {
  editingTaskId.value = null
  editingTitle.value = ''
}

const saveEdit = async (task) => {
  const title = editingTitle.value.trim()
  if (!title) return

  try {
    await updateTask(task.id, { title })
    cancelEdit()
    await fetchTasks()
  } catch (error) {
    console.error('编辑任务失败:', error)
  }
}

onMounted(() => {
  fetchTasks()
})
</script>