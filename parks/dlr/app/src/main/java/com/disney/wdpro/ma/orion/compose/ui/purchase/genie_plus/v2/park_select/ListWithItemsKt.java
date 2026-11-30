package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select;

import android.content.Context;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import c1.h1;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.model.ParkSelectItem;
import com.looksery.sdk.touch.Gestures;
import d0.w0;
import g3.d0;
import g3.g0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState$ParksWithCtaState;", "state", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "selectedOption", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem$AvailablePark;", "", "onChangeState", "ListWithItems", "(Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState$ParksWithCtaState;Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListWithItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListWithItems.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ListWithItemsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,84:1\n1282#2,6:85\n1282#2,6:93\n1282#2,6:99\n1282#2,6:105\n1282#2,6:111\n75#3:91\n75#3:92\n168#4,13:117\n*S KotlinDebug\n*F\n+ 1 ListWithItems.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ListWithItemsKt\n*L\n25#1:85,6\n31#1:93,6\n33#1:99,6\n37#1:105,6\n40#1:111,6\n29#1:91\n30#1:92\n41#1:117,13\n*E\n"})
public final class ListWithItemsKt {
    public static final void ListWithItems(@NotNull final UiState.ParksWithCtaState parksWithCtaState, @Nullable final ParkSelectItem parkSelectItem, @NotNull final Function1<? super ParkSelectItem.AvailablePark, Unit> function1, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(parksWithCtaState, "state");
        Intrinsics.checkNotNullParameter(function1, "onChangeState");
        n1.m mVarA = mVar.A(914275047);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(parksWithCtaState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(parkSelectItem) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function1) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(914275047, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.ListWithItems (ListWithItems.kt:22)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.j
                    public final Object invoke(Object obj) {
                        return ListWithItemsKt.ListWithItems$lambda$0$0((ParkSelectItem.AvailablePark) obj);
                    }
                };
                mVarA.G(objN);
            }
            final Function1 function2 = (Function1) objN;
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            x3.d dVar = (x3.d) mVarA.l(g1.f());
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new RadioAssetMapHelper();
                mVarA.G(objN2);
            }
            RadioAssetMapHelper radioAssetMapHelper = (RadioAssetMapHelper) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = radioAssetMapHelper.createRadioAssetMap(context, dVar);
                mVarA.G(objN3);
            }
            final Map map = (Map) objN3;
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.k
                    public final Object invoke(Object obj) {
                        return ListWithItemsKt.ListWithItems$lambda$3$0((g0) obj);
                    }
                };
                mVarA.G(objN4);
            }
            androidx.compose.ui.e eVarF = g3.u.f(aVar2, false, (Function1) objN4, 1, (Object) null);
            boolean zP = ((i2 & 112) == 32) | mVarA.P(parksWithCtaState) | mVarA.P(map) | ((i2 & 896) == 256);
            Object objN5 = mVarA.N();
            if (zP || objN5 == aVar.a()) {
                Function1 function3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.l
                    public final Object invoke(Object obj) {
                        return ListWithItemsKt.ListWithItems$lambda$4$0(parksWithCtaState, parkSelectItem, map, function1, function2, (LazyListScope) obj);
                    }
                };
                mVarA.G(function3);
                objN5 = function3;
            }
            mVar2 = mVarA;
            LazyDslKt.LazyColumn(eVarF, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN5, mVar2, 0, 510);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.m
                public final Object invoke(Object obj, Object obj2) {
                    return ListWithItemsKt.ListWithItems$lambda$5(parksWithCtaState, parkSelectItem, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListWithItems$lambda$0$0(ParkSelectItem.AvailablePark availablePark) {
        Intrinsics.checkNotNullParameter(availablePark, "it");
        availablePark.getLinkPressedListener().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListWithItems$lambda$3$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.a0(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListWithItems$lambda$4$0(UiState.ParksWithCtaState parksWithCtaState, final ParkSelectItem parkSelectItem, final Map map, final Function1 function1, final Function1 function2, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        final List<ParkSelectItem> items = parksWithCtaState.getItems();
        final ListWithItemsKt$ListWithItems$lambda$4$0$$inlined$items$default$1 listWithItemsKt$ListWithItems$lambda$4$0$$inlined$items$default$1 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.ListWithItemsKt$ListWithItems$lambda$4$0$$inlined$items$default$1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m328invoke(ParkSelectItem parkSelectItem2) {
                return null;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m328invoke((ParkSelectItem) obj);
            }
        };
        lazyListScope.items(items.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.ListWithItemsKt$ListWithItems$lambda$4$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return listWithItemsKt$ListWithItems$lambda$4$0$$inlined$items$default$1.invoke(items.get(i));
            }
        }, v1.v.c(802480018, true, new Function4<i0.h, Integer, n1.m, Integer, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.ListWithItemsKt$ListWithItems$lambda$4$0$$inlined$items$default$4
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
                invoke((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void invoke(i0.h hVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
                int i3;
                if ((i2 & 6) == 0) {
                    i3 = (mVar.changed(hVar) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= mVar.w(i) ? 32 : 16;
                }
                if (!mVar.e((i3 & 147) != 146, i3 & 1)) {
                    mVar.n();
                    return;
                }
                if (n1.w.P()) {
                    n1.w.Y(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                ParkSelectItem parkSelectItem2 = (ParkSelectItem) items.get(i);
                mVar.s(-1652810161);
                if (parkSelectItem2 instanceof ParkSelectItem.TopHeader) {
                    mVar.s(-1652790167);
                    ParkSelectItem.TopHeader topHeader = (ParkSelectItem.TopHeader) parkSelectItem2;
                    TopHeaderItemKt.TopHeaderItem(topHeader.getText(), topHeader.getPadding(), topHeader.getStyle(), mVar, MAPadding.$stable << 3, 0);
                    mVar.q();
                } else if (parkSelectItem2 instanceof ParkSelectItem.AvailablePark) {
                    mVar.s(-1652526326);
                    AvailableParkItemKt.AvailableParkItem((ParkSelectItem.AvailablePark) parkSelectItem2, parkSelectItem, map, function1, function2, mVar, 24576);
                    mVar.q();
                } else if (parkSelectItem2 instanceof ParkSelectItem.UnavailablePark) {
                    mVar.s(-1652141802);
                    UnavailableParkItemKt.UnavailableParkItem((ParkSelectItem.UnavailablePark) parkSelectItem2, parkSelectItem, map, mVar, 0);
                    mVar.q();
                } else if (parkSelectItem2 instanceof ParkSelectItem.Header) {
                    mVar.s(-1651875357);
                    HeaderItemKt.HeaderItem((ParkSelectItem.Header) parkSelectItem2, mVar, 0);
                    mVar.q();
                } else if (parkSelectItem2 instanceof ParkSelectItem.Divider) {
                    mVar.s(-1651746583);
                    h1.b(p2.p(androidx.compose.ui.e.a, x3.h.h(16), 0.0f, 2, (Object) null), MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), x3.h.h(1), 0.0f, mVar, 390, 8);
                    mVar.q();
                } else {
                    if (!(parkSelectItem2 instanceof ParkSelectItem.LegalDisclaimer)) {
                        mVar.s(916514868);
                        mVar.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVar.s(-1651440210);
                    LegalDisclaimerItemKt.LegalDisclaimerItem(((ParkSelectItem.LegalDisclaimer) parkSelectItem2).getText(), mVar, 0);
                    mVar.q();
                }
                mVar.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListWithItems$lambda$5(UiState.ParksWithCtaState parksWithCtaState, ParkSelectItem parkSelectItem, Function1 function1, int i, n1.m mVar, int i2) {
        ListWithItems(parksWithCtaState, parkSelectItem, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
