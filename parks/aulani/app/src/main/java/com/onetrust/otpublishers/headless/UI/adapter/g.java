package com.onetrust.otpublishers.headless.UI.adapter;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class g extends DiffUtil.ItemCallback<com.onetrust.otpublishers.headless.UI.DataModels.f> {
    public final boolean areContentsTheSame(Object obj, Object obj2) {
        com.onetrust.otpublishers.headless.UI.DataModels.f fVar = (com.onetrust.otpublishers.headless.UI.DataModels.f) obj;
        com.onetrust.otpublishers.headless.UI.DataModels.f fVar2 = (com.onetrust.otpublishers.headless.UI.DataModels.f) obj2;
        Intrinsics.checkNotNullParameter(fVar, "oldItem");
        Intrinsics.checkNotNullParameter(fVar2, "newItem");
        return Intrinsics.areEqual(fVar.b, fVar2.b) && fVar.d == fVar2.d;
    }

    public final boolean areItemsTheSame(Object obj, Object obj2) {
        com.onetrust.otpublishers.headless.UI.DataModels.f fVar = (com.onetrust.otpublishers.headless.UI.DataModels.f) obj;
        com.onetrust.otpublishers.headless.UI.DataModels.f fVar2 = (com.onetrust.otpublishers.headless.UI.DataModels.f) obj2;
        Intrinsics.checkNotNullParameter(fVar, "oldItem");
        Intrinsics.checkNotNullParameter(fVar2, "newItem");
        return Intrinsics.areEqual(fVar.a, fVar2.a);
    }
}
