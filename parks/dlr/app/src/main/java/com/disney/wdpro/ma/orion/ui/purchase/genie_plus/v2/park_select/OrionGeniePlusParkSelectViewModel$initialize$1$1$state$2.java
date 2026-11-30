package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionGeniePlusParkSelectViewModel$initialize$1$1$state$2 extends FunctionReferenceImpl implements Function2<List<? extends String>, String, Unit> {
    OrionGeniePlusParkSelectViewModel$initialize$1$1$state$2(Object obj) {
        super(2, obj, OrionGeniePlusParkSelectViewModel.class, "onLinkPressed", "onLinkPressed(Ljava/util/List;Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((List<String>) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(List<String> list, String str) {
        Intrinsics.checkNotNullParameter(list, "p0");
        Intrinsics.checkNotNullParameter(str, "p1");
        ((OrionGeniePlusParkSelectViewModel) ((CallableReference) this).receiver).onLinkPressed(list, str);
    }
}
