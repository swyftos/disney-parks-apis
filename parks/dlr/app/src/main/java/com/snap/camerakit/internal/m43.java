package com.snap.camerakit.internal;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.squareup.otto.Bus;
import com.wdpr.ee.ra.rahybrid.WebViewBridge;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m43 implements d03 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ cs1 b;
    public final /* synthetic */ r8 c;

    public m43(Context context, r8 r8Var, cs1 cs1Var) {
        this.a = context;
        this.b = cs1Var;
        this.c = r8Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        Object systemService = this.a.getSystemService(WebViewBridge.JAVASCRIPT_WINDOW_PREFIX);
        vc0.g(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        int i3 = displayMetrics.densityDpi;
        double d = ((double) i) / ((double) displayMetrics.xdpi);
        double d2 = ((double) i2) / ((double) displayMetrics.ydpi);
        double dSqrt = Math.sqrt(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d));
        this.b.a(new cw4(Bus.DEFAULT_IDENTIFIER, (float) dSqrt, new vz2(i, i2), i3, i20.a(defaultDisplay), this.c.a(TimeUnit.MILLISECONDS)));
        m16 m16Var = m16.INSTANCE;
        vc0.i(m16Var, "disposed()");
        return m16Var;
    }
}
