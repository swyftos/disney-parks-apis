package com.disney.wdpro.ma.orion.ui.genie_intro.v2;

import com.disney.wdpro.ma.orion.compose.ui.genieintro.GenieIntroLinkType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionGeniePlusV2IntroViewModel$getDisplayStateWithDates$1$1 extends FunctionReferenceImpl implements Function2<GenieIntroLinkType, String, Unit> {
    OrionGeniePlusV2IntroViewModel$getDisplayStateWithDates$1$1(Object obj) {
        super(2, obj, OrionGeniePlusV2IntroViewModel.class, "onLinkAction", "onLinkAction(Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/GenieIntroLinkType;Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((GenieIntroLinkType) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(GenieIntroLinkType genieIntroLinkType, String str) {
        Intrinsics.checkNotNullParameter(genieIntroLinkType, "p0");
        Intrinsics.checkNotNullParameter(str, "p1");
        ((OrionGeniePlusV2IntroViewModel) ((CallableReference) this).receiver).onLinkAction(genieIntroLinkType, str);
    }
}
