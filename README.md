# AI 编程小助手

这是一个前后端分离的 AI 编程助手应用，提供编程学习和求职面试相关的智能问答服务。

- **前端**：基于 Vue3 的现代化聊天界面
- **后端**：基于 Spring Boot 和 LangChain4j 的 AI 服务端

## 功能特性

- 💬 聊天室风格的界面设计
- 📱 用户消息显示在右侧，AI 消息显示在左侧
- 🔄 基于 SSE（Server-Sent Events）的实时流式响应
- 🆔 自动生成会话ID，区分不同会话
- ✨ 现代化的 UI 设计，流畅的用户体验

## 技术栈

### 前端技术栈

- **Vue 3** - 渐进式 JavaScript 框架
- **Vite** - 下一代前端构建工具
- **Axios** - HTTP 客户端库（虽然主要使用 EventSource，但项目已包含）

### 后端技术栈

- **Spring Boot 3.5.9** - Java 后端框架
- **Java 21** - 现代 Java 版本
- **LangChain4j** - Java 版本的 LangChain，用于构建 AI 应用
- **DashScope (通义千问)** - 阿里云大语言模型服务
- **Reactor** - 响应式编程框架，用于实现 SSE 流式响应
- **MCP (Model Context Protocol)** - 模型上下文协议，支持外部工具调用
- **RAG (Retrieval-Augmented Generation)** - 检索增强生成技术
- **Jsoup** - HTML 解析库，用于网页爬取
- **Lombok** - Java 代码简化工具

## 项目结构

```
ai-code-helper/
├── ai-code-helper-frontend/     # 前端项目
│   ├── src/
│   │   ├── api/
│   │   │   └── chat.js          # SSE 聊天接口封装
│   │   ├── App.vue              # 主应用组件（聊天界面）
│   │   ├── main.js              # 应用入口文件
│   │   └── style.css            # 全局样式
│   ├── index.html               # HTML 模板
│   ├── vite.config.js           # Vite 配置文件
│   └── package.json             # 项目依赖配置
│
└── 后端项目（根目录）
    ├── src/main/java/com/example/aicodehelper/
    │   ├── ai/
    │   │   ├── controller/
    │   │   │   └── AiController.java       # AI 接口控制器
    │   │   ├── config/
    │   │   │   └── CorsConfig.java         # CORS 跨域配置
    │   │   ├── guardrail/
    │   │   │   └── SafeInputGuardrail.java # 输入防护（敏感词过滤）
    │   │   ├── mcp/
    │   │   │   └── McpConfig.java          # MCP 工具调用配置
    │   │   ├── rag/
    │   │   │   └── RagConfig.java          # RAG 检索增强配置
    │   │   ├── tools/
    │   │   │   └── InterviewQuestionTool.java # 面试题搜索工具
    │   │   ├── AiCodeHelperService.java       # AI 服务接口定义
    │   │   └── AiCodeHelperServiceFactory.java # AI 服务工厂
    │   └── AiCodeHelperApplication.java       # Spring Boot 启动类
    ├── src/main/resources/
    │   ├── application.yml                    # 应用配置
    │   ├── application-dev.yml                # 开发环境配置
    │   ├── system-prompt.txt                  # AI 系统提示词
    │   └── docs/                              # RAG 知识库文档
    ├── pom.xml                                # Maven 依赖配置
    └── README.md                              # 项目说明文档
```

## 安装和运行

### 前端安装和运行

#### 1. 进入前端目录

```bash
cd ai-code-helper-frontend
```

#### 2. 安装依赖

```bash
npm install
```

#### 3. 启动开发服务器

```bash
npm run dev
```

前端应用将在 `http://localhost:3000` 启动。

#### 4. 构建生产版本

```bash
npm run build
```

构建产物将输出到 `dist/` 目录。

### 后端安装和运行

#### 1. 环境要求

- **JDK 21+** - Java 开发环境
- **Maven 3.6+** - 项目构建工具

#### 2. 配置 API Key

编辑 `src/main/resources/application-dev.yml`，配置你的 DashScope API Key：

```yaml
langchain4j:
  community:
    dashscope:
      chat-model:
        api-key: your-api-key-here
      embedding-model:
        api-key: your-api-key-here
      streaming-chat-model:
        api-key: your-api-key-here
```

#### 3. 编译项目

```bash
mvn clean compile
```

#### 4. 启动后端服务

```bash
mvn spring-boot:run
```

或者使用 Maven Wrapper：

```bash
# Windows
.\mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

后端服务将在 `http://localhost:8124` 启动。

#### 5. 打包项目

```bash
mvn clean package
```

打包后的 JAR 文件位于 `target/ai-code-helper-0.0.1-SNAPSHOT.jar`

#### 6. 运行打包后的应用

```bash
java -jar target/ai-code-helper-0.0.1-SNAPSHOT.jar
```

