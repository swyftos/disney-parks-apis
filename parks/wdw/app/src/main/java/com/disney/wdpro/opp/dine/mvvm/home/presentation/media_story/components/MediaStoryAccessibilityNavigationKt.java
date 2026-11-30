package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.graphics.x1;
import c1.v7;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.core.theme.ThemeKt;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderPeptasiaCodesKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001aK\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "imageContentDescription", "detailsContentDescription", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isFirstStep", "isLastStep", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onPreviousArrow", "onNextArrow", "MediaStoryAccessibilityNavigation", "(Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "MediaStoryAccessibilityNavigationPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaStoryAccessibilityNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaStoryAccessibilityNavigation.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryAccessibilityNavigationKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,106:1\n87#2:107\n84#2,9:108\n94#2:212\n80#3,6:117\n87#3,3:132\n90#3,2:141\n80#3,6:154\n87#3,3:169\n90#3,2:178\n94#3:201\n94#3:211\n391#4,9:123\n400#4:143\n391#4,9:160\n400#4:180\n401#4,2:199\n401#4,2:209\n4360#5,6:135\n4360#5,6:172\n99#6:144\n96#6,9:145\n106#6:202\n1282#7,6:181\n1282#7,6:187\n1282#7,6:193\n1282#7,6:203\n1282#7,6:213\n1282#7,6:219\n*S KotlinDebug\n*F\n+ 1 MediaStoryAccessibilityNavigation.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryAccessibilityNavigationKt\n*L\n49#1:107\n49#1:108,9\n49#1:212\n49#1:117,6\n49#1:132,3\n49#1:141,2\n50#1:154,6\n50#1:169,3\n50#1:178,2\n50#1:201\n49#1:211\n49#1:123,9\n49#1:143\n50#1:160,9\n50#1:180\n50#1:199,2\n49#1:209,2\n49#1:135,6\n50#1:172,6\n50#1:144\n50#1:145,9\n50#1:202\n58#1:181,6\n69#1:187,6\n77#1:193,6\n89#1:203,6\n103#1:213,6\n104#1:219,6\n*E\n"})
public final class MediaStoryAccessibilityNavigationKt {
    public static final void MediaStoryAccessibilityNavigation(@NotNull final String str, @NotNull final String str2, final boolean z, final boolean z2, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "imageContentDescription");
        Intrinsics.checkNotNullParameter(str2, "detailsContentDescription");
        Intrinsics.checkNotNullParameter(function0, "onPreviousArrow");
        Intrinsics.checkNotNullParameter(function1, "onNextArrow");
        n1.m mVarA = mVar.A(-1221170253);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.t(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.t(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function1) ? 131072 : 65536;
        }
        int i3 = i2;
        if (mVarA.e((74899 & i3) != 74898, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1221170253, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryAccessibilityNavigation (MediaStoryAccessibilityNavigation.kt:39)");
            }
            final String strA = e3.h.a(R.string.mobile_order_media_story_previous_image, mVarA, 0);
            final String strA2 = e3.h.a(R.string.mobile_order_media_story_next_image, mVarA, 0);
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarE = i3.e(aVar, 1.0f);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar2.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarE);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e eVarC = androidx.compose.foundation.layout.f0.c(g0Var, aVar, 2.0f, false, 2, (Object) null);
            x2.d0 d0VarB = c3.b(jVar.j(), aVar2.i(), mVarA, 48);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarC);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE3, aVar3.f());
            g3 g3Var = g3.a;
            String strValueOf = String.valueOf((char) MobileOrderPeptasiaCodesKt.LEFT_ARROW);
            boolean zChanged = mVarA.changed(strA);
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.i
                    public final Object invoke(Object obj) {
                        return MediaStoryAccessibilityNavigationKt.MediaStoryAccessibilityNavigation$lambda$0$0$0$0(strA, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            MediaStoryAccessibilityButtonKt.MediaStoryAccessibilityButton(g3.u.f(aVar, false, (Function1) objN, 1, (Object) null), strValueOf, function0, !z, mVarA, (i3 >> 6) & 896, 0);
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(f2.a.a(f3.d(g3Var, i3.d(aVar, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), 0.001f), ThemeKt.getMediaStoryBackground(), (x1) null, 2, (Object) null);
            boolean z3 = (i3 & 14) == 4;
            Object objN2 = mVarA.N();
            if (z3 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.j
                    public final Object invoke(Object obj) {
                        return MediaStoryAccessibilityNavigationKt.MediaStoryAccessibilityNavigation$lambda$0$0$1$0(str, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarF = g3.u.f(eVarD, false, (Function1) objN2, 1, (Object) null);
            ComposableSingletons$MediaStoryAccessibilityNavigationKt composableSingletons$MediaStoryAccessibilityNavigationKt = ComposableSingletons$MediaStoryAccessibilityNavigationKt.INSTANCE;
            v7.c(eVarF, (x1) null, 0L, 0L, (androidx.compose.foundation.t) null, 0.0f, composableSingletons$MediaStoryAccessibilityNavigationKt.m185getLambda$1107693731$opp_dine_ui_release(), mVarA, 1572864, 62);
            String strValueOf2 = String.valueOf((char) MobileOrderPeptasiaCodesKt.RIGHT_ARROW);
            boolean zChanged2 = mVarA.changed(strA2);
            Object objN3 = mVarA.N();
            if (zChanged2 || objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.k
                    public final Object invoke(Object obj) {
                        return MediaStoryAccessibilityNavigationKt.MediaStoryAccessibilityNavigation$lambda$0$0$2$0(strA2, (g3.g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            mVarA = mVarA;
            MediaStoryAccessibilityButtonKt.MediaStoryAccessibilityButton(g3.u.f(aVar, false, (Function1) objN3, 1, (Object) null), strValueOf2, function1, !z2, mVarA, (i3 >> 9) & 896, 0);
            mVarA.i();
            androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(f2.a.a(i3.h(androidx.compose.foundation.layout.f0.c(g0Var, aVar, 0.5f, false, 2, (Object) null), 0.0f, 1, (Object) null), 0.001f), ThemeKt.getMediaStoryBackground(), (x1) null, 2, (Object) null);
            boolean z4 = (i3 & 112) == 32;
            Object objN4 = mVarA.N();
            if (z4 || objN4 == n1.m.a.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.l
                    public final Object invoke(Object obj) {
                        return MediaStoryAccessibilityNavigationKt.MediaStoryAccessibilityNavigation$lambda$0$1$0(str2, (g3.g0) obj);
                    }
                };
                mVarA.G(objN4);
            }
            v7.c(g3.u.f(eVarD2, false, (Function1) objN4, 1, (Object) null), (x1) null, 0L, 0L, (androidx.compose.foundation.t) null, 0.0f, composableSingletons$MediaStoryAccessibilityNavigationKt.m186getLambda$542049215$opp_dine_ui_release(), mVarA, 1572864, 62);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.m
                public final Object invoke(Object obj, Object obj2) {
                    return MediaStoryAccessibilityNavigationKt.MediaStoryAccessibilityNavigation$lambda$1(str, str2, z, z2, function0, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryAccessibilityNavigation$lambda$0$0$0$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryAccessibilityNavigation$lambda$0$0$1$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        g3.d0.q0(g0Var, g3.j.b.e());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryAccessibilityNavigation$lambda$0$0$2$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryAccessibilityNavigation$lambda$0$1$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryAccessibilityNavigation$lambda$1(String str, String str2, boolean z, boolean z2, Function0 function0, Function0 function1, int i, n1.m mVar, int i2) {
        MediaStoryAccessibilityNavigation(str, str2, z, z2, function0, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MediaStoryAccessibilityNavigationPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(2010473127);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2010473127, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryAccessibilityNavigationPreview (MediaStoryAccessibilityNavigation.kt:96)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.n
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.o
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN2);
            }
            MediaStoryAccessibilityNavigation("Image Description", "Details Content Description", false, false, function0, (Function0) objN2, mVarA, 224694);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.p
                public final Object invoke(Object obj, Object obj2) {
                    return MediaStoryAccessibilityNavigationKt.MediaStoryAccessibilityNavigationPreview$lambda$2(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryAccessibilityNavigationPreview$lambda$2(int i, n1.m mVar, int i2) {
        MediaStoryAccessibilityNavigationPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
