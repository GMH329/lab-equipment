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

// 新增：路由守卫。没登录（localStorage 里没有 token）就只能停在登录页，
// 直接输 /equipment 会被弹回 /login。
router.beforeEach((to) => {
  const token = localStorage.getItem('token')
  if (to.path !== '/login' && !token) {
    return '/login'
  }
  return true
})

export default router
