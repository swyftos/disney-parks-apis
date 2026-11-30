package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qr4 implements ek0.b {
    public static final j12 l;
    public static final j12 m;
    public static final j12 n;
    public final et4 a = new et4(new pi3(this));
    public final pm0 b;
    public final yd1 c;
    public final yd1 d;
    public final rh4 e;
    public final yd1 f;
    public final pm0 g;
    public final yd1 h;
    public final yd1 i;
    public final yd1 j;
    public final yd1 k;

    static {
        byte[] bArr = x84.a;
        zf4 zf4Var = new zf4(byte[].class, bArr);
        zf4Var.c = "CAMERA_KIT_ADAPTIVE_TONE_MAPPING_LENS";
        l = new j12("CAMERA_KIT_ADAPTIVE_TONE_MAPPING_LENS", zf4Var);
        zf4 zf4Var2 = new zf4(byte[].class, bArr);
        zf4Var2.c = "CAMERA_KIT_PORTRAIT_LENS";
        m = new j12("CAMERA_KIT_PORTRAIT_LENS", zf4Var2);
        zf4 zf4Var3 = new zf4(byte[].class, bArr);
        zf4Var3.c = "CAMERA_KIT_WATERMARK_LENS";
        n = new j12("CAMERA_KIT_WATERMARK_LENS", zf4Var3);
    }

    public qr4(u26 u26Var, ee0 ee0Var, f36 f36Var) {
        pm0 pm0Var = new pm0(ee0Var);
        this.b = pm0Var;
        z02 z02Var = new z02(new hs3(new q54(u26Var)));
        this.c = z02Var;
        z02 z02Var2 = new z02(new n95(pm0Var, z02Var));
        this.d = z02Var2;
        rh4 rh4Var = new rh4(u26Var);
        this.e = rh4Var;
        z02 z02Var3 = new z02(new nj5(z02Var2, rh4Var));
        this.f = z02Var3;
        pm0 pm0Var2 = new pm0(f36Var);
        this.g = pm0Var2;
        z02 z02Var4 = new z02(nf4.a);
        this.h = z02Var4;
        z02 z02Var5 = new z02(new nz4(pm0Var2, z02Var3, z02Var, z02Var4));
        this.i = z02Var5;
        this.j = new z02(new kt5(z02Var5));
        this.k = new z02(new k34(z02Var5, z02Var, new pu3(u26Var), rh4Var, z02Var4));
    }

    public final ek0.b.c b() {
        Object value = this.a.getValue();
        vc0.i(value, "<get-processor>(...)");
        return (ek0.b.c) value;
    }

    public final void close() {
        r90 r90Var = fu0.a;
        r90Var.a("LensAdjustmentsComponent", "close", new Object[0]);
        ((nj1) this.h.get()).c();
        r90Var.a("LensAdjustmentsComponent", "closed", new Object[0]);
    }
}
