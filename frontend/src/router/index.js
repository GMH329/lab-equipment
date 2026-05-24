import { createRouter, createWebHistory } from 'vue-router'
import Login from '../views/Login.vue'
import EquipmentList from '../views/EquipmentList.vue'

const routes = [
  { path: '/', redirect: '/login' },
  { path: '/login', component: Login },
  { path: '/equipment', component: EquipmentList }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router