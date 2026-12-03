package androidx.media3.common;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class VideoFrameProcessingException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9844a;

    public VideoFrameProcessingException(Throwable th, long j5) {
        super(th);
        this.f9844a = j5;
    }

    public static VideoFrameProcessingException a(Exception exc) {
        return b(exc, -9223372036854775807L);
    }

    public static VideoFrameProcessingException b(Exception exc, long j5) {
        return exc instanceof VideoFrameProcessingException ? (VideoFrameProcessingException) exc : new VideoFrameProcessingException(exc, j5);
    }
}
