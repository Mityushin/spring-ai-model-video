# Spring AI Video Model

Общие контракты для Java 17+ и Spring AI 2.0.3. Модуль не зависит от SDK провайдеров, Spring Boot или приложений-потребителей.

```xml
<dependency>
  <groupId>io.github.mityushin</groupId>
  <artifactId>spring-ai-model-video</artifactId>
  <version>0.1.0-SNAPSHOT</version>
</dependency>
```

## Вызов модели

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

VideoModel расширяет Spring AI Model<VideoPrompt, VideoResponse>. VideoOptions задаёт модель и исходное изображение. Конкретный адаптер определяет остальные параметры. VideoResponse.getResults() возвращает список VideoGeneration.

- IN_PROGRESS означает, что задачу нужно проверить позже. Сохраните getTaskId() и настройки маршрутизации провайдера.
- READY означает, что результат доступен через getUrl(), getContent() или downloadContent(video) в зависимости от провайдера. getRatio() может содержать итоговое соотношение сторон.
- ERROR означает завершение с ошибкой. Дополнительные сведения могут быть доступны через getErrorCode().

Методы pollJobResult и downloadContent опциональны. Передавайте в pollJobResult объект Video, чтобы сохранить контекст провайдера. После перезапуска можно использовать идентификатор и адаптер с соответствующими настройками.

## Сборка и миграция

Установите библиотеку командой `mvn clean install`. Затем пересоберите spring-ai-higgsfield и spring-ai-sand-ai с установленными SDK. На чистом CI-агенте эти артефакты должны быть установлены или доступны через Maven-репозиторий.

Замените импорты общих типов из пакетов провайдеров на `io.github.mityushin.springai.video` и пересоберите приложение. Провайдерские модели и опции остаются в своих пакетах.
