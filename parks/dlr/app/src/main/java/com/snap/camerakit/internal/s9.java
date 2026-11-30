package com.snap.camerakit.internal;

import android.content.Context;
import android.view.GestureDetector;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class s9 extends an implements fv3 {
    public static final s9 i = new s9();

    public s9() {
        super(2, zy1.a, GestureDetector.class, "<init>", "<init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V", 0);
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        GestureDetector.OnGestureListener onGestureListener = (GestureDetector.OnGestureListener) obj2;
        vc0.j(onGestureListener, "p1");
        return new GestureDetector((Context) obj, onGestureListener);
    }
}
