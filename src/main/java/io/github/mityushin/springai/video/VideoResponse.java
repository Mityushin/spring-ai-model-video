package io.github.mityushin.springai.video;

import org.springframework.ai.model.ModelResponse;
import org.springframework.ai.model.MutableResponseMetadata;
import org.springframework.ai.model.ResponseMetadata;

import java.util.List;

public class VideoResponse implements ModelResponse<VideoGeneration> {

	private final List<VideoGeneration> generations;

	private final ResponseMetadata metadata;

	public VideoResponse(VideoGeneration generation) {
		this(List.of(generation));
	}

	public VideoResponse(List<VideoGeneration> generations) {
		this(generations, new MutableResponseMetadata());
	}

	public VideoResponse(List<VideoGeneration> generations, ResponseMetadata metadata) {
		this.generations = List.copyOf(generations);
		this.metadata = metadata;
	}

	@Override
	public VideoGeneration getResult() {
		return generations.isEmpty() ? null : generations.get(0);
	}

	@Override
	public List<VideoGeneration> getResults() {
		return generations;
	}

	@Override
	public ResponseMetadata getMetadata() {
		return metadata;
	}

}
