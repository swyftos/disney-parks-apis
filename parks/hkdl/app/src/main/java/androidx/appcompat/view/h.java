package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.a1;
import androidx.core.view.b1;
import androidx.core.view.c1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f1230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    b1 f1231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1232e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1229b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c1 f1233f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<a1> f1228a = new ArrayList<>();

    class a extends c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1234a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1235b = 0;

        a() {
        }

        void a() {
            this.f1235b = 0;
            this.f1234a = false;
            h.this.b();
        }

        @Override // androidx.core.view.b1
        public void onAnimationEnd(View view) {
            int i6 = this.f1235b + 1;
            this.f1235b = i6;
            if (i6 == h.this.f1228a.size()) {
                b1 b1Var = h.this.f1231d;
                if (b1Var != null) {
                    b1Var.onAnimationEnd(null);
                }
                a();
            }
        }

        @Override // androidx.core.view.c1, androidx.core.view.b1
        public void onAnimationStart(View view) {
            if (this.f1234a) {
                return;
            }
            this.f1234a = true;
            b1 b1Var = h.this.f1231d;
            if (b1Var != null) {
                b1Var.onAnimationStart(null);
            }
        }
    }

    public void a() {
        if (this.f1232e) {
            Iterator<a1> it = this.f1228a.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
            this.f1232e = false;
        }
    }

    void b() {
        this.f1232e = false;
    }

    public h c(a1 a1Var) {
        if (!this.f1232e) {
            this.f1228a.add(a1Var);
        }
        return this;
    }

    public h d(a1 a1Var, a1 a1Var2) {
        this.f1228a.add(a1Var);
        a1Var2.i(a1Var.d());
        this.f1228a.add(a1Var2);
        return this;
    }

    public h e(long j6) {
        if (!this.f1232e) {
            this.f1229b = j6;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f1232e) {
            this.f1230c = interpolator;
        }
        return this;
    }

    public h g(b1 b1Var) {
        if (!this.f1232e) {
            this.f1231d = b1Var;
        }
        return this;
    }

    public void h() {
        if (this.f1232e) {
            return;
        }
        for (a1 a1Var : this.f1228a) {
            long j6 = this.f1229b;
            if (j6 >= 0) {
                a1Var.e(j6);
            }
            Interpolator interpolator = this.f1230c;
            if (interpolator != null) {
                a1Var.f(interpolator);
            }
            if (this.f1231d != null) {
                a1Var.g(this.f1233f);
            }
            a1Var.k();
        }
        this.f1232e = true;
    }
}
