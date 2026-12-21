package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import p159m0.a0;
import p159m0.b0;
import p159m0.c0;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f15607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    b0 f15608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f15609e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15606b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c0 f15610f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<a0> f15605a = new ArrayList<>();

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
    class a extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f15611a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f15612b = 0;

        a() {
        }

        @Override // p159m0.b0
        public void b(View view) {
            int i10 = this.f15612b + 1;
            this.f15612b = i10;
            if (i10 == h.this.f15605a.size()) {
                b0 b0Var = h.this.f15608d;
                if (b0Var != null) {
                    b0Var.b(null);
                }
                d();
            }
        }

        @Override // p159m0.c0, p159m0.b0
        public void c(View view) {
            if (this.f15611a) {
                return;
            }
            this.f15611a = true;
            b0 b0Var = h.this.f15608d;
            if (b0Var != null) {
                b0Var.c(null);
            }
        }

        void d() {
            this.f15612b = 0;
            this.f15611a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f15609e) {
            Iterator<a0> it = this.f15605a.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
            this.f15609e = false;
        }
    }

    void b() {
        this.f15609e = false;
    }

    public h c(a0 a0Var) {
        if (!this.f15609e) {
            this.f15605a.add(a0Var);
        }
        return this;
    }

    public h d(a0 a0Var, a0 a0Var2) {
        this.f15605a.add(a0Var);
        a0Var2.k(a0Var.d());
        this.f15605a.add(a0Var2);
        return this;
    }

    public h e(long j10) {
        if (!this.f15609e) {
            this.f15606b = j10;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f15609e) {
            this.f15607c = interpolator;
        }
        return this;
    }

    public h g(b0 b0Var) {
        if (!this.f15609e) {
            this.f15608d = b0Var;
        }
        return this;
    }

    public void h() {
        if (this.f15609e) {
            return;
        }
        for (a0 a0Var : this.f15605a) {
            long j10 = this.f15606b;
            if (j10 >= 0) {
                a0Var.g(j10);
            }
            Interpolator interpolator = this.f15607c;
            if (interpolator != null) {
                a0Var.h(interpolator);
            }
            if (this.f15608d != null) {
                a0Var.i(this.f15610f);
            }
            a0Var.m();
        }
        this.f15609e = true;
    }
}
