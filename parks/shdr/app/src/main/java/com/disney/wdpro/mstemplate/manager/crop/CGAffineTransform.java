package com.disney.wdpro.mstemplate.manager.crop;

import com.disney.wdpro.tangram.util.TangramUtils;
import com.meicam.sdk.NvsPointD;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CGAffineTransform {
    public double a;
    public double b;
    public double c;
    public double d;
    public double tx;
    public double ty;

    public CGAffineTransform(double d, double d2, double d3, double d4, double d5, double d6) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.tx = d5;
        this.ty = d6;
    }

    public static CGAffineTransform makeRotation(double d) {
        double dCos = Math.cos(d);
        double dSin = Math.sin(d);
        return new CGAffineTransform(dCos, dSin, -dSin, dCos, TangramUtils.DEFAULT_ZERO_MARGIN, TangramUtils.DEFAULT_ZERO_MARGIN);
    }

    public static CGAffineTransform makeScale(double d, double d2) {
        return new CGAffineTransform(d, TangramUtils.DEFAULT_ZERO_MARGIN, TangramUtils.DEFAULT_ZERO_MARGIN, d2, TangramUtils.DEFAULT_ZERO_MARGIN, TangramUtils.DEFAULT_ZERO_MARGIN);
    }

    public NvsPointD applyTransform(NvsPointD nvsPointD) {
        double d = nvsPointD.x;
        double d2 = this.a * d;
        double d3 = nvsPointD.y;
        return new NvsPointD(d2 + (this.c * d3) + this.tx, (d * this.b) + (d3 * this.d) + this.ty);
    }

    public CGAffineTransform rotate(double d) {
        double dCos = Math.cos(d);
        double dSin = Math.sin(d);
        double d2 = this.a;
        double d3 = this.c;
        double d4 = (d2 * dCos) - (d3 * dSin);
        double d5 = this.b;
        double d6 = d5 * dCos;
        double d7 = this.d;
        return new CGAffineTransform(d4, d6 - (d7 * dSin), (d3 * dCos) + (d2 * dSin), (d5 * dSin) + (d7 * dCos), this.tx, this.ty);
    }

    public CGAffineTransform scale(double d, double d2) {
        return new CGAffineTransform(this.a * d, this.b * d2, this.c * d, this.d * d2, this.tx * d, this.ty * d2);
    }
}
