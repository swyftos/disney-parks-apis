package com.disney.wdpro.mstemplate.engine.interf;

import com.meicam.sdk.NvsTimeline;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface VideoFragmentListener {
    void onSeekingTimelinePosition(NvsTimeline nvsTimeline, long j);

    void playBackEOF(NvsTimeline nvsTimeline);

    void playStopped(NvsTimeline nvsTimeline);

    void playbackTimelinePosition(NvsTimeline nvsTimeline, long j);

    void streamingEngineStateChanged(int i);
}
