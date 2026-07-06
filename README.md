# Discover China — Travel Demo

中英双语国内旅游 Demo，面向英美游客。前端部署 **Vercel**，后端 + MySQL 部署 **Railway**，零服务器运维。

## 架构

```
浏览器 → Vercel (React) → Railway (Spring Boot + MySQL)
```

| 层 | 技术 |
|---|---|
| 前端 | React 18 · TypeScript · Vite · Tailwind · shadcn/ui · i18next · React Router |
| 后端 | Spring Boot 3 · JPA · MySQL 8 |
| 图片 | Unsplash 直链（存数据库） |

## 项目结构

```
sisiTour/
├── backend/          # Spring Boot API
├── frontend/         # React SPA
├── docker-compose.yml  # 本地 MySQL
└── README.md
```

## API

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/destinations` | 目的地列表 |
| GET | `/api/destinations/{id}` | 详情（行程 + 美食） |

## 本地开发

### 1. 启动 MySQL

```bash
docker compose up -d
```

### 2. 启动后端

```bash
cd backend
mvn spring-boot:run
```

默认连接 `localhost:3306/china_travel`，首次启动自动写入 5 个目的地种子数据。

### 3. 启动前端

```bash
cd frontend
npm install
npm run dev
```

访问 http://localhost:5173 。Vite 已将 `/api` 代理到 `http://localhost:8080`。

## 部署

### 后端 → Railway

1. 将 `backend/` 推送到 GitHub 独立仓库（或 monorepo 子目录）
2. [railway.app](https://railway.app) → New Project → Deploy from GitHub
3. 添加 **MySQL** 插件，Railway 会注入 `MYSQL_URL` 等变量
4. 在 Spring Boot 服务中设置环境变量：

| 变量 | 值 |
|------|-----|
| `CORS_ALLOWED_ORIGINS` | `https://你的项目.vercel.app` |
| `PORT` | Railway 自动注入 |

在 Railway 服务 Variables 中引用 MySQL 插件变量（或手动设置）：

```
SPRING_DATASOURCE_URL=jdbc:mysql://${{MYSQLHOST}}:${{MYSQLPORT}}/${{MYSQLDATABASE}}?useSSL=true&serverTimezone=UTC
SPRING_DATASOURCE_USERNAME=${{MYSQLUSER}}
SPRING_DATASOURCE_PASSWORD=${{MYSQLPASSWORD}}
```

本地默认连接 `localhost:3306/china_travel`（见 `docker-compose.yml`）。

5. Deploy 完成后记下公网 URL，例如：`https://travel-backend.up.railway.app`

### 前端 → Vercel

1. 将 `frontend/` 推送到 GitHub
2. [vercel.com](https://vercel.com) → Add New Project → 选择仓库
3. 在 Vercel Project Settings → Environment Variables 中设置：

| 变量 | 值 |
|------|-----|
| `VITE_API_BASE_URL` | Railway 后端公网 URL，例如 `https://travel-backend.up.railway.app` |

4. Deploy 后获得 `https://china-travel.vercel.app`

### CORS

后端 `application.yml` 通过 `CORS_ALLOWED_ORIGINS` 控制，部署时设为 Vercel 域名。多个来源可用英文逗号分隔，例如：

```
CORS_ALLOWED_ORIGINS=https://china-travel.vercel.app,https://china-travel-git-main-your-team.vercel.app
```

## 页面路由

| 路径 | 页面 |
|------|------|
| `/` | Landing |
| `/destinations` | 目的地卡片列表 |
| `/destinations/:id` | 详情（行程 + 美食） |

## 目的地数据

内置 5 城：北京、上海、西安、桂林、成都。图片为 Unsplash 链接，Demo 阶段可直接使用。

## License

MIT — Demo only.
