package p300x;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: x.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CameraThreadConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5653a extends F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f59964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f59965b;

    C5653a(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.f59964a = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.f59965b = handler;
    }

    @Override // p300x.F
    public Executor b() {
        return this.f59964a;
    }

    @Override // p300x.F
    public Handler c() {
        return this.f59965b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F) {
            F f10 = (F) obj;
            if (this.f59964a.equals(f10.b()) && this.f59965b.equals(f10.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f59965b.hashCode() ^ ((this.f59964a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f59964a + ", schedulerHandler=" + this.f59965b + "}";
    }
}
