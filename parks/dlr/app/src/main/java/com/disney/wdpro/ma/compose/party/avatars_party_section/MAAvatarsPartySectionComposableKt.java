package com.disney.wdpro.ma.compose.party.avatars_party_section;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.l1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b2.p;
import com.disney.wdpro.ma.compose.party.avatars_party_section.MAAvatarsPartySectionComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.google.ar.core.ImageMetadata;
import j2.f;
import j2.k;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import x3.h;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/compose/party/avatars_party_section/MAAvatarsPartySectionComposableConfig;", "config", "", "MAAvatarsPartySectionComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/compose/party/avatars_party_section/MAAvatarsPartySectionComposableConfig;Ln1/m;II)V", "MAAvatarsPartySectionComposablePreview", "(Lcom/disney/wdpro/ma/compose/party/avatars_party_section/MAAvatarsPartySectionComposableConfig;Ln1/m;I)V", "ma-compose-party_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAAvatarsPartySectionComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAAvatarsPartySectionComposable.kt\ncom/disney/wdpro/ma/compose/party/avatars_party_section/MAAvatarsPartySectionComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,125:1\n113#2:126\n113#2:127\n113#2:165\n113#2:167\n113#2:168\n113#2:214\n113#2:266\n113#2:267\n99#3:128\n96#3,9:129\n106#3:265\n80#4,6:138\n87#4,3:153\n90#4,2:162\n80#4,6:181\n87#4,3:196\n90#4,2:205\n94#4:217\n80#4,6:231\n87#4,3:246\n90#4,2:255\n94#4:260\n94#4:264\n391#5,9:144\n400#5:164\n391#5,9:187\n400#5:207\n401#5,2:215\n391#5,9:237\n400#5,3:257\n401#5,2:262\n4360#6,6:156\n4360#6,6:199\n4360#6,6:249\n75#7:166\n55#8:169\n68#8:170\n55#8:219\n68#8:220\n70#9:171\n67#9,9:172\n77#9:218\n70#9:221\n67#9,9:222\n77#9:261\n1282#10,6:208\n*S KotlinDebug\n*F\n+ 1 MAAvatarsPartySectionComposable.kt\ncom/disney/wdpro/ma/compose/party/avatars_party_section/MAAvatarsPartySectionComposableKt\n*L\n39#1:126\n40#1:127\n43#1:165\n46#1:167\n50#1:168\n71#1:214\n61#1:266\n65#1:267\n36#1:128\n36#1:129,9\n36#1:265\n36#1:138,6\n36#1:153,3\n36#1:162,2\n53#1:181,6\n53#1:196,3\n53#1:205,2\n53#1:217\n96#1:231,6\n96#1:246,3\n96#1:255,2\n96#1:260\n36#1:264\n36#1:144,9\n36#1:164\n53#1:187,9\n53#1:207\n53#1:215,2\n96#1:237,9\n96#1:257,3\n36#1:262,2\n36#1:156,6\n53#1:199,6\n96#1:249,6\n44#1:166\n50#1:169\n50#1:170\n95#1:219\n95#1:220\n53#1:171\n53#1:172,9\n53#1:218\n96#1:221\n96#1:222,9\n96#1:261\n60#1:208,6\n*E\n"})
public final class MAAvatarsPartySectionComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void MAAvatarsPartySectionComposable(@Nullable e eVar, @NotNull final MAAvatarsPartySectionComposableConfig mAAvatarsPartySectionComposableConfig, @Nullable m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        e eVar2;
        int i3;
        final e eVar3;
        int i4;
        int i5;
        int i6;
        char c;
        Intrinsics.checkNotNullParameter(mAAvatarsPartySectionComposableConfig, "config");
        m mVarA = mVar.A(-1764387291);
        int i7 = i2 & 1;
        int i8 = 2;
        if (i7 != 0) {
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
            i3 |= mVarA.P(mAAvatarsPartySectionComposableConfig) ? 32 : 16;
        }
        int i9 = 0;
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            eVar3 = i7 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(-1764387291, i3, -1, "com.disney.wdpro.ma.compose.party.avatars_party_section.MAAvatarsPartySectionComposable (MAAvatarsPartySectionComposable.kt:34)");
            }
            b2.e.c cVarA = b2.e.a.a();
            float f = 4;
            e eVarO = p2.o(eVar3, h.h(f), h.h(f));
            d0 d0VarB = c3.b(j.a.j(), cVarA, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarO);
            g.a aVar = g.k0;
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
            float fH = h.h(9);
            float f2 = 40;
            int iH = (int) (((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp / h.h(f2));
            mVarA.s(-454538052);
            int iMin = Math.min(mAAvatarsPartySectionComposableConfig.getAvatars().size(), iH);
            int i10 = 0;
            while (i10 < iMin) {
                MAAssetType.MAImageAsset mAImageAsset = (MAAssetType) mAAvatarsPartySectionComposableConfig.getAvatars().get(i10);
                float fH2 = i10 == 0 ? h.h(i9) : h.h(h.h(-fH) * i10);
                if (mAImageAsset instanceof MAAssetType.MAImageAsset) {
                    mVarA.s(-1205550306);
                    e.a aVar2 = e.a;
                    e eVarA = p.a(f2.f(aVar2, fH2, 0.0f, i8, (Object) null), i10 * (-1.0f));
                    d0 d0VarI = q.i(b2.e.a.o(), false);
                    int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
                    i0 i0VarF2 = mVarA.f();
                    e eVarE2 = c.e(mVarA, eVarA);
                    g.a aVar3 = g.k0;
                    int i11 = iH;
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
                    m mVarA3 = z4.a(mVarA);
                    i5 = iMin;
                    z4.b(mVarA3, d0VarI, aVar3.e());
                    z4.b(mVarA3, i0VarF2, aVar3.g());
                    Function2 function2B2 = aVar3.b();
                    if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                        mVarA3.G(Integer.valueOf(iHashCode2));
                        mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA3, eVarE2, aVar3.f());
                    e eVarI = androidx.compose.foundation.layout.w.a.i(aVar2);
                    Object objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function1() { // from class: uy.a
                            public final Object invoke(Object obj) {
                                return MAAvatarsPartySectionComposableKt.MAAvatarsPartySectionComposable$lambda$0$0$0$0((f) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    c = '0';
                    androidx.compose.foundation.w.b(eVarI, (Function1) objN, mVarA, 48);
                    i6 = i10;
                    i4 = i11;
                    MAImageComposableKt.MAImageTypeComposable(i3.r(aVar2, h.h(f2)), mAImageAsset, (String) null, (x2.h) null, mVarA, 6, 12);
                    mVarA.i();
                    mVarA.q();
                } else {
                    i4 = iH;
                    i5 = iMin;
                    i6 = i10;
                    c = '0';
                    if (mAImageAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset) {
                        mVarA.s(-1204588438);
                        mVarA.q();
                    } else if (mAImageAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
                        mVarA.s(-1204497174);
                        mVarA.q();
                    } else {
                        if (!(mAImageAsset instanceof MAAssetType.MAVideoAsset)) {
                            mVarA.s(-454532110);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(-1204413846);
                        mVarA.q();
                    }
                }
                i10 = i6 + 1;
                iH = i4;
                iMin = i5;
                i8 = 2;
                i9 = 0;
            }
            int i12 = iH;
            mVarA.q();
            if (mAAvatarsPartySectionComposableConfig.getAvatars().size() - i12 > 0) {
                mVarA.s(-1204137450);
                e eVarA2 = p.a(f2.f(e.a, h.h(h.h(-fH) * (i12 - 2)), 0.0f, 2, (Object) null), i12 * (-1.0f));
                d0 d0VarI2 = q.i(b2.e.a.o(), false);
                int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
                i0 i0VarF3 = mVarA.f();
                e eVarE3 = c.e(mVarA, eVarA2);
                g.a aVar4 = g.k0;
                Function0 function0A3 = aVar4.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A3);
                } else {
                    mVarA.g();
                }
                m mVarA4 = z4.a(mVarA);
                z4.b(mVarA4, d0VarI2, aVar4.e());
                z4.b(mVarA4, i0VarF3, aVar4.g());
                Function2 function2B3 = aVar4.b();
                if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                    mVarA4.G(Integer.valueOf(iHashCode3));
                    mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA4, eVarE3, aVar4.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                MAImageComposableKt.MAImageTypeComposable((e) null, new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue313", 0.0f, new MAColorType.MAHexColor(Long.toUnsignedString(MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU())), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), (String) null, (x2.h) null, mVarA, 0, 13);
                mVarA.i();
            } else {
                mVarA.s(-1207931943);
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: uy.b
                public final Object invoke(Object obj, Object obj2) {
                    return MAAvatarsPartySectionComposableKt.MAAvatarsPartySectionComposable$lambda$1(eVar3, mAAvatarsPartySectionComposableConfig, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAAvatarsPartySectionComposable$lambda$0$0$0$0(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        f.i0(fVar, androidx.compose.ui.graphics.i0.b.k(), fVar.T1(h.h(22)), 0L, 0.0f, new k(fVar.T1(h.h(4)), 0.0f, 0, 0, (l1) null, 30, (DefaultConstructorMarker) null), (j0) null, 0, 108, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAAvatarsPartySectionComposable$lambda$1(e eVar, MAAvatarsPartySectionComposableConfig mAAvatarsPartySectionComposableConfig, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        MAAvatarsPartySectionComposable(eVar, mAAvatarsPartySectionComposableConfig, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void MAAvatarsPartySectionComposablePreview(@NotNull final MAAvatarsPartySectionComposableConfig mAAvatarsPartySectionComposableConfig, @Nullable m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Intrinsics.checkNotNullParameter(mAAvatarsPartySectionComposableConfig, "config");
        m mVarA = mVar.A(-508942728);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(mAAvatarsPartySectionComposableConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-508942728, i2, -1, "com.disney.wdpro.ma.compose.party.avatars_party_section.MAAvatarsPartySectionComposablePreview (MAAvatarsPartySectionComposable.kt:118)");
            }
            MAAvatarsPartySectionComposable(e.a, mAAvatarsPartySectionComposableConfig, mVarA, ((i2 << 3) & 112) | 6, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: uy.c
                public final Object invoke(Object obj, Object obj2) {
                    return MAAvatarsPartySectionComposableKt.MAAvatarsPartySectionComposablePreview$lambda$0(mAAvatarsPartySectionComposableConfig, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAAvatarsPartySectionComposablePreview$lambda$0(MAAvatarsPartySectionComposableConfig mAAvatarsPartySectionComposableConfig, int i, m mVar, int i2) throws NoWhenBranchMatchedException {
        MAAvatarsPartySectionComposablePreview(mAAvatarsPartySectionComposableConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
