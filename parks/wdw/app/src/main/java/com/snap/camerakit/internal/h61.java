package com.snap.camerakit.internal;

import java.io.Closeable;
import java.nio.FloatBuffer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes31.dex */
public final class h61 implements Closeable {
    public boolean a;
    public volatile f55 b;
    public volatile f55 c;
    public da4 d;
    public final qk e;
    public final v72 f;
    public final zb3 g;
    public hb1 h;
    public sx1 i;
    public f55 j;

    public h61(qk qkVar, v72 v72Var, zb3 zb3Var) {
        vc0.j(qkVar, "shaderCache");
        vc0.j(v72Var, "texturedQuadFactory");
        vc0.j(zb3Var, "gles20Wrapper");
        this.a = true;
        this.b = new f55(3, null);
        this.c = new f55(3, null);
        this.e = qkVar;
        this.f = v72Var;
        this.g = zb3Var;
        this.h = hb1.CREATED;
        this.j = new f55(3, null);
    }

    public final void a(int i, f55 f55Var) throws q72 {
        vc0.j(f55Var, "texCoordMatrix");
        if (this.h != hb1.SET_UP) {
            throw new IllegalArgumentException("Cannot render, setup() was never called!");
        }
        f55 f55Var2 = this.j;
        float[] fArr = this.b.b;
        f55Var2.getClass();
        vc0.j(fArr, "floats");
        System.arraycopy(fArr, 0, f55Var2.b, 0, fArr.length);
        f55 f55Var3 = this.c;
        vc0.j(f55Var3, "transformationMatrix");
        f55Var2.d(f55Var3.b);
        this.j = f55Var2;
        zb3 zb3Var = this.g;
        zb3Var.getClass();
        qt4 qt4Var = new qt4(0.0f, 0.0f, 0.0f, 1.0f);
        zb3Var.e();
        qt4Var.a();
        zb3Var.f("glClearColor");
        zb3 zb3Var2 = this.g;
        zb3Var2.getClass();
        vj4 vj4Var = new vj4();
        zb3Var2.e();
        vj4Var.a();
        zb3Var2.f("glClear");
        sx1 sx1Var = this.i;
        if (sx1Var != null) {
            f55 f55Var4 = this.j;
            da4 da4Var = this.d;
            if (da4Var == null) {
                throw new q72("null inputParams in getter function!");
            }
            f23 f23Var = da4Var.c;
            vc0.j(f55Var4, "quadMatrix");
            vc0.j(f23Var, "inputTextureType");
            if (sx1Var.b != un1.SET_UP) {
                throw new IllegalArgumentException("Cannot render, setup() was never called!");
            }
            zb3 zb3Var3 = sx1Var.a;
            rh2 rh2Var = new rh2(sx1Var.c);
            zb3Var3.e();
            rh2Var.a();
            zb3Var3.f("glUseProgram");
            zb3 zb3Var4 = sx1Var.a;
            int i2 = sx1Var.f;
            FloatBuffer floatBuffer = sx1Var.d;
            if (floatBuffer == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            fs2 fs2Var = new fs2(i2, 3, floatBuffer);
            zb3Var4.e();
            fs2Var.a();
            zb3Var4.f("glVertexAttribPointer");
            zb3 zb3Var5 = sx1Var.a;
            h90 h90Var = new h90(sx1Var.f);
            zb3Var5.e();
            h90Var.a();
            zb3Var5.f("glEnableVertexAttribArray");
            zb3 zb3Var6 = sx1Var.a;
            int i3 = sx1Var.g;
            if (sx1Var.e == null) {
                sx1Var.e = zt1.a(qh2.b);
            }
            FloatBuffer floatBuffer2 = sx1Var.e;
            vc0.d(floatBuffer2);
            fs2 fs2Var2 = new fs2(i3, 2, floatBuffer2);
            zb3Var6.e();
            fs2Var2.a();
            zb3Var6.f("glVertexAttribPointer");
            zb3 zb3Var7 = sx1Var.a;
            h90 h90Var2 = new h90(sx1Var.g);
            zb3Var7.e();
            h90Var2.a();
            zb3Var7.f("glEnableVertexAttribArray");
            zb3 zb3Var8 = sx1Var.a;
            sm3 sm3Var = new sm3();
            zb3Var8.e();
            sm3Var.a();
            zb3Var8.f("glActiveTexture");
            zb3 zb3Var9 = sx1Var.a;
            tx1 tx1Var = new tx1(sx1Var.h);
            zb3Var9.e();
            tx1Var.a();
            zb3Var9.f("glUniform1i");
            zb3 zb3Var10 = sx1Var.a;
            o74 o74Var = new o74(f23Var.a(), i);
            zb3Var10.e();
            o74Var.a();
            zb3Var10.f("glBindTexture");
            zb3 zb3Var11 = sx1Var.a;
            int i4 = sx1Var.i;
            float[] fArr2 = f55Var4.b;
            vc0.j(fArr2, "value");
            w72 w72Var = new w72(i4, fArr2);
            zb3Var11.e();
            w72Var.a();
            zb3Var11.f("glUniformMatrix4vf");
            zb3 zb3Var12 = sx1Var.a;
            int i5 = sx1Var.j;
            float[] fArr3 = f55Var.b;
            vc0.j(fArr3, "value");
            w72 w72Var2 = new w72(i5, fArr3);
            zb3Var12.e();
            w72Var2.a();
            zb3Var12.f("glUniformMatrix4vf");
            zb3 zb3Var13 = sx1Var.a;
            ko koVar = new ko();
            zb3Var13.e();
            koVar.a();
            zb3Var13.f("glDrawArrays");
            zb3 zb3Var14 = sx1Var.a;
            de deVar = new de(sx1Var.g);
            zb3Var14.e();
            deVar.a();
            zb3Var14.f("glDisableVertexAttribArray");
            zb3 zb3Var15 = sx1Var.a;
            de deVar2 = new de(sx1Var.f);
            zb3Var15.e();
            deVar2.a();
            zb3Var15.f("glDisableVertexAttribArray");
        }
        if (this.a) {
            this.g.getClass();
            zb3.b();
        }
    }

    public final void b(da4 da4Var) throws q72 {
        ma maVar;
        if (da4Var.equals(this.d)) {
            return;
        }
        this.d = da4Var;
        sx1 sx1Var = this.i;
        if (sx1Var != null) {
            sx1Var.close();
            qk qkVar = this.e;
            int i = wl0.o.camera_kit_default_vertex_shader;
            d35 d35Var = (d35) qkVar;
            synchronized (d35Var) {
                try {
                    LinkedHashMap linkedHashMap = d35Var.c;
                    Integer numValueOf = Integer.valueOf(i);
                    Object obj = linkedHashMap.get(numValueOf);
                    if (obj == null) {
                        zb3 zb3Var = d35Var.b;
                        String strB = d35Var.b(i);
                        vc0.j(zb3Var, "gles20Wrapper");
                        ma maVar2 = new ma(zb3Var, 35633, strB);
                        fu0.a.a("DefaultShaderCache", "Created vertex shader %s for resourceId = %d", maVar2, Integer.valueOf(i));
                        linkedHashMap.put(numValueOf, maVar2);
                        obj = maVar2;
                    }
                    maVar = (ma) obj;
                } catch (Throwable th) {
                    throw th;
                }
            }
            ma maVarA = ((d35) this.e).a(wl0.o.discard_alpha_fragment_shader, da4Var.c.b());
            v72 v72Var = this.f;
            v72Var.getClass();
            sx1 sx1Var2 = new sx1(v72Var.a);
            sx1Var2.a(maVar, maVarA);
            this.i = sx1Var2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws q72 {
        if (this.h != hb1.SET_UP) {
            return;
        }
        d35 d35Var = (d35) this.e;
        synchronized (d35Var) {
            try {
                Iterator it = d35Var.c.entrySet().iterator();
                while (it.hasNext()) {
                    ma maVar = (ma) ((Map.Entry) it.next()).getValue();
                    maVar.close();
                    fu0.a.a("DefaultShaderCache", "Shader %s released", maVar);
                }
                d35Var.c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        sx1 sx1Var = this.i;
        if (sx1Var != null) {
            sx1Var.close();
        }
        this.i = null;
        this.h = hb1.RELEASED;
    }
}
