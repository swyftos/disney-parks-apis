package c0;

import android.os.Bundle;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.k0;
import androidx.navigation.c0;
import androidx.navigation.c2;
import androidx.navigation.f0;
import androidx.navigation.m2;
import androidx.navigation.q1;
import androidx.navigation.u;
import androidx.navigation.v1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStory;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryError;
import java.util.List;
import k1.d3;
import k1.k2;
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
import mv.n;
import q8.s;
import q8.s0;
import q8.t;
import s1.v;
import y.b;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0093\u0001\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\f2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\f2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"", "accessibilityMode", "", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;", "steps", "", "durationInSeconds", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryError;", "errorModel", "Lkotlin/Function0;", "", "onFinished", "Lkotlin/Function2;", "onBackPressed", "onPreviousStory", "onNextStory", "i", "(ZLjava/util/List;ILcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryError;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "stepToGo", "", "r", "(II)Ljava/lang/String;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderMediaStoryNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMediaStoryNavigation.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryNavigationKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,110:1\n1282#2,6:111\n*S KotlinDebug\n*F\n+ 1 MobileOrderMediaStoryNavigation.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MobileOrderMediaStoryNavigationKt\n*L\n36#1:111,6\n*E\n"})
public final class f0 {
    public static final void i(boolean z, final List<LocationMediaStory> list, final int i, final LocationMediaStoryError locationMediaStoryError, final Function0<Unit> function0, final Function2<? super LocationMediaStory, ? super Integer, Unit> function2, final Function2<? super LocationMediaStory, ? super Integer, Unit> function3, final Function2<? super LocationMediaStory, ? super Integer, Unit> function4, Composer composer, final int i2, final int i3) {
        boolean z2;
        int i4;
        int i5;
        Composer composer2;
        final boolean z3;
        final v1 v1Var;
        Intrinsics.checkNotNullParameter(list, "steps");
        Intrinsics.checkNotNullParameter(locationMediaStoryError, "errorModel");
        Intrinsics.checkNotNullParameter(function0, "onFinished");
        Intrinsics.checkNotNullParameter(function2, "onBackPressed");
        Intrinsics.checkNotNullParameter(function3, "onPreviousStory");
        Intrinsics.checkNotNullParameter(function4, "onNextStory");
        Composer composerD = composer.D(75195124);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
            z2 = z;
        } else if ((i2 & 6) == 0) {
            z2 = z;
            i4 = (composerD.w(z2) ? 4 : 2) | i2;
        } else {
            z2 = z;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerD.R(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 = i;
            i4 |= composerD.z(i5) ? 256 : 128;
        } else {
            i5 = i;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? composerD.changed(locationMediaStoryError) : composerD.R(locationMediaStoryError) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerD.R(function0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerD.R(function2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= composerD.R(function3) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= composerD.R(function4) ? 8388608 : 4194304;
        }
        if (composerD.g((4793491 & i4) != 4793490, i4 & 1)) {
            final boolean z4 = i6 != 0 ? false : z2;
            if (d.P()) {
                d.Y(75195124, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryNavigation (MobileOrderMediaStoryNavigation.kt:30)");
            }
            v1 v1VarA = t.a(new m2[0], composerD, 0);
            String destination = q.MediaStoryHome.getDestination();
            boolean zR = composerD.R(list) | ((i4 & 7168) == 2048 || ((i4 & 4096) != 0 && composerD.R(locationMediaStoryError))) | ((i4 & 14) == 4) | ((i4 & 896) == 256) | composerD.R(v1VarA) | ((57344 & i4) == 16384) | ((458752 & i4) == 131072) | ((3670016 & i4) == 1048576) | ((29360128 & i4) == 8388608);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                v1Var = v1VarA;
                final int i7 = i5;
                Function1 function1 = new Function1() { // from class: oz.x
                    public final Object invoke(Object obj) {
                        return f0.j(list, locationMediaStoryError, z4, i7, v1Var, function0, function2, function3, function4, (q1) obj);
                    }
                };
                composerD.I(function1);
                objO = function1;
            } else {
                v1Var = v1VarA;
            }
            composer2 = composerD;
            s0.x(v1Var, destination, (Modifier) null, (e) null, (String) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) objO, composer2, 48, 0, 1020);
            if (d.P()) {
                d.X();
            }
            z3 = z4;
        } else {
            composer2 = composerD;
            composer2.r();
            z3 = z2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: oz.y
                public final Object invoke(Object obj, Object obj2) {
                    return f0.q(z3, list, i, locationMediaStoryError, function0, function2, function3, function4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(final List list, final LocationMediaStoryError locationMediaStoryError, final boolean z, final int i, final v1 v1Var, final Function0 function0, final Function2 function2, final Function2 function3, final Function2 function4, q1 q1Var) {
        Intrinsics.checkNotNullParameter(q1Var, "$this$NavHost");
        s.d(q1Var, q.MediaStoryHome.getDestination(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, v.c(-844998889, true, new Function4() { // from class: oz.z
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return f0.k(list, locationMediaStoryError, z, i, v1Var, function0, function2, function3, function4, (b) obj, (f0) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        s.d(q1Var, q.MediaStoryNext.getDestination(), CollectionsKt.listOf(new u[]{androidx.navigation.v.a("steps", new Function1() { // from class: oz.a0
            public final Object invoke(Object obj) {
                return f0.m((c0) obj);
            }
        }), androidx.navigation.v.a("currentStep", new Function1() { // from class: oz.b0
            public final Object invoke(Object obj) {
                return f0.n((c0) obj);
            }
        })}), (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, v.c(653456782, true, new Function4() { // from class: oz.c0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return f0.o(list, locationMediaStoryError, z, i, v1Var, function0, function2, function3, function4, (b) obj, (f0) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 252, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(List list, final LocationMediaStoryError locationMediaStoryError, boolean z, int i, v1 v1Var, Function0 function0, Function2 function2, Function2 function3, Function2 function4, b bVar, androidx.navigation.f0 f0Var, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (d.P()) {
            d.Y(-844998889, i2, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryNavigation.<anonymous>.<anonymous>.<anonymous> (MobileOrderMediaStoryNavigation.kt:37)");
        }
        r0.l(z, (LocationMediaStory) list.get(0), i, v1Var, list.size(), 0, v.e(-2091412861, true, new Function2() { // from class: oz.d0
            public final Object invoke(Object obj, Object obj2) {
                return f0.l(locationMediaStoryError, (Composer) obj, ((Integer) obj2).intValue());
            }
        }, composer, 54), locationMediaStoryError.a(), function0, function2, function3, function4, composer, (LocationMediaStory.$stable << 3) | 1572864, 0, 32);
        if (d.P()) {
            d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(LocationMediaStoryError locationMediaStoryError, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-2091412861, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MobileOrderMediaStoryNavigation.kt:45)");
            }
            vu.d.d((Modifier) null, new vu.e(n.c(locationMediaStoryError.b(), "E240"), k0.d(4294441980L), 0L, kotlin.Function0.e(), (String) null, 0L, 0L, locationMediaStoryError.a(), k0.d(4294180351L), 0L, (String) null, false, (Function0) null, 7796, (DefaultConstructorMarker) null), composer, vu.e.$stable << 3, 1);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "$this$navArgument");
        c0Var.d(c2.d);
        c0Var.b(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "$this$navArgument");
        c0Var.d(c2.d);
        c0Var.b(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(List list, final LocationMediaStoryError locationMediaStoryError, boolean z, int i, v1 v1Var, Function0 function0, Function2 function2, Function2 function3, Function2 function4, b bVar, androidx.navigation.f0 f0Var, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        if (d.P()) {
            d.Y(653456782, i2, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryNavigation.<anonymous>.<anonymous>.<anonymous> (MobileOrderMediaStoryNavigation.kt:68)");
        }
        Bundle bundleB = f0Var.b();
        int i3 = bundleB != null ? bundleB.getInt("currentStep") : 1;
        LocationMediaStory locationMediaStory = (LocationMediaStory) list.get(i3 - 1);
        Bundle bundleB2 = f0Var.b();
        r0.l(z, locationMediaStory, i, v1Var, bundleB2 != null ? bundleB2.getInt("steps") : list.size(), i3, v.e(1145505274, true, new Function2() { // from class: oz.e0
            public final Object invoke(Object obj, Object obj2) {
                return f0.p(locationMediaStoryError, (Composer) obj, ((Integer) obj2).intValue());
            }
        }, composer, 54), locationMediaStoryError.a(), function0, function2, function3, function4, composer, (LocationMediaStory.$stable << 3) | 1572864, 0, 0);
        if (d.P()) {
            d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(LocationMediaStoryError locationMediaStoryError, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(1145505274, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MobileOrderMediaStoryNavigation.kt:78)");
            }
            vu.d.d((Modifier) null, new vu.e(n.c(locationMediaStoryError.b(), "E240"), k0.d(4294441980L), 0L, kotlin.Function0.e(), (String) null, 0L, 0L, locationMediaStoryError.a(), k0.d(4294180351L), 0L, (String) null, false, (Function0) null, 7796, (DefaultConstructorMarker) null), composer, vu.e.$stable << 3, 1);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(boolean z, List list, int i, LocationMediaStoryError locationMediaStoryError, Function0 function0, Function2 function2, Function2 function3, Function2 function4, int i2, int i3, Composer composer, int i4) {
        i(z, list, i, locationMediaStoryError, function0, function2, function3, function4, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final String r(int i, int i2) {
        return "mediaStory/" + i + "/" + i2;
    }
}
