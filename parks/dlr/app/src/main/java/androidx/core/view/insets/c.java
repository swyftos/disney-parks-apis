package androidx.core.view.insets;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class c implements SystemBarStateMonitor.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<b> f7411a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SystemBarStateMonitor f7412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m4.e f7413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m4.e f7414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7416f;

    c(SystemBarStateMonitor systemBarStateMonitor, List<b> list) {
        m4.e eVar = m4.e.f19366e;
        this.f7413c = eVar;
        this.f7414d = eVar;
        f(list, false);
        f(list, true);
        systemBarStateMonitor.g(this);
        this.f7412b = systemBarStateMonitor;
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
                this.f7411a.add(bVar);
            }
        }
    }

    private void j() {
        m4.e eVarA = m4.e.f19366e;
        for (int size = this.f7411a.size() - 1; size >= 0; size--) {
            eVarA = m4.e.a(eVarA, this.f7411a.get(size).b(this.f7413c, this.f7414d, eVarA));
        }
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void a() {
        int i6 = this.f7415e;
        boolean z5 = i6 > 0;
        int i7 = i6 - 1;
        this.f7415e = i7;
        if (z5 && i7 == 0) {
            j();
        }
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void b(m4.e eVar, m4.e eVar2) {
        this.f7413c = eVar;
        this.f7414d = eVar2;
        j();
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void c() {
        this.f7415e++;
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void d(int i6, m4.e eVar, RectF rectF) {
        m4.e eVar2 = this.f7414d;
        for (int size = this.f7411a.size() - 1; size >= 0; size--) {
            b bVar = this.f7411a.get(size);
            int iE = bVar.e();
            if ((iE & i6) != 0) {
                bVar.l(true);
                if (iE == 1) {
                    int i7 = eVar2.f19367a;
                    if (i7 > 0) {
                        bVar.k(eVar.f19367a / i7);
                    }
                    bVar.j(rectF.left);
                } else if (iE == 2) {
                    int i8 = eVar2.f19368b;
                    if (i8 > 0) {
                        bVar.k(eVar.f19368b / i8);
                    }
                    bVar.j(rectF.top);
                } else if (iE == 4) {
                    int i9 = eVar2.f19369c;
                    if (i9 > 0) {
                        bVar.k(eVar.f19369c / i9);
                    }
                    bVar.j(rectF.right);
                } else if (iE == 8) {
                    int i10 = eVar2.f19370d;
                    if (i10 > 0) {
                        bVar.k(eVar.f19370d / i10);
                    }
                    bVar.j(rectF.bottom);
                }
            }
        }
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void e(int i6) {
        for (int size = this.f7411a.size() - 1; size >= 0; size--) {
            this.f7411a.get(size).a(i6);
        }
    }

    void g() {
        if (this.f7416f) {
            return;
        }
        this.f7416f = true;
        this.f7412b.m(this);
        for (int size = this.f7411a.size() - 1; size >= 0; size--) {
            this.f7411a.get(size).h(null);
        }
        this.f7411a.clear();
    }

    b h(int i6) {
        return this.f7411a.get(i6);
    }

    int i() {
        return this.f7411a.size();
    }
}
