package com.onetrust.otpublishers.headless.UI.extensions;

import androidx.lifecycle.m0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class j {
    public static final <T> T a(@NotNull m0<T> m0Var) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        if (m0Var.getValue() == null) {
            throw new IllegalStateException("LiveData does not have any value");
        }
        T t = (T) m0Var.getValue();
        Intrinsics.checkNotNull(t);
        return t;
    }
}
