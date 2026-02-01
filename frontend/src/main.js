import { createApp } from 'vue'
import { createPinia } from 'pinia'
import App from './App.vue'
import router from './router'

// Import Vant Styles
import 'vant/lib/index.css'
import { Button, Field, CellGroup, Form, NavBar, Tabbar, TabbarItem, List, Cell, Tag, Card, Dialog, Toast } from 'vant'

const app = createApp(App)

app.use(createPinia())
app.use(router)

// Register Vant Components globally for simplicity
app.use(Button).use(Field).use(CellGroup).use(Form).use(NavBar).use(Tabbar).use(TabbarItem)
app.use(List).use(Cell).use(Tag).use(Card).use(Dialog).use(Toast)

app.mount('#app')
