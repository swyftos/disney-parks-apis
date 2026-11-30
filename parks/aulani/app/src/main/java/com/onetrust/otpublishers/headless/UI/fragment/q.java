package com.onetrust.otpublishers.headless.UI.fragment;

import androidx.appcompat.widget.SwitchCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class q extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ C0215k a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(C0215k c0215k) {
        super(1);
        this.a = c0215k;
    }

    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a.a;
        Intrinsics.checkNotNull(bVar);
        SwitchCompat switchCompat = bVar.b.f;
        Intrinsics.checkNotNull(bool);
        switchCompat.setChecked(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
