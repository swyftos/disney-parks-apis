package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import p261u.Z;

/* JADX INFO: compiled from: CameraProviderExecutionState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g implements Z.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Throwable f16816d;

    public g(long j10, int i10, Throwable th) {
        this.f16815c = SystemClock.elapsedRealtime() - j10;
        this.f16814b = i10;
        if (th instanceof CameraValidator.CameraIdListIncorrectException) {
            this.f16813a = 2;
            this.f16816d = th;
            return;
        }
        if (!(th instanceof InitializationException)) {
            this.f16813a = 0;
            this.f16816d = th;
            return;
        }
        Throwable cause = th.getCause();
        th = cause != null ? cause : th;
        this.f16816d = th;
        if (th instanceof CameraUnavailableException) {
            this.f16813a = 2;
        } else if (th instanceof IllegalArgumentException) {
            this.f16813a = 1;
        } else {
            this.f16813a = 0;
        }
    }

    @Override // u.Z.b
    public int a() {
        return this.f16813a;
    }

    @Override // u.Z.b
    public Throwable b() {
        return this.f16816d;
    }

    @Override // u.Z.b
    public long c() {
        return this.f16815c;
    }
}
