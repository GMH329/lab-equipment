<template>
  <div style="padding: 20px;">
    <h1>设备列表</h1>
    <el-table :data="equipmentList" border>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="设备名称" />
      <el-table-column prop="availableCount" label="可用数量" />
      <el-table-column prop="totalCount" label="总数" />
      <el-table-column label="操作">
        <template #default="{ row }">
          <el-button 
            type="primary" 
            size="small"
            :disabled="row.availableCount === 0"
            @click="handleBorrow(row.id)"
          >借用</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
import { ElMessage } from 'element-plus'

const equipmentList = ref([])

const fetchList = async () => {
  const res = await axios.get('http://localhost:8080/api/equipment/list')
  equipmentList.value = res.data.data
}

const handleBorrow = async (id) => {
  try {
    const res = await axios.post(`http://localhost:8080/api/equipment/borrow/${id}`)
    if (res.data.code === 200) {
      ElMessage.success('借用成功')
      fetchList()
    } else {
      ElMessage.error(res.data.msg)
    }
  } catch (error) {
    ElMessage.error('借用失败')
  }
}

onMounted(() => fetchList())
</script>