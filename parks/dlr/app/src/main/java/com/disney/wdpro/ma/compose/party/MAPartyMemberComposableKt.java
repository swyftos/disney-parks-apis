package com.disney.wdpro.ma.compose.party;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import c1.oa;
import com.disney.wdpro.ma.compose.party.MAPartyMemberComposableKt;
import com.disney.wdpro.ma.jetpack.compose.common.MAImageConfig;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.google.ar.core.ImageMetadata;
import g3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/compose/party/MAPartyMemberData;", "data", "", "MAPartyMemberComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/compose/party/MAPartyMemberData;Ln1/m;II)V", "PreviewPartyMemberCompose", "(Lcom/disney/wdpro/ma/compose/party/MAPartyMemberData;Ln1/m;I)V", "ma-compose-party_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPartyMemberComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPartyMemberComposable.kt\ncom/disney/wdpro/ma/compose/party/MAPartyMemberComposableKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,104:1\n99#2:105\n97#2,8:106\n106#2:198\n80#3,6:114\n87#3,3:129\n90#3,2:138\n80#3,6:152\n87#3,3:167\n90#3,2:176\n94#3:193\n94#3:197\n391#4,9:120\n400#4:140\n391#4,9:158\n400#4:178\n401#4,2:191\n401#4,2:195\n4360#5,6:132\n4360#5,6:170\n87#6:141\n83#6,10:142\n94#6:194\n1282#7,6:179\n1282#7,6:185\n113#8:199\n113#8:200\n113#8:201\n*S KotlinDebug\n*F\n+ 1 MAPartyMemberComposable.kt\ncom/disney/wdpro/ma/compose/party/MAPartyMemberComposableKt\n*L\n28#1:105\n28#1:106,8\n28#1:198\n28#1:114,6\n28#1:129,3\n28#1:138,2\n43#1:152,6\n43#1:167,3\n43#1:176,2\n43#1:193\n28#1:197\n28#1:120,9\n28#1:140\n43#1:158,9\n43#1:178\n43#1:191,2\n28#1:195,2\n28#1:132,6\n43#1:170,6\n43#1:141\n43#1:142,10\n43#1:194\n55#1:179,6\n71#1:185,6\n97#1:199\n98#1:200\n99#1:201\n*E\n"})
public final class MAPartyMemberComposableKt {
    public static final void MAPartyMemberComposable(@Nullable e eVar, @NotNull final MAPartyMemberData mAPartyMemberData, @Nullable m mVar, final int i, final int i2) {
        final e eVar2;
        int i3;
        m mVar2;
        Intrinsics.checkNotNullParameter(mAPartyMemberData, "data");
        m mVarA = mVar.A(-89707254);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = i | (mVarA.changed(eVar2) ? 4 : 2);
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? mVarA.changed(mAPartyMemberData) : mVarA.P(mAPartyMemberData) ? 32 : 16;
        }
        int i5 = i3;
        if (mVarA.e((i5 & 19) != 18, i5 & 1)) {
            e eVar3 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(-89707254, i5, -1, "com.disney.wdpro.ma.compose.party.MAPartyMemberComposable (MAPartyMemberComposable.kt:26)");
            }
            j jVar = j.a;
            j.e eVarJ = jVar.j();
            b2.e.a aVar = b2.e.a;
            d0 d0VarB = c3.b(eVarJ, aVar.l(), mVarA, 6);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVar3);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            e.a aVar3 = e.a;
            MAAssetComposableKt.MAAssetComposable(i3.r(p2.q(aVar3, mAPartyMemberData.getAvatarImageConfig().getPadding().getStart-D9Ej5fM(), mAPartyMemberData.getAvatarImageConfig().getPadding().getTop-D9Ej5fM(), mAPartyMemberData.getAvatarImageConfig().getPadding().getEnd-D9Ej5fM(), mAPartyMemberData.getAvatarImageConfig().getPadding().getBottom-D9Ej5fM()), mAPartyMemberData.getAvatarImageConfig().getImageSize-D9Ej5fM()), mAPartyMemberData.getAvatarImageConfig().getImageAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
            d0 d0VarA = c0.a(jVar.k(), aVar.k(), mVarA, 0);
            int iHashCode2 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            e eVarE2 = c.e(mVarA, aVar3);
            Function0 function0A2 = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            g0 g0Var = g0.a;
            String text = mAPartyMemberData.getDisplayedTextConfig().getTextWithAccessibility().getText();
            int i6 = mAPartyMemberData.getDisplayedTextConfig().getTextAlign-e0LSkKk();
            j3.g3 fontStyle = mAPartyMemberData.getDisplayedTextConfig().getFontStyle();
            e eVarQ = p2.q(aVar3, mAPartyMemberData.getDisplayedTextConfig().getPadding().getStart-D9Ej5fM(), mAPartyMemberData.getDisplayedTextConfig().getPadding().getTop-D9Ej5fM(), mAPartyMemberData.getDisplayedTextConfig().getPadding().getEnd-D9Ej5fM(), mAPartyMemberData.getDisplayedTextConfig().getPadding().getBottom-D9Ej5fM());
            int i7 = i5 & 112;
            boolean z = i7 == 32 || ((i5 & 64) != 0 && mVarA.P(mAPartyMemberData));
            Object objN = mVarA.N();
            if (z || objN == m.a.a()) {
                objN = new Function1() { // from class: ty.l
                    public final Object invoke(Object obj) {
                        return MAPartyMemberComposableKt.MAPartyMemberComposable$lambda$0$0$0$0(mAPartyMemberData, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            e eVar4 = eVar3;
            oa.l(text, u.f(eVarQ, false, (Function1) objN, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(i6), 0L, 0, false, 0, 0, (Function1) null, fontStyle, mVarA, 0, 0, 65020);
            MATextStyleConfig messageTextConfig = mAPartyMemberData.getMessageTextConfig();
            if (messageTextConfig == null) {
                mVarA.s(2089064374);
                mVarA.q();
                mVar2 = mVarA;
            } else {
                mVarA.s(2089064375);
                String text2 = messageTextConfig.getTextWithAccessibility().getText();
                int i8 = messageTextConfig.getTextAlign-e0LSkKk();
                j3.g3 fontStyle2 = messageTextConfig.getFontStyle();
                e eVarQ2 = p2.q(aVar3, messageTextConfig.getPadding().getStart-D9Ej5fM(), messageTextConfig.getPadding().getTop-D9Ej5fM(), messageTextConfig.getPadding().getEnd-D9Ej5fM(), messageTextConfig.getPadding().getBottom-D9Ej5fM());
                boolean z2 = i7 == 32 || ((i5 & 64) != 0 && mVarA.P(mAPartyMemberData));
                Object objN2 = mVarA.N();
                if (z2 || objN2 == m.a.a()) {
                    objN2 = new Function1() { // from class: ty.m
                        public final Object invoke(Object obj) {
                            return MAPartyMemberComposableKt.MAPartyMemberComposable$lambda$0$0$1$0$0(mAPartyMemberData, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                mVar2 = mVarA;
                oa.l(text2, u.f(eVarQ2, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(i8), 0L, 0, false, 0, 0, (Function1) null, fontStyle2, mVar2, 0, 0, 65020);
                Unit unit = Unit.INSTANCE;
                mVar2.q();
            }
            mVar2.i();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ty.n
                public final Object invoke(Object obj, Object obj2) {
                    return MAPartyMemberComposableKt.MAPartyMemberComposable$lambda$1(eVar2, mAPartyMemberData, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyMemberComposable$lambda$0$0$0$0(MAPartyMemberData mAPartyMemberData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAPartyMemberData.getDisplayedTextConfig().getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyMemberComposable$lambda$0$0$1$0$0(MAPartyMemberData mAPartyMemberData, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAPartyMemberData.getDisplayedTextConfig().getTextWithAccessibility().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyMemberComposable$lambda$1(e eVar, MAPartyMemberData mAPartyMemberData, int i, int i2, m mVar, int i3) {
        MAPartyMemberComposable(eVar, mAPartyMemberData, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void PreviewPartyMemberCompose(final MAPartyMemberData mAPartyMemberData, m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(1641767790);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(mAPartyMemberData) : mVarA.P(mAPartyMemberData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(1641767790, i2, -1, "com.disney.wdpro.ma.compose.party.PreviewPartyMemberCompose (MAPartyMemberComposable.kt:93)");
            }
            float f = 16;
            MAPartyMemberComposable(p2.r(e.a, x3.h.h(f), 0.0f, x3.h.h(f), x3.h.h(f), 2, (Object) null), mAPartyMemberData, mVarA, ((i2 << 3) & 112) | (((MATextStyleConfig.$stable | MAPadding.$stable) | MAImageConfig.$stable) << 3), 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ty.k
                public final Object invoke(Object obj, Object obj2) {
                    return MAPartyMemberComposableKt.PreviewPartyMemberCompose$lambda$0(mAPartyMemberData, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPartyMemberCompose$lambda$0(MAPartyMemberData mAPartyMemberData, int i, m mVar, int i2) {
        PreviewPartyMemberCompose(mAPartyMemberData, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
