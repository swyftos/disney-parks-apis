package com.snap.camerakit.internal;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m54 extends ec2 implements hc {
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m54(Context context) {
        super(0);
        this.b = context;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return new File(this.b.getFilesDir(), "camera_kit_" + a03.REMOTE_ASSET);
    }
}
