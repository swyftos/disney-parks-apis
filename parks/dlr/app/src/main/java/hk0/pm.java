package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum pm {
    VIDEO_AVC("video/avc", true),
    VIDEO_AV1("video/av01", true),
    VIDEO_HEVC("video/hevc", true),
    VIDEO_VP9("video/x-vnd.on2.vp9", true),
    AUDIO_AAC("audio/mp4a-latm", false),
    AUDIO_AMR_WB("audio/amr-wb", false),
    AUDIO_PCM("audio/raw", false),
    AUDIO_OPUS("audio/opus", false);

    private final boolean isVideo;
    private final String value;

    pm(String str, boolean z) {
        this.value = str;
        this.isVideo = z;
    }

    public final String a() {
        return this.value;
    }

    public final boolean b() {
        return this.isVideo;
    }
}
