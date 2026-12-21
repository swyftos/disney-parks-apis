package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2608m;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3188q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f30219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f30220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f30221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f30222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f30223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final C3202t f30224f;

    C3188q(W1 w10, String str, String str2, String str3, long j10, long j11, Bundle bundle) {
        C3202t c3202t;
        C2608m.f(str2);
        C2608m.f(str3);
        this.f30219a = str2;
        this.f30220b = str3;
        this.f30221c = true == TextUtils.isEmpty(str) ? null : str;
        this.f30222d = j10;
        this.f30223e = j11;
        if (j11 != 0 && j11 > j10) {
            w10.b().w().b("Event created with reverse previous/current timestamps. appId", C3199s1.z(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            c3202t = new C3202t(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    w10.b().r().a("Param name can't be null");
                    it.remove();
                } else {
                    Object objO = w10.N().o(next, bundle2.get(next));
                    if (objO == null) {
                        w10.b().w().b("Param value can't be null", w10.D().e(next));
                        it.remove();
                    } else {
                        w10.N().C(bundle2, next, objO);
                    }
                }
            }
            c3202t = new C3202t(bundle2);
        }
        this.f30224f = c3202t;
    }

    final C3188q a(W1 w10, long j10) {
        return new C3188q(w10, this.f30221c, this.f30219a, this.f30220b, this.f30222d, j10, this.f30224f);
    }

    public final String toString() {
        return "Event{appId='" + this.f30219a + "', name='" + this.f30220b + "', params=" + this.f30224f.toString() + "}";
    }

    private C3188q(W1 w10, String str, String str2, String str3, long j10, long j11, C3202t c3202t) {
        C2608m.f(str2);
        C2608m.f(str3);
        C2608m.l(c3202t);
        this.f30219a = str2;
        this.f30220b = str3;
        this.f30221c = true == TextUtils.isEmpty(str) ? null : str;
        this.f30222d = j10;
        this.f30223e = j11;
        if (j11 != 0 && j11 > j10) {
            w10.b().w().c("Event created with reverse previous/current timestamps. appId, name", C3199s1.z(str2), C3199s1.z(str3));
        }
        this.f30224f = c3202t;
    }
}
