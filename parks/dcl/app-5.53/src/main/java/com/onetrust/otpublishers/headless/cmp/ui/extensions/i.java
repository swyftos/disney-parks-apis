package com.onetrust.otpublishers.headless.cmp.ui.extensions;

import androidx.lifecycle.LiveData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class i {
    public static final <T> T a(LiveData<T> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        if (liveData.getValue() == null) {
            throw new IllegalStateException("LiveData does not have any value");
        }
        T t = (T) liveData.getValue();
        Intrinsics.checkNotNull(t);
        return t;
    }
}
