package com.disney.wdpro.media_player_lib.banner.videoPlayer;

import com.disney.wdpro.media_player_lib.player.ProgressManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BannerVideoProgressManager extends ProgressManager {
    private final Map<String, Long> mVideoMap = new LinkedHashMap();

    @Override // com.disney.wdpro.media_player_lib.player.ProgressManager
    public long getSavedProgress(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Long l = this.mVideoMap.get(url);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.disney.wdpro.media_player_lib.player.ProgressManager
    public void saveProgress(String url, long j) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.mVideoMap.put(url, Long.valueOf(j + ((long) 400)));
    }
}
