package com.onetrust.otpublishers.headless.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class d implements ViewBinding {
    public final CoordinatorLayout a;
    public final a b;
    public final LinearLayout c;

    public d(CoordinatorLayout coordinatorLayout, a aVar, LinearLayout linearLayout) {
        this.a = coordinatorLayout;
        this.b = aVar;
        this.c = linearLayout;
    }

    public final View getRoot() {
        return this.a;
    }
}
