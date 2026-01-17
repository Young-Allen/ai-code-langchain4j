# AI 编程小助手 - 前端项目

这是一个基于 Vue3 的聊天界面应用，用于与 AI 编程助手进行实时对话。

## 功能特性

- 💬 聊天室风格的界面设计
- 📱 用户消息显示在右侧，AI 消息显示在左侧
- 🔄 基于 SSE（Server-Sent Events）的实时流式响应
- 🆔 自动生成会话ID，区分不同会话
- ✨ 现代化的 UI 设计，流畅的用户体验

## 技术栈

- **Vue 3** - 渐进式 JavaScript 框架
- **Vite** - 下一代前端构建工具
- **Axios** - HTTP 客户端库（虽然主要使用 EventSource，但项目已包含）

## 项目结构

```
ai-code-helper-frontend/
├── src/
│   ├── api/
│   │   └── chat.js          # SSE 聊天接口封装
│   ├── App.vue              # 主应用组件（聊天界面）
│   ├── main.js              # 应用入口文件
│   └── style.css            # 全局样式
├── index.html               # HTML 模板
├── vite.config.js           # Vite 配置文件
└── package.json             # 项目依赖配置
```

## 安装和运行

### 1. 安装依赖

```bash
npm install
```

### 2. 启动开发服务器

```bash
npm run dev
```

应用将在 `http://localhost:3000` 启动。

### 3. 构建生产版本

```bash
npm run build
```

构建产物将输出到 `dist/` 目录。

## 后端接口说明

### 接口地址

- **基础URL**: `http://localhost:8124/api`
- **聊天接口**: `GET /ai/chat?memoryId={memoryId}&message={message}`

### 接口要求

- 接口返回格式为 **SSE (Server-Sent Events)**
- `memoryId`: 会话ID，用于区分不同的聊天会话
- `message`: 用户输入的消息内容

### 后端接口示例（Spring Boot）

```java
@GetMapping("/chat")
public Flux<ServerSentEvent<String>> chat(int memoryId, String message) {
    return aiCodeHelperService.chatStream(memoryId, message)
            .map(chunk -> ServerSentEvent.<String>builder()
                    .data(chunk)
                    .build());
}
```

## 使用说明

1. 打开应用后，系统会自动生成一个会话ID（显示在输入框下方）
2. 在输入框中输入问题，按 `Enter` 或点击"发送"按钮
3. AI 的回复会通过 SSE 实时流式显示
4. 每个会话使用独立的 `memoryId`，刷新页面会生成新的会话ID

## 注意事项

1. **跨域问题**: 如果前端和后端运行在不同端口，需要确保后端配置了 CORS 支持
2. **SSE 连接**: EventSource 不支持自定义请求头，如果后端需要认证，可能需要通过 URL 参数传递 token
3. **浏览器兼容性**: EventSource 在现代浏览器中都有良好支持

## 开发建议

- 如需修改 API 地址，请编辑 `src/api/chat.js` 中的 `API_BASE_URL`
- 界面样式可通过修改 `src/App.vue` 中的 `<style>` 部分进行自定义
- 如需添加新功能（如消息历史、多会话管理等），可以在现有组件基础上扩展
