package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum d implements yp3 {
    LIVE_CAMERA(0),
    STORY_REPLY(1),
    CHAT_REPLY(2),
    RESTART(3),
    PREVIEW_CANCEL(4),
    MAP(5),
    BITMOJI_STICKERS(6),
    POST_CAPTURE_PREVIEW(7),
    POST_CAPTURE_TRANSCODING(8),
    UNRECOGNIZED(-1);

    public static final int BITMOJI_STICKERS_VALUE = 6;
    public static final int CHAT_REPLY_VALUE = 2;
    public static final int LIVE_CAMERA_VALUE = 0;
    public static final int MAP_VALUE = 5;
    public static final int POST_CAPTURE_PREVIEW_VALUE = 7;
    public static final int POST_CAPTURE_TRANSCODING_VALUE = 8;
    public static final int PREVIEW_CANCEL_VALUE = 4;
    public static final int RESTART_VALUE = 3;
    public static final int STORY_REPLY_VALUE = 1;
    private static final e04 internalValueMap = new e04() { // from class: com.snap.camerakit.internal.bc6
    };
    private final int value;

    d(int i) {
        this.value = i;
    }

    @Override // com.snap.camerakit.internal.yp3
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
