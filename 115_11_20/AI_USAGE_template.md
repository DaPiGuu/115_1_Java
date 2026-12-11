# 第七週AI使用紀錄

姓名／學號：黃耀信 / A114222016
工具及來源：教師模擬檔（ai/HeavyRover.java）、Gemini

## 精簡紀錄

| 使用目的與Prompt摘要（註明來源） | 採納／拒絕與理由 | 本人驗證：預期、實際、證據位置 | 最終修改與commit |
|---|---|---|---|
| 檢視教師模擬錯誤版（來源：課程教材 `ai/HeavyRover.java`） | **拒絕**：錯誤版重複宣告了 `private int energy` 與 `samples`，導致修改到子類別自己的欄位而非父類別狀態，且未檢查 `isStopped()`、未呼叫 `countAction()`。 | 預期鑽探後狀態為 `12/3/1/1`；錯誤版因父類別欄位未更新，實際會維持 `20/0/0/1`（詳見 `HeavyRoverTry` 測試邏輯）。 | 刪除重複欄位，改呼叫父類別 `spendEnergy`、`addSamples` 與 `countAction`（已完成修正） |
| 詢問 `duplicate class` 編譯錯誤原因及 `HeavyRover` 的 TODO 2、TODO 3 寫法（來源：Gemini） | **採納**：確認錯誤原因是 `ai` 與 `starter` 同時設為 Sources Root；並採納透過 `isStopped()` 與父類別 `protected` 方法實作 `drill()` 的建議。 | 取消 `ai` 的 Sources Root 標記並修改 `HeavyRover.java` 後，執行 `HeavyRoverTry.java` 全部測試案例（鑽探、探索、能源不足、已達標等）皆顯示「相符」。 | 修正 `115_11_20.iml` 模組設定並完成 `starter/HeavyRover.java`（已完成測試並存檔） |

## 反思

- 哪個案例讓我發現「回成功卻沒更新正確狀態」：`HeavyRoverTry` 中的第一個測試案例（初始能源 20、樣本 0，呼叫 `h.drill()` 後檢查狀態是否為 `12/3/1/1`）。若在子類別重複宣告欄位，方法雖然回傳「成功」，但 `getEnergy()` 和 `getSamples()` 讀取父類別欄位時數值完全沒變。
- 我保留或拒絕AI建議的理由：拒絕教師模擬版中「自行宣告欄位並直接加減數值」的做法，因為這會破壞繼承的狀態封裝；保留 Gemini 建議「先檢查 `isStopped()`、再用 `spendEnergy()` 判斷能源不足，最後呼叫父類別 `protected` 方法更新狀態」的結構，符合題目不重複造輪子的設計。
- 我仍無法解釋或尚未完成的部分：無，`HeavyRoverTry` 與 `MissionLog` 測試皆已通過。