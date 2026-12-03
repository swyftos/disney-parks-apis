package p019d2;

import android.app.Notification;

/* JADX INFO: compiled from: ForegroundInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Notification f16903c;

    public f(int i5, Notification notification, int i6) {
        this.f16901a = i5;
        this.f16903c = notification;
        this.f16902b = i6;
    }

    public int a() {
        return this.f16902b;
    }

    public Notification b() {
        return this.f16903c;
    }

    public int c() {
        return this.f16901a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f16901a == fVar.f16901a && this.f16902b == fVar.f16902b) {
            return this.f16903c.equals(fVar.f16903c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f16901a * 31) + this.f16902b) * 31) + this.f16903c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f16901a + ", mForegroundServiceType=" + this.f16902b + ", mNotification=" + this.f16903c + '}';
    }
}
