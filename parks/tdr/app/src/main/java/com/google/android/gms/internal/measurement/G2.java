package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class G2 implements InterfaceC0962n2 {
    private static final Map b = new S.a();
    private final SharedPreferences a;

    static G2 b(Context context, String str, Runnable runnable) {
        G2 g2;
        if (C0891e2.a()) {
            throw null;
        }
        synchronized (G2.class) {
            try {
                g2 = (G2) b.get(null);
                if (g2 == null) {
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
        return g2;
    }

    static synchronized void c() {
        Map map = b;
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            SharedPreferences sharedPreferences = ((G2) it.next()).a;
            throw null;
        }
        map.clear();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0962n2
    public final Object a(String str) {
        throw null;
    }
}
