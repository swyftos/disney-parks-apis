package com.onetrust.otpublishers.headless.UI.extensions;

import androidx.lifecycle.m0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class j {
    public static final <T> T a(m0<T> m0Var) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        if (m0Var.getValue() == null) {
            throw new IllegalStateException("LiveData does not have any value");
        }
        T t = (T) m0Var.getValue();
        Intrinsics.checkNotNull(t);
        return t;
    }
}
