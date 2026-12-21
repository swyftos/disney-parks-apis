package com.urbanairship.preferencecenter.ui;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
/* synthetic */ class PreferenceCenterFragment$onViewCreated$1$1 extends FunctionReferenceImpl implements Function0 {
    PreferenceCenterFragment$onViewCreated$1$1(Object obj) {
        super(0, obj, RecyclerView.class, "isAnimating", "isAnimating()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((RecyclerView) this.receiver).isAnimating());
    }
}
