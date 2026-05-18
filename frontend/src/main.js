import Vue from 'vue'
import ElementUI from 'element-ui'
import 'element-ui/lib/theme-chalk/index.css'
import './index.css'
import App from './App.vue'
import router from './router'
import store from './store'
import { formatDate } from './utils/format'

Vue.config.productionTip = false

Vue.use(ElementUI)

Vue.prototype.$formatDate = formatDate

new Vue({
  router,
  store,
  render: h => h(App)
}).$mount('#app')
