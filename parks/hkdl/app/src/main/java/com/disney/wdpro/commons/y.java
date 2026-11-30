package com.disney.wdpro.commons;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class y {
    public static void a(ViewGroup viewGroup, boolean z, Class... clsArr) {
        if (viewGroup != null) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                for (Class cls : clsArr) {
                    if (cls.isAssignableFrom(childAt.getClass())) {
                        childAt.setEnabled(z);
                        break;
                    }
                }
                if (childAt instanceof ViewGroup) {
                    a((ViewGroup) childAt, z, clsArr);
                }
            }
        }
    }
}
