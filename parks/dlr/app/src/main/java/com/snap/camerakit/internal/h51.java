package com.snap.camerakit.internal;

import android.net.Uri;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h51 extends ec2 implements hx {
    public static final h51 b = new h51();

    public h51() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        String str = (String) obj;
        vc0.j(str, "it");
        return Uri.parse(str);
    }
}
