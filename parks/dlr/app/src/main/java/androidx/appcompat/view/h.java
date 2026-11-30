package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.b1;
import androidx.core.view.c1;
import androidx.core.view.d1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f1150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    c1 f1151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1152e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1149b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d1 f1153f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<b1> f1148a = new ArrayList<>();

    class a extends d1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1154a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1155b = 0;

        a() {
        }

        void a() {
            this.f1155b = 0;
            this.f1154a = false;
            h.this.b();
        }

        @Override // androidx.core.view.c1
        public void onAnimationEnd(View view) {
            int i6 = this.f1155b + 1;
            this.f1155b = i6;
            if (i6 == h.this.f1148a.size()) {
                c1 c1Var = h.this.f1151d;
                if (c1Var != null) {
                    c1Var.onAnimationEnd(null);
                }
                a();
            }
        }

        @Override // androidx.core.view.d1, androidx.core.view.c1
        public void onAnimationStart(View view) {
            if (this.f1154a) {
                return;
            }
            this.f1154a = true;
            c1 c1Var = h.this.f1151d;
            if (c1Var != null) {
                c1Var.onAnimationStart(null);
            }
        }
    }

    public void a() {
        if (this.f1152e) {
            Iterator<b1> it = this.f1148a.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
            this.f1152e = false;
        }
    }

    void b() {
        this.f1152e = false;
    }

    public h c(b1 b1Var) {
        if (!this.f1152e) {
            this.f1148a.add(b1Var);
        }
        return this;
    }

    public h d(b1 b1Var, b1 b1Var2) {
        this.f1148a.add(b1Var);
        b1Var2.i(b1Var.d());
        this.f1148a.add(b1Var2);
        return this;
    }

    public h e(long j6) {
        if (!this.f1152e) {
            this.f1149b = j6;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f1152e) {
            this.f1150c = interpolator;
        }
        return this;
    }

    public h g(c1 c1Var) {
        if (!this.f1152e) {
            this.f1151d = c1Var;
        }
        return this;
    }

    public void h() {
        if (this.f1152e) {
            return;
        }
        for (b1 b1Var : this.f1148a) {
            long j6 = this.f1149b;
            if (j6 >= 0) {
                b1Var.e(j6);
            }
            Interpolator interpolator = this.f1150c;
            if (interpolator != null) {
                b1Var.f(interpolator);
            }
            if (this.f1151d != null) {
                b1Var.g(this.f1153f);
            }
            b1Var.k();
        }
        this.f1152e = true;
    }
}
