package io.github.mityushin.springai.video;

import org.springframework.ai.model.Model;

@FunctionalInterface
public interface VideoModel extends Model<VideoPrompt, VideoResponse> {

	@Override
	VideoResponse call(VideoPrompt prompt);

	default byte[] downloadContent(Video video) {
		throw new UnsupportedOperationException("Download content unsupported");
	}

	default Video pollJobResult(Video job) {
		return pollJobResult(job.getTaskId());
	}

	default Video pollJobResult(String taskId) {
		throw new UnsupportedOperationException("Poll job result allowed only on async models");
	}

}
