package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components;

import android.os.Bundle;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStory;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryError;
import com.disney.wdpro.opp.dine.mvvm.core.theme.ThemeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.b2;
import u8.l2;
import u8.q1;
import u8.v1;
import w8.t0;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0093\u0001\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\f2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\f2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0016\u001a\u00020\u00138\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0018\u001a\u00020\u00138\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00138\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "accessibilityMode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;", MobileOrderMediaStoryNavigationKt.MEDIA_STORY_STEPS, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "durationInSeconds", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryError;", "errorModel", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onFinished", "Lkotlin/Function2;", "onBackPressed", "onPreviousStory", "onNextStory", "MobileOrderMediaStoryNavigation", "(ZLjava/util/List;ILcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryError;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "stepToGo", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "buildMediaStoryNextDestination", "(II)Ljava/lang/String;", "MEDIA_STORY_STEPS", "Ljava/lang/String;", "MEDIA_STORY_CURRENT_STEPS", "MEDIA_STORY_HOME", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderMediaStoryNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMediaStoryNavigation.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryNavigationKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,110:1\n1282#2,6:111\n*S KotlinDebug\n*F\n+ 1 MobileOrderMediaStoryNavigation.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryNavigationKt\n*L\n36#1:111,6\n*E\n"})
public final class MobileOrderMediaStoryNavigationKt {

    @NotNull
    public static final String MEDIA_STORY_CURRENT_STEPS = "currentStep";

    @NotNull
    public static final String MEDIA_STORY_HOME = "mediaStory";

    @NotNull
    public static final String MEDIA_STORY_STEPS = "steps";

