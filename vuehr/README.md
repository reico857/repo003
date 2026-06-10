# vuehr

vuehr 是 vhr 项目的前端管理台，基于 Vue 2 和 Element UI 构建，负责登录、权限菜单、员工资料、薪资管理、系统配置、消息通知和聊天等页面交互。

## 目录角色

- `src/components/`：业务页面与复用组件
- `src/router/`：路由配置
- `src/store/`：全局状态管理
- `src/utils/`：请求与格式化工具

## 开发命令

```bash
npm install
npm run dev
```

本地开发默认访问：`http://localhost:8080`

## 构建验证

```bash
npm run build
```

前端开发环境通过代理转发后端接口，请先确保后端服务已经启动。
