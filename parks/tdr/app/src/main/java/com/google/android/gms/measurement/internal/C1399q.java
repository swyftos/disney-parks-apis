package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C0819m;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1399q {
    final String a;
    final String b;
    final String c;
    final long d;
    final long e;
    final C1413t f;

    C1399q(W1 w1, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        C1413t c1413t;
        C0819m.f(str2);
        C0819m.f(str3);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            w1.b().w().b("Event created with reverse previous/current timestamps. appId", C1410s1.z(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            c1413t = new C1413t(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    w1.b().r().a("Param name can't be null");
                    it.remove();
                } else {
                    Object objO = w1.N().o(next, bundle2.get(next));
                    if (objO == null) {
                        w1.b().w().b("Param value can't be null", w1.D().e(next));
                        it.remove();
                    } else {
                        w1.N().C(bundle2, next, objO);
                    }
                }
            }
            c1413t = new C1413t(bundle2);
        }
        this.f = c1413t;
    }

    final C1399q a(W1 w1, long j) {
        return new C1399q(w1, this.c, this.a, this.b, this.d, j, this.f);
    }

    public final String toString() {
        return "Event{appId='" + this.a + "', name='" + this.b + "', params=" + this.f.toString() + "}";
    }

    private C1399q(W1 w1, String str, String str2, String str3, long j, long j2, C1413t c1413t) {
        C0819m.f(str2);
        C0819m.f(str3);
        C0819m.l(c1413t);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            w1.b().w().c("Event created with reverse previous/current timestamps. appId, name", C1410s1.z(str2), C1410s1.z(str3));
        }
        this.f = c1413t;
    }
}
