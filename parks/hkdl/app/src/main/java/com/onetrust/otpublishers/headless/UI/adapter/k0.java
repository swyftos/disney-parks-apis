package com.onetrust.otpublishers.headless.UI.adapter;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class k0 extends androidx.recyclerview.widget.h.f<com.onetrust.otpublishers.headless.UI.DataModels.j> {
    public final boolean areContentsTheSame(Object obj, Object obj2) {
        com.onetrust.otpublishers.headless.UI.DataModels.j jVar = (com.onetrust.otpublishers.headless.UI.DataModels.j) obj;
        com.onetrust.otpublishers.headless.UI.DataModels.j jVar2 = (com.onetrust.otpublishers.headless.UI.DataModels.j) obj2;
        Intrinsics.checkNotNullParameter(jVar, "oldItem");
        Intrinsics.checkNotNullParameter(jVar2, "newItem");
        return Intrinsics.areEqual(jVar.b, jVar2.b) && jVar.c == jVar2.c;
    }

    public final boolean areItemsTheSame(Object obj, Object obj2) {
        com.onetrust.otpublishers.headless.UI.DataModels.j jVar = (com.onetrust.otpublishers.headless.UI.DataModels.j) obj;
        com.onetrust.otpublishers.headless.UI.DataModels.j jVar2 = (com.onetrust.otpublishers.headless.UI.DataModels.j) obj2;
        Intrinsics.checkNotNullParameter(jVar, "oldItem");
        Intrinsics.checkNotNullParameter(jVar2, "newItem");
        return Intrinsics.areEqual(jVar.a, jVar2.a);
    }
}
