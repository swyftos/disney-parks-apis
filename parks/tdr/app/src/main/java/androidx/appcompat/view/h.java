package androidx.appcompat.view;

import Ta.a0;
import Ta.b0;
import Ta.c0;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f6255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    b0 f6256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6257e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f6254b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c0 f6258f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<a0> f6253a = new ArrayList<>();

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
    class a extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6259a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6260b = 0;

        a() {
        }

        @Override // Ta.b0
        public void b(View view) {
            int i5 = this.f6260b + 1;
            this.f6260b = i5;
            if (i5 == h.this.f6253a.size()) {
                b0 b0Var = h.this.f6256d;
                if (b0Var != null) {
                    b0Var.b(null);
                }
                d();
            }
        }

        @Override // Ta.c0, Ta.b0
        public void c(View view) {
            if (this.f6259a) {
                return;
            }
            this.f6259a = true;
            b0 b0Var = h.this.f6256d;
            if (b0Var != null) {
                b0Var.c(null);
            }
        }

        void d() {
            this.f6260b = 0;
            this.f6259a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f6257e) {
            Iterator<a0> it = this.f6253a.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
            this.f6257e = false;
        }
    }

    void b() {
        this.f6257e = false;
    }

    public h c(a0 a0Var) {
        if (!this.f6257e) {
            this.f6253a.add(a0Var);
        }
        return this;
    }

    public h d(a0 a0Var, a0 a0Var2) {
        this.f6253a.add(a0Var);
        a0Var2.k(a0Var.d());
        this.f6253a.add(a0Var2);
        return this;
    }

    public h e(long j5) {
        if (!this.f6257e) {
            this.f6254b = j5;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f6257e) {
            this.f6255c = interpolator;
        }
        return this;
    }

    public h g(b0 b0Var) {
        if (!this.f6257e) {
            this.f6256d = b0Var;
        }
        return this;
    }

    public void h() {
        if (this.f6257e) {
            return;
        }
        for (a0 a0Var : this.f6253a) {
            long j5 = this.f6254b;
            if (j5 >= 0) {
                a0Var.g(j5);
            }
            Interpolator interpolator = this.f6255c;
            if (interpolator != null) {
                a0Var.h(interpolator);
            }
            if (this.f6256d != null) {
                a0Var.i(this.f6258f);
            }
            a0Var.m();
        }
        this.f6257e = true;
    }
}
