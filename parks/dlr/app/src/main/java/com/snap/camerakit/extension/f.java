package com.snap.camerakit.extension;

import com.snap.camerakit.internal.ec2;
import com.snap.camerakit.internal.hx;
import com.snap.camerakit.internal.u92;
import com.snap.camerakit.internal.vc0;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class f extends ec2 implements hx {
    public final /* synthetic */ Extension b;
    public final /* synthetic */ Closeable c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Extension extension, Closeable closeable) {
        super(1);
        this.b = extension;
        this.c = closeable;
    }

    public final Object a(Object obj) throws IOException {
        Extension extension = (Extension) obj;
        vc0.j(extension, "it");
        if (extension.equals(this.b)) {
            this.c.close();
        }
        return u92.a;
    }
}
