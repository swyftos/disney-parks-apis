package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class c0 {
    private static final AtomicInteger m = new AtomicInteger();
    private final v a;
    private final b0.b b;
    private boolean c;
    private boolean d;
    private boolean e = true;
    private int f;
    private int g;
    private int h;
    private int i;
    private Drawable j;
    private Drawable k;
    private Object l;

    c0(v vVar, Uri uri, int i) {
        if (vVar.n) {
            throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
        }
        this.a = vVar;
        this.b = new b0.b(uri, i, vVar.k);
    }

    private b0 c(long j) {
        int andIncrement = m.getAndIncrement();
        b0 b0VarA = this.b.a();
        b0VarA.a = andIncrement;
        b0VarA.b = j;
        boolean z = this.a.m;
        if (z) {
            k0.u("Main", "created", b0VarA.g(), b0VarA.toString());
        }
        b0 b0VarQ = this.a.q(b0VarA);
        if (b0VarQ != b0VarA) {
            b0VarQ.a = andIncrement;
            b0VarQ.b = j;
            if (z) {
                k0.u("Main", "changed", b0VarQ.d(), "into " + b0VarQ);
            }
        }
        return b0VarQ;
    }

    private Drawable i() {
        int i = this.f;
        return i != 0 ? this.a.d.getDrawable(i) : this.j;
    }

    public c0 a(int i) {
        this.b.b(i);
        return this;
    }

    c0 b() {
        this.l = null;
        return this;
    }

    public c0 d(int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Error image resource invalid.");
        }
        if (this.k != null) {
            throw new IllegalStateException("Error image already set.");
        }
        this.g = i;
        return this;
    }

    public c0 e(Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("Error image may not be null.");
        }
        if (this.g != 0) {
            throw new IllegalStateException("Error image already set.");
        }
        this.k = drawable;
        return this;
    }

    public void f(e eVar) {
        long jNanoTime = System.nanoTime();
        if (this.d) {
            throw new IllegalStateException("Fit cannot be used with fetch.");
        }
        if (this.b.c()) {
            if (!this.b.d()) {
                this.b.g(v.f.LOW);
            }
            b0 b0VarC = c(jNanoTime);
            String strH = k0.h(b0VarC, new StringBuilder());
            if (!r.shouldReadFromMemoryCache(this.h) || this.a.m(strH) == null) {
                this.a.p(new k(this.a, b0VarC, this.h, this.i, this.l, strH, eVar));
                return;
            }
            if (this.a.m) {
                k0.u("Main", "completed", b0VarC.g(), "from " + v.e.MEMORY);
            }
            if (eVar != null) {
                eVar.onSuccess();
            }
        }
    }

    public c0 g() {
        this.d = true;
        return this;
    }

    public Bitmap h() throws IOException {
        long jNanoTime = System.nanoTime();
        k0.d();
        if (this.d) {
            throw new IllegalStateException("Fit cannot be used with get.");
        }
        if (!this.b.c()) {
            return null;
        }
        b0 b0VarC = c(jNanoTime);
        m mVar = new m(this.a, b0VarC, this.h, this.i, this.l, k0.h(b0VarC, new StringBuilder()));
        v vVar = this.a;
        return c.g(vVar, vVar.e, vVar.f, vVar.g, mVar).t();
    }

    public void j(ImageView imageView) {
        k(imageView, null);
    }

    public void k(ImageView imageView, e eVar) {
        Bitmap bitmapM;
        long jNanoTime = System.nanoTime();
        k0.c();
        if (imageView == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (!this.b.c()) {
            this.a.b(imageView);
            if (this.e) {
                z.d(imageView, i());
                return;
            }
            return;
        }
        if (this.d) {
            if (this.b.e()) {
                throw new IllegalStateException("Fit cannot be used with resize.");
            }
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            if (width == 0 || height == 0) {
                if (this.e) {
                    z.d(imageView, i());
                }
                this.a.e(imageView, new h(this, imageView, eVar));
                return;
            }
            this.b.h(width, height);
        }
        b0 b0VarC = c(jNanoTime);
        String strG = k0.g(b0VarC);
        if (!r.shouldReadFromMemoryCache(this.h) || (bitmapM = this.a.m(strG)) == null) {
            if (this.e) {
                z.d(imageView, i());
            }
            this.a.g(new n(this.a, imageView, b0VarC, this.h, this.i, this.g, this.k, strG, this.l, eVar, this.c));
            return;
        }
        this.a.b(imageView);
        v vVar = this.a;
        Context context = vVar.d;
        v.e eVar2 = v.e.MEMORY;
        z.c(imageView, context, bitmapM, eVar2, this.c, vVar.l);
        if (this.a.m) {
            k0.u("Main", "completed", b0VarC.g(), "from " + eVar2);
        }
        if (eVar != null) {
            eVar.onSuccess();
        }
    }

    public void l(h0 h0Var) {
        Bitmap bitmapM;
        long jNanoTime = System.nanoTime();
        k0.c();
        if (h0Var == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (this.d) {
            throw new IllegalStateException("Fit cannot be used with a Target.");
        }
        if (!this.b.c()) {
            this.a.c(h0Var);
            h0Var.onPrepareLoad(this.e ? i() : null);
            return;
        }
        b0 b0VarC = c(jNanoTime);
        String strG = k0.g(b0VarC);
        if (!r.shouldReadFromMemoryCache(this.h) || (bitmapM = this.a.m(strG)) == null) {
            h0Var.onPrepareLoad(this.e ? i() : null);
            this.a.g(new i0(this.a, h0Var, b0VarC, this.h, this.i, this.k, strG, this.l, this.g));
        } else {
            this.a.c(h0Var);
            h0Var.onBitmapLoaded(bitmapM, v.e.MEMORY);
        }
    }

    public c0 m(r rVar, r... rVarArr) {
        if (rVar == null) {
            throw new IllegalArgumentException("Memory policy cannot be null.");
        }
        this.h = rVar.index | this.h;
        if (rVarArr == null) {
            throw new IllegalArgumentException("Memory policy cannot be null.");
        }
        if (rVarArr.length > 0) {
            for (r rVar2 : rVarArr) {
                if (rVar2 == null) {
                    throw new IllegalArgumentException("Memory policy cannot be null.");
                }
                this.h = rVar2.index | this.h;
            }
        }
        return this;
    }

    public c0 n() {
        this.c = true;
        return this;
    }

    public c0 o() {
        if (this.f != 0) {
            throw new IllegalStateException("Placeholder resource already set.");
        }
        if (this.j != null) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.e = false;
        return this;
    }

    public c0 p() {
        this.b.f();
        return this;
    }

    public c0 q(int i) {
        if (!this.e) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        }
        if (i == 0) {
            throw new IllegalArgumentException("Placeholder image resource invalid.");
        }
        if (this.j != null) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.f = i;
        return this;
    }

    public c0 r(Drawable drawable) {
        if (!this.e) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        }
        if (this.f != 0) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.j = drawable;
        return this;
    }

    public c0 s(int i, int i2) {
        this.b.h(i, i2);
        return this;
    }

    public c0 t(String str) {
        this.b.i(str);
        return this;
    }

    public c0 u(j0 j0Var) {
        this.b.j(j0Var);
        return this;
    }

    c0 v() {
        this.d = false;
        return this;
    }
}
