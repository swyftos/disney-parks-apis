package com.snap.camerakit.internal;

import android.content.Context;
import android.view.OrientationEventListener;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ch extends OrientationEventListener {
    public final /* synthetic */ hx a;
    public final /* synthetic */ oj5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch(Context context, hx hxVar, oj5 oj5Var) {
        super(context);
        this.a = hxVar;
        this.b = oj5Var;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        int iIntValue = ((Number) this.a.a(Integer.valueOf(i))).intValue();
        if (iIntValue >= 0) {
            ((bs3) this.b).a(Integer.valueOf(iIntValue));
        }
    }
}
