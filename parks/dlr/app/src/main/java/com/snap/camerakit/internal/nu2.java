package com.snap.camerakit.internal;

import android.os.Build;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nu2 implements d03 {
    public final /* synthetic */ cs1 a;
    public final /* synthetic */ r8 b;

    public nu2(cs1 cs1Var, r8 r8Var) {
        this.a = cs1Var;
        this.b = r8Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        cs1 cs1Var = this.a;
        String str = Build.MODEL;
        vc0.i(str, "MODEL");
        String str2 = Build.MANUFACTURER;
        vc0.i(str2, "MANUFACTURER");
        String str3 = Build.BRAND;
        vc0.i(str3, "BRAND");
        String str4 = Build.BOARD;
        vc0.i(str4, "BOARD");
        cs1Var.a(new hm4(str, str2, str3, str4, this.b.a(TimeUnit.MILLISECONDS)));
        m16 m16Var = m16.INSTANCE;
        vc0.i(m16Var, "disposed()");
        return m16Var;
    }
}
