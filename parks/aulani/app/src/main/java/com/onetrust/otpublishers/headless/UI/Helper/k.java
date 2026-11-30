package com.onetrust.otpublishers.headless.UI.Helper;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class k {
    public static final void a(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (i.a) {
            view.setNextFocusRightId(i);
        } else {
            view.setNextFocusLeftId(i);
        }
    }

    public static final void b(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (i.a) {
            view.setNextFocusLeftId(i);
        } else {
            view.setNextFocusRightId(i);
        }
    }
}
