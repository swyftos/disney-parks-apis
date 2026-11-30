package com.snap.camerakit.internal;

import android.graphics.SurfaceTexture;
import com.snap.camerakit.ImageProcessor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ss3 extends ImageProcessor.c.b {
    public final SurfaceTexture c;
    public final ImageProcessor.c.f d;
    public final int e;
    public final hc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss3(SurfaceTexture surfaceTexture, ImageProcessor.c.f fVar, int i) {
        super(surfaceTexture, fVar);
        zi3 zi3Var = zi3.b;
        vc0.j(surfaceTexture, "surfaceTexture");
        vc0.j(fVar, "purpose");
        this.c = surfaceTexture;
        this.d = fVar;
        this.e = i;
        this.f = zi3Var;
    }

    public final ImageProcessor.c.d a() {
        h8 h8Var = (h8) lr.b.acquire();
        if (h8Var == null) {
            h8Var = new h8();
        }
        h8Var.a = ((Number) this.f.a()).longValue();
        return h8Var;
    }

    public final SurfaceTexture b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ss3)) {
            return false;
        }
        ss3 ss3Var = (ss3) obj;
        return vc0.f(this.c, ss3Var.c) && this.d == ss3Var.d && this.e == ss3Var.e && vc0.f(this.f, ss3Var.f);
    }

    public final ImageProcessor.c.f getPurpose() {
        return this.d;
    }

    public final int getRotationDegrees() {
        return this.e;
    }

    public final int hashCode() {
        return this.f.hashCode() + xn2.a(this.e, (this.d.hashCode() + (this.c.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "Output.BackedBySurfaceTexture(surfaceTexture=" + this.c + ", purpose=" + this.d + ')';
    }
}
