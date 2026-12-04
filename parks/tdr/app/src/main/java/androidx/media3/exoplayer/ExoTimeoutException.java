package androidx.media3.exoplayer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class ExoTimeoutException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10115a;

    public ExoTimeoutException(int i5) {
        super(a(i5));
        this.f10115a = i5;
    }

    private static String a(int i5) {
        if (i5 == 1) {
            return "Player release timed out.";
        }
        if (i5 != 2) {
            return i5 != 3 ? "Undefined timeout." : "Detaching surface timed out.";
        }
        return "Setting foreground mode timed out.";
    }
}
