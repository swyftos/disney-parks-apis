package com.disney.wdpro.ma.jetpack.compose.composable;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import b1.y5;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.google.ar.core.ImageMetadata;
import d3.f0;
import d3.u;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import k3.l;
import k3.y;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.j;
import r3.k;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"MAIconWithTextComposable", "", "modifier", "Landroidx/compose/ui/Modifier;", "iconConfiguration", "Lcom/disney/wdpro/ma/jetpack/compose/composable/MAIconConfiguration;", "textConfiguration", "Lcom/disney/wdpro/ma/jetpack/compose/composable/MATextContentConfiguration;", "(Landroidx/compose/ui/Modifier;Lcom/disney/wdpro/ma/jetpack/compose/composable/MAIconConfiguration;Lcom/disney/wdpro/ma/jetpack/compose/composable/MATextContentConfiguration;Landroidx/compose/runtime/Composer;II)V", "PreviewIconWithText", "(Landroidx/compose/runtime/Composer;I)V", "ma-jetpack-compose_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAIconWithTextComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAIconWithTextComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/MAIconWithTextComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,95:1\n1282#2,6:96\n99#3:102\n96#3,9:103\n106#3:142\n80#4,6:112\n87#4,3:127\n90#4,2:136\n94#4:141\n391#5,9:118\n400#5,3:138\n4360#6,6:130\n113#7:143\n113#7:144\n*S KotlinDebug\n*F\n+ 1 MAIconWithTextComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/MAIconWithTextComposableKt\n*L\n37#1:96,6\n36#1:102\n36#1:103,9\n36#1:142\n36#1:112,6\n36#1:127,3\n36#1:136,2\n36#1:141\n36#1:118,9\n36#1:138,3\n36#1:130,6\n91#1:143\n92#1:144\n*E\n"})
public final class MAIconWithTextComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void MAIconWithTextComposable(Modifier modifier, final MAIconConfiguration mAIconConfiguration, final MATextContentConfiguration mATextContentConfiguration, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(mAIconConfiguration, "iconConfiguration");
        Intrinsics.checkNotNullParameter(mATextContentConfiguration, "textConfiguration");
        Composer composerD = composer.D(-360570600);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(mAIconConfiguration) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(mATextContentConfiguration) ? 256 : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            modifier3 = i4 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-360570600, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MAIconWithTextComposable (MAIconWithTextComposable.kt:34)");
            }
            boolean zR = composerD.R(mATextContentConfiguration);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.b
                    public final Object invoke(Object obj) {
                        return MAIconWithTextComposableKt.MAIconWithTextComposable$lambda$0$0(mATextContentConfiguration, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = u.f(modifier3, false, (Function1) objO, 1, (Object) null);
            d0 d0VarB = b3.b(i.a.j(), y1.e.a.i(), composerD, 48);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarB, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f3 f3Var = f3.a;
            Modifier.a aVar2 = Modifier.a;
            MAAssetComposableKt.MAAssetComposable(g3.r(aVar2, mAIconConfiguration.m22getAssetSizeD9Ej5fM()), mAIconConfiguration.getAssetType(), null, null, composerD, 0, 12);
            j3.a(g3.w(aVar2, mAIconConfiguration.m23getIconSpacingD9Ej5fM()), composerD, 0);
            composer2 = composerD;
            y5.l(mATextContentConfiguration.getTextWithAccessibility().getText(), (Modifier) null, 0L, 0L, (y) null, (k3.d0) null, (l) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.m81getTextStyleXOJAsU$default(MAHyperionTypography.INSTANCE, mATextContentConfiguration.getFontWeight(), mATextContentConfiguration.getFontSize(), mATextContentConfiguration.m28getColor0d7_KjU(), mATextContentConfiguration.getFontFamily(), null, 16, null), composer2, 0, 0, 65534);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.c
                public final Object invoke(Object obj, Object obj2) {
                    return MAIconWithTextComposableKt.MAIconWithTextComposable$lambda$2(modifier3, mAIconConfiguration, mATextContentConfiguration, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAIconWithTextComposable$lambda$0$0(MATextContentConfiguration mATextContentConfiguration, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, mATextContentConfiguration.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAIconWithTextComposable$lambda$2(Modifier modifier, MAIconConfiguration mAIconConfiguration, MATextContentConfiguration mATextContentConfiguration, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        MAIconWithTextComposable(modifier, mAIconConfiguration, mATextContentConfiguration, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void PreviewIconWithText(Composer composer, final int i) throws NoWhenBranchMatchedException {
        Composer composerD = composer.D(1469843967);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1469843967, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.PreviewIconWithText (MAIconWithTextComposable.kt:79)");
            }
            MAIconWithTextComposable(null, new MAIconConfiguration(u3.h.h(14), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue182", 18.0f, new MAColorType.MAHexColor("#008900")), null, 2, null), u3.h.h(8), null), new MATextContentConfiguration(new TextWithAccessibility("Sample Text", (String) null, 2, (DefaultConstructorMarker) null), i0.b.g(), null, 0, null, 28, null), composerD, 0, 1);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.a
                public final Object invoke(Object obj, Object obj2) {
                    return MAIconWithTextComposableKt.PreviewIconWithText$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PreviewIconWithText$lambda$0(int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        PreviewIconWithText(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
