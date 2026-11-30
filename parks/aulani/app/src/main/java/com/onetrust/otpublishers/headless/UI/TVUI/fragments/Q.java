package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class Q extends View.AccessibilityDelegate {
    public final /* synthetic */ O a;

    public Q(O o) {
        this.a = o;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        O o = this.a;
        o.j.d = new ArrayList();
        o.j.notifyDataSetChanged();
        o.g = new ArrayList();
        O o2 = this.a;
        com.onetrust.otpublishers.headless.accessibility.a.a(o2.b, o2.e.j.r);
        return true;
    }
}
