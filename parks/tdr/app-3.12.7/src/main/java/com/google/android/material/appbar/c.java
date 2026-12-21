package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: ViewOffsetBehavior.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class c<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f30514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30516c;

    public c() {
        this.f30515b = 0;
        this.f30516c = 0;
    }

    public int E() {
        d dVar = this.f30514a;
        if (dVar != null) {
            return dVar.b();
        }
        return 0;
    }

    protected void F(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        coordinatorLayout.K(v10, i10);
    }

    public boolean G(int i10) {
        d dVar = this.f30514a;
        if (dVar != null) {
            return dVar.e(i10);
        }
        this.f30515b = i10;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        F(coordinatorLayout, v10, i10);
        if (this.f30514a == null) {
            this.f30514a = new d(v10);
        }
        this.f30514a.c();
        this.f30514a.a();
        int i11 = this.f30515b;
        if (i11 != 0) {
            this.f30514a.e(i11);
            this.f30515b = 0;
        }
        int i12 = this.f30516c;
        if (i12 == 0) {
            return true;
        }
        this.f30514a.d(i12);
        this.f30516c = 0;
        return true;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30515b = 0;
        this.f30516c = 0;
    }
}
