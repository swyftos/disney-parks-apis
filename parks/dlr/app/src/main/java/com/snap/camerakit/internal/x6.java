package com.snap.camerakit.internal;

import android.graphics.Bitmap;
import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x6 extends ec2 implements hx {
    public final /* synthetic */ Bitmap b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(Bitmap bitmap) {
        super(1);
        this.b = bitmap;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        Consumer consumer = (Consumer) obj;
        vc0.j(consumer, "callback");
        return new g72(this.b, consumer);
    }
}
