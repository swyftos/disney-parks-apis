package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithoutDateModel;", MMEConstants.ML_MODEL, "Lkotlin/Function0;", "", "ctaClickListener", "MAGenieIntroWithoutDateComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithoutDateModel;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAGenieIntroWithoutDateComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAGenieIntroWithoutDateComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithoutDateComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,72:1\n1282#2,6:73\n1282#2,6:81\n113#3:79\n113#3:80\n*S KotlinDebug\n*F\n+ 1 MAGenieIntroWithoutDateComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithoutDateComposableKt\n*L\n25#1:73,6\n54#1:81,6\n50#1:79\n51#1:80\n*E\n"})
public final class MAGenieIntroWithoutDateComposableKt {
    public static final void MAGenieIntroWithoutDateComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAGenieIntroWithoutDateModel mAGenieIntroWithoutDateModel, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(mAGenieIntroWithoutDateModel, MMEConstants.ML_MODEL);
        Intrinsics.checkNotNullParameter(function0, "ctaClickListener");
        n1.m mVarA = mVar.A(1804243228);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(mAGenieIntroWithoutDateModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(1804243228, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroWithoutDateComposable (MAGenieIntroWithoutDateComposable.kt:19)");
            }
            androidx.compose.ui.e eVarF = i3.f(eVar3, 0.0f, 1, (Object) null);
            boolean zP = mVarA.P(mAGenieIntroWithoutDateModel) | ((i3 & 896) == 256);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.y1
                    public final Object invoke(Object obj) {
                        return MAGenieIntroWithoutDateComposableKt.MAGenieIntroWithoutDateComposable$lambda$0$0(mAGenieIntroWithoutDateModel, function0, (LazyListScope) obj);
                    }
                };
                mVarA.G(objN);
            }
            LazyDslKt.LazyColumn(eVarF, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (d0.w0) null, false, (OverscrollEffect) null, (Function1) objN, mVarA, 0, 510);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.z1
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroWithoutDateComposableKt.MAGenieIntroWithoutDateComposable$lambda$1(eVar3, mAGenieIntroWithoutDateModel, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroWithoutDateComposable$lambda$0$0(final MAGenieIntroWithoutDateModel mAGenieIntroWithoutDateModel, final Function0 function0, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-2067816665, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.b2
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MAGenieIntroWithoutDateComposableKt.MAGenieIntroWithoutDateComposable$lambda$0$0$0(mAGenieIntroWithoutDateModel, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-1114573168, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.c2
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MAGenieIntroWithoutDateComposableKt.MAGenieIntroWithoutDateComposable$lambda$0$0$1(mAGenieIntroWithoutDateModel, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-1285412625, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.d2
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MAGenieIntroWithoutDateComposableKt.MAGenieIntroWithoutDateComposable$lambda$0$0$2(mAGenieIntroWithoutDateModel, function0, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroWithoutDateComposable$lambda$0$0$0(MAGenieIntroWithoutDateModel mAGenieIntroWithoutDateModel, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2067816665, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroWithoutDateComposable.<anonymous>.<anonymous>.<anonymous> (MAGenieIntroWithoutDateComposable.kt:26)");
            }
            MAGenieIntroLandingImageComposableKt.MAGenieIntroLandingImageComposable(androidx.compose.foundation.layout.k.b(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), 1.7777778f, false, 2, (Object) null), new MAGenieIntroLandingImageModel(mAGenieIntroWithoutDateModel.getHeroAsset(), mAGenieIntroWithoutDateModel.getHeroAssetAccessibility(), mAGenieIntroWithoutDateModel.getHeroAssetPlaceholder()), mVar, 6, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroWithoutDateComposable$lambda$0$0$1(MAGenieIntroWithoutDateModel mAGenieIntroWithoutDateModel, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1114573168, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroWithoutDateComposable.<anonymous>.<anonymous>.<anonymous> (MAGenieIntroWithoutDateComposable.kt:39)");
            }
            MAGenieIntroInformationComposableKt.MAGenieIntroInformationComposable(null, mAGenieIntroWithoutDateModel.getInformationModel(), mAGenieIntroWithoutDateModel.getLinkAction(), mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroWithoutDateComposable$lambda$0$0$2(MAGenieIntroWithoutDateModel mAGenieIntroWithoutDateModel, final Function0 function0, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1285412625, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroWithoutDateComposable.<anonymous>.<anonymous>.<anonymous> (MAGenieIntroWithoutDateComposable.kt:46)");
            }
            androidx.compose.ui.e eVarI = i3.i(p2.o(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(24)), x3.h.h(44));
            TextWithAccessibility primaryCTA = mAGenieIntroWithoutDateModel.getPrimaryCTA();
            PrimaryCTAStateColors primaryCTAStateColors = mAGenieIntroWithoutDateModel.getPrimaryCTAStateColors();
            boolean zChanged = mVar.changed(function0);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.a2
                    public final Object invoke() {
                        return MAGenieIntroWithoutDateComposableKt.MAGenieIntroWithoutDateComposable$lambda$0$0$2$0$0(function0);
                    }
                };
                mVar.G(objN);
            }
            MADrawableSpecButtonComposableKt.MADrawableSpecButtonComposable(eVarI, primaryCTA, false, primaryCTAStateColors, (Function0) objN, mVar, 0, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroWithoutDateComposable$lambda$0$0$2$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroWithoutDateComposable$lambda$1(androidx.compose.ui.e eVar, MAGenieIntroWithoutDateModel mAGenieIntroWithoutDateModel, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        MAGenieIntroWithoutDateComposable(eVar, mAGenieIntroWithoutDateModel, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
