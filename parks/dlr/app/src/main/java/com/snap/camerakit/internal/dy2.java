package com.snap.camerakit.internal;

import android.view.Surface;
import com.snap.camerakit.ImageProcessor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dy2 extends ImageProcessor.c.a {
    public final Surface c;
    public final ImageProcessor.c.f d;
    public final int e;
    public final fq5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy2(Surface surface, ImageProcessor.c.f fVar, int i) {
        super(surface, fVar);
        fq5 fq5Var = fq5.b;
        vc0.j(surface, "surface");
        vc0.j(fVar, "purpose");
        this.c = surface;
        this.d = fVar;
        this.e = i;
        this.f = fq5Var;
    }

    public final ImageProcessor.c.d a() {
        h8 h8Var = (h8) lr.b.acquire();
        if (h8Var == null) {
            h8Var = new h8();
        }
        this.f.getClass();
        h8Var.a = System.nanoTime();
        return h8Var;
    }

    public final Surface b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy2)) {
            return false;
        }
        dy2 dy2Var = (dy2) obj;
        return vc0.f(this.c, dy2Var.c) && this.d == dy2Var.d && this.e == dy2Var.e && vc0.f(this.f, dy2Var.f);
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
        return "Output.BackedBySurface(surface=" + this.c + ", purpose=" + this.d + ')';
    }
}
