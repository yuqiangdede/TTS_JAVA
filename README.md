# TTS_JAVA

基于 `Spring Boot 2.7`、`Java 11` 和 `sherpa-onnx` 的本地离线 TTS 服务。
当前固定使用单模型 `sherpa-onnx-vits-zh-ll`，运行方式为 `CPU only`。

目标平台：

- Windows x64
- Linux x64
- Linux arm64

## 当前模型

- 模型目录：`resource/tts/model/sherpa-onnx-vits-zh-ll`
- 页面只保留音色选择，不再提供模型选择
- 接口只保留固定模型的健康检查、音色列表和合成

## 模型和运行库下载

在项目根目录执行：

```powershell
.\scripts\download-models.bat
```

脚本行为：

- 只处理 `sherpa-onnx-vits-zh-ll`
- 如果 `resource/tts/model/sherpa-onnx-vits-zh-ll` 目录已存在且完整，则直接跳过
- 如果目录不存在，但 `resource/tts/model/sherpa-onnx-vits-zh-ll.tar.bz2` 已存在，则直接解压，不重新下载
- 如果目录和压缩包都不存在，则才会执行下载
- 会清理旧的 `vits-melo-tts-zh_en`、`vits-zh-hf-fanchen-wnj`、`tts-model` 和 `aishell3` 残留

## 启动方式

```powershell
mvn clean package -DskipTests
```

```powershell
mvn spring-boot:run
```

项目已通过 `.mvn/maven.config` 将本地 Maven 仓库固定到 `E:\Cache\repository`。

## 默认地址

- 页面：`http://localhost:17009/tts/`
- 健康检查：`GET /tts/api/v1/tts/health`
- 音色列表：`GET /tts/api/v1/tts/voices`
- 合成接口：`POST /tts/api/v1/tts/synthesize`

