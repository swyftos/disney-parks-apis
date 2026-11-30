package com.disney.wdpro.ma.jetpack.compose.composable;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import g3.g0;
import g3.u;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/jetpack/compose/composable/MAIconConfiguration;", "iconConfiguration", "Lcom/disney/wdpro/ma/jetpack/compose/composable/MATextContentConfiguration;", "textConfiguration", "", "MAIconWithTextComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/jetpack/compose/composable/MAIconConfiguration;Lcom/disney/wdpro/ma/jetpack/compose/composable/MATextContentConfiguration;Ln1/m;II)V", "PreviewIconWithText", "(Ln1/m;I)V", "ma-jetpack-compose_release"}, k = BERTags.INTEGER, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAIconWithTextComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAIconWithTextComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/MAIconWithTextComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,95:1\n1282#2,6:96\n99#3:102\n96#3,9:103\n106#3:142\n80#4,6:112\n87#4,3:127\n90#4,2:136\n94#4:141\n391#5,9:118\n400#5,3:138\n4360#6,6:130\n113#7:143\n113#7:144\n*S KotlinDebug\n*F\n+ 1 MAIconWithTextComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/MAIconWithTextComposableKt\n*L\n37#1:96,6\n36#1:102\n36#1:103,9\n36#1:142\n36#1:112,6\n36#1:127,3\n36#1:136,2\n36#1:141\n36#1:118,9\n36#1:138,3\n36#1:130,6\n91#1:143\n92#1:144\n*E\n"})
public final class MAIconWithTextComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void MAIconWithTextComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAIconConfiguration mAIconConfiguration, @NotNull final MATextContentConfiguration mATextContentConfiguration, @Nullable m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        androidx.compose.ui.e eVar2;
        int i3;
        m mVar2;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(mAIconConfiguration, "iconConfiguration");
        Intrinsics.checkNotNullParameter(mATextContentConfiguration, "textConfiguration");
        m mVarA = mVar.A(-360570600);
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
            i3 |= mVarA.P(mAIconConfiguration) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(mATextContentConfiguration) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(-360570600, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.MAIconWithTextComposable (MAIconWithTextComposable.kt:34)");
            }
            boolean zP = mVarA.P(mATextContentConfiguration);
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.b
                    public final Object invoke(Object obj) {
                        return MAIconWithTextComposableKt.MAIconWithTextComposable$lambda$0$0(mATextContentConfiguration, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarF = u.f(eVar3, false, (Function1) objN, 1, (Object) null);
            d0 d0VarB = c3.b(j.a.j(), b2.e.a.i(), mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            g3 g3Var = g3.a;
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            MAAssetComposableKt.MAAssetComposable(i3.r(aVar2, mAIconConfiguration.m216getAssetSizeD9Ej5fM()), mAIconConfiguration.getAssetType(), null, null, mVarA, 0, 12);
            l3.a(i3.w(aVar2, mAIconConfiguration.m217getIconSpacingD9Ej5fM()), mVarA, 0);
            mVar2 = mVarA;
            oa.l(mATextContentConfiguration.getTextWithAccessibility().getText(), (androidx.compose.ui.e) null, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.m276getTextStyleXOJAsU$default(MAHyperionTypography.INSTANCE, mATextContentConfiguration.getFontWeight(), mATextContentConfiguration.getFontSize(), mATextContentConfiguration.m222getColor0d7_KjU(), mATextContentConfiguration.getFontFamily(), null, 16, null), mVar2, 0, 0, 65534);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.c
                public final Object invoke(Object obj, Object obj2) {
                    return MAIconWithTextComposableKt.MAIconWithTextComposable$lambda$2(eVar3, mAIconConfiguration, mATextContentConfiguration, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAIconWithTextComposable$lambda$0$0(MATextContentConfiguration mATextContentConfiguration, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mATextContentConfiguration.getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAIconWithTextComposable$lambda$2(androidx.compose.ui.e eVar, MAIconConfiguration mAIconConfiguration, MATextContentConfiguration mATextContentConfiguration, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        MAIconWithTextComposable(eVar, mAIconConfiguration, mATextContentConfiguration, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void PreviewIconWithText(@Nullable m mVar, final int i) throws NoWhenBranchMatchedException {
        m mVarA = mVar.A(1469843967);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(1469843967, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.PreviewIconWithText (MAIconWithTextComposable.kt:79)");
            }
            MAIconWithTextComposable(null, new MAIconConfiguration(x3.h.h(14), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue182", 18.0f, new MAColorType.MAHexColor("#008900")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), x3.h.h(8), null), new MATextContentConfiguration(new TextWithAccessibility("Sample Text", (String) null, 2, (DefaultConstructorMarker) null), androidx.compose.ui.graphics.i0.b.h(), null, 0, null, 28, null), mVarA, 0, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.a
                public final Object invoke(Object obj, Object obj2) {
                    return MAIconWithTextComposableKt.PreviewIconWithText$lambda$0(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PreviewIconWithText$lambda$0(int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        PreviewIconWithText(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
