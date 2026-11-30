package androidx.core.view.insets;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class c implements SystemBarStateMonitor.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<b> f7228a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SystemBarStateMonitor f7229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m4.e f7230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m4.e f7231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7233f;

    c(SystemBarStateMonitor systemBarStateMonitor, List<b> list) {
        m4.e eVar = m4.e.f18720e;
        this.f7230c = eVar;
        this.f7231d = eVar;
        f(list, false);
        f(list, true);
        systemBarStateMonitor.g(this);
        this.f7229b = systemBarStateMonitor;
    }

    private void f(List<b> list, boolean z5) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = list.get(i6);
            if (bVar.g() == z5) {
                Object objD = bVar.d();
                if (objD != null) {
                    throw new IllegalStateException(bVar + " (" + (i6 + 1) + "/" + size + ") is already controlled by " + objD + " but is still added to " + this);
                }
                bVar.h(this);
                this.f7228a.add(bVar);
            }
        }
    }

    private void j() {
        m4.e eVarA = m4.e.f18720e;
        for (int size = this.f7228a.size() - 1; size >= 0; size--) {
            eVarA = m4.e.a(eVarA, this.f7228a.get(size).b(this.f7230c, this.f7231d, eVarA));
        }
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void a() {
        int i6 = this.f7232e;
        boolean z5 = i6 > 0;
        int i7 = i6 - 1;
        this.f7232e = i7;
        if (z5 && i7 == 0) {
            j();
        }
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void b(m4.e eVar, m4.e eVar2) {
        this.f7230c = eVar;
        this.f7231d = eVar2;
        j();
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void c() {
        this.f7232e++;
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void d(int i6, m4.e eVar, RectF rectF) {
        m4.e eVar2 = this.f7231d;
        for (int size = this.f7228a.size() - 1; size >= 0; size--) {
            b bVar = this.f7228a.get(size);
            int iE = bVar.e();
            if ((iE & i6) != 0) {
                bVar.l(true);
                if (iE == 1) {
                    int i7 = eVar2.f18721a;
                    if (i7 > 0) {
                        bVar.k(eVar.f18721a / i7);
                    }
                    bVar.j(rectF.left);
                } else if (iE == 2) {
                    int i8 = eVar2.f18722b;
                    if (i8 > 0) {
                        bVar.k(eVar.f18722b / i8);
                    }
                    bVar.j(rectF.top);
                } else if (iE == 4) {
                    int i9 = eVar2.f18723c;
                    if (i9 > 0) {
                        bVar.k(eVar.f18723c / i9);
                    }
                    bVar.j(rectF.right);
                } else if (iE == 8) {
                    int i10 = eVar2.f18724d;
                    if (i10 > 0) {
                        bVar.k(eVar.f18724d / i10);
                    }
                    bVar.j(rectF.bottom);
                }
            }
        }
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void e(int i6) {
        for (int size = this.f7228a.size() - 1; size >= 0; size--) {
            this.f7228a.get(size).a(i6);
        }
    }

    void g() {
        if (this.f7233f) {
            return;
        }
        this.f7233f = true;
        this.f7229b.m(this);
        for (int size = this.f7228a.size() - 1; size >= 0; size--) {
            this.f7228a.get(size).h(null);
        }
        this.f7228a.clear();
    }

    b h(int i6) {
        return this.f7228a.get(i6);
    }

    int i() {
        return this.f7228a.size();
    }
}
