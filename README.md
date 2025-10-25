# OldMan Xposed Module

这是一个Xposed模块，用于Hook `com.ant.helper.launcher.module.vip.model.VipState` 类，修改VIP状态。

## 功能

- Hook `getVipType` 方法，返回值为 5
- Hook `isVip` 方法，返回值为 true
- Hook `getName` 方法，返回值为 '永久会员'

## 使用GitHub Actions构建APK

本项目已配置GitHub Actions，可以自动构建APK，无需在本地安装Android Studio。

### 构建步骤

1. 将代码推送到GitHub仓库
2. 在GitHub仓库页面点击 "Actions" 标签
3. 选择 "Build APK" 工作流
4. 点击 "Run workflow" 开始构建
5. 构建完成后，在 "Artifacts" 部分下载生成的APK文件

### 本地构建（可选）

如果您想在本地构建，需要安装以下环境：
- JDK 8 或更高版本
- Android SDK
- Gradle

然后运行以下命令：

```bash
./gradlew assembleDebug
```

构建完成后，APK文件位于 `app/build/outputs/apk/debug/` 目录下。

## 安装和使用

1. 在已Root的Android设备上安装Xposed框架
2. 安装本模块APK
3. 在Xposed管理器中激活本模块
4. 重启设备使模块生效

## 注意事项

- 本模块仅适用于特定应用，请确保目标应用已安装
- 使用前请备份重要数据
- 本模块仅供学习交流使用，请勿用于非法用途