<template>
  <div style="display: flex; justify-content: center; align-items: center; height: 100vh; background: #f0f2f5;">
    <el-card style="width: 400px;">
      <h2 style="text-align: center;">实验室设备借用系统</h2>
      <el-form>
        <el-form-item>
          <el-input v-model="form.username" placeholder="用户名" />
        </el-form-item>
        <el-form-item>
          <el-input v-model="form.password" type="password" placeholder="密码" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleLogin" style="width:100%">登录</el-button>
        </el-form-item>
      </el-form>
      <div style="text-align: center; color: #999;">
        测试账号：admin / 123456
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'
import { ElMessage } from 'element-plus'

const router = useRouter()
const form = reactive({ username: '', password: '' })

const handleLogin = async () => {
  try {
    const res = await axios.post('http://localhost:8080/api/user/login', {
      username: form.username,
      password: form.password
    })
    if (res.data.code === 200) {
      localStorage.setItem('token', res.data.data)
      ElMessage.success('登录成功')
      // 跳转到设备列表页
      router.push('/equipment')
    } else {
      ElMessage.error(res.data.msg)
    }
  } catch (error) {
    ElMessage.error('登录失败')
  }
}
</script>