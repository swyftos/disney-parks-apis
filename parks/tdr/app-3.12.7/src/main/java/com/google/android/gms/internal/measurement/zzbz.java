package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzbz extends zzce {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference f27728f = new AtomicReference();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f27729g;

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0003, code lost:
    
        r2 = r2.get("r");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object r4(Bundle bundle, Class cls) {
        Object obj;
        if (bundle == null || obj == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException e10) {
            Log.w("AM", String.format("Unexpected object type. Expected, Received: %s, %s", cls.getCanonicalName(), obj.getClass().getCanonicalName()), e10);
            throw e10;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcf
    public final void J(Bundle bundle) {
        synchronized (this.f27728f) {
            try {
                try {
                    this.f27728f.set(bundle);
                    this.f27729g = true;
                    this.f27728f.notify();
                } catch (Throwable th) {
                    this.f27728f.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Bundle S(long j10) {
        Bundle bundle;
        synchronized (this.f27728f) {
            if (!this.f27729g) {
                try {
                    this.f27728f.wait(j10);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f27728f.get();
        }
        return bundle;
    }

    public final String V(long j10) {
        return (String) r4(S(j10), String.class);
    }
}
