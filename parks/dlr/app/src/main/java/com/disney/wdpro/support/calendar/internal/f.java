package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class f extends com.disney.wdpro.support.util.b.e {
    private a accessibilityComponent;

    public f(Context context, a aVar, int i) {
        super(context, i);
        this.accessibilityComponent = aVar;
    }

    public void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
        a aVar = this.accessibilityComponent;
        if (aVar != null) {
            aVar.h(jVar);
        }
        super.onInitializeAccessibilityNodeInfo(view, jVar);
    }

    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        a aVar = this.accessibilityComponent;
        if (aVar != null) {
            aVar.d(i);
        }
        return super.performAccessibilityAction(view, i, bundle);
    }
}
