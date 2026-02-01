<script setup>
import { ref, onMounted } from 'vue'
import { useUserStore } from '../stores/user'
import axios from 'axios'
import { showSuccessToast, showFailToast } from 'vant'

const active = ref(0)
const userStore = useUserStore()
const orders = ref([])

// Form Data
const pickupCode = ref('')
const pickupLocation = ref('East Gate')
const deliveryLocation = ref('Dormitory 10')
const description = ref('')

const onSubmit = async () => {
  try {
    const res = await axios.post('/api/order/create', {
      studentId: userStore.user.id,
      pickupCode: pickupCode.value,
      pickupLocation: pickupLocation.value,
      deliveryLocation: deliveryLocation.value,
      description: description.value,
      price: 5.00
    })
    if (res.data.code === 200) {
      showSuccessToast('Order Placed!')
      active.value = 1 // Switch to list tab
      fetchOrders()
    }
  } catch (err) {
    showFailToast('Failed to place order')
  }
}

const fetchOrders = async () => {
  try {
    const res = await axios.get(`/api/order/my-orders?userId=${userStore.user.id}&role=STUDENT`)
    if (res.data.code === 200) {
      orders.value = res.data.data
    }
  } catch (err) {
    console.error(err)
  }
}

onMounted(() => {
  fetchOrders()
})
</script>

<template>
  <div class="page-container">
    <van-nav-bar title="我是学生 - 下单" />
    
    <!-- Tab 1: Place Order -->
    <div v-if="active === 0" class="content">
      <van-form @submit="onSubmit">
        <van-cell-group inset title="Order Info">
          <van-field v-model="pickupCode" name="Code" label="取件码" placeholder="SMS Code / Pickup No." :rules="[{ required: true }]" />
          <van-field v-model="pickupLocation" name="From" label="取件点" placeholder="e.g. East Gate" />
          <van-field v-model="deliveryLocation" name="To" label="送达点" placeholder="e.g. Dorm 5" />
          <van-field v-model="description" name="Note" label="备注" placeholder="e.g. Leave at door" />
        </van-cell-group>
        <div style="margin: 16px;">
          <van-button round block type="primary" native-type="submit">
            发布订单 (￥5.00)
          </van-button>
        </div>
      </van-form>
    </div>

    <!-- Tab 2: History -->
    <div v-if="active === 1" class="content">
      <van-list>
        <van-card
          v-for="item in orders"
          :key="item.id"
          :price="item.price"
          :desc="item.description"
          :title="`${item.pickupLocation} -> ${item.deliveryLocation}`"
          :thumb="'https://fastly.jsdelivr.net/npm/@vant/assets/cat.jpeg'"
        >
          <template #tags>
            <van-tag plain type="primary">{{ item.status }}</van-tag>
            <van-tag plain type="danger" v-if="item.pickupCode">Code: {{ item.pickupCode }}</van-tag>
          </template>
        </van-card>
      </van-list>
    </div>

    <van-tabbar v-model="active" @change="fetchOrders">
      <van-tabbar-item icon="edit">下单</van-tabbar-item>
      <van-tabbar-item icon="orders-o">订单</van-tabbar-item>
    </van-tabbar>
  </div>
</template>

<style scoped>
.page-container {
  padding-bottom: 50px;
}
.content {
  margin-top: 20px;
}
</style>
