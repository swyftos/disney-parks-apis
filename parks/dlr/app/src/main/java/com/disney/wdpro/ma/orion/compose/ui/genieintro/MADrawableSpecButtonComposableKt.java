package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import android.graphics.Color;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.v4;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aE\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aI\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u000f\u0010\u0016\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001d\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001f²\u0006\f\u0010\u001e\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "primaryCTAText", "", "enabled", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors;", "primaryCTAColors", "Lkotlin/Function0;", "", "buttonOnClick", "MADrawableSpecButtonComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Landroidx/compose/ui/graphics/a0;", "gradient", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors$Color;", "primaryPressedCTAColors", "onClick", "GradientButton", "(Ljava/lang/String;Landroidx/compose/ui/graphics/a0;ZLandroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors$Color;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "GradientContinueButtonPreviewComposable", "(Ln1/m;I)V", "hex", "Landroidx/compose/ui/graphics/i0;", "defaultColor", "parseHexColorSafe-4WTKRHQ", "(Ljava/lang/String;J)J", "parseHexColorSafe", "isTapped", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMADrawableSpecButtonComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MADrawableSpecButtonComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MADrawableSpecButtonComposableKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,162:1\n87#2:163\n83#2,10:164\n94#2:204\n80#3,6:174\n87#3,3:189\n90#3,2:198\n94#3:203\n80#3,6:234\n87#3,3:249\n90#3,2:258\n94#3:263\n391#4,9:180\n400#4,3:200\n391#4,9:240\n400#4,3:260\n4360#5,6:192\n4360#5,6:252\n1282#6,6:205\n1282#6,6:211\n1282#6,6:217\n85#7:223\n1#8:224\n70#9:225\n68#9,8:226\n77#9:264\n*S KotlinDebug\n*F\n+ 1 MADrawableSpecButtonComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/genieintro/MADrawableSpecButtonComposableKt\n*L\n36#1:163\n36#1:164,10\n36#1:204\n36#1:174,6\n36#1:189,3\n36#1:198,2\n36#1:203\n89#1:234,6\n89#1:249,3\n89#1:258,2\n89#1:263\n36#1:180,9\n36#1:200,3\n89#1:240,9\n89#1:260,3\n36#1:192,6\n89#1:252,6\n63#1:205,6\n77#1:211,6\n142#1:217,6\n64#1:223\n89#1:225\n89#1:226,8\n89#1:264\n*E\n"})
public final class MADrawableSpecButtonComposableKt {
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:76:0x010c  */
    /* JADX WARN: Code duplicated, block: B:79:0x016d  */
    /* JADX WARN: Code duplicated, block: B:84:0x017b  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    public static final void GradientButton(@NotNull final String str, @NotNull final androidx.compose.ui.graphics.a0 a0Var, final boolean z, @Nullable androidx.compose.ui.e eVar, @Nullable final PrimaryCTAStateColors.Color color, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        boolean z2;
        androidx.compose.ui.e eVar2;
        boolean z3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Object objN;
        n1.m.a aVar;
        String gradientColorStart;
        String gradientColorEnd;
        boolean z4;
        Object objN2;
        PrimaryCTAStateColors.Color.GradientColor background;
        PrimaryCTAStateColors.Color.GradientColor background2;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(str, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        Intrinsics.checkNotNullParameter(a0Var, "gradient");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(603828489);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(a0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z2 = z;
            i3 |= mVarA.t(z2) ? 256 : Gestures.TYPE_LONG_PRESS;
        } else {
            z2 = z;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
            }
            if ((i & 24576) == 0) {
                if (mVarA.changed(color)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((196608 & i) == 0) {
                if (mVarA.P(function0)) {
                    i4 = 131072;
                } else {
                    i4 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i4;
            }
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(603828489, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.GradientButton (MADrawableSpecButtonComposable.kt:61)");
                }
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = f0.l.a();
                    mVarA.G(objN);
                }
                f0.m mVar3 = (f0.m) objN;
                int i7 = i3;
                final v4 v4VarA = f0.p.a(mVar3, mVarA, 6);
                androidx.compose.ui.graphics.a0.a aVar2 = androidx.compose.ui.graphics.a0.b;
                if (color != null || (background2 = color.getBackground()) == null) {
                    gradientColorStart = null;
                } else {
                    gradientColorStart = background2.getGradientColorStart();
                }
                androidx.compose.ui.graphics.i0 i0VarM = androidx.compose.ui.graphics.i0.m(m298parseHexColorSafe4WTKRHQ(gradientColorStart, androidx.compose.ui.graphics.k0.d(4281479799L)));
                if (color != null || (background = color.getBackground()) == null) {
                    gradientColorEnd = null;
                } else {
                    gradientColorEnd = background.getGradientColorEnd();
                }
                final androidx.compose.ui.graphics.a0 a0VarB = androidx.compose.ui.graphics.a0.a.b(aVar2, CollectionsKt.listOf(new androidx.compose.ui.graphics.i0[]{i0VarM, androidx.compose.ui.graphics.i0.m(m298parseHexColorSafe4WTKRHQ(gradientColorEnd, androidx.compose.ui.graphics.k0.d(4281479799L)))}), 0.0f, 0.0f, 0, 14, (Object) null);
                c1.e0 e0VarA = c1.f0.a.a(androidx.compose.ui.graphics.i0.b.i(), 0L, 0L, 0L, mVarA, (c1.f0.l << 12) | 6, 14);
                s2 s2VarG = p2.g(0.0f, 0.0f, 3, (Object) null);
                o0.g gVarA = o0.h.a(50);
                z4 = (i7 & 458752) == 131072;
                objN2 = mVarA.N();
                if (z4 || objN2 == aVar.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.d
                        public final Object invoke() {
                            return MADrawableSpecButtonComposableKt.GradientButton$lambda$2$0(function0);
                        }
                    };
                    mVarA.G(objN2);
                }
                Function0 function1 = (Function0) objN2;
                final boolean z5 = z2;
                eVar2 = eVar4;
                c1.j0.c(function1, eVar2, z, mVar3, (c1.g0) null, gVarA, (androidx.compose.foundation.t) null, e0VarA, s2VarG, v1.v.e(815586073, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MADrawableSpecButtonComposableKt.GradientButton$lambda$3(z5, color, a0Var, v4VarA, a0VarB, str, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i7 >> 6) & 112) | 905972736 | (i7 & 896), 80);
                mVar2 = mVarA;
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVar2 = mVarA;
                mVar2.n();
            }
            eVar3 = eVar2;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.f
                    public final Object invoke(Object obj, Object obj2) {
                        return MADrawableSpecButtonComposableKt.GradientButton$lambda$4(str, a0Var, z, eVar3, color, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        if ((i & 24576) == 0) {
            if (mVarA.changed(color)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i3 |= i5;
        }
        if ((196608 & i) == 0) {
            if (mVarA.P(function0)) {
                i4 = 131072;
            } else {
                i4 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i3 |= i4;
        }
        if ((74899 & i3) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA.e(z3, i3 & 1)) {
            if (i6 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(603828489, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.GradientButton (MADrawableSpecButtonComposable.kt:61)");
            }
            objN = mVarA.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = f0.l.a();
                mVarA.G(objN);
            }
            f0.m mVar4 = (f0.m) objN;
            int i8 = i3;
            final v4 v4VarA2 = f0.p.a(mVar4, mVarA, 6);
            androidx.compose.ui.graphics.a0.a aVar3 = androidx.compose.ui.graphics.a0.b;
            if (color != null) {
                gradientColorStart = null;
            } else {
                gradientColorStart = null;
            }
            androidx.compose.ui.graphics.i0 i0VarM2 = androidx.compose.ui.graphics.i0.m(m298parseHexColorSafe4WTKRHQ(gradientColorStart, androidx.compose.ui.graphics.k0.d(4281479799L)));
            if (color != null) {
                gradientColorEnd = null;
            } else {
                gradientColorEnd = null;
            }
            final androidx.compose.ui.graphics.a0 a0VarB2 = androidx.compose.ui.graphics.a0.a.b(aVar3, CollectionsKt.listOf(new androidx.compose.ui.graphics.i0[]{i0VarM2, androidx.compose.ui.graphics.i0.m(m298parseHexColorSafe4WTKRHQ(gradientColorEnd, androidx.compose.ui.graphics.k0.d(4281479799L)))}), 0.0f, 0.0f, 0, 14, (Object) null);
            c1.e0 e0VarA2 = c1.f0.a.a(androidx.compose.ui.graphics.i0.b.i(), 0L, 0L, 0L, mVarA, (c1.f0.l << 12) | 6, 14);
            s2 s2VarG2 = p2.g(0.0f, 0.0f, 3, (Object) null);
            o0.g gVarA2 = o0.h.a(50);
            if ((i8 & 458752) == 131072) {
            }
            objN2 = mVarA.N();
            if (z4) {
                objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.d
                    public final Object invoke() {
                        return MADrawableSpecButtonComposableKt.GradientButton$lambda$2$0(function0);
                    }
                };
                mVarA.G(objN2);
            } else {
                objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.d
                    public final Object invoke() {
                        return MADrawableSpecButtonComposableKt.GradientButton$lambda$2$0(function0);
                    }
                };
                mVarA.G(objN2);
            }
            Function0 function2 = (Function0) objN2;
            final boolean z6 = z2;
            eVar2 = eVar4;
            c1.j0.c(function2, eVar2, z, mVar4, (c1.g0) null, gVarA2, (androidx.compose.foundation.t) null, e0VarA2, s2VarG2, v1.v.e(815586073, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MADrawableSpecButtonComposableKt.GradientButton$lambda$3(z6, color, a0Var, v4VarA2, a0VarB2, str, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i8 >> 6) & 112) | 905972736 | (i8 & 896), 80);
            mVar2 = mVarA;
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        eVar3 = eVar2;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.f
                public final Object invoke(Object obj, Object obj2) {
                    return MADrawableSpecButtonComposableKt.GradientButton$lambda$4(str, a0Var, z, eVar3, color, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean GradientButton$lambda$1(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GradientButton$lambda$2$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    public static final Unit GradientButton$lambda$3(boolean z, PrimaryCTAStateColors.Color color, androidx.compose.ui.graphics.a0 a0Var, v4 v4Var, androidx.compose.ui.graphics.a0 a0Var2, String str, f3 f3Var, n1.m mVar, int i) {
        androidx.compose.ui.e eVarB;
        PrimaryCTAStateColors.Color.GradientColor background;
        String gradientColorStart;
        Intrinsics.checkNotNullParameter(f3Var, "$this$Button");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(815586073, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.GradientButton.<anonymous> (MADrawableSpecButtonComposable.kt:79)");
            }
            if (!z) {
                eVarB = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.k0.d(4290303487L), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            } else if (!GradientButton$lambda$1(v4Var)) {
                eVarB = androidx.compose.foundation.h.b(androidx.compose.ui.e.a, a0Var, (androidx.compose.ui.graphics.x1) null, 0.0f, 6, (Object) null);
            } else if (color == null || (background = color.getBackground()) == null || (gradientColorStart = background.getGradientColorStart()) == null) {
                eVarB = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.k0.d(4281479799L), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            } else {
                if (gradientColorStart.length() <= 0) {
                    gradientColorStart = null;
                }
                if (gradientColorStart == null || (eVarB = androidx.compose.foundation.h.b(androidx.compose.ui.e.a, a0Var2, (androidx.compose.ui.graphics.x1) null, 0.0f, 6, (Object) null)) == null) {
                    eVarB = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.k0.d(4281479799L), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                }
            }
            androidx.compose.ui.e eVarF = i3.f(eVarB, 0.0f, 1, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.e(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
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
            z4.b(mVarA, d0VarI, aVar.e());
            z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            oa.l(str, androidx.compose.ui.e.a, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, androidx.compose.ui.graphics.i0.b.k(), (n3.m) null, 21, 8, (Object) null), mVar, 48, 0, 65020);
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
    public static final Unit GradientButton$lambda$4(String str, androidx.compose.ui.graphics.a0 a0Var, boolean z, androidx.compose.ui.e eVar, PrimaryCTAStateColors.Color color, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        GradientButton(str, a0Var, z, eVar, color, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void GradientContinueButtonPreviewComposable(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-449503424);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-449503424, i, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.GradientContinueButtonPreviewComposable (MADrawableSpecButtonComposable.kt:124)");
            }
            androidx.compose.ui.graphics.a0 a0VarB = androidx.compose.ui.graphics.a0.a.b(androidx.compose.ui.graphics.a0.b, CollectionsKt.listOf(new androidx.compose.ui.graphics.i0[]{androidx.compose.ui.graphics.i0.m(androidx.compose.ui.graphics.k0.d(4281363663L)), androidx.compose.ui.graphics.i0.m(androidx.compose.ui.graphics.k0.d(4289018559L))}), 0.0f, 0.0f, 0, 14, (Object) null);
            PrimaryCTAStateColors.Color color = new PrimaryCTAStateColors.Color("#FFFFFF", new PrimaryCTAStateColors.Color.GradientColor("#005D3F", "#005D3F"));
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.g
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            GradientButton("Continue", a0VarB, true, null, color, (Function0) objN, mVarA, 197046, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.h
                public final Object invoke(Object obj, Object obj2) {
                    return MADrawableSpecButtonComposableKt.GradientContinueButtonPreviewComposable$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GradientContinueButtonPreviewComposable$lambda$1(int i, n1.m mVar, int i2) {
        GradientContinueButtonPreviewComposable(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:106:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0100  */
    /* JADX WARN: Code duplicated, block: B:77:0x011f  */
    /* JADX WARN: Code duplicated, block: B:79:0x012d  */
    /* JADX WARN: Code duplicated, block: B:82:0x014d  */
    /* JADX WARN: Code duplicated, block: B:87:0x015e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0172  */
    /* JADX WARN: Code duplicated, block: B:95:0x0183  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ad  */
    public static final void MADrawableSpecButtonComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final TextWithAccessibility textWithAccessibility, boolean z, @Nullable PrimaryCTAStateColors primaryCTAStateColors, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        boolean z2;
        int i4;
        PrimaryCTAStateColors primaryCTAStateColors2;
        int i5;
        boolean z3;
        final androidx.compose.ui.e eVar3;
        final boolean z4;
        final PrimaryCTAStateColors primaryCTAStateColors3;
        w3 w3VarC;
        int i6;
        androidx.compose.ui.e eVar4;
        PrimaryCTAStateColors primaryCTAStateColors4;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        PrimaryCTAStateColors.Color pressed;
        String gradientColorStart;
        String gradientColorEnd;
        PrimaryCTAStateColors.Color normal;
        PrimaryCTAStateColors.Color.GradientColor background;
        PrimaryCTAStateColors.Color normal2;
        PrimaryCTAStateColors.Color.GradientColor background2;
        int i7;
        Intrinsics.checkNotNullParameter(textWithAccessibility, "primaryCTAText");
        Intrinsics.checkNotNullParameter(function0, "buttonOnClick");
        n1.m mVarA2 = mVar.A(374318361);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA2.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(textWithAccessibility) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= mVarA2.t(z2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    primaryCTAStateColors2 = primaryCTAStateColors;
                    if (mVarA2.changed(primaryCTAStateColors2)) {
                        i5 = 2048;
                    } else {
                        i5 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if (mVarA2.P(function0)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA2.e(z3, i3 & 1)) {
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                        i6 = i9;
                    } else {
                        i6 = i9;
                        eVar4 = eVar2;
                    }
                    boolean z5 = i6 == 0 ? z2 : true;
                    if (i4 != 0) {
                        primaryCTAStateColors4 = null;
                    } else {
                        primaryCTAStateColors4 = primaryCTAStateColors2;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(374318361, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MADrawableSpecButtonComposable (MADrawableSpecButtonComposable.kt:34)");
                    }
                    androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                    x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF = mVarA2.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, aVar);
                    z2.g.a aVar2 = z2.g.k0;
                    function0A = aVar2.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarA, aVar2.e());
                    z4.b(mVarA, i0VarF, aVar2.g());
                    function2B = aVar2.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar2.f());
                    androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                    pressed = null;
                    String text = textWithAccessibility.getText();
                    androidx.compose.ui.graphics.a0.a aVar3 = androidx.compose.ui.graphics.a0.b;
                    if (primaryCTAStateColors4 != null || (normal2 = primaryCTAStateColors4.getNormal()) == null || (background2 = normal2.getBackground()) == null) {
                        gradientColorStart = null;
                    } else {
                        gradientColorStart = background2.getGradientColorStart();
                    }
                    androidx.compose.ui.graphics.i0 i0VarM = androidx.compose.ui.graphics.i0.m(m298parseHexColorSafe4WTKRHQ(gradientColorStart, androidx.compose.ui.graphics.k0.d(4281363663L)));
                    if (primaryCTAStateColors4 != null || (normal = primaryCTAStateColors4.getNormal()) == null || (background = normal.getBackground()) == null) {
                        gradientColorEnd = null;
                    } else {
                        gradientColorEnd = background.getGradientColorEnd();
                    }
                    androidx.compose.ui.graphics.a0 a0VarB = androidx.compose.ui.graphics.a0.a.b(aVar3, CollectionsKt.listOf(new androidx.compose.ui.graphics.i0[]{i0VarM, androidx.compose.ui.graphics.i0.m(m298parseHexColorSafe4WTKRHQ(gradientColorEnd, androidx.compose.ui.graphics.k0.d(4289018559L)))}), 0.0f, 0.0f, 0, 14, (Object) null);
                    if (primaryCTAStateColors4 != null) {
                        pressed = primaryCTAStateColors4.getPressed();
                    }
                    int i10 = (i3 & 896) | ((i3 << 9) & 7168) | ((i3 << 3) & 458752);
                    boolean z6 = z5;
                    GradientButton(text, a0VarB, z6, eVar4, pressed, function0, mVarA2, i10, 0);
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z4 = z6;
                    eVar3 = eVar4;
                    primaryCTAStateColors3 = primaryCTAStateColors4;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    z4 = z2;
                    primaryCTAStateColors3 = primaryCTAStateColors2;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.i
                        public final Object invoke(Object obj, Object obj2) {
                            return MADrawableSpecButtonComposableKt.MADrawableSpecButtonComposable$lambda$1(eVar3, textWithAccessibility, z4, primaryCTAStateColors3, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            primaryCTAStateColors2 = primaryCTAStateColors;
            if ((i & 24576) == 0) {
                if (mVarA2.P(function0)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA2.e(z3, i3 & 1)) {
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                    i6 = i9;
                } else {
                    i6 = i9;
                    eVar4 = eVar2;
                }
                if (i6 == 0) {
                }
                if (i4 != 0) {
                    primaryCTAStateColors4 = null;
                } else {
                    primaryCTAStateColors4 = primaryCTAStateColors2;
                }
                if (n1.w.P()) {
                    n1.w.Y(374318361, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MADrawableSpecButtonComposable (MADrawableSpecButtonComposable.kt:34)");
                }
                androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF2 = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, aVar4);
                z2.g.a aVar5 = z2.g.k0;
                function0A = aVar5.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA2, aVar5.e());
                z4.b(mVarA, i0VarF2, aVar5.g());
                function2B = aVar5.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE2, aVar5.f());
                androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                pressed = null;
                String text2 = textWithAccessibility.getText();
                androidx.compose.ui.graphics.a0.a aVar6 = androidx.compose.ui.graphics.a0.b;
                if (primaryCTAStateColors4 != null) {
                    gradientColorStart = null;
                } else {
                    gradientColorStart = null;
                }
                androidx.compose.ui.graphics.i0 i0VarM2 = androidx.compose.ui.graphics.i0.m(m298parseHexColorSafe4WTKRHQ(gradientColorStart, androidx.compose.ui.graphics.k0.d(4281363663L)));
                if (primaryCTAStateColors4 != null) {
                    gradientColorEnd = null;
                } else {
                    gradientColorEnd = null;
                }
                androidx.compose.ui.graphics.a0 a0VarB2 = androidx.compose.ui.graphics.a0.a.b(aVar6, CollectionsKt.listOf(new androidx.compose.ui.graphics.i0[]{i0VarM2, androidx.compose.ui.graphics.i0.m(m298parseHexColorSafe4WTKRHQ(gradientColorEnd, androidx.compose.ui.graphics.k0.d(4289018559L)))}), 0.0f, 0.0f, 0, 14, (Object) null);
                if (primaryCTAStateColors4 != null) {
                    pressed = primaryCTAStateColors4.getPressed();
                }
                int i11 = (i3 & 896) | ((i3 << 9) & 7168) | ((i3 << 3) & 458752);
                boolean z7 = z5;
                GradientButton(text2, a0VarB2, z7, eVar4, pressed, function0, mVarA2, i11, 0);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                z4 = z7;
                eVar3 = eVar4;
                primaryCTAStateColors3 = primaryCTAStateColors4;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                z4 = z2;
                primaryCTAStateColors3 = primaryCTAStateColors2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.i
                    public final Object invoke(Object obj, Object obj2) {
                        return MADrawableSpecButtonComposableKt.MADrawableSpecButtonComposable$lambda$1(eVar3, textWithAccessibility, z4, primaryCTAStateColors3, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                primaryCTAStateColors2 = primaryCTAStateColors;
                if (mVarA2.changed(primaryCTAStateColors2)) {
                    i5 = 2048;
                } else {
                    i5 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if (mVarA2.P(function0)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA2.e(z3, i3 & 1)) {
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                    i6 = i9;
                } else {
                    i6 = i9;
                    eVar4 = eVar2;
                }
                if (i6 == 0) {
                }
                if (i4 != 0) {
                    primaryCTAStateColors4 = null;
                } else {
                    primaryCTAStateColors4 = primaryCTAStateColors2;
                }
                if (n1.w.P()) {
                    n1.w.Y(374318361, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MADrawableSpecButtonComposable (MADrawableSpecButtonComposable.kt:34)");
                }
                androidx.compose.ui.e.a aVar7 = androidx.compose.ui.e.a;
                x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF3 = mVarA2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, aVar7);
                z2.g.a aVar8 = z2.g.k0;
                function0A = aVar8.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA3, aVar8.e());
                z4.b(mVarA, i0VarF3, aVar8.g());
                function2B = aVar8.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, aVar8.f());
                androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                pressed = null;
                String text3 = textWithAccessibility.getText();
                androidx.compose.ui.graphics.a0.a aVar9 = androidx.compose.ui.graphics.a0.b;
                if (primaryCTAStateColors4 != null) {
                    gradientColorStart = null;
                } else {
                    gradientColorStart = null;
                }
                androidx.compose.ui.graphics.i0 i0VarM3 = androidx.compose.ui.graphics.i0.m(m298parseHexColorSafe4WTKRHQ(gradientColorStart, androidx.compose.ui.graphics.k0.d(4281363663L)));
                if (primaryCTAStateColors4 != null) {
                    gradientColorEnd = null;
                } else {
                    gradientColorEnd = null;
                }
                androidx.compose.ui.graphics.a0 a0VarB3 = androidx.compose.ui.graphics.a0.a.b(aVar9, CollectionsKt.listOf(new androidx.compose.ui.graphics.i0[]{i0VarM3, androidx.compose.ui.graphics.i0.m(m298parseHexColorSafe4WTKRHQ(gradientColorEnd, androidx.compose.ui.graphics.k0.d(4289018559L)))}), 0.0f, 0.0f, 0, 14, (Object) null);
                if (primaryCTAStateColors4 != null) {
                    pressed = primaryCTAStateColors4.getPressed();
                }
                int i12 = (i3 & 896) | ((i3 << 9) & 7168) | ((i3 << 3) & 458752);
                boolean z8 = z5;
                GradientButton(text3, a0VarB3, z8, eVar4, pressed, function0, mVarA2, i12, 0);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                z4 = z8;
                eVar3 = eVar4;
                primaryCTAStateColors3 = primaryCTAStateColors4;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                z4 = z2;
                primaryCTAStateColors3 = primaryCTAStateColors2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.i
                    public final Object invoke(Object obj, Object obj2) {
                        return MADrawableSpecButtonComposableKt.MADrawableSpecButtonComposable$lambda$1(eVar3, textWithAccessibility, z4, primaryCTAStateColors3, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        primaryCTAStateColors2 = primaryCTAStateColors;
        if ((i & 24576) == 0) {
            if (mVarA2.P(function0)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i3 |= i7;
        }
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA2.e(z3, i3 & 1)) {
            if (i8 != 0) {
                eVar4 = androidx.compose.ui.e.a;
                i6 = i9;
            } else {
                i6 = i9;
                eVar4 = eVar2;
            }
            if (i6 == 0) {
            }
            if (i4 != 0) {
                primaryCTAStateColors4 = null;
            } else {
                primaryCTAStateColors4 = primaryCTAStateColors2;
            }
            if (n1.w.P()) {
                n1.w.Y(374318361, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.genieintro.MADrawableSpecButtonComposable (MADrawableSpecButtonComposable.kt:34)");
            }
            androidx.compose.ui.e.a aVar10 = androidx.compose.ui.e.a;
            x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF4 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, aVar10);
            z2.g.a aVar11 = z2.g.k0;
            function0A = aVar11.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarA4, aVar11.e());
            z4.b(mVarA, i0VarF4, aVar11.g());
            function2B = aVar11.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar11.f());
            androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
            pressed = null;
            String text4 = textWithAccessibility.getText();
            androidx.compose.ui.graphics.a0.a aVar12 = androidx.compose.ui.graphics.a0.b;
            if (primaryCTAStateColors4 != null) {
                gradientColorStart = null;
            } else {
                gradientColorStart = null;
            }
            androidx.compose.ui.graphics.i0 i0VarM4 = androidx.compose.ui.graphics.i0.m(m298parseHexColorSafe4WTKRHQ(gradientColorStart, androidx.compose.ui.graphics.k0.d(4281363663L)));
            if (primaryCTAStateColors4 != null) {
                gradientColorEnd = null;
            } else {
                gradientColorEnd = null;
            }
            androidx.compose.ui.graphics.a0 a0VarB4 = androidx.compose.ui.graphics.a0.a.b(aVar12, CollectionsKt.listOf(new androidx.compose.ui.graphics.i0[]{i0VarM4, androidx.compose.ui.graphics.i0.m(m298parseHexColorSafe4WTKRHQ(gradientColorEnd, androidx.compose.ui.graphics.k0.d(4289018559L)))}), 0.0f, 0.0f, 0, 14, (Object) null);
            if (primaryCTAStateColors4 != null) {
                pressed = primaryCTAStateColors4.getPressed();
            }
            int i13 = (i3 & 896) | ((i3 << 9) & 7168) | ((i3 << 3) & 458752);
            boolean z9 = z5;
            GradientButton(text4, a0VarB4, z9, eVar4, pressed, function0, mVarA2, i13, 0);
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            z4 = z9;
            eVar3 = eVar4;
            primaryCTAStateColors3 = primaryCTAStateColors4;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
            z4 = z2;
            primaryCTAStateColors3 = primaryCTAStateColors2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.genieintro.i
                public final Object invoke(Object obj, Object obj2) {
                    return MADrawableSpecButtonComposableKt.MADrawableSpecButtonComposable$lambda$1(eVar3, textWithAccessibility, z4, primaryCTAStateColors3, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MADrawableSpecButtonComposable$lambda$1(androidx.compose.ui.e eVar, TextWithAccessibility textWithAccessibility, boolean z, PrimaryCTAStateColors primaryCTAStateColors, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        MADrawableSpecButtonComposable(eVar, textWithAccessibility, z, primaryCTAStateColors, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: parseHexColorSafe-4WTKRHQ, reason: not valid java name */
    public static final long m298parseHexColorSafe4WTKRHQ(@Nullable String str, long j) {
        String string;
        if (str != null) {
            try {
                string = StringsKt.trim(str).toString();
            } catch (IllegalArgumentException unused) {
            }
        } else {
            string = null;
        }
        if (string != null && string.length() != 0 && StringsKt.startsWith$default(string, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false, 2, (Object) null)) {
            return androidx.compose.ui.graphics.k0.b(Color.parseColor(string));
        }
        return j;
    }
}
