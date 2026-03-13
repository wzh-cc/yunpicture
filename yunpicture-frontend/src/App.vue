<template>
  <div id="app">
    <a-config-provider :locale="zhCN">
      <BasicLayout />
    </a-config-provider>
  </div>
</template>

<script setup lang="ts">

//全局中文化
import zhCN from 'ant-design-vue/es/locale/zh_CN';
import dayjs from 'dayjs';
import 'dayjs/locale/zh-cn';
dayjs.locale('zh-cn');

import { RouterLink, RouterView } from 'vue-router'
import HelloWorld from './components/HelloWorld.vue'
import BasicLayout from '@/layouts/BasicLayout.vue'
//import { healthUsingGet } from '@/api/mainController.ts'
//import { useLoginUserStore } from '@/stores/useLoginUserStore.ts'

//改为在权限校验文件中获取
//const loginUserStore = useLoginUserStore()
//loginUserStore.fetchLoginUser()

//healthUsingGet().then((res) => {
//console.log(res)
//})
</script>

<style scoped></style>
