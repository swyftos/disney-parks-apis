package hk0;

import android.os.SystemClock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ip extends Exception {
    public final String a;
    public final Throwable b;

    public /* synthetic */ ip(String str, int i) {
        this(str, (Throwable) null);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.b;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.a;
    }

    public ip(String str, Throwable th) {
        super(str, th);
        this.a = str;
        this.b = th;
        SystemClock.elapsedRealtime();
    }
}
