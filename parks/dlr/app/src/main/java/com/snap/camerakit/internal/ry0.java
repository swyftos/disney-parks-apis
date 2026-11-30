package com.snap.camerakit.internal;

import com.looksery.sdk.LSNativeLibraryLoader;
import java.io.File;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ry0 extends ec2 implements fv3 {
    public final /* synthetic */ wf0 b;
    public final /* synthetic */ u00 c;
    public final /* synthetic */ gl1 d;
    public final /* synthetic */ lk e;
    public final /* synthetic */ qk f;
    public final /* synthetic */ v72 g;
    public final /* synthetic */ gy h;
    public final /* synthetic */ zb3 i;
    public final /* synthetic */ bd4 j;
    public final /* synthetic */ bd4 k;
    public final /* synthetic */ oj5 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry0(wf0 wf0Var, u00 u00Var, gl1 gl1Var, lk lkVar, qk qkVar, v72 v72Var, gy gyVar, zb3 zb3Var, bd4 bd4Var, bd4 bd4Var2, oj5 oj5Var) {
        super(2);
        this.b = wf0Var;
        this.c = u00Var;
        this.d = gl1Var;
        this.e = lkVar;
        this.f = qkVar;
        this.g = v72Var;
        this.h = gyVar;
        this.i = zb3Var;
        this.j = bd4Var;
        this.k = bd4Var2;
        this.l = oj5Var;
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        o53 o53Var = (o53) obj;
        hx hxVar = (hx) obj2;
        vc0.j(o53Var, "contextWrapper");
        vc0.j(hxVar, "runOnGlThread");
        wf0 wf0Var = this.b;
        wf0Var.getClass();
        ne.b();
        jq0 jq0Var = wf0Var.a;
        if (!jq0Var.a.isDirectory() || !jq0Var.b.isDirectory() || !jq0Var.c.isDirectory()) {
            File file = wf0Var.b.a;
            File file2 = wf0Var.a.a;
            int i = wf0Var.c.b;
            if (file.isDirectory()) {
                for (int i2 = 0; i2 < i && !file.renameTo(file2); i2++) {
                }
            }
            File file3 = wf0Var.b.b;
            File file4 = wf0Var.a.b;
            int i3 = wf0Var.c.b;
            if (file3.isDirectory()) {
                for (int i4 = 0; i4 < i3 && !file3.renameTo(file4); i4++) {
                }
            }
            File file5 = wf0Var.b.c;
            File file6 = wf0Var.a.c;
            int i5 = wf0Var.c.b;
            if (file5.isDirectory()) {
                for (int i6 = 0; i6 < i5 && !file5.renameTo(file6); i6++) {
                }
            }
        }
        if (!LSNativeLibraryLoader.checkIfLoadedOrTryToLoad()) {
            this.c.accept(new UnsatisfiedLinkError(LSNativeLibraryLoader.getLastLoadError()));
            return gc0.d();
        }
        gb2 gb2Var = (gb2) ((zg2) this.d.C.get()).get();
        bd4 bd4VarA = this.e.a(yj5.a).a(u26.d);
        vc0.i(gb2Var, "lensCore");
        cl clVar = new cl(gb2Var, this.f, this.g, this.h, this.i, o53Var, this.j, this.k, bd4VarA, hxVar);
        ((bs3) this.l).a(new y56(gb2Var, clVar));
        return ki1.b(clVar);
    }
}
