package com.snap.camerakit.internal;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.wdpr.ee.ra.rahybrid.WebViewLifecycleInfoProvider;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ki0 {
    public final Context a;
    public final HashMap b;
    public final int c;
    public final dn5 d;
    public final boolean e;

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    public ki0(Context context) {
        String strB;
        TelephonyManager telephonyManager;
        this.a = context == null ? null : context.getApplicationContext();
        int i = up3.a;
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            strB = xj3.b(Locale.getDefault().getCountry());
        } else {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (TextUtils.isEmpty(networkCountryIso)) {
                strB = xj3.b(Locale.getDefault().getCountry());
            } else {
                strB = xj3.b(networkCountryIso);
            }
        }
        int[] iArrB = vs0.b(strB);
        HashMap map = new HashMap(8);
        map.put(0, 1000000L);
        if5 if5Var = vs0.n;
        map.put(2, (Long) if5Var.get(iArrB[0]));
        map.put(3, (Long) vs0.o.get(iArrB[1]));
        map.put(4, (Long) vs0.p.get(iArrB[2]));
        map.put(5, (Long) vs0.q.get(iArrB[3]));
        map.put(10, (Long) vs0.r.get(iArrB[4]));
        map.put(9, (Long) vs0.s.get(iArrB[5]));
        map.put(7, (Long) if5Var.get(iArrB[0]));
        this.b = map;
        this.c = WebViewLifecycleInfoProvider.LifecycleState.UNINITIALIZED;
        this.d = vi.a;
        this.e = true;
    }
}
