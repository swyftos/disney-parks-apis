package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import androidx.appcompat.widget.SwitchCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class J extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ v a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(v vVar) {
        super(1);
        this.a = vVar;
    }

    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        v vVar = this.a;
        v.a aVar = v.n;
        SwitchCompat switchCompat = vVar.a().b.c;
        Intrinsics.checkNotNull(bool);
        switchCompat.setChecked(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
