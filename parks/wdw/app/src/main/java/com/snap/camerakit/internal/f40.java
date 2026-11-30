package com.snap.camerakit.internal;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes31.dex */
public final class f40 extends ec2 implements hx {
    public static final f40 b = new f40();

    public f40() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        Resources resources = (Resources) obj;
        vc0.j(resources, "$this$null");
        return Integer.valueOf(resources.getDimensionPixelOffset(wl0.l.camera_kit_camera_lenses_carousel_widget_margin));
    }
}
