package com.snap.camerakit.extension;

import com.snap.camerakit.internal.ec2;
import com.snap.camerakit.internal.hx;
import com.snap.camerakit.internal.u92;
import com.snap.camerakit.internal.vc0;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class d extends ec2 implements hx {
    public final /* synthetic */ Extension b;
    public final /* synthetic */ AtomicReference c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Extension extension, AtomicReference atomicReference) {
        super(1);
        this.b = extension;
        this.c = atomicReference;
    }

    public final Object a(Object obj) throws IOException {
        Extension.Point point;
        Extension extension = (Extension) obj;
        vc0.j(extension, "it");
        if (extension.equals(this.b) && (point = (Extension.Point) this.c.getAndSet(null)) != null) {
            point.close();
        }
        return u92.a;
    }
}
