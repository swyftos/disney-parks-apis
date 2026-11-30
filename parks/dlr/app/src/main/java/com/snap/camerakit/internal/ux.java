package com.snap.camerakit.internal;

import android.content.Context;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ux implements yd1 {
    public final pm0 a;
    public final pm0 b;
    public final yd1 c;

    public ux(pm0 pm0Var, pm0 pm0Var2, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = pm0Var2;
        this.c = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Context context = (Context) this.a.a;
        i42 i42Var = (i42) this.b.a;
        rd0 rd0Var = (rd0) this.c.get();
        vc0.j(context, "context");
        vc0.j(i42Var, "applicationInfo");
        if (!i42Var.l || rd0Var == null) {
            return wb5.a;
        }
        SimpleDateFormat simpleDateFormat = x10.a;
        a aVar = a.a;
        vc0.j(rd0Var, "diagnosticsRecordDumper");
        return new un0(new eq5(context, rd0Var, aVar));
    }
}