    public static final void MobileOrderMediaStoryNavigation(boolean z, @NotNull final List<LocationMediaStory> list, final int i, @NotNull final LocationMediaStoryError locationMediaStoryError, @NotNull final Function0<Unit> function0, @NotNull final Function2<? super LocationMediaStory, ? super Integer, Unit> function2, @NotNull final Function2<? super LocationMediaStory, ? super Integer, Unit> function3, @NotNull final Function2<? super LocationMediaStory, ? super Integer, Unit> function4, @Nullable n1.m mVar, final int i2, final int i3) {
        boolean z2;
        int i4;
        int i5;
        n1.m mVar2;
        final boolean z3;
        final v1 v1Var;
        Intrinsics.checkNotNullParameter(list, MEDIA_STORY_STEPS);
        Intrinsics.checkNotNullParameter(locationMediaStoryError, "errorModel");
        Intrinsics.checkNotNullParameter(function0, "onFinished");
        Intrinsics.checkNotNullParameter(function2, "onBackPressed");
        Intrinsics.checkNotNullParameter(function3, "onPreviousStory");
        Intrinsics.checkNotNullParameter(function4, "onNextStory");
        n1.m mVarA = mVar.A(75195124);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
            z2 = z;
        } else if ((i2 & 6) == 0) {
            z2 = z;
            i4 = (mVarA.t(z2) ? 4 : 2) | i2;
        } else {
            z2 = z;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.P(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 = i;
            i4 |= mVarA.w(i5) ? 256 : 128;
        } else {
            i5 = i;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? mVarA.changed(locationMediaStoryError) : mVarA.P(locationMediaStoryError) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= mVarA.P(function0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= mVarA.P(function2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= mVarA.P(function3) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= mVarA.P(function4) ? 8388608 : 4194304;
        }
        if (mVarA.e((4793491 & i4) != 4793490, i4 & 1)) {
            final boolean z4 = i6 != 0 ? false : z2;
            if (n1.w.P()) {
                n1.w.Y(75195124, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryNavigation (MobileOrderMediaStoryNavigation.kt:30)");
            }
            v1 v1VarA = w8.u.a(new l2[0], mVarA, 0);
            String destination = MediaStoryDestination.MediaStoryHome.getDestination();
            boolean zP = mVarA.P(list) | ((i4 & 7168) == 2048 || ((i4 & 4096) != 0 && mVarA.P(locationMediaStoryError))) | ((i4 & 14) == 4) | ((i4 & 896) == 256) | mVarA.P(v1VarA) | ((57344 & i4) == 16384) | ((458752 & i4) == 131072) | ((3670016 & i4) == 1048576) | ((29360128 & i4) == 8388608);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                v1Var = v1VarA;
                final int i7 = i5;
                Function1 function1 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.y
                    public final Object invoke(Object obj) {
                        return MobileOrderMediaStoryNavigationKt.MobileOrderMediaStoryNavigation$lambda$0$0(list, locationMediaStoryError, z4, i7, v1Var, function0, function2, function3, function4, (q1) obj);
                    }
                };
                mVarA.G(function1);
                objN = function1;
            } else {
                v1Var = v1VarA;
            }
            mVar2 = mVarA;
            t0.v(v1Var, destination, (androidx.compose.ui.e) null, (b2.e) null, (String) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) objN, mVar2, 48, 0, 1020);
            if (n1.w.P()) {
                n1.w.X();
            }
            z3 = z4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            z3 = z2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.z
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderMediaStoryNavigationKt.MobileOrderMediaStoryNavigation$lambda$1(z3, list, i, locationMediaStoryError, function0, function2, function3, function4, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStoryNavigation$lambda$0$0(final List list, final LocationMediaStoryError locationMediaStoryError, final boolean z, final int i, final v1 v1Var, final Function0 function0, final Function2 function2, final Function2 function3, final Function2 function4, q1 q1Var) {
        Intrinsics.checkNotNullParameter(q1Var, "$this$NavHost");
        w8.t.d(q1Var, MediaStoryDestination.MediaStoryHome.getDestination(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, v1.v.c(-844998889, true, new Function4() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.a0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MobileOrderMediaStoryNavigationKt.MobileOrderMediaStoryNavigation$lambda$0$0$0(list, locationMediaStoryError, z, i, v1Var, function0, function2, function3, function4, (z.b) obj, (u8.f0) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        w8.t.d(q1Var, MediaStoryDestination.MediaStoryNext.getDestination(), CollectionsKt.listOf(new u8.u[]{u8.v.a(MEDIA_STORY_STEPS, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.b0
            public final Object invoke(Object obj) {
                return MobileOrderMediaStoryNavigationKt.MobileOrderMediaStoryNavigation$lambda$0$0$1((u8.c0) obj);
            }
        }), u8.v.a(MEDIA_STORY_CURRENT_STEPS, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.c0
            public final Object invoke(Object obj) {
                return MobileOrderMediaStoryNavigationKt.MobileOrderMediaStoryNavigation$lambda$0$0$2((u8.c0) obj);
            }
        })}), (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, v1.v.c(653456782, true, new Function4() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.d0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MobileOrderMediaStoryNavigationKt.MobileOrderMediaStoryNavigation$lambda$0$0$3(list, locationMediaStoryError, z, i, v1Var, function0, function2, function3, function4, (z.b) obj, (u8.f0) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
            }
        }), 252, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStoryNavigation$lambda$0$0$0(List list, final LocationMediaStoryError locationMediaStoryError, boolean z, int i, v1 v1Var, Function0 function0, Function2 function2, Function2 function3, Function2 function4, z.b bVar, u8.f0 f0Var, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (n1.w.P()) {
            n1.w.Y(-844998889, i2, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryNavigation.<anonymous>.<anonymous>.<anonymous> (MobileOrderMediaStoryNavigation.kt:37)");
        }
        MobileOrderMediaStoryScreenKt.MobileOrderMediaStory(z, (LocationMediaStory) list.get(0), i, v1Var, list.size(), 0, v1.v.e(-2091412861, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.e0
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderMediaStoryNavigationKt.MobileOrderMediaStoryNavigation$lambda$0$0$0$0(locationMediaStoryError, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }, mVar, 54), locationMediaStoryError.a(), function0, function2, function3, function4, mVar, (LocationMediaStory.$stable << 3) | 1572864, 0, 32);
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStoryNavigation$lambda$0$0$0$0(LocationMediaStoryError locationMediaStoryError, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2091412861, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MobileOrderMediaStoryNavigation.kt:45)");
            }
            hq.d.d((androidx.compose.ui.e) null, new hq.e(com.disney.wdpro.fnb.commons.util.y.n(locationMediaStoryError.b(), "E240"), androidx.compose.ui.graphics.k0.d(4294441980L), 0L, ThemeKt.getMediaStoryBackground(), (String) null, 0L, 0L, locationMediaStoryError.a(), androidx.compose.ui.graphics.k0.d(4294180351L), 0L, (String) null, false, (Function0) null, 7796, (DefaultConstructorMarker) null), mVar, hq.e.$stable << 3, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStoryNavigation$lambda$0$0$1(u8.c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "$this$navArgument");
        c0Var.d(b2.d);
        c0Var.b(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStoryNavigation$lambda$0$0$2(u8.c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "$this$navArgument");
        c0Var.d(b2.d);
        c0Var.b(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStoryNavigation$lambda$0$0$3(List list, final LocationMediaStoryError locationMediaStoryError, boolean z, int i, v1 v1Var, Function0 function0, Function2 function2, Function2 function3, Function2 function4, z.b bVar, u8.f0 f0Var, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        if (n1.w.P()) {
            n1.w.Y(653456782, i2, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryNavigation.<anonymous>.<anonymous>.<anonymous> (MobileOrderMediaStoryNavigation.kt:68)");
        }
        Bundle bundleB = f0Var.b();
        int i3 = bundleB != null ? bundleB.getInt(MEDIA_STORY_CURRENT_STEPS) : 1;
        LocationMediaStory locationMediaStory = (LocationMediaStory) list.get(i3 - 1);
        Bundle bundleB2 = f0Var.b();
        MobileOrderMediaStoryScreenKt.MobileOrderMediaStory(z, locationMediaStory, i, v1Var, bundleB2 != null ? bundleB2.getInt(MEDIA_STORY_STEPS) : list.size(), i3, v1.v.e(1145505274, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.f0
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderMediaStoryNavigationKt.MobileOrderMediaStoryNavigation$lambda$0$0$3$0(locationMediaStoryError, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }, mVar, 54), locationMediaStoryError.a(), function0, function2, function3, function4, mVar, (LocationMediaStory.$stable << 3) | 1572864, 0, 0);
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStoryNavigation$lambda$0$0$3$0(LocationMediaStoryError locationMediaStoryError, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1145505274, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MobileOrderMediaStoryNavigation.kt:78)");
            }
            hq.d.d((androidx.compose.ui.e) null, new hq.e(com.disney.wdpro.fnb.commons.util.y.n(locationMediaStoryError.b(), "E240"), androidx.compose.ui.graphics.k0.d(4294441980L), 0L, ThemeKt.getMediaStoryBackground(), (String) null, 0L, 0L, locationMediaStoryError.a(), androidx.compose.ui.graphics.k0.d(4294180351L), 0L, (String) null, false, (Function0) null, 7796, (DefaultConstructorMarker) null), mVar, hq.e.$stable << 3, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderMediaStoryNavigation$lambda$1(boolean z, List list, int i, LocationMediaStoryError locationMediaStoryError, Function0 function0, Function2 function2, Function2 function3, Function2 function4, int i2, int i3, n1.m mVar, int i4) {
        MobileOrderMediaStoryNavigation(z, list, i, locationMediaStoryError, function0, function2, function3, function4, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final String buildMediaStoryNextDestination(int i, int i2) {
        return "mediaStory/" + i + "/" + i2;
    }
}
