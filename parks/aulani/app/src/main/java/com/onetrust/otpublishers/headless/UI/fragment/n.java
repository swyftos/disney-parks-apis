package com.onetrust.otpublishers.headless.UI.fragment;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class n extends Lambda implements Function1<List<? extends String>, Unit> {
    public final /* synthetic */ C0215k a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(C0215k c0215k) {
        super(1);
        this.a = c0215k;
    }

    public final Object invoke(Object obj) {
        List<String> list = (List) obj;
        C0215k c0215k = this.a;
        Intrinsics.checkNotNull(list);
        int i = C0215k.k;
        c0215k.a(list);
        return Unit.INSTANCE;
    }
}
