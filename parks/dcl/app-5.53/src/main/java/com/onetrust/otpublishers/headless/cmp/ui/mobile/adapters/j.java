package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class j extends DiffUtil.ItemCallback<com.onetrust.otpublishers.headless.cmp.ui.datamodels.h> {
    public final boolean areContentsTheSame(Object obj, Object obj2) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.h hVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.h) obj;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.h hVar2 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.h) obj2;
        Intrinsics.checkNotNullParameter(hVar, "oldItem");
        Intrinsics.checkNotNullParameter(hVar2, "newItem");
        return Intrinsics.areEqual(hVar.b, hVar2.b) && hVar.d == hVar2.d;
    }

    public final boolean areItemsTheSame(Object obj, Object obj2) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.h hVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.h) obj;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.h hVar2 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.h) obj2;
        Intrinsics.checkNotNullParameter(hVar, "oldItem");
        Intrinsics.checkNotNullParameter(hVar2, "newItem");
        return Intrinsics.areEqual(hVar.a, hVar2.a);
    }
}
