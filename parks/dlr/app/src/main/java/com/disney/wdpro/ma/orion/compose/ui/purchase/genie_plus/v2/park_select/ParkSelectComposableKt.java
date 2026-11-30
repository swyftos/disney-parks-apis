package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import com.disney.wdpro.ma.orion.compose.ui.common.screen.BlankScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.model.ParkSelectItem;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\b\u001a\u00020\u00022\u0016\b\u0001\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\n\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState;", "state", "", "ParkSelectComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/UiState;Ln1/m;I)V", "Lkotlin/Pair;", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/model/ParkSelectItem;", "stateAndSelectedItem", "Preview_ParkItem", "(Lkotlin/Pair;Ln1/m;I)V", "Preview_ParkSelectComposable", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkSelectComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkSelectComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ParkSelectComposableKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,90:1\n75#2:91\n75#2:92\n1282#3,6:93\n1282#3,6:99\n1282#3,6:105\n1282#3,6:111\n*S KotlinDebug\n*F\n+ 1 ParkSelectComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ParkSelectComposableKt\n*L\n53#1:91\n54#1:92\n55#1:93,6\n57#1:99,6\n66#1:105,6\n67#1:111,6\n*E\n"})
public final class ParkSelectComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void ParkSelectComposable(@NotNull final UiState uiState, @Nullable n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Intrinsics.checkNotNullParameter(uiState, "state");
        n1.m mVarA = mVar.A(531014802);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(uiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(531014802, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.ParkSelectComposable (ParkSelectComposable.kt:29)");
            }
            if (uiState instanceof UiState.ParksWithCtaState) {
                mVarA.s(1097525173);
                ParksWithCtaScreenComposableKt.ParksWithCtaScreenComposable((UiState.ParksWithCtaState) uiState, null, mVarA, i2 & 14, 2);
                mVarA.q();
            } else {
                if (!(uiState instanceof UiState.ContentFailure)) {
                    mVarA.s(-795881569);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(1097621025);
                BlankScreenComposableKt.BlankScreenComposable(mVarA, 0);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.o
                public final Object invoke(Object obj, Object obj2) {
                    return ParkSelectComposableKt.ParkSelectComposable$lambda$0(uiState, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ParkSelectComposable$lambda$0(UiState uiState, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        ParkSelectComposable(uiState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void Preview_ParkItem(@NotNull final Pair<? extends ParkSelectItem, ? extends ParkSelectItem> pair, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(pair, "stateAndSelectedItem");
        n1.m mVarA = mVar.A(-706633476);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(pair) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-706633476, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.Preview_ParkItem (ParkSelectComposable.kt:49)");
            }
            ParkSelectItem parkSelectItem = (ParkSelectItem) pair.component1();
            ParkSelectItem parkSelectItem2 = (ParkSelectItem) pair.component2();
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            x3.d dVar = (x3.d) mVarA.l(g1.f());
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new RadioAssetMapHelper();
                mVarA.G(objN);
            }
            RadioAssetMapHelper radioAssetMapHelper = (RadioAssetMapHelper) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = radioAssetMapHelper.createRadioAssetMap(context, dVar);
                mVarA.G(objN2);
            }
            Map map = (Map) objN2;
            if (parkSelectItem instanceof ParkSelectItem.AvailablePark) {
                mVarA.s(-1682676917);
                ParkSelectItem.AvailablePark availablePark = (ParkSelectItem.AvailablePark) parkSelectItem;
                Object objN3 = mVarA.N();
                if (objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.p
                        public final Object invoke(Object obj) {
                            return ParkSelectComposableKt.Preview_ParkItem$lambda$2$0((ParkSelectItem.AvailablePark) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                Function1 function1 = (Function1) objN3;
                Object objN4 = mVarA.N();
                if (objN4 == aVar.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.q
                        public final Object invoke(Object obj) {
                            return ParkSelectComposableKt.Preview_ParkItem$lambda$3$0((ParkSelectItem.AvailablePark) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                AvailableParkItemKt.AvailableParkItem(availablePark, parkSelectItem2, map, function1, (Function1) objN4, mVarA, 27648);
                mVarA.q();
            } else if (parkSelectItem instanceof ParkSelectItem.UnavailablePark) {
                mVarA.s(-1682384525);
                UnavailableParkItemKt.UnavailableParkItem((ParkSelectItem.UnavailablePark) parkSelectItem, parkSelectItem2, map, mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(-469906368);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.r
                public final Object invoke(Object obj, Object obj2) {
                    return ParkSelectComposableKt.Preview_ParkItem$lambda$4(pair, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_ParkItem$lambda$2$0(ParkSelectItem.AvailablePark availablePark) {
        Intrinsics.checkNotNullParameter(availablePark, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_ParkItem$lambda$3$0(ParkSelectItem.AvailablePark availablePark) {
        Intrinsics.checkNotNullParameter(availablePark, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_ParkItem$lambda$4(Pair pair, int i, n1.m mVar, int i2) {
        Preview_ParkItem(pair, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void Preview_ParkSelectComposable(@NotNull final UiState uiState, @Nullable n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Intrinsics.checkNotNullParameter(uiState, "state");
        n1.m mVarA = mVar.A(-173291639);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(uiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-173291639, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.Preview_ParkSelectComposable (ParkSelectComposable.kt:84)");
            }
            ParkSelectComposable(uiState, mVarA, i2 & 14);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.n
                public final Object invoke(Object obj, Object obj2) {
                    return ParkSelectComposableKt.Preview_ParkSelectComposable$lambda$0(uiState, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Preview_ParkSelectComposable$lambda$0(UiState uiState, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        Preview_ParkSelectComposable(uiState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
