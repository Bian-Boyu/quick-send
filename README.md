# ⚡ 闪送北洋 (Quick Send Beiyang)

> 高校封闭管理下的校内即时配送方案 | Campus Crowdsourced Delivery Solution

## 📖 项目简介 (Introduction)

**闪送北洋** 是一款针对高校封闭管理场景开发的校内即时众包配送平台。针对“外卖进不来，学生出不去”的痛点，采用“兼职+专职配送员+校内短链路配送”模式，连接校门外卖存放点与学生宿舍，实现“最后1公里，15分钟送达”。

本项目包含完整的**后端 API** (Spring Boot) 与 **移动端 H5** (Vue 3 + Vant)，区分 **下单者 (学生)** 与 **配送员 (骑手)** 两种角色视图。

## 📂 项目结构 (Structure)

```
quick-send/
├── backend/            # 后端服务 (Spring Boot + MyBatis + MySQL)
├── frontend/           # 前端应用 (Vue 3 + Vite + Vant)
├── docs/               # 产品文档与设计图
│   ├── product_analysis.md    # 产品分析报告
│   ├── competitor_analysis.md # 竞品分析报告
│   ├── requirement_document.md# 需求文档 (PRD)
│   └── flowcharts.md          # 业务流程图与架构图
└── sql/                # 数据库初始化脚本
```

## 🚀 快速开始 (Getting Started)

### 1. 环境准备
*   JDK 17+
*   Node.js 16+
*   MySQL 8.0+

### 2. 数据库初始化
创建数据库并导入表结构：
```bash
mysql -u root -p < sql/schema.sql
```

### 3. 启动后端
```bash
cd backend
mvn spring-boot:run
```
*   服务地址: `http://localhost:8080`

### 4. 启动前端
```bash
cd frontend
npm install
npm run dev
```
*   访问地址: `http://localhost:5173`

## 👥 角色功能 (Roles & Features)

### 🧑‍🎓 下单者 (Student)
*   **极速下单**：支持取件码/短信粘贴识别，快速发布代取需求。
*   **隐私保护**：使用虚拟号/隐藏真实手机号，保护个人隐私。
*   **实时追踪**：查看骑手接单、取货、送达的全流程状态。

### 🛵 配送员 (Rider)
*   **接单大厅**：根据距离、收益智能排序订单，支持“顺路拼单”。
*   **收益看板**：实时查看今日收入、历史准时率与信用分。
*   **异常上报**：遇到丢件、联系不上等情况一键上报。

## 📄 文档索引 (Documentation)
*   [产品分析报告](docs/product_analysis.md)
*   [竞品分析报告](docs/competitor_analysis.md)
*   [需求文档 (PRD)](docs/requirement_document.md)
*   [流程图与架构](docs/flowcharts.md)
