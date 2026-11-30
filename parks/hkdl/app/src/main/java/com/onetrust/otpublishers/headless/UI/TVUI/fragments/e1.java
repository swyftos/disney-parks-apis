package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class e1 extends View.AccessibilityDelegate {
    public final /* synthetic */ c1 a;

    public e1(c1 c1Var) {
        this.a = c1Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        c1 c1Var = this.a;
        c1Var.j.d = new ArrayList();
        c1Var.j.notifyDataSetChanged();
        c1Var.g = new ArrayList();
        c1 c1Var2 = this.a;
        com.onetrust.otpublishers.headless.accessibility.d.g(c1Var2.b, c1Var2.e.j.r);
        return true;
    }
}
