package com.snap.camerakit.internal;

import android.view.Surface;
import com.looksery.sdk.media.ExternalSurfaceStream;
import com.looksery.sdk.media.VideoStream;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rt extends ExternalSurfaceStream implements VideoStream {
    public final le2 a;
    public final c45 b;
    public volatile long d;
    public volatile int f;
    public volatile int g;
    public volatile int h;
    public volatile boolean i;
    public final ej c = new ej(this);
    public volatile int e = 1;

    public rt(le2 le2Var, c45 c45Var) {
        this.a = le2Var;
        this.b = c45Var;
    }

    public final long durationMs() {
        return this.d;
    }

    public final long getCurrentTimeMs() {
        return this.a.g();
    }

    public final int getHeight() {
        return this.h;
    }

    public final int getPlayCount() {
        return this.f;
    }

    public final float getVolume() {
        checkIfReleased();
        return this.a.s;
    }

    public final int getWidth() {
        return this.g;
    }

    public final boolean isReady() {
        checkIfReleased();
        le2 le2Var = this.a;
        le2Var.v();
        return le2Var.d.A.e == 3 && this.i;
    }

    public final void pause() {
        this.a.s(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void prepare(boolean z, float f, float f2, long j) {
        ?? r5;
        float f3;
        le2 le2Var = this.a;
        ej ejVar = this.c;
        le2Var.getClass();
        ejVar.getClass();
        le2Var.e.add(ejVar);
        le2Var.d.y(ejVar);
        le2 le2Var2 = this.a;
        int i = z ? 2 : 0;
        le2Var2.v();
        le2Var2.d.o(i);
        le2 le2Var3 = this.a;
        hb3 hb3Var = new hb3(f, 1.0f);
        le2Var3.v();
        th3 th3Var = le2Var3.d;
        if (th3Var.A.n.equals(hb3Var)) {
            f3 = 1.0f;
            r5 = 1;
        } else {
            j13 j13Var = th3Var.A;
            r5 = 1;
            f3 = 1.0f;
            j13 j13Var2 = new j13(j13Var.a, j13Var.b, j13Var.c, j13Var.d, j13Var.e, j13Var.f, j13Var.g, j13Var.h, j13Var.i, j13Var.j, j13Var.k, j13Var.l, j13Var.m, hb3Var, j13Var.q, j13Var.r, j13Var.s, j13Var.o, j13Var.p);
            th3Var.s++;
            th3Var.h.h.b(4, hb3Var).b();
            th3Var.u(j13Var2, 0, 1, false, false, 5, -9223372036854775807L, -1);
        }
        le2 le2Var4 = this.a;
        le2Var4.v();
        int i2 = up3.a;
        float fMax = Math.max(0.0f, Math.min(f2, f3));
        if (le2Var4.s != fMax) {
            le2Var4.s = fMax;
            le2Var4.m(r5, 2, Float.valueOf(le2Var4.h.f * fMax));
            le2Var4.f.F(fMax);
            Iterator it = le2Var4.e.iterator();
            while (it.hasNext()) {
                ((gj4) it.next()).F(fMax);
            }
        }
        le2 le2Var5 = this.a;
        Surface surfacePrepareSurface = prepareSurface();
        le2Var5.v();
        le2Var5.o(surfacePrepareSurface);
        int i3 = surfacePrepareSurface == null ? 0 : -1;
        le2Var5.l(i3, i3);
        this.a.p(this.b, r5);
        this.a.s(r5);
        if (j != 0) {
            le2 le2Var6 = this.a;
            le2Var6.b(le2Var6.e(), j);
        }
    }

    public final void release() {
        le2 le2Var = this.a;
        le2Var.v();
        d64 d64Var = le2Var.h;
        le2Var.v();
        d64Var.a(1, le2Var.d.A.l);
        le2Var.d.t(null);
        this.a.u();
        super.release();
    }

    public final void resume() {
        this.a.s(true);
    }

    public final void seekToMs(long j) {
        le2 le2Var = this.a;
        le2Var.b(le2Var.e(), j);
    }

    public final void setVolume(float f) {
        checkIfReleased();
        le2 le2Var = this.a;
        le2Var.v();
        int i = up3.a;
        float fMax = Math.max(0.0f, Math.min(f, 1.0f));
        if (le2Var.s == fMax) {
            return;
        }
        le2Var.s = fMax;
        le2Var.m(1, 2, Float.valueOf(le2Var.h.f * fMax));
        le2Var.f.F(fMax);
        Iterator it = le2Var.e.iterator();
        while (it.hasNext()) {
            ((gj4) it.next()).F(fMax);
        }
    }
}
