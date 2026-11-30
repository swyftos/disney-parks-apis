package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import java.util.HashMap;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class m0 extends View.AccessibilityDelegate {
    public final /* synthetic */ k0 a;

    public m0(k0 k0Var) {
        this.a = k0Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        k0 k0Var = this.a;
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.j jVar = k0Var.j;
        HashMap map = new HashMap();
        jVar.getClass();
        jVar.d = new HashMap(map);
        k0Var.j.notifyDataSetChanged();
        k0Var.g = new HashMap();
        k0 k0Var2 = this.a;
        com.onetrust.otpublishers.headless.accessibility.a.a(k0Var2.b, k0Var2.e.j.r);
        return true;
    }
}
