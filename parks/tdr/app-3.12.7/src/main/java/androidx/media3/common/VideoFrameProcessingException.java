package androidx.media3.common;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class VideoFrameProcessingException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19196a;

    public VideoFrameProcessingException(Throwable th, long j10) {
        super(th);
        this.f19196a = j10;
    }

    public static VideoFrameProcessingException a(Exception exc) {
        return b(exc, -9223372036854775807L);
    }

    public static VideoFrameProcessingException b(Exception exc, long j10) {
        return exc instanceof VideoFrameProcessingException ? (VideoFrameProcessingException) exc : new VideoFrameProcessingException(exc, j10);
    }
}
