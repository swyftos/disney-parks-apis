package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class e extends v80.b.c {
    private a accessibilityComponent;

    public e(Context context, a aVar, int i) {
        super(context, i);
        this.accessibilityComponent = aVar;
    }

    public void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
        a aVar = this.accessibilityComponent;
        if (aVar != null) {
            aVar.b(jVar);
        }
        super.onInitializeAccessibilityNodeInfo(view, jVar);
    }

    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        a aVar = this.accessibilityComponent;
        if (aVar != null) {
            aVar.f(i);
        }
        return super.performAccessibilityAction(view, i, bundle);
    }
}
