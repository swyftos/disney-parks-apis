package com.snap.camerakit.internal;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ha6 extends ec2 implements fv3 {
    public final /* synthetic */ ec2 b;
    public final /* synthetic */ d7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ha6(fv3 fv3Var, d7 d7Var) {
        super(2);
        this.b = (ec2) fv3Var;
        this.c = d7Var;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.fv3] */
    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        View view = (View) obj;
        MotionEvent motionEvent = (MotionEvent) obj2;
        vc0.j(view, "view");
        vc0.j(motionEvent, "motionEvent");
        if (!((Boolean) this.b.a(view, motionEvent)).booleanValue()) {
            this.c.b.dispatchTouchEvent(motionEvent);
        }
        return Boolean.TRUE;
    }
}
