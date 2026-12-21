package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3007i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C3002h f29127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C3002h f29128c;

    /* synthetic */ C3007i(String str, C3012j c3012j) {
        C3002h c3002h = new C3002h();
        this.f29127b = c3002h;
        this.f29128c = c3002h;
        str.getClass();
        this.f29126a = str;
    }

    public final C3007i a(Object obj) {
        C3002h c3002h = new C3002h();
        this.f29128c.f29121b = c3002h;
        this.f29128c = c3002h;
        c3002h.f29120a = obj;
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f29126a);
        sb2.append('{');
        C3002h c3002h = this.f29127b.f29121b;
        String str = "";
        while (c3002h != null) {
            Object obj = c3002h.f29120a;
            sb2.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            c3002h = c3002h.f29121b;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
