package com.onetrust.otpublishers.headless.UI.fragment;

import androidx.appcompat.widget.SwitchCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class i extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ v2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(v2 v2Var) {
        super(1);
        this.a = v2Var;
    }

    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        v2 v2Var = this.a;
        v2.a aVar = v2.p;
        SwitchCompat switchCompat = v2Var.p2().b.c;
        Intrinsics.checkNotNull(bool);
        switchCompat.setChecked(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
