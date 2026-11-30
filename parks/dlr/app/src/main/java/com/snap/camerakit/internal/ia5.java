package com.snap.camerakit.internal;

import android.opengl.Matrix;
import android.view.Surface;
import com.snap.camerakit.ImageProcessor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ia5 implements Runnable {
    public final /* synthetic */ cl a;
    public final /* synthetic */ ImageProcessor.Input b;
    public final /* synthetic */ cl c;
    public final /* synthetic */ af1 d;
    public final /* synthetic */ af1 e;
    public final /* synthetic */ gv0 f;
    public final /* synthetic */ gv0 g;
    public final /* synthetic */ sk0 h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ f55 l;
    public final /* synthetic */ f55 m;
    public final /* synthetic */ o5 n;
    public final /* synthetic */ f55 o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Set q;
    public final /* synthetic */ int r;
    public final /* synthetic */ int s;
    public final /* synthetic */ sk0 t;

    public ia5(cl clVar, ImageProcessor.Input input, cl clVar2, af1 af1Var, af1 af1Var2, gv0 gv0Var, gv0 gv0Var2, sk0 sk0Var, int i, int i2, int i3, f55 f55Var, f55 f55Var2, o5 o5Var, f55 f55Var3, int i4, Set set, int i5, int i6, sk0 sk0Var2) {
        this.a = clVar;
        this.b = input;
        this.c = clVar2;
        this.d = af1Var;
        this.e = af1Var2;
        this.f = gv0Var;
        this.g = gv0Var2;
        this.h = sk0Var;
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.l = f55Var;
        this.m = f55Var2;
        this.n = o5Var;
        this.o = f55Var3;
        this.p = i4;
        this.q = set;
        this.r = i5;
        this.s = i6;
        this.t = sk0Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws q72 {
        wt0 wt0Var;
        vz2 vz2Var;
        Object fa4Var;
        hb4 hb4Var = this.a.i;
        ((y35) hb4Var.a).a(hb4Var.c);
        ImageProcessor.Input.Frame frame = this.b.readFrame();
        long timestamp = frame.getTimestamp();
        if (this.c.k.compareAndSet(true, false) || this.c.m.compareAndSet(true, false)) {
            af1 af1Var = this.d;
            Set setKeySet = this.c.l.keySet();
            vc0.i(setKeySet, "outputs.keys");
            Iterator it = setKeySet.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                int i = pv.a[((ImageProcessor.c) ((y56) it.next()).a).getPurpose().ordinal()];
                if (i == 1) {
                    z3 = true;
                } else if (i == 2) {
                    z = true;
                } else if (i == 3) {
                    z2 = true;
                }
            }
            if (z && !z2) {
                wt0Var = wt0.VIDEO_RECORDING;
            } else if (z2) {
                wt0Var = wt0.PHOTO_CAPTURE;
            } else {
                wt0Var = z3 ? wt0.PREVIEW : wt0.PREVIEW;
            }
            af1Var.a = wt0Var;
            af1 af1Var2 = this.e;
            ConcurrentHashMap concurrentHashMap = this.c.l;
            if (concurrentHashMap.isEmpty()) {
                vz2Var = new vz2(0, 0);
            } else if (concurrentHashMap.size() == 1) {
                uf2 uf2VarI = ((kq3) wy4.h(concurrentHashMap.values())).i();
                vz2Var = new vz2(uf2VarI.a, uf2VarI.b);
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    if (((ImageProcessor.c) ((y56) entry.getKey()).a).getPurpose() == ImageProcessor.c.f.PREVIEW) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Map map = concurrentHashMap;
                if (!linkedHashMap.isEmpty()) {
                    map = linkedHashMap;
                }
                Iterator it2 = map.values().iterator();
                int iMax = 0;
                int iMax2 = 0;
                while (it2.hasNext()) {
                    uf2 uf2VarI2 = ((kq3) it2.next()).i();
                    iMax = Math.max(iMax, uf2VarI2.a);
                    iMax2 = Math.max(iMax2, uf2VarI2.b);
                }
                vz2Var = new vz2(iMax, iMax2);
            }
            af1Var2.a = vz2Var;
            ly3 ly3Var = this.b.c() ? ly3.FRONT : ly3.BACK;
            vz2 vz2Var2 = new vz2(this.f.a, this.g.a);
            int i2 = h44.a[((wt0) this.d.a).ordinal()];
            if (i2 == 1) {
                fa4Var = new fa4(ly3Var, vz2Var2, (vz2) this.e.a);
            } else if (i2 == 2) {
                fa4Var = new oz3(ly3Var, vz2Var2, (vz2) this.e.a);
            } else {
                if (i2 != 3) {
                    throw new vh3();
                }
                fa4Var = new mm4(ly3Var, vz2Var2, (vz2) this.e.a);
            }
            this.c.b.a(fa4Var);
        }
        sk0 sk0Var = this.h;
        boolean z4 = this.i % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER != 0;
        sk0Var.a = z4;
        this.f.a = !z4 ? this.j : this.k;
        this.g.a = !z4 ? this.k : this.j;
        f55 f55Var = this.l;
        o5 o5Var = this.n;
        if (o5Var != null) {
            float[] fArr = ((f55) o5Var.c).b;
            f55Var.getClass();
            vc0.j(fArr, "floats");
            System.arraycopy(fArr, 0, f55Var.b, 0, fArr.length);
            vy2 vy2Var = f55Var.a;
            float[] fArr2 = f55Var.b;
            vy2Var.getClass();
            vc0.j(fArr2, "mInv");
            Matrix.invertM(fArr2, 0, fArr2, 0);
            f55 f55Var2 = this.o;
            float[] fArrB = frame.b();
            f55Var2.getClass();
            vc0.j(fArrB, "floats");
            System.arraycopy(fArrB, 0, f55Var2.b, 0, fArrB.length);
            f55 f55Var3 = this.o;
            vc0.j(f55Var3, "transformationMatrix");
            f55Var.d(f55Var3.b);
        } else {
            float[] fArrB2 = frame.b();
            f55Var.getClass();
            vc0.j(fArrB2, "floats");
            System.arraycopy(fArrB2, 0, f55Var.b, 0, fArrB2.length);
        }
        f55 f55Var4 = this.m;
        vy2 vy2Var2 = f55Var4.a;
        float[] fArr3 = f55Var4.b;
        vy2Var2.getClass();
        vc0.j(fArr3, "sm");
        Matrix.setIdentityM(fArr3, 0);
        f55.b(f55Var4, this.p);
        if (this.q.contains(ImageProcessor.Input.d.b.a)) {
            f55.c(f55Var4);
        }
        if (this.q.contains(ImageProcessor.Input.d.c.a)) {
            float[] fArrB3 = se.b();
            try {
                f55Var4.a.getClass();
                Matrix.setRotateM(fArrB3, 0, 180.0f, 1.0f, 0.0f, 0.0f);
                f55Var4.d(fArrB3);
                se.a(fArrB3);
            } catch (Throwable th) {
                se.a(fArrB3);
                throw th;
            }
        }
        cl clVar = this.c;
        gb2 gb2Var = clVar.a;
        int i3 = clVar.j;
        float[] fArr4 = this.l.b;
        float[] fArr5 = this.m.b;
        int i4 = this.f.a;
        int i5 = this.g.a;
        vz2 vz2Var3 = (vz2) this.e.a;
        String str = "glBindFramebuffer";
        String str2 = "transformationMatrix";
        String str3 = "mInv";
        int i6 = 0;
        yr1 yr1VarA = z72.a(i3, 36197, timestamp, fArr4, fArr5, i4, i5, vz2Var3.a, vz2Var3.b, frame.d(), frame.a(), this.i, this.b.c(), (wt0) this.d.a);
        try {
            ((sd1) gb2Var.j.a().a(yr1VarA)).c();
            uh2.b.a(yr1VarA);
            frame.c();
            cl clVar2 = this.c;
            gb2 gb2Var2 = clVar2.a;
            for (Map.Entry entry2 : clVar2.l.entrySet()) {
                y56 y56Var = (y56) entry2.getKey();
                kq3 kq3Var = (kq3) entry2.getValue();
                ImageProcessor.c cVar = (ImageProcessor.c) y56Var.a;
                Set set = (Set) y56Var.b;
                int i7 = (cVar.getPurpose() == ImageProcessor.c.f.RECORDING || cVar.getPurpose() == ImageProcessor.c.f.SNAPSHOT) ? i6 : 1;
                Object objA = gb2Var2.j.c().a(Integer.valueOf(i7));
                sd1 sd1Var = (sd1) objA;
                if (sd1Var.getTextureId() == 0 && i7 == 1) {
                    sd1Var.c();
                    objA = gb2Var2.j.c().a(Integer.valueOf(i6));
                    i7 = i6;
                }
                sd1 sd1Var2 = (sd1) objA;
                this.c.u = new vz2(sd1Var2.b(), sd1Var2.a());
                float[] fArr6 = this.c.n.b;
                vc0.j(fArr6, "textureTransform");
                x4.i iVar = wx1.a;
                jw2 jw2Var = (jw2) iVar.acquire();
                if (jw2Var == null) {
                    jw2Var = new jw2();
                }
                jw2Var.a = i7;
                jw2Var.b = fArr6;
                jw2Var.c = true;
                gb2Var2.j.b().a(jw2Var);
                iVar.a(jw2Var);
                ImageProcessor.c.d dVarA = cVar.a();
                kq3Var.k();
                kq3Var.a(dVarA.getTimestamp());
                try {
                    uf2 uf2VarI3 = kq3Var.i();
                    int rotationDegrees = cVar.getRotationDegrees();
                    if (rotationDegrees == Integer.MIN_VALUE) {
                        rotationDegrees = i6;
                    }
                    if (!set.contains(ImageProcessor.c.e.b.a)) {
                        rotationDegrees = ((rotationDegrees - this.r) + n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER;
                    }
                    boolean z5 = (this.s - rotationDegrees) % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER != 0 ? 1 : i6;
                    f55 f55Var5 = this.c.o;
                    vy2 vy2Var3 = f55Var5.a;
                    float[] fArr7 = f55Var5.b;
                    vy2Var3.getClass();
                    vc0.j(fArr7, "sm");
                    int i8 = i6;
                    Matrix.setIdentityM(fArr7, i8);
                    f55Var5.a(-0.5f, -0.5f);
                    f55.b(f55Var5, rotationDegrees);
                    f55Var5.a(0.5f, 0.5f);
                    y50.a(f55Var5, ((sd1) objA).b(), ((sd1) objA).a(), this.t.a, uf2VarI3.a, uf2VarI3.b, z5);
                    vy2 vy2Var4 = f55Var5.a;
                    float[] fArr8 = f55Var5.b;
                    vy2Var4.getClass();
                    String str4 = str3;
                    vc0.j(fArr8, str4);
                    Matrix.invertM(fArr8, i8, fArr8, i8);
                    f55 f55Var6 = this.c.n;
                    String str5 = str2;
                    vc0.j(f55Var6, str5);
                    f55Var5.d(f55Var6.b);
                    uf2VarI3.a();
                    try {
                        h61 h61Var = this.c.q;
                        if (h61Var != null) {
                            int textureId = ((sd1) objA).getTextureId();
                            dVarA.getTimestamp();
                            h61Var.a(textureId, this.c.o);
                        }
                        zb3 zb3Var = uf2VarI3.c;
                        zb3Var.getClass();
                        vw3 vw3Var = new vw3();
                        zb3Var.e();
                        vw3Var.a();
                        String str6 = str;
                        zb3Var.f(str6);
                        Surface surfaceC = kq3Var.c();
                        if (surfaceC.isValid()) {
                            kq3Var.d();
                        } else {
                            fu0.a.f("LensCoreImageProcessor", "Surface [" + surfaceC + "] is invalid, cannot swap buffers", new Object[i8]);
                        }
                        dVarA.c();
                        sd1Var2.c();
                        str3 = str4;
                        str = str6;
                        i6 = i8;
                        str2 = str5;
                    } catch (Throwable th2) {
                        String str7 = str;
                        zb3 zb3Var2 = uf2VarI3.c;
                        zb3Var2.getClass();
                        vw3 vw3Var2 = new vw3();
                        zb3Var2.e();
                        vw3Var2.a();
                        zb3Var2.f(str7);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    dVarA.c();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            uh2.b.a(yr1VarA);
            throw th4;
        }
    }
}
