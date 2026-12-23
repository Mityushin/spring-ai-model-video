# Spring AI Video Model

[Русская документация](README.ru.md)

Shared video generation contracts for Java 17+ and Spring AI 2.0.3. This independent library extends Spring AI's model interfaces. It has no provider SDK or Spring Boot dependency.

## Installation

Run `mvn clean install` to install the development snapshot locally.

```xml
<dependency>
  <groupId>io.github.mityushin</groupId>
  <artifactId>spring-ai-model-video</artifactId>
  <version>0.1.0-SNAPSHOT</version>
</dependency>
```

## Submit and poll

Supply a provider implementation and its matching options. See [Spring AI Sand AI](https://github.com/Mityushin/spring-ai-sand-ai) and [Spring AI Higgsfield](https://github.com/Mityushin/spring-ai-higgsfield) for adapters. Use adapter versions built against this contract.

```java
import io.github.mityushin.springai.video.*;

class VideoService {
    Video submit(VideoModel model, String text, VideoOptions options) {
        VideoResponse response = model.call(new VideoPrompt(text, options));
        return response.getResult().getOutput();
    }

    Video check(VideoModel model, Video job) {
        return job.isTerminal() ? job : model.pollJobResult(job);
    }
}
```

`VideoModel` implements the Spring AI `Model<VideoPrompt, VideoResponse>` contract. `VideoResponse.getResults()` exposes all generations. Each `VideoGeneration` contains a `Video` with a normalized `VideoJobStatus`.

| Status | Next step |
| --- | --- |
| `IN_PROGRESS` | Persist the task ID and provider settings. Check again later with a bounded polling interval and deadline. |
| `READY` | Read the URL, inline bytes or provider download handle. The resolved ratio may be available via `getRatio()`. |
| `ERROR` | Stop polling and inspect `getErrorCode()` if available. |

Polling and downloading are optional provider operations. Pass the original job to `pollJobResult(job)` to retain provider context. After restarting, use `pollJobResult(id)` on a model configured for the same provider endpoint.

## Migration

Import shared types from `io.github.mityushin.springai.video`. Keep provider-specific models and options in their adapter packages. Rebuild consumers after changing imports.

Licensed under the [MIT License](LICENSE).

## Development

Run `mvn verify` to check Java formatting, run tests and build the binary, source and Javadoc JARs. Use `mvn spring-javaformat:apply` to format Java and `python3 tools/format_pom.py --check` to check the POM.

The optional `release` profile requires release versions, GPG signing and Maven Central credentials. Normal builds do not publish artifacts.
