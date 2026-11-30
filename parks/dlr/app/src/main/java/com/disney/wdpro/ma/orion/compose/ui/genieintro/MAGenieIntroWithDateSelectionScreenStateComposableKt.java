package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c1.v7;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.jetpack.compose.composable.MAIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.MAIconWithTextComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.MATextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.semantics.MAComposeSemanticsConstants;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.util.Streams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.v4;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\u001a_\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017²\u0006\u000e\u0010\u0015\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel;", MMEConstants.ML_MODEL, "Lkotlin/Function1;", "", "", "enablePullToRefresh", "isRefreshing", "Lkotlin/Function0;", "accessibleRefreshListener", "infoCollapsedListener", "GenieIntroWithDateSelectionScreenStateComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "", "accessibilityText", "clickListener", "MAGenieIntroPTRAccessibleComposable", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "LOADER_TAG", "Ljava/lang/String;", "infoCollapsed", "ptrState", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAGenieIntroWithDateSelectionScreenStateComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAGenieIntroWithDateSelectionScreenStateComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateSelectionScreenStateComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,250:1\n1282#2,6:251\n1282#2,6:257\n1282#2,6:263\n1282#2,6:269\n1282#2,6:275\n1282#2,6:282\n1282#2,6:289\n1282#2,6:295\n1282#2,6:301\n1282#2,6:355\n1282#2,6:361\n75#3:281\n113#4:288\n113#4:353\n113#4:354\n113#4:367\n113#4:368\n113#4:369\n85#5:307\n117#5,2:308\n85#5:310\n70#6:311\n66#6,10:312\n77#6:352\n80#7,6:322\n87#7,3:337\n90#7,2:346\n94#7:351\n391#8,9:328\n400#8,3:348\n4360#9,6:340\n*S KotlinDebug\n*F\n+ 1 MAGenieIntroWithDateSelectionScreenStateComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateSelectionScreenStateComposableKt\n*L\n58#1:251,6\n62#1:257,6\n69#1:263,6\n76#1:269,6\n183#1:275,6\n197#1:282,6\n204#1:289,6\n214#1:295,6\n209#1:301,6\n118#1:355,6\n125#1:361,6\n196#1:281\n203#1:288\n115#1:353\n116#1:354\n146#1:367\n147#1:368\n155#1:369\n58#1:307\n58#1:308,2\n62#1:310\n78#1:311\n78#1:312,10\n78#1:352\n78#1:322,6\n78#1:337,3\n78#1:346,2\n78#1:351\n78#1:328,9\n78#1:348,3\n78#1:340,6\n*E\n"})
public final class MAGenieIntroWithDateSelectionScreenStateComposableKt {

    @NotNull
    private static final String LOADER_TAG = "MAGenieIntroWithDateLoader";

