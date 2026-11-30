package com.onetrust.otpublishers.headless.UI.extensions;

import androidx.lifecycle.LiveData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
