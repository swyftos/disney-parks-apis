package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import c1.v7;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.ExperienceCardComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.OrionModifyExperienceCardDataConfig;
import com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.usecase.OrionSomethingWentWrongScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.usecase.OrionSomethingWentWrongScreenConfig;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionClosedExperienceComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionClosedExperienceDataConfig;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionModifyExperienceSectionHeaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionModifyExperienceSectionSubHeaderComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionNoExperiencesComposableKt;
import com.disney.wdpro.ma.orion.ui.common.debug.SomethingWentWrongDebugHelper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import d0.w0;
import j3.g3;
import j3.o0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.j4;
import n1.v4;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aM\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\u00020\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014²\u0006\f\u0010\u0013\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "state", "Lkotlin/Function0;", "", "experiencesFinishedLoading", "Lkotlin/Function1;", "", "enablePullToRefresh", "Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;", "somethingWentWrongDebugHelper", "OrionFlexModsModifyExperienceScreenComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/ma/orion/ui/common/debug/SomethingWentWrongDebugHelper;Ln1/m;II)V", "Preview_OrionFlexModsModifyExperienceScreenComposable", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;Ln1/m;I)V", "", "LOADER_TAG", "Ljava/lang/String;", "ptrState", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsModifyExperienceScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsModifyExperienceScreenComposable.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,276:1\n1282#2,6:277\n1282#2,6:283\n1282#2,6:289\n1282#2,6:296\n1282#2,6:302\n1282#2,6:320\n85#3:295\n1563#4:308\n1634#4,3:309\n1563#4:312\n1634#4,3:313\n1563#4:316\n1634#4,3:317\n113#5:326\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsModifyExperienceScreenComposable.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenComposableKt\n*L\n71#1:277,6\n267#1:283,6\n268#1:289,6\n94#1:296,6\n113#1:302,6\n228#1:320,6\n71#1:295\n154#1:308\n154#1:309,3\n185#1:312\n185#1:313,3\n214#1:316\n214#1:317,3\n231#1:326\n*E\n"})
public final class OrionFlexModsModifyExperienceScreenComposableKt {

    @NotNull
    private static final String LOADER_TAG = "OrionFlexModsModifyExperienceLoader";

