package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
class e<V extends View> extends CoordinatorLayout.c<V> {
    private f a;
    private int b;
    private int c;

    public e() {
        this.b = 0;
        this.c = 0;
    }

    public int I() {
        f fVar = this.a;
        if (fVar != null) {
            return fVar.c();
        }
        return 0;
    }

    protected void J(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.I(v, i);
    }

    public boolean K(int i) {
        f fVar = this.a;
        if (fVar != null) {
            return fVar.f(i);
        }
        this.b = i;
        return false;
    }

    public boolean p(CoordinatorLayout coordinatorLayout, V v, int i) {
        J(coordinatorLayout, v, i);
        if (this.a == null) {
            this.a = new f(v);
        }
        this.a.d();
        this.a.a();
        int i2 = this.b;
        if (i2 != 0) {
            this.a.f(i2);
            this.b = 0;
        }
        int i3 = this.c;
        if (i3 == 0) {
            return true;
        }
        this.a.e(i3);
        this.c = 0;
        return true;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.c = 0;
    }
}
