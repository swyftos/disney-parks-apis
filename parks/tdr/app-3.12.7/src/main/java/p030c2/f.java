package p030c2;

import android.app.Notification;

/* JADX INFO: compiled from: ForegroundInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Notification f23115c;

    public f(int i10, Notification notification, int i11) {
        this.f23113a = i10;
        this.f23115c = notification;
        this.f23114b = i11;
    }

    public int a() {
        return this.f23114b;
    }

    public Notification b() {
        return this.f23115c;
    }

    public int c() {
        return this.f23113a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f23113a == fVar.f23113a && this.f23114b == fVar.f23114b) {
            return this.f23115c.equals(fVar.f23115c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f23113a * 31) + this.f23114b) * 31) + this.f23115c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f23113a + ", mForegroundServiceType=" + this.f23114b + ", mNotification=" + this.f23115c + '}';
    }
}
