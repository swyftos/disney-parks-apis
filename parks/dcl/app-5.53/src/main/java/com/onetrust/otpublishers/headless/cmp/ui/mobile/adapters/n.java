package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class n extends DiffUtil.ItemCallback<com.onetrust.otpublishers.headless.cmp.ui.datamodels.l> {
    public final boolean areContentsTheSame(Object obj, Object obj2) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.l) obj;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar2 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.l) obj2;
        Intrinsics.checkNotNullParameter(lVar, "oldItem");
        Intrinsics.checkNotNullParameter(lVar2, "newItem");
        return Intrinsics.areEqual(lVar.b, lVar2.b) && lVar.c == lVar2.c;
    }

    public final boolean areItemsTheSame(Object obj, Object obj2) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.l) obj;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar2 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.l) obj2;
        Intrinsics.checkNotNullParameter(lVar, "oldItem");
        Intrinsics.checkNotNullParameter(lVar2, "newItem");
        return Intrinsics.areEqual(lVar.a, lVar2.a);
    }
}