## 后端功能特性

### 核心功能

1. **流式聊天接口** - 基于 SSE 的实时流式响应，提供流畅的对话体验
2. **RAG 检索增强生成** - 从本地知识库（`src/main/resources/docs`）中检索相关信息，提供更准确的回答
3. **MCP 工具调用** - 支持通过 Model Context Protocol 调用外部工具（如网页搜索）
4. **自定义工具** - 内置面试题搜索工具，可从面试鸭网站获取相关面试题
5. **输入防护** - 敏感词过滤机制，确保输入内容的安全性
6. **对话记忆管理** - 每个会话（memoryId）独立管理对话历史，最多保留 10 条消息

### 技术实现

- **响应式编程** - 使用 Reactor 框架实现 SSE 流式输出
- **向量检索** - 基于 Embedding 模型的语义检索，支持相似度搜索
- **文档分割** - 智能文档切分，每段最多 1000 字符，重叠 200 字符
- **跨域支持** - 全局 CORS 配置，支持前后端分离部署

## 后端接口说明

### 接口地址

- **基础URL**: `http://localhost:8124/api`
- **聊天接口**: `GET /ai/chat?memoryId={memoryId}&message={message}`

### 接口参数

- `memoryId`: 会话ID（整数），用于区分不同的聊天会话，每个会话拥有独立的对话记忆
- `message`: 用户输入的消息内容（字符串）

### 接口返回

- 返回格式：**SSE (Server-Sent Events)**
- 内容类型：`text/event-stream`
- 数据格式：每个数据块为纯文本字符串，前端通过 EventSource 接收

### 接口实现

```java
@GetMapping("/chat")
public Flux<ServerSentEvent<String>> chat(int memoryId, String message) {
    return aiCodeHelperService.chatStream(memoryId, message)
            .map(chunk -> ServerSentEvent.<String>builder()
                    .data(chunk)
                    .build());
}
```

### RAG 知识库

后端在启动时会自动加载 `src/main/resources/docs/` 目录下的文档到向量数据库，支持以下格式：

- Java 编程学习路线.md
- 程序员常见面试题.md
- 鱼皮的求职指南.md
- 鱼皮的项目学习建议.md

当用户提问时，系统会自动从这些文档中检索相关内容，提供更准确的回答。

## 使用说明

### 启动完整应用

1. **启动后端服务**：在项目根目录运行 `mvn spring-boot:run`
2. **启动前端服务**：在 `ai-code-helper-frontend` 目录运行 `npm run dev`
3. 打开浏览器访问 `http://localhost:3000`

### 聊天功能

1. 打开应用后，系统会自动生成一个会话ID（显示在输入框下方）
2. 在输入框中输入问题，按 `Enter` 或点击"发送"按钮
3. AI 的回复会通过 SSE 实时流式显示
4. 每个会话使用独立的 `memoryId`，刷新页面会生成新的会话ID
5. 系统会根据问题自动从知识库检索相关内容，并结合工具调用提供回答

## 注意事项

### 前端注意事项

1. **跨域问题**: 后端已配置 CORS 支持，允许所有来源的请求（开发环境）
2. **SSE 连接**: EventSource 不支持自定义请求头，如果后端需要认证，可能需要通过 URL 参数传递 token
3. **浏览器兼容性**: EventSource 在现代浏览器中都有良好支持

### 后端注意事项

1. **API Key 配置**: 必须配置有效的 DashScope API Key 才能使用 AI 功能
2. **知识库更新**: 如果修改了 `docs/` 目录下的文档，需要重启服务以重新加载向量数据库
3. **内存使用**: 每个会话最多保留 10 条消息，避免内存溢出
4. **向量检索**: RAG 检索的相似度阈值设置为 0.75，低于此值的文档片段不会被检索

## 开发建议

### 前端开发

- 如需修改 API 地址，请编辑 `ai-code-helper-frontend/src/api/chat.js` 中的 `API_BASE_URL`
- 界面样式可通过修改 `ai-code-helper-frontend/src/App.vue` 中的 `<style>` 部分进行自定义
- 如需添加新功能（如消息历史、多会话管理等），可以在现有组件基础上扩展

### 后端开发

- **添加新工具**: 在 `ai/tools/` 目录下创建新的工具类，使用 `@Tool` 注解标记方法，并在 `AiCodeHelperServiceFactory` 中注册
- **修改 RAG 配置**: 编辑 `ai/rag/RagConfig.java`，可调整文档分割策略、检索数量、相似度阈值等
- **扩展知识库**: 将新文档放入 `src/main/resources/docs/` 目录，重启服务即可自动加载
- **自定义系统提示词**: 编辑 `src/main/resources/system-prompt.txt` 来调整 AI 的行为和风格
- **添加输入防护规则**: 在 `ai/guardrail/SafeInputGuardrail.java` 中添加敏感词或自定义验证逻辑
