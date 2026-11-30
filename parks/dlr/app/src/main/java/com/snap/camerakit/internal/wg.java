package com.snap.camerakit.internal;

import android.content.Context;
import com.venuenext.vnlocationservice.Analytics;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wg implements pq2 {
    public final /* synthetic */ r8 a;
    public final /* synthetic */ Context b;

    public wg(r8 r8Var, Context context) {
        this.a = r8Var;
        this.b = context;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        byte[] bArr = (byte[]) obj;
        vc0.j(bArr, Analytics.DataStore.COLUMN);
        return ep4.a(new w6(this.b, "camera_kit_diagnostics_" + x10.a.format(Long.valueOf(this.a.a(TimeUnit.MILLISECONDS))) + ".zip", bArr));
    }
}
