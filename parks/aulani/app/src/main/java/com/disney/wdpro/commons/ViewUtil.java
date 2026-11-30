package com.disney.wdpro.commons;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class ViewUtil {
    private ViewUtil() {
    }

    public static void enableUI(ViewGroup viewGroup, boolean z, Class... clsArr) {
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
                    enableUI((ViewGroup) childAt, z, clsArr);
                }
            }
        }
    }
}
