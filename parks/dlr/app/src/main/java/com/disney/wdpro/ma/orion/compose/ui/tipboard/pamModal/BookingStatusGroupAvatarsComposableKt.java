package com.disney.wdpro.ma.orion.compose.ui.tipboard.pamModal;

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
import b2.p;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageComposableKt;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.BookingStatusGroupAvatarsComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.pamModal.BookingStatusGroupAvatarsComposableKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import j2.f;
import j2.k;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/BookingStatusGroupAvatarsComposableConfig;", "config", "", "BookingStatusGroupAvatarsComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/BookingStatusGroupAvatarsComposableConfig;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookingStatusGroupAvatarsComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingStatusGroupAvatarsComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/pamModal/BookingStatusGroupAvatarsComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,70:1\n113#2:71\n113#2:72\n113#2:110\n113#2:113\n113#2:159\n113#2:169\n113#2:170\n99#3:73\n96#3,9:74\n106#3:168\n80#4,6:83\n87#4,3:98\n90#4,2:107\n80#4,6:126\n87#4,3:141\n90#4,2:150\n94#4:162\n94#4:167\n391#5,9:89\n400#5:109\n391#5,9:132\n400#5:152\n401#5,2:160\n401#5,2:165\n4360#6,6:101\n4360#6,6:144\n1878#7,2:111\n1880#7:164\n55#8:114\n68#8:115\n70#9:116\n67#9,9:117\n77#9:163\n1282#10,6:153\n*S KotlinDebug\n*F\n+ 1 BookingStatusGroupAvatarsComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/pamModal/BookingStatusGroupAvatarsComposableKt\n*L\n30#1:71\n31#1:72\n34#1:110\n36#1:113\n57#1:159\n47#1:169\n51#1:170\n28#1:73\n28#1:74,9\n28#1:168\n28#1:83,6\n28#1:98,3\n28#1:107,2\n39#1:126,6\n39#1:141,3\n39#1:150,2\n39#1:162\n28#1:167\n28#1:89,9\n28#1:109\n39#1:132,9\n39#1:152\n39#1:160,2\n28#1:165,2\n28#1:101,6\n39#1:144,6\n35#1:111,2\n35#1:164\n36#1:114\n36#1:115\n39#1:116\n39#1:117,9\n39#1:163\n46#1:153,6\n*E\n"})
public final class BookingStatusGroupAvatarsComposableKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    public static final void BookingStatusGroupAvatarsComposable(@Nullable e eVar, @NotNull final BookingStatusGroupAvatarsComposableConfig bookingStatusGroupAvatarsComposableConfig, @Nullable m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        final e eVar2;
        float f;
        Intrinsics.checkNotNullParameter(bookingStatusGroupAvatarsComposableConfig, "config");
        m mVarA = mVar.A(1469474410);
        int i3 = (i & 48) == 0 ? ((i & 64) == 0 ? mVarA.changed(bookingStatusGroupAvatarsComposableConfig) : mVarA.P(bookingStatusGroupAvatarsComposableConfig) ? 32 : 16) | i : i;
        ?? r11 = 0;
        if (mVarA.e((i3 & 17) != 16, i3 & 1)) {
            eVar2 = (i2 & 1) != 0 ? e.a : eVar;
            if (w.P()) {
                w.Y(1469474410, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.pamModal.BookingStatusGroupAvatarsComposable (BookingStatusGroupAvatarsComposable.kt:26)");
            }
            e eVarO = p2.o(e.a, h.h(16), h.h(4));
            d0 d0VarB = c3.b(j.a.j(), b2.e.a.l(), mVarA, 0);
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
            float fH = h.h(12);
            mVarA.s(51106469);
            int i4 = 0;
            for (Object obj : bookingStatusGroupAvatarsComposableConfig.getAvatars()) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                MAAssetType.MAImageAsset mAImageAsset = (MAAssetType) obj;
                float fH2 = i4 == 0 ? h.h((float) r11) : h.h(h.h(-fH) * i4);
                if (mAImageAsset instanceof MAAssetType.MAImageAsset) {
                    mVarA.s(-355616270);
                    e.a aVar2 = e.a;
                    e eVarA = p.a(f2.f(aVar2, fH2, 0.0f, 2, (Object) null), i4 * (-1.0f));
                    d0 d0VarI = q.i(b2.e.a.o(), (boolean) r11);
                    int iHashCode2 = Long.hashCode(n1.h.b(mVarA, (int) r11));
                    i0 i0VarF2 = mVarA.f();
                    e eVarE2 = c.e(mVarA, eVarA);
                    g.a aVar3 = g.k0;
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
                    f = fH;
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
                        objN = new Function1() { // from class: o00.a
                            public final Object invoke(Object obj2) {
                                return BookingStatusGroupAvatarsComposableKt.BookingStatusGroupAvatarsComposable$lambda$0$0$0$0$0((j2.f) obj2);
                            }
                        };
                        mVarA.G(objN);
                    }
                    androidx.compose.foundation.w.b(eVarI, (Function1) objN, mVarA, 48);
                    MAImageComposableKt.MAImageTypeComposable(i3.r(aVar2, h.h(40)), mAImageAsset, (String) null, (x2.h) null, mVarA, 6, 12);
                    mVarA.i();
                    mVarA.q();
                } else {
                    f = fH;
                    if (mAImageAsset instanceof MAAssetType.MALottieAsset.MALocalLottieAsset) {
                        mVarA.s(-354655797);
                        mVarA.q();
                    } else if (mAImageAsset instanceof MAAssetType.MALottieAsset.MANetworkLottieAsset) {
                        mVarA.s(-354610165);
                        mVarA.q();
                    } else {
                        if (!(mAImageAsset instanceof MAAssetType.MAVideoAsset)) {
                            mVarA.s(681263637);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(-354572469);
                        mVarA.q();
                    }
                }
                fH = f;
                i4 = i5;
                r11 = 0;
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar2 = eVar;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: o00.b
                public final Object invoke(Object obj2, Object obj3) {
                    return BookingStatusGroupAvatarsComposableKt.BookingStatusGroupAvatarsComposable$lambda$1(eVar2, bookingStatusGroupAvatarsComposableConfig, i, i2, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookingStatusGroupAvatarsComposable$lambda$0$0$0$0$0(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        f.i0(fVar, androidx.compose.ui.graphics.i0.b.k(), fVar.T1(h.h(22)), 0L, 0.0f, new k(fVar.T1(h.h(4)), 0.0f, 0, 0, (l1) null, 30, (DefaultConstructorMarker) null), (j0) null, 0, 108, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit BookingStatusGroupAvatarsComposable$lambda$1(e eVar, BookingStatusGroupAvatarsComposableConfig bookingStatusGroupAvatarsComposableConfig, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        BookingStatusGroupAvatarsComposable(eVar, bookingStatusGroupAvatarsComposableConfig, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
