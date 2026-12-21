package com.onetrust.otpublishers.headless.cmp.ui.helper;

import android.view.View;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@JvmName(name = "TVUtilsExt")
public final class j {
    public static final void a(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (h.a) {
            view.setNextFocusRightId(i);
        } else {
            view.setNextFocusLeftId(i);
        }
    }

    public static final void b(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (h.a) {
            view.setNextFocusLeftId(i);
        } else {
            view.setNextFocusRightId(i);
        }
    }
}
