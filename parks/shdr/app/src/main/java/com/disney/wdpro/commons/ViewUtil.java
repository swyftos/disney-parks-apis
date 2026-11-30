package com.disney.wdpro.commons;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ViewUtil {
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
