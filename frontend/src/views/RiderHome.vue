<script setup>
import { ref, onMounted } from 'vue'
import { useUserStore } from '../stores/user'
import axios from 'axios'
import { showSuccessToast, showFailToast } from 'vant'

const active = ref(0)
const userStore = useUserStore()
const pendingOrders = ref([])
const myTasks = ref([])

const fetchPending = async () => {
  try {
    const res = await axios.get('/api/order/pending')
    if (res.data.code === 200) {
      pendingOrders.value = res.data.data
    }
  } catch (err) {
    console.error(err)
  }
}

const fetchMyTasks = async () => {
  try {
    const res = await axios.get(`/api/order/my-orders?userId=${userStore.user.id}&role=RIDER`)
    if (res.data.code === 200) {
      myTasks.value = res.data.data
    }
  } catch (err) {
    console.error(err)
  }
}

const acceptOrder = async (orderId) => {
  try {
    const res = await axios.post(`/api/order/accept?orderId=${orderId}&riderId=${userStore.user.id}`)
    if (res.data.code === 200) {
      showSuccessToast('Grabbed!')
      fetchPending()
      fetchMyTasks()
    }
  } catch (err) {
    showFailToast('Failed to grab')
  }
}

const completeOrder = async (orderId) => {
  try {
    const res = await axios.post(`/api/order/complete?orderId=${orderId}`)
    if (res.data.code === 200) {
      showSuccessToast('Completed!')
      fetchMyTasks()
    }
  } catch (err) {
    showFailToast('Failed to complete')
  }
}

onMounted(() => {
  fetchPending()
  fetchMyTasks()
})
</script>

<template>
  <div class="page-container">
    <van-nav-bar title="我是骑手 - 接单大厅" />
    
    <!-- Tab 1: Order Hall -->
    <div v-if="active === 0" class="content">
      <div v-if="pendingOrders.length === 0" style="text-align:center; padding:20px; color:#999;">暂无新订单</div>
      <van-card
        v-for="item in pendingOrders"
        :key="item.id"
        :price="item.price"
        :desc="item.description"
        :title="`${item.pickupLocation} -> ${item.deliveryLocation}`"
        :thumb="'https://fastly.jsdelivr.net/npm/@vant/assets/ipad.jpeg'"
      >
        <template #footer>
          <van-button size="mini" type="primary" @click="acceptOrder(item.id)">抢单 Grab</van-button>
        </template>
      </van-card>
    </div>

    <!-- Tab 2: My Tasks -->
    <div v-if="active === 1" class="content">
      <van-card
        v-for="item in myTasks"
        :key="item.id"
        :price="item.price"
        :desc="item.description"
        :title="`${item.pickupLocation} -> ${item.deliveryLocation}`"
        :thumb="'https://fastly.jsdelivr.net/npm/@vant/assets/ipad.jpeg'"
      >
        <template #tags>
           <van-tag type="success">{{ item.status }}</van-tag>
        </template>
        <template #footer>
          <van-button v-if="item.status !== 'DELIVERED'" size="mini" type="success" @click="completeOrder(item.id)">确认送达 Complete</van-button>
        </template>
      </van-card>
    </div>

    <van-tabbar v-model="active" @change="() => { fetchPending(); fetchMyTasks(); }">
      <van-tabbar-item icon="shop-o">接单大厅</van-tabbar-item>
      <van-tabbar-item icon="logistics">我的任务</van-tabbar-item>
    </van-tabbar>
  </div>
</template>

<style scoped>
.page-container {
  padding-bottom: 50px;
}
.content {
  margin-top: 10px;
}
</style>
