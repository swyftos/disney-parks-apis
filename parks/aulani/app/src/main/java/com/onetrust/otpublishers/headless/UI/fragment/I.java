package com.onetrust.otpublishers.headless.UI.fragment;

import androidx.appcompat.widget.SwitchCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class I extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ u a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(u uVar) {
        super(1);
        this.a = uVar;
    }

    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        u uVar = this.a;
        u.a aVar = u.p;
        SwitchCompat switchCompat = uVar.a().b.c;
        Intrinsics.checkNotNull(bool);
        switchCompat.setChecked(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
