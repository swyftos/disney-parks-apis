package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class o3 extends View.AccessibilityDelegate {
    public final /* synthetic */ h3 a;

    public o3(h3 h3Var) {
        this.a = h3Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        h3 h3Var = this.a;
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.z zVar = h3Var.j;
        HashMap map = new HashMap();
        zVar.getClass();
        zVar.d = new HashMap(map);
        h3Var.j.notifyDataSetChanged();
        h3Var.g = new HashMap();
        h3 h3Var2 = this.a;
        com.onetrust.otpublishers.headless.accessibility.d.g(h3Var2.b, h3Var2.e.j.r);
        return true;
    }
}
