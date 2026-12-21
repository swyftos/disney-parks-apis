package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Uri f26665f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComponentName f26668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f26669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f26670e;

    public b0(String str, String str2, int i10, boolean z10) {
        C2608m.f(str);
        this.f26666a = str;
        C2608m.f(str2);
        this.f26667b = str2;
        this.f26668c = null;
        this.f26669d = 4225;
        this.f26670e = z10;
    }

    public final ComponentName a() {
        return this.f26668c;
    }

    public final Intent b(Context context) {
        Bundle bundleCall;
        if (this.f26666a == null) {
            return new Intent().setComponent(this.f26668c);
        }
        Intent intent = null;
        if (this.f26670e) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", this.f26666a);
            try {
                bundleCall = context.getContentResolver().call(f26665f, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e10) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e10.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f26666a)));
            }
        }
        return intent == null ? new Intent(this.f26666a).setPackage(this.f26667b) : intent;
    }

    public final String c() {
        return this.f26667b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return C2607l.a(this.f26666a, b0Var.f26666a) && C2607l.a(this.f26667b, b0Var.f26667b) && C2607l.a(this.f26668c, b0Var.f26668c) && this.f26670e == b0Var.f26670e;
    }

    public final int hashCode() {
        return C2607l.b(this.f26666a, this.f26667b, this.f26668c, 4225, Boolean.valueOf(this.f26670e));
    }

    public final String toString() {
        String str = this.f26666a;
        if (str != null) {
            return str;
        }
        C2608m.l(this.f26668c);
        return this.f26668c.flattenToString();
    }
}
