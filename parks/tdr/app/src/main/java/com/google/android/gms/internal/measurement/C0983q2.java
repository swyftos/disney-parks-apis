package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0983q2 implements InterfaceC0962n2 {
    private static C0983q2 c;
    private final Context a;
    private final ContentObserver b;

    private C0983q2() {
        this.a = null;
        this.b = null;
    }

    static C0983q2 b(Context context) {
        C0983q2 c0983q2;
        synchronized (C0983q2.class) {
            try {
                if (c == null) {
                    c = androidx.core.content.d.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new C0983q2(context) : new C0983q2();
                }
                c0983q2 = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0983q2;
    }

    static synchronized void e() {
        Context context;
        try {
            C0983q2 c0983q2 = c;
            if (c0983q2 != null && (context = c0983q2.a) != null && c0983q2.b != null) {
                context.getContentResolver().unregisterContentObserver(c.b);
            }
            c = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0962n2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        if (this.a == null) {
            return null;
        }
        try {
            return (String) C0947l2.a(new InterfaceC0955m2() { // from class: com.google.android.gms.internal.measurement.o2
                @Override // com.google.android.gms.internal.measurement.InterfaceC0955m2
                public final Object zza() {
                    return this.a.d(str);
                }
            });
        } catch (IllegalStateException | NullPointerException | SecurityException e) {
            Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e);
            return null;
        }
    }

    final /* synthetic */ String d(String str) {
        return C0875c2.a(this.a.getContentResolver(), str, null);
    }

    private C0983q2(Context context) {
        this.a = context;
        C0976p2 c0976p2 = new C0976p2(this, null);
        this.b = c0976p2;
        context.getContentResolver().registerContentObserver(C0875c2.a, true, c0976p2);
    }
}
