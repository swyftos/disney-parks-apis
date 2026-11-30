package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.b1;
import androidx.core.view.c1;
import androidx.core.view.d1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f1147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    c1 f1148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1149e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1146b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d1 f1150f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<b1> f1145a = new ArrayList<>();

    class a extends d1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1151a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1152b = 0;

        a() {
        }

        void a() {
            this.f1152b = 0;
            this.f1151a = false;
            h.this.b();
        }

        @Override // androidx.core.view.c1
        public void onAnimationEnd(View view) {
            int i6 = this.f1152b + 1;
            this.f1152b = i6;
            if (i6 == h.this.f1145a.size()) {
                c1 c1Var = h.this.f1148d;
                if (c1Var != null) {
                    c1Var.onAnimationEnd(null);
                }
                a();
            }
        }

        @Override // androidx.core.view.d1, androidx.core.view.c1
        public void onAnimationStart(View view) {
            if (this.f1151a) {
                return;
            }
            this.f1151a = true;
            c1 c1Var = h.this.f1148d;
            if (c1Var != null) {
                c1Var.onAnimationStart(null);
            }
        }
    }

    public void a() {
        if (this.f1149e) {
            Iterator<b1> it = this.f1145a.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
            this.f1149e = false;
        }
    }

    void b() {
        this.f1149e = false;
    }

    public h c(b1 b1Var) {
        if (!this.f1149e) {
            this.f1145a.add(b1Var);
        }
        return this;
    }

    public h d(b1 b1Var, b1 b1Var2) {
        this.f1145a.add(b1Var);
        b1Var2.i(b1Var.d());
        this.f1145a.add(b1Var2);
        return this;
    }

    public h e(long j6) {
        if (!this.f1149e) {
            this.f1146b = j6;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f1149e) {
            this.f1147c = interpolator;
        }
        return this;
    }

    public h g(c1 c1Var) {
        if (!this.f1149e) {
            this.f1148d = c1Var;
        }
        return this;
    }

    public void h() {
        if (this.f1149e) {
            return;
        }
        for (b1 b1Var : this.f1145a) {
            long j6 = this.f1146b;
            if (j6 >= 0) {
                b1Var.e(j6);
            }
            Interpolator interpolator = this.f1147c;
            if (interpolator != null) {
                b1Var.f(interpolator);
            }
            if (this.f1148d != null) {
                b1Var.g(this.f1150f);
            }
            b1Var.k();
        }
        this.f1149e = true;
    }
}
