package p112x;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: x.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CameraThreadConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1440a extends F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f21169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f21170b;

    C1440a(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.f21169a = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.f21170b = handler;
    }

    @Override // p112x.F
    public Executor b() {
        return this.f21169a;
    }

    @Override // p112x.F
    public Handler c() {
        return this.f21170b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F) {
            F f5 = (F) obj;
            if (this.f21169a.equals(f5.b()) && this.f21170b.equals(f5.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f21170b.hashCode() ^ ((this.f21169a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f21169a + ", schedulerHandler=" + this.f21170b + "}";
    }
}
