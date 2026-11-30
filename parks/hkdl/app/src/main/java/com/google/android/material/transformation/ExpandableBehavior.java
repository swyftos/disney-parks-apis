package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {
    private int a;

    class a implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View a;
        final /* synthetic */ int b;
        final /* synthetic */ ia0.a c;

        a(View view, int i, ia0.a aVar) {
            this.a = view;
            this.b = i;
            this.c = aVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.a == this.b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                ia0.a aVar = this.c;
                expandableBehavior.L((View) aVar, this.a, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.a = 0;
    }

    private boolean J(boolean z) {
        if (!z) {
            return this.a == 1;
        }
        int i = this.a;
        return i == 0 || i == 2;
    }

    protected ia0.a K(CoordinatorLayout coordinatorLayout, View view) {
        List listR = coordinatorLayout.r(view);
        int size = listR.size();
        for (int i = 0; i < size; i++) {
            ia0.a aVar = (View) listR.get(i);
            if (i(coordinatorLayout, view, aVar)) {
                return aVar;
            }
        }
        return null;
    }

    protected abstract boolean L(View view, View view2, boolean z, boolean z2);

    public abstract boolean i(CoordinatorLayout coordinatorLayout, View view, View view2);

    public boolean l(CoordinatorLayout coordinatorLayout, View view, View view2) {
        ia0.a aVar = (ia0.a) view2;
        if (!J(aVar.a())) {
            return false;
        }
        this.a = aVar.a() ? 1 : 2;
        return L((View) aVar, view, aVar.a(), true);
    }

    public boolean p(CoordinatorLayout coordinatorLayout, View view, int i) {
        ia0.a aVarK;
        if (view.isLaidOut() || (aVarK = K(coordinatorLayout, view)) == null || !J(aVarK.a())) {
            return false;
        }
        int i2 = aVarK.a() ? 1 : 2;
        this.a = i2;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, i2, aVarK));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
    }
}
