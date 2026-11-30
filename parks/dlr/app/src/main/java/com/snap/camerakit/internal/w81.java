package com.snap.camerakit.internal;

import android.net.Uri;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w81 extends ec2 implements hx {
    public static final w81 b = new w81();

    public w81() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        String str = (String) obj;
        vc0.j(str, "uri");
        Uri uri = Uri.parse(str);
        vc0.i(uri, "parse(uri)");
        return uri;
    }
}