    public static final void OrionFlexModsModifyExperienceScreenComposable(@Nullable androidx.compose.ui.e eVar, @Nullable final OrionFlexModsModifyExperienceFragmentViewModel.UiState uiState, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super Boolean, Unit> function1, @NotNull final SomethingWentWrongDebugHelper somethingWentWrongDebugHelper, @Nullable n1.m mVar, final int i, final int i2) {
        final androidx.compose.ui.e eVar2;
        int i3;
        OrionFlexModsModifyExperienceFragmentViewModel.UiState uiState2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(function0, "experiencesFinishedLoading");
        Intrinsics.checkNotNullParameter(function1, "enablePullToRefresh");
        Intrinsics.checkNotNullParameter(somethingWentWrongDebugHelper, "somethingWentWrongDebugHelper");
        n1.m mVarA = mVar.A(578795121);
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
            uiState2 = uiState;
            i3 |= mVarA.changed(uiState2) ? 32 : 16;
        } else {
            uiState2 = uiState;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= (32768 & i) == 0 ? mVarA.changed(somethingWentWrongDebugHelper) : mVarA.P(somethingWentWrongDebugHelper) ? 16384 : 8192;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            if (i4 != 0) {
                eVar2 = androidx.compose.ui.e.a;
            }
            if (n1.w.P()) {
                n1.w.Y(578795121, i3, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenComposable (OrionFlexModsModifyExperienceScreenComposable.kt:68)");
            }
            final LazyListState lazyListStateC = androidx.compose.foundation.lazy.b.c(0, 0, mVarA, 0, 3);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = j4.d(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.y
                    public final Object invoke() {
                        return Boolean.valueOf(OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$0$0(lazyListStateC));
                    }
                });
                mVarA.G(objN);
            }
            function1.invoke(Boolean.valueOf(OrionFlexModsModifyExperienceScreenComposable$lambda$1((v4) objN)));
            final OrionFlexModsModifyExperienceFragmentViewModel.UiState uiState3 = uiState2;
            mVar2 = mVarA;
            v7.c(i3.f(eVar2, 0.0f, 1, (Object) null), (x1) null, k0.d(4294967295L), 0L, (androidx.compose.foundation.t) null, 0.0f, v1.v.e(-431219019, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.z
                public final Object invoke(Object obj, Object obj2) {
                    return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2(uiState3, function0, somethingWentWrongDebugHelper, eVar2, lazyListStateC, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVar2, 1573248, 58);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        final androidx.compose.ui.e eVar3 = eVar2;
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.a0
                public final Object invoke(Object obj, Object obj2) {
                    return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$3(eVar3, uiState, function0, function1, somethingWentWrongDebugHelper, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OrionFlexModsModifyExperienceScreenComposable$lambda$0$0(LazyListState lazyListState) {
        return lazyListState.getFirstVisibleItemIndex() == 0 && lazyListState.getFirstVisibleItemScrollOffset() == 0;
    }

    private static final boolean OrionFlexModsModifyExperienceScreenComposable$lambda$1(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2(final OrionFlexModsModifyExperienceFragmentViewModel.UiState uiState, Function0 function0, final SomethingWentWrongDebugHelper somethingWentWrongDebugHelper, androidx.compose.ui.e eVar, LazyListState lazyListState, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-431219019, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenComposable.<anonymous> (OrionFlexModsModifyExperienceScreenComposable.kt:84)");
            }
            if (uiState instanceof OrionFlexModsModifyExperienceFragmentViewModel.UiState.AvailabilityServiceFailure) {
                mVar.s(-198520807);
                function0.invoke();
                OrionFlexModsModifyExperienceFragmentViewModel.UiState.AvailabilityServiceFailure availabilityServiceFailure = (OrionFlexModsModifyExperienceFragmentViewModel.UiState.AvailabilityServiceFailure) uiState;
                OrionSomethingWentWrongScreenConfig orionSomethingWentWrongScreenConfig = new OrionSomethingWentWrongScreenConfig(availabilityServiceFailure.getScreenContent().getTitle(), availabilityServiceFailure.getScreenContent().getDescription(), availabilityServiceFailure.getScreenContent().getRetryLinkText(), (MAAssetType) null, 8, (DefaultConstructorMarker) null);
                boolean zP = mVar.P(somethingWentWrongDebugHelper) | mVar.changed(uiState);
                Object objN = mVar.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.t
                        public final Object invoke() {
                            return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2$0$0(somethingWentWrongDebugHelper, uiState);
                        }
                    };
                    mVar.G(objN);
                }
                OrionSomethingWentWrongScreenComposableKt.OrionSomethingWentWrongScreenComposable((androidx.compose.ui.e) null, orionSomethingWentWrongScreenConfig, (Function0) objN, availabilityServiceFailure.getReloadTipBoardTask(), mVar, OrionSomethingWentWrongScreenConfig.$stable << 3, 1);
                mVar.q();
            } else if (uiState instanceof OrionFlexModsModifyExperienceFragmentViewModel.UiState.NoExperiences) {
                mVar.s(-2084590250);
                OrionFlexModsModifyExperienceFragmentViewModel.UiState.NoExperiences noExperiences = (OrionFlexModsModifyExperienceFragmentViewModel.UiState.NoExperiences) uiState;
                OrionNoExperiencesComposableKt.OrionNoExperiencesComposable(noExperiences.getScreenContent().getIcon(), noExperiences.getScreenContent().getMessage(), mVar, 0);
                mVar.q();
            } else if (uiState instanceof OrionFlexModsModifyExperienceFragmentViewModel.UiState.Error) {
                mVar.s(-197639477);
                mVar.q();
            } else if (uiState instanceof OrionFlexModsModifyExperienceFragmentViewModel.UiState.ExperiencesRetrieved) {
                mVar.s(-197375605);
                function0.invoke();
                final OrionFlexModsModifyExperienceFragmentViewModel.UiState.ExperiencesRetrieved experiencesRetrieved = (OrionFlexModsModifyExperienceFragmentViewModel.UiState.ExperiencesRetrieved) uiState;
                boolean zP2 = mVar.P(experiencesRetrieved);
                Object objN2 = mVar.N();
                if (zP2 || objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.u
                        public final Object invoke(Object obj) {
                            return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0(experiencesRetrieved, (LazyListScope) obj);
                        }
                    };
                    mVar.G(objN2);
                }
                LazyDslKt.LazyColumn(eVar, lazyListState, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN2, mVar, 0, 508);
                mVar.q();
            } else if (Intrinsics.areEqual(uiState, OrionFlexModsModifyExperienceFragmentViewModel.UiState.Initialized.INSTANCE)) {
                mVar.s(-190457397);
                mVar.q();
            } else if (uiState instanceof OrionFlexModsModifyExperienceFragmentViewModel.UiState.Loading) {
                mVar.s(-190419205);
                OrionVistaLoaderComposableKt.OrionVistaLoaderComposable(LOADER_TAG, "OrionFlexModsModifyExperienceScreenComposable", i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), ((OrionFlexModsModifyExperienceFragmentViewModel.UiState.Loading) uiState).getLoadingText(), (TextWithAccessibility) null, (Long) null, (com.disney.wdpro.support.radial_spinner.h) null, (com.disney.wdpro.analytics.t.b) null, mVar, 438, 240);
                mVar.q();
            } else if (Intrinsics.areEqual(uiState, OrionFlexModsModifyExperienceFragmentViewModel.UiState.OnAccessibleRefresh.INSTANCE)) {
                mVar.s(-190089365);
                mVar.q();
            } else {
                if (uiState != null) {
                    mVar.s(-2084607906);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(-190066549);
                mVar.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2$0$0(SomethingWentWrongDebugHelper somethingWentWrongDebugHelper, OrionFlexModsModifyExperienceFragmentViewModel.UiState uiState) {
        somethingWentWrongDebugHelper.log(new SomethingWentWrongDebugHelper.DebugInfo(((OrionFlexModsModifyExperienceFragmentViewModel.UiState.AvailabilityServiceFailure) uiState).getThrowable()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0(final OrionFlexModsModifyExperienceFragmentViewModel.UiState.ExperiencesRetrieved experiencesRetrieved, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        final OrionModifyExperienceCardDataConfig currentExperienceItem = experiencesRetrieved.getCurrentExperienceItem();
        if (currentExperienceItem != null) {
            LazyListScope.stickyHeader$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1339779668, true, new Function4() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.r
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$0$0(experiencesRetrieved, (i0.h) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }), 3, (Object) null);
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-1764252704, true, new Function3() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.b0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$0$1(currentExperienceItem, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
        }
        if (!experiencesRetrieved.getPreferredExperienceItems().isEmpty() || !experiencesRetrieved.getOtherExperienceItems().isEmpty()) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableSingletons$OrionFlexModsModifyExperienceScreenComposableKt.INSTANCE.getLambda$502141253$orion_ui_release(), 3, (Object) null);
            LazyListScope.stickyHeader$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1897343929, true, new Function4() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.c0
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$1(experiencesRetrieved, (i0.h) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }), 3, (Object) null);
        }
        if (!experiencesRetrieved.getPreferredExperienceItems().isEmpty()) {
            if (experiencesRetrieved.getDisplaySubsectionHeadings()) {
                LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(440563507, true, new Function3() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.d0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$2(experiencesRetrieved, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, (Object) null);
            }
            List<OrionModifyExperienceCardDataConfig> preferredExperienceItems = experiencesRetrieved.getPreferredExperienceItems();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(preferredExperienceItems, 10));
            for (final OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig : preferredExperienceItems) {
                LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-1828417970, true, new Function3() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.e0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$3$0(orionModifyExperienceCardDataConfig, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, (Object) null);
                LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableSingletons$OrionFlexModsModifyExperienceScreenComposableKt.INSTANCE.m311getLambda$2109746441$orion_ui_release(), 3, (Object) null);
                arrayList.add(Unit.INSTANCE);
            }
        }
        if (!experiencesRetrieved.getOtherExperienceItems().isEmpty()) {
            if (experiencesRetrieved.getDisplaySubsectionHeadings()) {
                LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(35275730, true, new Function3() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.f0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$4(experiencesRetrieved, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, (Object) null);
            }
            List<OrionModifyExperienceCardDataConfig> otherExperienceItems = experiencesRetrieved.getOtherExperienceItems();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(otherExperienceItems, 10));
            for (final OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig2 : otherExperienceItems) {
                LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(2061261549, true, new Function3() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.g0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$5$0(orionModifyExperienceCardDataConfig2, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, (Object) null);
                LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableSingletons$OrionFlexModsModifyExperienceScreenComposableKt.INSTANCE.getLambda$1779933078$orion_ui_release(), 3, (Object) null);
                arrayList2.add(Unit.INSTANCE);
            }
        }
        if (experiencesRetrieved.getUnavailableItems() != null && !experiencesRetrieved.getUnavailableItems().isEmpty()) {
            LazyListScope.stickyHeader$default(lazyListScope, (Object) null, (Object) null, v1.v.c(170092000, true, new Function4() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.h0
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$6(experiencesRetrieved, (i0.h) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }), 3, (Object) null);
            List<OrionClosedExperienceDataConfig> unavailableItems = experiencesRetrieved.getUnavailableItems();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(unavailableItems, 10));
            for (final OrionClosedExperienceDataConfig orionClosedExperienceDataConfig : unavailableItems) {
                LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(89395402, true, new Function3() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.i0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$7$0(orionClosedExperienceDataConfig, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, (Object) null);
                LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableSingletons$OrionFlexModsModifyExperienceScreenComposableKt.INSTANCE.m310getLambda$1523183117$orion_ui_release(), 3, (Object) null);
                arrayList3.add(Unit.INSTANCE);
            }
        }
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1811610048, true, new Function3() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.j0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$8(experiencesRetrieved, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$0$0(OrionFlexModsModifyExperienceFragmentViewModel.UiState.ExperiencesRetrieved experiencesRetrieved, i0.h hVar, int i, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(hVar, "$this$stickyHeader");
        if (mVar.e((i2 & 129) != 128, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1339779668, i2, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionFlexModsModifyExperienceScreenComposable.kt:116)");
            }
            OrionModifyExperienceSectionHeaderComposableKt.OrionModifyExperienceSectionHeaderComposable((androidx.compose.ui.e) null, experiencesRetrieved.getHeaders().getSelectNewTime(), mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$0$1(OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1764252704, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionFlexModsModifyExperienceScreenComposable.kt:122)");
            }
            ExperienceCardComposableKt.ModifyExperienceCardComposable(new OrionModifyExperienceCardDataConfig(orionModifyExperienceCardDataConfig.getDetailsContent(), (OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetInfo) null, (TextWithAccessibility) null, orionModifyExperienceCardDataConfig.getBookedTime(), orionModifyExperienceCardDataConfig.getStandBy(), orionModifyExperienceCardDataConfig.getFlex(), orionModifyExperienceCardDataConfig.getOnClick(), 6, (DefaultConstructorMarker) null), mVar, OrionModifyExperienceCardDataConfig.$stable);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$1(OrionFlexModsModifyExperienceFragmentViewModel.UiState.ExperiencesRetrieved experiencesRetrieved, i0.h hVar, int i, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(hVar, "$this$stickyHeader");
        if (mVar.e((i2 & 129) != 128, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1897343929, i2, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionFlexModsModifyExperienceScreenComposable.kt:140)");
            }
            OrionModifyExperienceSectionHeaderComposableKt.OrionModifyExperienceSectionHeaderComposable((androidx.compose.ui.e) null, experiencesRetrieved.getHeaders().getSelectNewExperience(), mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$2(OrionFlexModsModifyExperienceFragmentViewModel.UiState.ExperiencesRetrieved experiencesRetrieved, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(440563507, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionFlexModsModifyExperienceScreenComposable.kt:147)");
            }
            OrionModifyExperienceSectionSubHeaderComposableKt.OrionModifyExperienceSectionSubHeaderComposable((androidx.compose.ui.e) null, experiencesRetrieved.getSubHeaders().getMyTopPicks(), mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$3$0(OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1828417970, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionFlexModsModifyExperienceScreenComposable.kt:157)");
            }
            ExperienceCardComposableKt.ModifyExperienceCardComposable(new OrionModifyExperienceCardDataConfig(orionModifyExperienceCardDataConfig.getDetailsContent(), (OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetInfo) null, (TextWithAccessibility) null, (OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetWithText) null, orionModifyExperienceCardDataConfig.getStandBy(), orionModifyExperienceCardDataConfig.getFlex(), orionModifyExperienceCardDataConfig.getOnClick(), 14, (DefaultConstructorMarker) null), mVar, OrionModifyExperienceCardDataConfig.$stable);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$4(OrionFlexModsModifyExperienceFragmentViewModel.UiState.ExperiencesRetrieved experiencesRetrieved, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(35275730, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionFlexModsModifyExperienceScreenComposable.kt:178)");
            }
            OrionModifyExperienceSectionSubHeaderComposableKt.OrionModifyExperienceSectionSubHeaderComposable((androidx.compose.ui.e) null, experiencesRetrieved.getSubHeaders().getOtherExperience(), mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$5$0(OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2061261549, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionFlexModsModifyExperienceScreenComposable.kt:187)");
            }
            ExperienceCardComposableKt.ModifyExperienceCardComposable(new OrionModifyExperienceCardDataConfig(orionModifyExperienceCardDataConfig.getDetailsContent(), orionModifyExperienceCardDataConfig.getAssetInfo(), orionModifyExperienceCardDataConfig.getErrorReason(), (OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetWithText) null, orionModifyExperienceCardDataConfig.getStandBy(), orionModifyExperienceCardDataConfig.getFlex(), orionModifyExperienceCardDataConfig.getOnClick(), 8, (DefaultConstructorMarker) null), mVar, OrionModifyExperienceCardDataConfig.$stable);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$6(OrionFlexModsModifyExperienceFragmentViewModel.UiState.ExperiencesRetrieved experiencesRetrieved, i0.h hVar, int i, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(hVar, "$this$stickyHeader");
        if (mVar.e((i2 & 129) != 128, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(170092000, i2, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionFlexModsModifyExperienceScreenComposable.kt:208)");
            }
            OrionModifyExperienceSectionHeaderComposableKt.OrionModifyExperienceSectionHeaderComposable((androidx.compose.ui.e) null, experiencesRetrieved.getHeaders().getUnavailable(), mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$7$0(OrionClosedExperienceDataConfig orionClosedExperienceDataConfig, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(89395402, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionFlexModsModifyExperienceScreenComposable.kt:215)");
            }
            OrionClosedExperienceComposableKt.OrionClosedExperienceComposable(orionClosedExperienceDataConfig, 0L, mVar, OrionClosedExperienceDataConfig.$stable, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$8(final OrionFlexModsModifyExperienceFragmentViewModel.UiState.ExperiencesRetrieved experiencesRetrieved, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1811610048, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionFlexModsModifyExperienceScreenComposable.kt:225)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            boolean zP = mVar.P(experiencesRetrieved);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.s
                    public final Object invoke(Object obj) {
                        return OrionFlexModsModifyExperienceScreenComposableKt.OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$8$0$0(experiencesRetrieved, (g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            float f = 16;
            androidx.compose.ui.e eVarQ = p2.q(g3.u.f(aVar, false, (Function1) objN, 1, (Object) null), x3.h.h(f), x3.h.h(12), x3.h.h(f), x3.h.h(f));
            String text = experiencesRetrieved.getLegalDisclaimer().getText();
            g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null);
            u3.j.a aVar2 = u3.j.b;
            oa.l(text, eVarQ, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar2.f()), 0L, 0, false, 0, 0, (Function1) null, g3.c(g3Var, 0L, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, aVar2.a(), 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null), mVar, 0, 0, 65020);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$2$1$0$0$8$0$0(OrionFlexModsModifyExperienceFragmentViewModel.UiState.ExperiencesRetrieved experiencesRetrieved, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, experiencesRetrieved.getLegalDisclaimer().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsModifyExperienceScreenComposable$lambda$3(androidx.compose.ui.e eVar, OrionFlexModsModifyExperienceFragmentViewModel.UiState uiState, Function0 function0, Function1 function1, SomethingWentWrongDebugHelper somethingWentWrongDebugHelper, int i, int i2, n1.m mVar, int i3) {
        OrionFlexModsModifyExperienceScreenComposable(eVar, uiState, function0, function1, somethingWentWrongDebugHelper, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void Preview_OrionFlexModsModifyExperienceScreenComposable(@NotNull OrionFlexModsModifyExperienceFragmentViewModel.UiState uiState, @Nullable n1.m mVar, final int i) {
        int i2;
        final OrionFlexModsModifyExperienceFragmentViewModel.UiState uiState2;
        Intrinsics.checkNotNullParameter(uiState, "state");
        n1.m mVarA = mVar.A(1923431724);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(uiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1923431724, i2, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.Preview_OrionFlexModsModifyExperienceScreenComposable (OrionFlexModsModifyExperienceScreenComposable.kt:263)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.v
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.w
                    public final Object invoke(Object obj) {
                        return OrionFlexModsModifyExperienceScreenComposableKt.Preview_OrionFlexModsModifyExperienceScreenComposable$lambda$1$0(((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN2);
            }
            uiState2 = uiState;
            OrionFlexModsModifyExperienceScreenComposable(null, uiState2, function0, (Function1) objN2, new SomethingWentWrongDebugHelper() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenComposableKt.Preview_OrionFlexModsModifyExperienceScreenComposable.3
                @Override // com.disney.wdpro.ma.orion.ui.common.debug.SomethingWentWrongDebugHelper
                public void log(SomethingWentWrongDebugHelper.DebugInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                }
            }, mVarA, ((i2 << 3) & 112) | 3456, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            uiState2 = uiState;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.x
                public final Object invoke(Object obj, Object obj2) {
                    return OrionFlexModsModifyExperienceScreenComposableKt.Preview_OrionFlexModsModifyExperienceScreenComposable$lambda$2(uiState2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_OrionFlexModsModifyExperienceScreenComposable$lambda$1$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_OrionFlexModsModifyExperienceScreenComposable$lambda$2(OrionFlexModsModifyExperienceFragmentViewModel.UiState uiState, int i, n1.m mVar, int i2) {
        Preview_OrionFlexModsModifyExperienceScreenComposable(uiState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
