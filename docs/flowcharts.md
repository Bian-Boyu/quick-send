# 核心业务流程图 (Flowcharts)

## 3.1 核心配送全流程（泳道图）

```mermaid
sequenceDiagram
    participant User as 下单者(学生)
    participant System as 闪送北洋平台
    participant Rider as 配送员(骑手)

    Note over User, Rider: 阶段一：下单与接单
    User->>System: 1. 填写取件码/位置/送达地
    User->>System: 2. 支付订单费用
    System->>System: 订单池运算 (隐私加密/价格计算)
    System->>Rider: 推送订单 (接单大厅可见)
    
    opt 智能调度
        System->>Rider: 标记为“顺路单”或“高收益”
    end

    Rider->>System: 3. 抢单/接单
    System->>User: 通知：骑手已接单 (显示骑手虚拟号)

    Note over User, Rider: 阶段二：配送与交付
    Rider->>Rider: 前往校门取餐
    Rider->>System: 4. 上传取餐凭证(拍照)并确认取货
    System->>User: 更新状态：配送中
    Rider->>Rider: 校内短链路配送
    Rider->>User: 5. 电话联系/送达指定位置
    Rider->>System: 6. 确认送达

    Note over User, Rider: 阶段三：结算与评价
    System->>User: 订单完成通知
    User->>System: 7. 评价与打分
    System->>Rider: 结算运费至钱包 (根据评分加权)
```

## 3.2 异常处理流程（思维导图逻辑）

*   **场景：骑手接单后无法配送**
    *   骑手端：发起转单申请 -> 系统扣除少量信用分 -> 重新放入订单池。
*   **场景：外卖丢件/被拿错**
    *   骑手端：现场拍照上报异常 -> 系统冻结订单 -> 客服/管理员介入 -> 判定责任（赔付或取消）。

## 3.3 核心算法逻辑

### 动态定价与收益机制
*   **基础公式**：`最终价格 = 基础距离费 + 重量附加费 + 时段调节系数 + 天气系数`
*   **时段调节**：
    *   午高峰 (11:30-13:00)：系数 1.2
    *   晚高峰 (17:30-19:00)：系数 1.2
    *   闲时：系数 1.0
*   **天气接口**：对接天气API，若判定为雨/雪/大风，自动触发 `天气系数 1.3`。

### 信用分与接单优先级体系
*   **评分维度**：
    1.  **准时率** (权重 50%)：近30天准时送达比例。
    2.  **用户评分** (权重 30%)：用户打分的平均值。
    3.  **活跃度** (权重 20%)：日均接单量。
