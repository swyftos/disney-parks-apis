package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class G2 implements InterfaceC2751n2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f27121b = new S.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f27122a;

    static G2 b(Context context, String str, Runnable runnable) {
        G2 g10;
        if (C2680e2.a()) {
            throw null;
        }
        synchronized (G2.class) {
            try {
                g10 = (G2) f27121b.get(null);
                if (g10 == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        throw null;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return g10;
    }

    static synchronized void c() {
        Map map = f27121b;
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            SharedPreferences sharedPreferences = ((G2) it.next()).f27122a;
            throw null;
        }
        map.clear();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2751n2
    public final Object a(String str) {
        throw null;
    }
}
