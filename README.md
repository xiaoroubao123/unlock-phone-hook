# UnlockPhoneHook

一个用于 **LSPosed** 的最小 Android 模块，强制在小米运动健康（`com.mi.health`）中放开“解锁手机”入口的支持判断。

## 下载

最新成品 APK：

- [UnlockPhoneHook-v1.0.0.apk](releases/UnlockPhoneHook-v1.0.0.apk)

SHA256：

```text
db97a5b8728c5a79c80cdda9390087a7b832966b85c8a81659a32f1a1e9eac49
```

## Hook 目标

作用域：`com.mi.health`

Hook 方法：

- `com.xiaomi.fitness.devicesettings.common.extensions.DeviceModelExtKt#isSupportUnlockPhone`
- `com.xiaomi.fitness.devicesettings.DeviceSettingsComponent#isSupportUnlockPhone`
- `com.xiaomi.fitness.devicesettings.DeviceSettingsComponent$Companion#isSupportUnlockPhone`

上述 `boolean` 方法 Hook 后统一返回 `true`，并在 LSPosed 日志中记录原始值与改写结果。

## 已验证环境

- 手机：Redmi K80 Pro，HyperOS / Android 17
- 配套应用：小米运动健康 `com.mi.health`
- 手表：REDMI Watch 6
- 框架：LSPosed

## 编译

需要 JDK 17、Android SDK 35、Android SDK Build-Tools 35。

```bash
./gradlew assembleRelease
```

APK 输出：

```text
app/build/outputs/apk/release/app-release.apk
```

## 安装启用

1. 安装生成的 APK；
2. 在 LSPosed 管理器中启用 `UnlockPhoneHook`；
3. 确认作用域包含 `com.mi.health`；
4. 强制停止小米运动健康后重新打开；
5. 进入手表安全设置查看“解锁手机”入口。

## 注意事项

- 本模块只放开界面支持判断；若手表固件未下发 `unlock_phone` 能力位，入口可能显示但无法真正绑定。
- 健康 App 更新后混淆类名/方法名可能变化，需要重新定位 Hook 点。
- `api-82.jar` 为 Xposed 编译期 API，使用 `compileOnly`，不打入运行时。

## License

Apache-2.0
