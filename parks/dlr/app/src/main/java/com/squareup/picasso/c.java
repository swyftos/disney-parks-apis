package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.net.NetworkInfo;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.snap.camerakit.internal.n36;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import okio.BufferedSource;
import okio.q0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class c implements Runnable {
    private static final Object t = new Object();
    private static final ThreadLocal<StringBuilder> u = new a();
    private static final AtomicInteger v = new AtomicInteger();
    private static final d0 w = new b();
    final int a = v.incrementAndGet();
    final v b;
    final i c;
    final com.squareup.picasso.d d;
    final f0 e;
    final String f;
    final b0 g;
    final int h;
    int i;
    final d0 j;
    com.squareup.picasso.a k;
    List<com.squareup.picasso.a> l;
    Bitmap m;
    Future<?> n;
    v.e o;
    Exception p;
    int q;
    int r;
    v.f s;

    static class a extends ThreadLocal<StringBuilder> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    }

    static class b extends d0 {
        b() {
        }

        @Override // com.squareup.picasso.d0
        public boolean canHandleRequest(b0 b0Var) {
            return true;
        }

        @Override // com.squareup.picasso.d0
        public d0.a load(b0 b0Var, int i) throws IOException {
            throw new IllegalStateException("Unrecognized type of request: " + b0Var);
        }
    }

    /* JADX INFO: renamed from: com.squareup.picasso.c$c, reason: collision with other inner class name */
    static class RunnableC0006c implements Runnable {
        final /* synthetic */ j0 a;
        final /* synthetic */ RuntimeException b;

        RunnableC0006c(j0 j0Var, RuntimeException runtimeException) {
            this.a = j0Var;
            this.b = runtimeException;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new RuntimeException("Transformation " + this.a.key() + " crashed with exception.", this.b);
        }
    }

    static class d implements Runnable {
        final /* synthetic */ StringBuilder a;

        d(StringBuilder sb) {
            this.a = sb;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new NullPointerException(this.a.toString());
        }
    }

    static class e implements Runnable {
        final /* synthetic */ j0 a;

        e(j0 j0Var) {
            this.a = j0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new IllegalStateException("Transformation " + this.a.key() + " returned input Bitmap but recycled it.");
        }
    }

    static class f implements Runnable {
        final /* synthetic */ j0 a;

        f(j0 j0Var) {
            this.a = j0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new IllegalStateException("Transformation " + this.a.key() + " mutated input Bitmap but failed to recycle the original.");
        }
    }

    c(v vVar, i iVar, com.squareup.picasso.d dVar, f0 f0Var, com.squareup.picasso.a aVar, d0 d0Var) {
        this.b = vVar;
        this.c = iVar;
        this.d = dVar;
        this.e = f0Var;
        this.k = aVar;
        this.f = aVar.d();
        this.g = aVar.i();
        this.s = aVar.h();
        this.h = aVar.e();
        this.i = aVar.f();
        this.j = d0Var;
        this.r = d0Var.getRetryCount();
    }

    static Bitmap a(List<j0> list, Bitmap bitmap) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            j0 j0Var = list.get(i);
            try {
                Bitmap bitmapTransform = j0Var.transform(bitmap);
                if (bitmapTransform == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Transformation ");
                    sb.append(j0Var.key());
                    sb.append(" returned null after ");
                    sb.append(i);
                    sb.append(" previous transformation(s).\n\nTransformation list:\n");
                    Iterator<j0> it = list.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next().key());
                        sb.append('\n');
                    }
                    v.o.post(new d(sb));
                    return null;
                }
                if (bitmapTransform == bitmap && bitmap.isRecycled()) {
                    v.o.post(new e(j0Var));
                    return null;
                }
                if (bitmapTransform != bitmap && !bitmap.isRecycled()) {
                    v.o.post(new f(j0Var));
                    return null;
                }
                i++;
                bitmap = bitmapTransform;
            } catch (RuntimeException e2) {
                v.o.post(new RunnableC0006c(j0Var, e2));
                return null;
            }
        }
        return bitmap;
    }

    private v.f d() {
        v.f fVarH = v.f.LOW;
        List<com.squareup.picasso.a> list = this.l;
        boolean z = (list == null || list.isEmpty()) ? false : true;
        com.squareup.picasso.a aVar = this.k;
        if (aVar == null && !z) {
            return fVarH;
        }
        if (aVar != null) {
            fVarH = aVar.h();
        }
        if (z) {
            int size = this.l.size();
            for (int i = 0; i < size; i++) {
                v.f fVarH2 = this.l.get(i).h();
                if (fVarH2.ordinal() > fVarH.ordinal()) {
                    fVarH = fVarH2;
                }
            }
        }
        return fVarH;
    }

    static Bitmap e(q0 q0Var, b0 b0Var) throws IOException {
        BufferedSource bufferedSourceC = okio.a0.c(q0Var);
        boolean zS = k0.s(bufferedSourceC);
        boolean z = b0Var.r;
        BitmapFactory.Options optionsCreateBitmapOptions = d0.createBitmapOptions(b0Var);
        boolean zRequiresInSampleSize = d0.requiresInSampleSize(optionsCreateBitmapOptions);
        if (zS) {
            byte[] bArrR = bufferedSourceC.R();
            if (zRequiresInSampleSize) {
                BitmapFactoryInstrumentation.decodeByteArray(bArrR, 0, bArrR.length, optionsCreateBitmapOptions);
                d0.calculateInSampleSize(b0Var.h, b0Var.i, optionsCreateBitmapOptions, b0Var);
            }
            return BitmapFactoryInstrumentation.decodeByteArray(bArrR, 0, bArrR.length, optionsCreateBitmapOptions);
        }
        InputStream inputStreamE2 = bufferedSourceC.e2();
        if (zRequiresInSampleSize) {
            p pVar = new p(inputStreamE2);
            pVar.a(false);
            long jC = pVar.c(1024);
            BitmapFactoryInstrumentation.decodeStream(pVar, (Rect) null, optionsCreateBitmapOptions);
            d0.calculateInSampleSize(b0Var.h, b0Var.i, optionsCreateBitmapOptions, b0Var);
            pVar.b(jC);
            pVar.a(true);
            inputStreamE2 = pVar;
        }
        Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamE2, (Rect) null, optionsCreateBitmapOptions);
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        throw new IOException("Failed to decode stream.");
    }

    static c g(v vVar, i iVar, com.squareup.picasso.d dVar, f0 f0Var, com.squareup.picasso.a aVar) {
        b0 b0VarI = aVar.i();
        List<d0> listI = vVar.i();
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            d0 d0Var = listI.get(i);
            if (d0Var.canHandleRequest(b0VarI)) {
                return new c(vVar, iVar, dVar, f0Var, aVar, d0Var);
            }
        }
        return new c(vVar, iVar, dVar, f0Var, aVar, w);
    }

    static int l(int i) {
        switch (i) {
            case 3:
            case 4:
                return n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return n36.BITMOJI_APP_KEYBOARD_MAIN_VC_DID_APPEAR_COLD_FIELD_NUMBER;
            default:
                return 0;
        }
    }

    static int m(int i) {
        return (i == 2 || i == 7 || i == 4 || i == 5) ? -1 : 1;
    }

    private static boolean v(boolean z, int i, int i2, int i3, int i4) {
        if (!z) {
            return true;
        }
        if (i3 == 0 || i <= i3) {
            return i4 != 0 && i2 > i4;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0210  */
    /* JADX WARN: Code duplicated, block: B:98:0x0276  */
    static Bitmap y(b0 b0Var, Bitmap bitmap, int i) {
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        int i6;
        int i7;
        float f10;
        float f11;
        float f12;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Bitmap bitmapCreateBitmap;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean z2 = b0Var.m;
        Matrix matrix = new Matrix();
        if (b0Var.e() || i != 0) {
            int iFloor = b0Var.h;
            int iFloor2 = b0Var.i;
            float f13 = b0Var.n;
            if (f13 != 0.0f) {
                double d2 = f13;
                double dCos = Math.cos(Math.toRadians(d2));
                double dSin = Math.sin(Math.toRadians(d2));
                if (b0Var.q) {
                    matrix.setRotate(f13, b0Var.o, b0Var.p);
                    float f14 = b0Var.o;
                    double d3 = 1.0d - dCos;
                    float f15 = b0Var.p;
                    double d4 = (((double) f14) * d3) + (((double) f15) * dSin);
                    double d5 = (((double) f15) * d3) - (((double) f14) * dSin);
                    int i15 = b0Var.h;
                    double d6 = (((double) i15) * dCos) + d4;
                    double d7 = (((double) i15) * dSin) + d5;
                    int i16 = b0Var.i;
                    double d8 = ((((double) i15) * dCos) + d4) - (((double) i16) * dSin);
                    i2 = width;
                    double d9 = (((double) i15) * dSin) + d5 + (((double) i16) * dCos);
                    i3 = height;
                    double d10 = d4 - (((double) i16) * dSin);
                    double d11 = (((double) i16) * dCos) + d5;
                    double dMax = Math.max(d10, Math.max(d8, Math.max(d4, d6)));
                    double dMin = Math.min(d10, Math.min(d8, Math.min(d4, d6)));
                    double dMax2 = Math.max(d11, Math.max(d9, Math.max(d5, d7)));
                    double dMin2 = Math.min(d11, Math.min(d9, Math.min(d5, d7)));
                    int iFloor3 = (int) Math.floor(dMax - dMin);
                    iFloor2 = (int) Math.floor(dMax2 - dMin2);
                    iFloor = iFloor3;
                    z = z2;
                } else {
                    i2 = width;
                    i3 = height;
                    matrix.setRotate(f13);
                    int i17 = b0Var.h;
                    double d12 = ((double) i17) * dCos;
                    double d13 = ((double) i17) * dSin;
                    int i18 = b0Var.i;
                    double d14 = (((double) i17) * dCos) - (((double) i18) * dSin);
                    double d15 = (((double) i17) * dSin) + (((double) i18) * dCos);
                    double d16 = -(((double) i18) * dSin);
                    double d17 = ((double) i18) * dCos;
                    z = z2;
                    double dMax3 = Math.max(d16, Math.max(d14, Math.max(0.0d, d12)));
                    double dMin3 = Math.min(d16, Math.min(d14, Math.min(0.0d, d12)));
                    double dMax4 = Math.max(d17, Math.max(d15, Math.max(0.0d, d13)));
                    double dMin4 = Math.min(d17, Math.min(d15, Math.min(0.0d, d13)));
                    iFloor = (int) Math.floor(dMax3 - dMin3);
                    iFloor2 = (int) Math.floor(dMax4 - dMin4);
                }
            } else {
                i2 = width;
                i3 = height;
                z = z2;
            }
            if (i != 0) {
                int iL = l(i);
                int iM = m(i);
                if (iL != 0) {
                    matrix.preRotate(iL);
                    if (iL == 90 || iL == 270) {
                        matrix = matrix;
                        matrix = matrix;
                        int i19 = iFloor2;
                        iFloor2 = iFloor;
                        iFloor = i19;
                    }
                } else {
                    matrix = matrix;
                }
                matrix = matrix;
                if (iM != 1) {
                    matrix.postScale(iM, 1.0f);
                }
            } else {
                matrix = matrix;
            }
            if (b0Var.j) {
                if (iFloor != 0) {
                    i6 = i2;
                    f10 = iFloor / i6;
                    i7 = i3;
                } else {
                    i6 = i2;
                    i7 = i3;
                    f10 = iFloor2 / i7;
                }
                if (iFloor2 != 0) {
                    f11 = iFloor2;
                    f12 = i7;
                } else {
                    f11 = iFloor;
                    f12 = i6;
                }
                float f16 = f11 / f12;
                if (f10 > f16) {
                    int iCeil = (int) Math.ceil(i7 * (f16 / f10));
                    int i20 = b0Var.k;
                    if ((i20 & 48) == 48) {
                        i9 = 0;
                    } else {
                        i9 = (i20 & 80) == 80 ? i7 - iCeil : (i7 - iCeil) / 2;
                    }
                    i8 = iCeil;
                    f16 = iFloor2 / iCeil;
                } else {
                    if (f10 < f16) {
                        int iCeil2 = (int) Math.ceil(i6 * (f10 / f16));
                        int i21 = b0Var.k;
                        if ((i21 & 3) == 3) {
                            i10 = 0;
                        } else {
                            i10 = (i21 & 5) == 5 ? i6 - iCeil2 : (i6 - iCeil2) / 2;
                        }
                        i11 = i10;
                        i6 = iCeil2;
                        i8 = i7;
                        f10 = iFloor / iCeil2;
                        z = z;
                        i9 = 0;
                    } else {
                        f10 = f16;
                        i8 = i7;
                        i9 = 0;
                    }
                    if (v(z, i6, i7, iFloor, iFloor2)) {
                        matrix.preScale(f10, f16);
                    }
                    i12 = i9;
                    i13 = i11;
                    i4 = i6;
                    i14 = i8;
                }
                i11 = 0;
                if (v(z, i6, i7, iFloor, iFloor2)) {
                    matrix.preScale(f10, f16);
                }
                i12 = i9;
                i13 = i11;
                i4 = i6;
                i14 = i8;
            } else {
                boolean z3 = z;
                i4 = i2;
                i5 = i3;
                if (b0Var.l) {
                    if (iFloor != 0) {
                        f6 = iFloor;
                        f7 = i4;
                    } else {
                        f6 = iFloor2;
                        f7 = i5;
                    }
                    float f17 = f6 / f7;
                    if (iFloor2 != 0) {
                        f8 = iFloor2;
                        f9 = i5;
                    } else {
                        f8 = iFloor;
                        f9 = i4;
                    }
                    float f18 = f8 / f9;
                    if (f17 >= f18) {
                        f17 = f18;
                    }
                    if (v(z3, i4, i5, iFloor, iFloor2)) {
                        matrix.preScale(f17, f17);
                    }
                } else if ((iFloor != 0 || iFloor2 != 0) && (iFloor != i4 || iFloor2 != i5)) {
                    if (iFloor != 0) {
                        f2 = iFloor;
                        f3 = i4;
                    } else {
                        f2 = iFloor2;
                        f3 = i5;
                    }
                    float f19 = f2 / f3;
                    if (iFloor2 != 0) {
                        f4 = iFloor2;
                        f5 = i5;
                    } else {
                        f4 = iFloor;
                        f5 = i4;
                    }
                    float f20 = f4 / f5;
                    if (v(z3, i4, i5, iFloor, iFloor2)) {
                        matrix.preScale(f19, f20);
                    }
                }
            }
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i13, i12, i4, i14, matrix, true);
            if (bitmapCreateBitmap != bitmap) {
                return bitmap;
            }
            bitmap.recycle();
            return bitmapCreateBitmap;
        }
        i4 = width;
        i5 = height;
        i14 = i5;
        i13 = 0;
        i12 = 0;
        bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i13, i12, i4, i14, matrix, true);
        if (bitmapCreateBitmap != bitmap) {
            return bitmap;
        }
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    static void z(b0 b0Var) {
        String strA = b0Var.a();
        StringBuilder sb = u.get();
        sb.ensureCapacity(strA.length() + 8);
        sb.replace(8, sb.length(), strA);
        Thread.currentThread().setName(sb.toString());
    }

    void b(com.squareup.picasso.a aVar) {
        boolean z = this.b.m;
        b0 b0Var = aVar.b;
        if (this.k == null) {
            this.k = aVar;
            if (z) {
                List<com.squareup.picasso.a> list = this.l;
                if (list == null || list.isEmpty()) {
                    k0.u("Hunter", "joined", b0Var.d(), "to empty hunter");
                    return;
                } else {
                    k0.u("Hunter", "joined", b0Var.d(), k0.l(this, "to "));
                    return;
                }
            }
            return;
        }
        if (this.l == null) {
            this.l = new ArrayList(3);
        }
        this.l.add(aVar);
        if (z) {
            k0.u("Hunter", "joined", b0Var.d(), k0.l(this, "to "));
        }
        v.f fVarH = aVar.h();
        if (fVarH.ordinal() > this.s.ordinal()) {
            this.s = fVarH;
        }
    }

    boolean c() {
        List<com.squareup.picasso.a> list;
        Future<?> future;
        return this.k == null && ((list = this.l) == null || list.isEmpty()) && (future = this.n) != null && future.cancel(false);
    }

    void f(com.squareup.picasso.a aVar) {
        boolean zRemove;
        if (this.k == aVar) {
            this.k = null;
            zRemove = true;
        } else {
            List<com.squareup.picasso.a> list = this.l;
            zRemove = list != null ? list.remove(aVar) : false;
        }
        if (zRemove && aVar.h() == this.s) {
            this.s = d();
        }
        if (this.b.m) {
            k0.u("Hunter", "removed", aVar.b.d(), k0.l(this, "from "));
        }
    }

    com.squareup.picasso.a h() {
        return this.k;
    }

    List<com.squareup.picasso.a> i() {
        return this.l;
    }

    b0 j() {
        return this.g;
    }

    Exception k() {
        return this.p;
    }

    String n() {
        return this.f;
    }

    v.e o() {
        return this.o;
    }

    int p() {
        return this.h;
    }

    v q() {
        return this.b;
    }

    v.f r() {
        return this.s;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            z(this.g);
            if (this.b.m) {
                k0.t("Hunter", "executing", k0.k(this));
            }
            Bitmap bitmapT = t();
            this.m = bitmapT;
            if (bitmapT == null) {
                this.c.e(this);
            } else {
                this.c.d(this);
            }
        } catch (IOException e2) {
            this.p = e2;
            this.c.g(this);
        } catch (t.b e3) {
            if (!s.isOfflineOnly(e3.b) || e3.a != 504) {
                this.p = e3;
            }
            this.c.e(this);
        } catch (Exception e4) {
            this.p = e4;
            this.c.e(this);
        } catch (OutOfMemoryError e5) {
            StringWriter stringWriter = new StringWriter();
            this.e.a().a(new PrintWriter(stringWriter));
            this.p = new RuntimeException(stringWriter.toString(), e5);
            this.c.e(this);
        } finally {
            Thread.currentThread().setName("Picasso-Idle");
        }
    }

    Bitmap s() {
        return this.m;
    }

    Bitmap t() throws IOException {
        Bitmap bitmapY;
        if (r.shouldReadFromMemoryCache(this.h)) {
            bitmapY = this.d.get(this.f);
            if (bitmapY != null) {
                this.e.d();
                this.o = v.e.MEMORY;
                if (this.b.m) {
                    k0.u("Hunter", "decoded", this.g.d(), "from cache");
                }
                return bitmapY;
            }
        } else {
            bitmapY = null;
        }
        int i = this.r == 0 ? s.OFFLINE.index : this.i;
        this.i = i;
        d0.a aVarLoad = this.j.load(this.g, i);
        if (aVarLoad != null) {
            this.o = aVarLoad.c();
            this.q = aVarLoad.b();
            bitmapY = aVarLoad.a();
            if (bitmapY == null) {
                q0 q0VarD = aVarLoad.d();
                try {
                    Bitmap bitmapE = e(q0VarD, this.g);
                    try {
                        q0VarD.close();
                    } catch (IOException unused) {
                    }
                    bitmapY = bitmapE;
                } catch (Throwable th) {
                    try {
                        q0VarD.close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            }
        }
        if (bitmapY != null) {
            if (this.b.m) {
                k0.t("Hunter", "decoded", this.g.d());
            }
            this.e.b(bitmapY);
            if (this.g.f() || this.q != 0) {
                synchronized (t) {
                    try {
                        if (this.g.e() || this.q != 0) {
                            bitmapY = y(this.g, bitmapY, this.q);
                            if (this.b.m) {
                                k0.t("Hunter", "transformed", this.g.d());
                            }
                        }
                        if (this.g.b()) {
                            bitmapY = a(this.g.g, bitmapY);
                            if (this.b.m) {
                                k0.u("Hunter", "transformed", this.g.d(), "from custom transformations");
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (bitmapY != null) {
                    this.e.c(bitmapY);
                }
            }
        }
        return bitmapY;
    }

    boolean u() {
        Future<?> future = this.n;
        return future != null && future.isCancelled();
    }

    boolean w(boolean z, NetworkInfo networkInfo) {
        int i = this.r;
        if (i <= 0) {
            return false;
        }
        this.r = i - 1;
        return this.j.shouldRetry(z, networkInfo);
    }

    boolean x() {
        return this.j.supportsReplay();
    }
}
