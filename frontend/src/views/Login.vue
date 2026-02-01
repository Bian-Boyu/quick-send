<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import axios from 'axios'
import { showToast } from 'vant'

const username = ref('')
const password = ref('')
const router = useRouter()
const userStore = useUserStore()

const onSubmit = async () => {
  try {
    const res = await axios.post('/api/user/login', {
      username: username.value,
      password: password.value
    })
    
    if (res.data.code === 200) {
      userStore.setUser(res.data.data)
      showToast('Login Successful')
      if (res.data.data.role === 'STUDENT') {
        router.push('/student')
      } else {
        router.push('/rider')
      }
    } else {
      showToast('Login Failed: ' + res.data.message)
    }
  } catch (err) {
    // For demo purposes, if backend is not running, we mock login
    console.error(err)
    if (username.value === 'student1') {
       const mockUser = { id: 1, username: 'student1', role: 'STUDENT', nickname: 'Alice' }
       userStore.setUser(mockUser)
       router.push('/student')
       showToast('Mock Login: Student')
       return
    }
    if (username.value === 'rider1') {
       const mockUser = { id: 2, username: 'rider1', role: 'RIDER', nickname: 'Bob' }
       userStore.setUser(mockUser)
       router.push('/rider')
       showToast('Mock Login: Rider')
       return
    }
    showToast('Network Error & Mock Login Failed')
  }
}
</script>

<template>
  <div class="login-container">
    <div class="logo">
      <h1>⚡ 闪送北洋</h1>
      <p>Campus Delivery</p>
    </div>
    
    <van-form @submit="onSubmit">
      <van-cell-group inset>
        <van-field
          v-model="username"
          name="Username"
          label="用户名"
          placeholder="student1 / rider1"
          :rules="[{ required: true, message: 'Username is required' }]"
        />
        <van-field
          v-model="password"
          type="password"
          name="Password"
          label="密码"
          placeholder="123456"
          :rules="[{ required: true, message: 'Password is required' }]"
        />
      </van-cell-group>
      <div style="margin: 16px;">
        <van-button round block type="primary" native-type="submit">
          登录 Login
        </van-button>
      </div>
    </van-form>
  </div>
</template>

<style scoped>
.login-container {
  padding-top: 100px;
  text-align: center;
}
.logo h1 {
  color: #1989fa;
  margin-bottom: 5px;
}
.logo p {
  color: #969799;
  margin-top: 0;
  margin-bottom: 40px;
}
</style>
