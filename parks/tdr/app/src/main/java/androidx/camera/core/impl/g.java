package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import p098u.Z;

/* JADX INFO: compiled from: CameraProviderExecutionState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g implements Z.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f7463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Throwable f7464d;

    public g(long j5, int i5, Throwable th) {
        this.f7463c = SystemClock.elapsedRealtime() - j5;
        this.f7462b = i5;
        if (th instanceof CameraValidator.CameraIdListIncorrectException) {
            this.f7461a = 2;
            this.f7464d = th;
            return;
        }
        if (!(th instanceof InitializationException)) {
            this.f7461a = 0;
            this.f7464d = th;
            return;
        }
        Throwable cause = th.getCause();
        th = cause != null ? cause : th;
        this.f7464d = th;
        if (th instanceof CameraUnavailableException) {
            this.f7461a = 2;
        } else if (th instanceof IllegalArgumentException) {
            this.f7461a = 1;
        } else {
            this.f7461a = 0;
        }
    }

    @Override // u.Z.b
    public int a() {
        return this.f7461a;
    }

    @Override // u.Z.b
    public Throwable b() {
        return this.f7464d;
    }

    @Override // u.Z.b
    public long c() {
        return this.f7463c;
    }
}
