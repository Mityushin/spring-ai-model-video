package io.github.mityushin.springai.video;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VideoContractTest {

	@Test
	void submitAndPoll() {
		VideoModel model = new VideoModel() {
			public VideoResponse call(VideoPrompt prompt) {
				return new VideoResponse(new VideoGeneration(Video.ofTaskId(prompt.getInstructions())));
			}

			public Video pollJobResult(String id) {
				return Video.ofReadyTaskId(id);
			}
		};
		var response = model.call(new VideoPrompt("123"));
		var job = response.getResult().getOutput();
		assertFalse(job.isTerminal());
		assertEquals("123", model.pollJobResult(job).getTaskId());
		assertTrue(model.pollJobResult(job).isSucceeded());
		assertSame(response.getMetadata(), response.getMetadata());
	}

	@Test
	void outputs() {
		var failed = Video.ofFailedTaskId("1", "failed");
		assertTrue(failed.isTerminal());
		assertFalse(failed.isSucceeded());
		assertEquals("failed", failed.getErrorCode());
		assertEquals("9:16", Video.ofUrl("url", "9:16").getRatio());
		assertArrayEquals(new byte[] { 1 }, Video.ofContent(new byte[] { 1 }, "1:1").getContent());
	}

}
