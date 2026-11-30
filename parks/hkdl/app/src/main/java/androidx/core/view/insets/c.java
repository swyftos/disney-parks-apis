package androidx.core.view.insets;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class c implements SystemBarStateMonitor.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<b> f7525a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SystemBarStateMonitor f7526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i4.e f7527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i4.e f7528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7530f;

    c(SystemBarStateMonitor systemBarStateMonitor, List<b> list) {
        i4.e eVar = i4.e.f17352e;
        this.f7527c = eVar;
        this.f7528d = eVar;
        d(list, false);
        d(list, true);
        systemBarStateMonitor.g(this);
        this.f7526b = systemBarStateMonitor;
    }

    private void d(List<b> list, boolean z6) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = list.get(i6);
            if (bVar.g() == z6) {
                Object objD = bVar.d();
                if (objD != null) {
                    throw new IllegalStateException(bVar + " (" + (i6 + 1) + "/" + size + ") is already controlled by " + objD + " but is still added to " + this);
                }
                bVar.h(this);
                this.f7525a.add(bVar);
            }
        }
    }

    private void h() {
        i4.e eVarA = i4.e.f17352e;
        for (int size = this.f7525a.size() - 1; size >= 0; size--) {
            eVarA = i4.e.a(eVarA, this.f7525a.get(size).b(this.f7527c, this.f7528d, eVarA));
        }
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void a(i4.e eVar, i4.e eVar2) {
        this.f7527c = eVar;
        this.f7528d = eVar2;
        h();
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void b(int i6, i4.e eVar, RectF rectF) {
        i4.e eVar2 = this.f7528d;
        for (int size = this.f7525a.size() - 1; size >= 0; size--) {
            b bVar = this.f7525a.get(size);
            int iE = bVar.e();
            if ((iE & i6) != 0) {
                bVar.l(true);
                if (iE == 1) {
                    int i7 = eVar2.f17353a;
                    if (i7 > 0) {
                        bVar.k(eVar.f17353a / i7);
                    }
                    bVar.j(rectF.left);
                } else if (iE == 2) {
                    int i8 = eVar2.f17354b;
                    if (i8 > 0) {
                        bVar.k(eVar.f17354b / i8);
                    }
                    bVar.j(rectF.top);
                } else if (iE == 4) {
                    int i9 = eVar2.f17355c;
                    if (i9 > 0) {
                        bVar.k(eVar.f17355c / i9);
                    }
                    bVar.j(rectF.right);
                } else if (iE == 8) {
                    int i10 = eVar2.f17356d;
                    if (i10 > 0) {
                        bVar.k(eVar.f17356d / i10);
                    }
                    bVar.j(rectF.bottom);
                }
            }
        }
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void c(int i6) {
        for (int size = this.f7525a.size() - 1; size >= 0; size--) {
            this.f7525a.get(size).a(i6);
        }
    }

    void e() {
        if (this.f7530f) {
            return;
        }
        this.f7530f = true;
        this.f7526b.m(this);
        for (int size = this.f7525a.size() - 1; size >= 0; size--) {
            this.f7525a.get(size).h(null);
        }
        this.f7525a.clear();
    }

    b f(int i6) {
        return this.f7525a.get(i6);
    }

    int g() {
        return this.f7525a.size();
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void onAnimationEnd() {
        int i6 = this.f7529e;
        boolean z6 = i6 > 0;
        int i7 = i6 - 1;
        this.f7529e = i7;
        if (z6 && i7 == 0) {
            h();
        }
    }

    @Override // androidx.core.view.insets.SystemBarStateMonitor.c
    public void onAnimationStart() {
        this.f7529e++;
    }
}