    public static final void GenieIntroWithDateSelectionScreenStateComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAGenieIntroWithDateModel mAGenieIntroWithDateModel, @NotNull final Function1<? super Boolean, Unit> function1, final boolean z, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super Boolean, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(mAGenieIntroWithDateModel, MMEConstants.ML_MODEL);
        Intrinsics.checkNotNullParameter(function1, "enablePullToRefresh");
        Intrinsics.checkNotNullParameter(function0, "accessibleRefreshListener");
        Intrinsics.checkNotNullParameter(function2, "infoCollapsedListener");
        n1.m mVarA = mVar.A(-650921374);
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
            i3 |= mVarA.P(mAGenieIntroWithDateModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.t(z) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= mVarA.P(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (mVarA.e((74899 & i3) != 74898, i3 & 1)) {
            final androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-650921374, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.GenieIntroWithDateSelectionScreenStateComposable (MAGenieIntroWithDateSelectionScreenStateComposable.kt:56)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.valueOf(mAGenieIntroWithDateModel.getLearnMore().getInfoCollapsed()), (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final n1.b2 b2Var = (n1.b2) objN;
            final LazyListState lazyListStateC = androidx.compose.foundation.lazy.b.c(0, 0, mVarA, 0, 3);
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = j4.d(new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.r1
                    public final Object invoke() {
                        return Boolean.valueOf(MAGenieIntroWithDateSelectionScreenStateComposableKt.GenieIntroWithDateSelectionScreenStateComposable$lambda$3$0(lazyListStateC));
                    }
                });
                mVarA.G(objN2);
            }
            v4 v4Var = (v4) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = f0.l.a();
                mVarA.G(objN3);
            }
            final f0.m mVar3 = (f0.m) objN3;
            function1.invoke(Boolean.valueOf(GenieIntroWithDateSelectionScreenStateComposable$lambda$4(v4Var)));
            androidx.compose.ui.e eVarF = i3.f(eVar4, 0.0f, 1, (Object) null);
            boolean zP = mVarA.P(mAGenieIntroWithDateModel) | ((57344 & i3) == 16384) | ((i3 & 14) == 4) | ((458752 & i3) == 131072);
            Object objN4 = mVarA.N();
            if (zP || objN4 == aVar.a()) {
                Function1 function3 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.s1
                    public final Object invoke(Object obj) {
                        return MAGenieIntroWithDateSelectionScreenStateComposableKt.GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0(mAGenieIntroWithDateModel, function0, eVar4, mVar3, function2, b2Var, (LazyListScope) obj);
                    }
                };
                mVarA.G(function3);
                objN4 = function3;
            }
            LazyDslKt.LazyColumn(eVarF, lazyListStateC, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (d0.w0) null, false, (OverscrollEffect) null, (Function1) objN4, mVarA, 0, 508);
            mVar2 = mVarA;
            if (z) {
                mVar2.s(183212066);
                androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.q(androidx.compose.ui.graphics.i0.b.k(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                Object objN5 = mVar2.N();
                if (objN5 == aVar.a()) {
                    objN5 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.t1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVar2.G(objN5);
                }
                OrionVistaLoaderComposableKt.OrionVistaLoaderComposable(LOADER_TAG, "GenieIntroWithDateSelectionScreenStateComposable", androidx.compose.foundation.z.f(eVarD, mVar3, (androidx.compose.foundation.e1) null, false, (String) null, (g3.j) null, (Function0) objN5, 28, (Object) null), mAGenieIntroWithDateModel.getLoaderText(), mAGenieIntroWithDateModel.getElapsedLoaderText(), mAGenieIntroWithDateModel.getElapsedThresholdSeconds(), null, null, mVar2, 54, 192);
            } else {
                mVar2.s(176130240);
            }
            mVar2.q();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.u1
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroWithDateSelectionScreenStateComposableKt.GenieIntroWithDateSelectionScreenStateComposable$lambda$8(eVar3, mAGenieIntroWithDateModel, function1, z, function0, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean GenieIntroWithDateSelectionScreenStateComposable$lambda$1(n1.b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void GenieIntroWithDateSelectionScreenStateComposable$lambda$2(n1.b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GenieIntroWithDateSelectionScreenStateComposable$lambda$3$0(LazyListState lazyListState) {
        return lazyListState.getFirstVisibleItemIndex() == 0 && lazyListState.getFirstVisibleItemScrollOffset() == 0;
    }

    private static final boolean GenieIntroWithDateSelectionScreenStateComposable$lambda$4(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0(final MAGenieIntroWithDateModel mAGenieIntroWithDateModel, final Function0 function0, final androidx.compose.ui.e eVar, final f0.m mVar, final Function1 function1, final n1.b2 b2Var, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-1357747529, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.x1
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MAGenieIntroWithDateSelectionScreenStateComposableKt.GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0$0(mAGenieIntroWithDateModel, function0, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-1216647314, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.m1
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MAGenieIntroWithDateSelectionScreenStateComposableKt.GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0$1(mAGenieIntroWithDateModel, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        ComposableSingletons$MAGenieIntroWithDateSelectionScreenStateComposableKt composableSingletons$MAGenieIntroWithDateSelectionScreenStateComposableKt = ComposableSingletons$MAGenieIntroWithDateSelectionScreenStateComposableKt.INSTANCE;
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$MAGenieIntroWithDateSelectionScreenStateComposableKt.m297getLambda$582348305$orion_compose_ui_release(), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(51950704, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.n1
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MAGenieIntroWithDateSelectionScreenStateComposableKt.GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0$2(mAGenieIntroWithDateModel, eVar, mVar, function1, b2Var, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        if (GenieIntroWithDateSelectionScreenStateComposable$lambda$1(b2Var)) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, composableSingletons$MAGenieIntroWithDateSelectionScreenStateComposableKt.m296getLambda$1568601253$orion_compose_ui_release(), 3, (Object) null);
        } else {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(2095870866, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.o1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MAGenieIntroWithDateSelectionScreenStateComposableKt.GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0$3(mAGenieIntroWithDateModel, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0$0(MAGenieIntroWithDateModel mAGenieIntroWithDateModel, Function0 function0, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1357747529, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.GenieIntroWithDateSelectionScreenStateComposable.<anonymous>.<anonymous>.<anonymous> (MAGenieIntroWithDateSelectionScreenStateComposable.kt:77)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            MAGenieIntroLandingImageComposableKt.MAGenieIntroLandingImageComposable(androidx.compose.foundation.layout.k.b(i3.h(aVar, 0.0f, 1, (Object) null), 1.7777778f, false, 2, (Object) null), new MAGenieIntroLandingImageModel(mAGenieIntroWithDateModel.getHeroAsset(), mAGenieIntroWithDateModel.getHeroAssetAccessibility(), mAGenieIntroWithDateModel.getHeroAssetPlaceholder()), mVar, 6, 0);
            MAGenieIntroPTRAccessibleComposable(mAGenieIntroWithDateModel.getPullToRefreshAccessibility(), function0, mVar, 0);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0$1(MAGenieIntroWithDateModel mAGenieIntroWithDateModel, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1216647314, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.GenieIntroWithDateSelectionScreenStateComposable.<anonymous>.<anonymous>.<anonymous> (MAGenieIntroWithDateSelectionScreenStateComposable.kt:96)");
            }
            MAGenieIntroDateSelectionSectionComposableKt.MAGenieIntroDateSelectionSectionComposable(null, mAGenieIntroWithDateModel.getDateSectionModel(), mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0$2(MAGenieIntroWithDateModel mAGenieIntroWithDateModel, androidx.compose.ui.e eVar, f0.m mVar, final Function1 function1, final n1.b2 b2Var, i0.h hVar, n1.m mVar2, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar2.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(51950704, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.GenieIntroWithDateSelectionScreenStateComposable.<anonymous>.<anonymous>.<anonymous> (MAGenieIntroWithDateSelectionScreenStateComposable.kt:111)");
            }
            final MAGenieIntroWithDateModel.MAGenieIntroLearnMoreModel learnMore = mAGenieIntroWithDateModel.getLearnMore();
            androidx.compose.ui.e eVarR = p2.r(p2.p(eVar, x3.h.h(16), 0.0f, 2, (Object) null), 0.0f, x3.h.h(24), 0.0f, 0.0f, 13, (Object) null);
            boolean zChanged = mVar2.changed(function1);
            Object objN = mVar2.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.v1
                    public final Object invoke() {
                        return MAGenieIntroWithDateSelectionScreenStateComposableKt.GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0$2$0$0(function1, b2Var);
                    }
                };
                mVar2.G(objN);
            }
            androidx.compose.ui.e eVarF = androidx.compose.foundation.z.f(eVarR, mVar, (androidx.compose.foundation.e1) null, false, (String) null, (g3.j) null, (Function0) objN, 28, (Object) null);
            boolean zP = mVar2.P(learnMore);
            Object objN2 = mVar2.N();
            if (zP || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.w1
                    public final Object invoke(Object obj) {
                        return MAGenieIntroWithDateSelectionScreenStateComposableKt.GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0$2$1$0(learnMore, b2Var, (g3.g0) obj);
                    }
                };
                mVar2.G(objN2);
            }
            MAIconWithTextComposableKt.MAIconWithTextComposable(g3.u.e(eVarF, true, (Function1) objN2), new MAIconConfiguration(x3.h.h(18), GenieIntroWithDateSelectionScreenStateComposable$lambda$1(b2Var) ? learnMore.getCollapsed().getAsset() : learnMore.getExpanded().getAsset(), x3.h.h(8), (DefaultConstructorMarker) null), new MATextContentConfiguration(TextWithAccessibility.copy$default(mAGenieIntroWithDateModel.getLearnMore().getText(), (String) null, "", 1, (Object) null), MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, (n3.m) null, 16, (DefaultConstructorMarker) null), mVar2, (MAIconConfiguration.$stable << 3) | (MATextContentConfiguration.$stable << 6), 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0$2$0$0(Function1 function1, n1.b2 b2Var) {
        GenieIntroWithDateSelectionScreenStateComposable$lambda$2(b2Var, !GenieIntroWithDateSelectionScreenStateComposable$lambda$1(b2Var));
        function1.invoke(Boolean.valueOf(GenieIntroWithDateSelectionScreenStateComposable$lambda$1(b2Var)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0$2$1$0(MAGenieIntroWithDateModel.MAGenieIntroLearnMoreModel mAGenieIntroLearnMoreModel, n1.b2 b2Var, g3.g0 g0Var) {
        String description;
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        if (GenieIntroWithDateSelectionScreenStateComposable$lambda$1(b2Var)) {
            description = mAGenieIntroLearnMoreModel.getCollapsed().getDescription();
            if (description == null) {
                description = MAComposeSemanticsConstants.COLLAPSED_STATE_DESCRIPTION;
            }
        } else {
            description = mAGenieIntroLearnMoreModel.getExpanded().getDescription();
            if (description == null) {
                description = MAComposeSemanticsConstants.EXPANDED_STATE_DESCRIPTION;
            }
        }
        g3.d0.v0(g0Var, description);
        g3.d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GenieIntroWithDateSelectionScreenStateComposable$lambda$6$0$3(MAGenieIntroWithDateModel mAGenieIntroWithDateModel, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2095870866, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.GenieIntroWithDateSelectionScreenStateComposable.<anonymous>.<anonymous>.<anonymous> (MAGenieIntroWithDateSelectionScreenStateComposable.kt:153)");
            }
            MAGenieIntroInformationComposableKt.MAGenieIntroInformationComposable(p2.r(androidx.compose.ui.e.a, 0.0f, 0.0f, 0.0f, x3.h.h(8), 7, (Object) null), mAGenieIntroWithDateModel.getLearnMore().getInformationModel(), mAGenieIntroWithDateModel.getLearnMore().getLinkAction(), mVar, 6, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GenieIntroWithDateSelectionScreenStateComposable$lambda$8(androidx.compose.ui.e eVar, MAGenieIntroWithDateModel mAGenieIntroWithDateModel, Function1 function1, boolean z, Function0 function0, Function1 function2, int i, int i2, n1.m mVar, int i3) {
        GenieIntroWithDateSelectionScreenStateComposable(eVar, mAGenieIntroWithDateModel, function1, z, function0, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void MAGenieIntroPTRAccessibleComposable(final String str, final Function0<Unit> function0, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(457772586);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(457772586, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MAGenieIntroPTRAccessibleComposable (MAGenieIntroWithDateSelectionScreenStateComposable.kt:194)");
            }
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                Object systemService = context.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                objN = new MADefaultAccessibilityManager((AccessibilityManager) systemService);
                mVarA.G(objN);
            }
            final MADefaultAccessibilityManager mADefaultAccessibilityManager = (MADefaultAccessibilityManager) objN;
            androidx.compose.ui.e eVarI = i3.i(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), x3.h.h(18));
            boolean z = (i2 & 14) == 4;
            Object objN2 = mVarA.N();
            if (z || objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.l1
                    public final Object invoke(Object obj) {
                        return MAGenieIntroWithDateSelectionScreenStateComposableKt.MAGenieIntroPTRAccessibleComposable$lambda$1$0(str, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarC = g3.u.c(eVarI, (Function1) objN2);
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = f0.l.a();
                mVarA.G(objN3);
            }
            f0.m mVar2 = (f0.m) objN3;
            boolean zP = mVarA.P(mADefaultAccessibilityManager) | ((i2 & 112) == 32);
            Object objN4 = mVarA.N();
            if (zP || objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.p1
                    public final Object invoke() {
                        return MAGenieIntroWithDateSelectionScreenStateComposableKt.MAGenieIntroPTRAccessibleComposable$lambda$3$0(mADefaultAccessibilityManager, function0);
                    }
                };
                mVarA.G(objN4);
            }
            v7.c(androidx.compose.foundation.z.f(eVarC, mVar2, (androidx.compose.foundation.e1) null, false, (String) null, (g3.j) null, (Function0) objN4, 28, (Object) null), (androidx.compose.ui.graphics.x1) null, androidx.compose.ui.graphics.i0.b.i(), 0L, (androidx.compose.foundation.t) null, 0.0f, ComposableSingletons$MAGenieIntroWithDateSelectionScreenStateComposableKt.INSTANCE.getLambda$2029050990$orion_compose_ui_release(), mVarA, 1573248, 58);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.q1
                public final Object invoke(Object obj, Object obj2) {
                    return MAGenieIntroWithDateSelectionScreenStateComposableKt.MAGenieIntroPTRAccessibleComposable$lambda$4(str, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroPTRAccessibleComposable$lambda$1$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, str);
        g3.d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroPTRAccessibleComposable$lambda$3$0(MADefaultAccessibilityManager mADefaultAccessibilityManager, Function0 function0) {
        if (mADefaultAccessibilityManager.isScreenReaderOn()) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAGenieIntroPTRAccessibleComposable$lambda$4(String str, Function0 function0, int i, n1.m mVar, int i2) {
        MAGenieIntroPTRAccessibleComposable(str, function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
