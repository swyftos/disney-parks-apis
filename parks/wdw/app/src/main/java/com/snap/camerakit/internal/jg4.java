package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes31.dex */
public final class jg4 implements Runnable {
    public final /* synthetic */ cl a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ ImageProcessor.Input c;
    public final /* synthetic */ cl d;

    public jg4(cl clVar, AtomicBoolean atomicBoolean, ImageProcessor.Input input, cl clVar2) {
        this.a = clVar;
        this.b = atomicBoolean;
        this.c = input;
        this.d = clVar2;
    }

    @Override // java.lang.Runnable
    public final void run() throws q72 {
        u92 u92Var;
        ma maVar;
        hb4 hb4Var = this.a.i;
        ((y35) hb4Var.a).a(hb4Var.c);
        ImageProcessor.Input.Frame frame = null;
        if (!this.b.get()) {
            this.c.b(this.d.j);
            f23 f23Var = mf1.a ? f23.EXTERNAL_OES : f23.TEXTURE_2D;
            h61 h61Var = this.d.q;
            if (h61Var != null) {
                h61Var.b(new da4(this.c.getWidth(), this.c.getHeight(), f23Var));
                u92Var = u92.a;
            } else {
                u92Var = null;
            }
            if (u92Var == null) {
                cl clVar = this.d;
                h61 h61Var2 = (h61) clVar.e.a();
                h61Var2.b(new da4(this.c.getWidth(), this.c.getHeight(), f23Var));
                hb1 hb1Var = h61Var2.h;
                if (hb1Var != hb1.CREATED && hb1Var != hb1.RELEASED) {
                    throw new IllegalArgumentException("Cannot setup, already set up or released!");
                }
                r90 r90Var = fu0.a;
                da4 da4Var = h61Var2.d;
                if (da4Var == null) {
                    throw new q72("null inputParams in getter function!");
                }
                Integer numValueOf = Integer.valueOf(da4Var.a);
                da4 da4Var2 = h61Var2.d;
                if (da4Var2 == null) {
                    throw new q72("null inputParams in getter function!");
                }
                Integer numValueOf2 = Integer.valueOf(da4Var2.b);
                da4 da4Var3 = h61Var2.d;
                if (da4Var3 == null) {
                    throw new q72("null inputParams in getter function!");
                }
                r90Var.a("DefaultRenderPass", "Setup. input size:%dx%d, texture type:%s", numValueOf, numValueOf2, da4Var3.c);
                qk qkVar = h61Var2.e;
                int i = wl0.o.camera_kit_default_vertex_shader;
                d35 d35Var = (d35) qkVar;
                synchronized (d35Var) {
                    try {
                        LinkedHashMap linkedHashMap = d35Var.c;
                        Integer numValueOf3 = Integer.valueOf(i);
                        Object obj = linkedHashMap.get(numValueOf3);
                        if (obj == null) {
                            zb3 zb3Var = d35Var.b;
                            String strB = d35Var.b(i);
                            vc0.j(zb3Var, "gles20Wrapper");
                            ma maVar2 = new ma(zb3Var, 35633, strB);
                            r90Var.a("DefaultShaderCache", "Created vertex shader %s for resourceId = %d", maVar2, Integer.valueOf(i));
                            linkedHashMap.put(numValueOf3, maVar2);
                            obj = maVar2;
                        }
                        maVar = (ma) obj;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                qk qkVar2 = h61Var2.e;
                int i2 = wl0.o.discard_alpha_fragment_shader;
                da4 da4Var4 = h61Var2.d;
                if (da4Var4 == null) {
                    throw new q72("null inputParams in getter function!");
                }
                ma maVarA = ((d35) qkVar2).a(i2, da4Var4.c.b());
                v72 v72Var = h61Var2.f;
                v72Var.getClass();
                sx1 sx1Var = new sx1(v72Var.a);
                sx1Var.a(maVar, maVarA);
                h61Var2.i = sx1Var;
                h61Var2.h = hb1.SET_UP;
                f55 f55Var = new f55(3, null);
                if (!f55Var.equals(h61Var2.b)) {
                    h61Var2.b = f55Var;
                }
                f55 f55Var2 = new f55(3, null);
                if (!f55Var2.equals(h61Var2.c)) {
                    h61Var2.c = f55Var2;
                }
                h61Var2.a = this.d.v;
                clVar.q = h61Var2;
            }
            if (this.c instanceof oy1) {
                this.d.a.n.d().c(this.c.b());
            } else {
                this.d.a.n.d().c(h5.a);
            }
            frame = this.c.readFrame();
        }
        if (frame != null) {
            frame.c();
        }
    }
}
