package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W1 f29491a;

    public A4(W1 w10) {
        this.f29491a = w10;
    }

    final void a(String str, Bundle bundle) {
        String string;
        this.f29491a.a().h();
        if (this.f29491a.o()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f29491a.F().f29596u.b(string);
        this.f29491a.F().f29597v.b(this.f29491a.c().a());
    }

    final void b() {
        this.f29491a.a().h();
        if (d()) {
            if (e()) {
                this.f29491a.F().f29596u.b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                this.f29491a.I().u("auto", "_cmpx", bundle);
            } else {
                String strA = this.f29491a.F().f29596u.a();
                if (TextUtils.isEmpty(strA)) {
                    this.f29491a.b().t().a("Cache still valid but referrer not found");
                } else {
                    long jA = ((this.f29491a.F().f29597v.a() / 3600000) - 1) * 3600000;
                    Uri uri = Uri.parse(strA);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", jA);
                    Object obj = pair.first;
                    this.f29491a.I().u(obj == null ? "app" : (String) obj, "_cmp", (Bundle) pair.second);
                }
                this.f29491a.F().f29596u.b(null);
            }
            this.f29491a.F().f29597v.b(0L);
        }
    }

    final void c() {
        if (d() && e()) {
            this.f29491a.F().f29596u.b(null);
        }
    }

    final boolean d() {
        return this.f29491a.F().f29597v.a() > 0;
    }

    final boolean e() {
        return d() && this.f29491a.c().a() - this.f29491a.F().f29597v.a() > this.f29491a.z().r(null, C3155j1.f30019S);
    }
}
