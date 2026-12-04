package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1218i {
    private final String a;
    private final C1213h b;
    private C1213h c;

    /* synthetic */ C1218i(String str, C1223j c1223j) {
        C1213h c1213h = new C1213h();
        this.b = c1213h;
        this.c = c1213h;
        str.getClass();
        this.a = str;
    }

    public final C1218i a(Object obj) {
        C1213h c1213h = new C1213h();
        this.c.b = c1213h;
        this.c = c1213h;
        c1213h.a = obj;
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.a);
        sb.append('{');
        C1213h c1213h = this.b.b;
        String str = "";
        while (c1213h != null) {
            Object obj = c1213h.a;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            c1213h = c1213h.b;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
