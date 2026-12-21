package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2772q2 implements InterfaceC2751n2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C2772q2 f27568c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f27569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentObserver f27570b;

    private C2772q2() {
        this.f27569a = null;
        this.f27570b = null;
    }

    static C2772q2 b(Context context) {
        C2772q2 c2772q2;
        synchronized (C2772q2.class) {
            try {
                if (f27568c == null) {
                    f27568c = androidx.core.content.d.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new C2772q2(context) : new C2772q2();
                }
                c2772q2 = f27568c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2772q2;
    }

    static synchronized void e() {
        Context context;
        try {
            C2772q2 c2772q2 = f27568c;
            if (c2772q2 != null && (context = c2772q2.f27569a) != null && c2772q2.f27570b != null) {
                context.getContentResolver().unregisterContentObserver(f27568c.f27570b);
            }
            f27568c = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2751n2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        if (this.f27569a == null) {
            return null;
        }
        try {
            return (String) C2736l2.a(new InterfaceC2744m2() { // from class: com.google.android.gms.internal.measurement.o2
                @Override // com.google.android.gms.internal.measurement.InterfaceC2744m2
                public final Object zza() {
                    return this.f27543a.d(str);
                }
            });
        } catch (IllegalStateException | NullPointerException | SecurityException e10) {
            Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e10);
            return null;
        }
    }

    final /* synthetic */ String d(String str) {
        return C2664c2.a(this.f27569a.getContentResolver(), str, null);
    }

    private C2772q2(Context context) {
        this.f27569a = context;
        C2765p2 c2765p2 = new C2765p2(this, null);
        this.f27570b = c2765p2;
        context.getContentResolver().registerContentObserver(C2664c2.f27374a, true, c2765p2);
    }
}
