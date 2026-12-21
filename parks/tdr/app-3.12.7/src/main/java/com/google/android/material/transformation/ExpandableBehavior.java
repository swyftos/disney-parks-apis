package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p159m0.Q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f31691a;

    class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f31692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f31693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p098h5.a f31694c;

        a(View view, int i10, p098h5.a aVar) {
            this.f31692a = view;
            this.f31693b = i10;
            this.f31694c = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f31692a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f31691a == this.f31693b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                p098h5.a aVar = this.f31694c;
                expandableBehavior.H((View) aVar, this.f31692a, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f31691a = 0;
    }

    private boolean F(boolean z10) {
        if (!z10) {
            return this.f31691a == 1;
        }
        int i10 = this.f31691a;
        return i10 == 0 || i10 == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected p098h5.a G(CoordinatorLayout coordinatorLayout, View view) {
        List<View> listT = coordinatorLayout.t(view);
        int size = listT.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = listT.get(i10);
            if (e(coordinatorLayout, view, view2)) {
                return (p098h5.a) view2;
            }
        }
        return null;
    }

    protected abstract boolean H(View view, View view2, boolean z10, boolean z11);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean e(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        p098h5.a aVar = (p098h5.a) view2;
        if (!F(aVar.a())) {
            return false;
        }
        this.f31691a = aVar.a() ? 1 : 2;
        return H((View) aVar, view, aVar.a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        p098h5.a aVarG;
        if (Q.P(view) || (aVarG = G(coordinatorLayout, view)) == null || !F(aVarG.a())) {
            return false;
        }
        int i11 = aVarG.a() ? 1 : 2;
        this.f31691a = i11;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, i11, aVarG));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31691a = 0;
    }
}
