package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import android.content.Context;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.x2;
import c1.oa;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001a?\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\bH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000f\u0010\r\u001a\u000f\u0010\u0010\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreCardModel;", "model", "Landroidx/compose/ui/e;", "modifier", "", "testTagPrefix", "Lkotlin/Function1;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreClickEvent;", "", "onClick", "StoreCard", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreCardModel;Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "StoreCardPreview", "(Ln1/m;I)V", "StoreCardFeaturedPreview", "StoreCardNoOperatingHoursPreview", "StoreCardFeaturedNoOperatingHoursPreview", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoreCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreCard.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreCardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,284:1\n113#2:285\n113#2:286\n113#2:317\n113#2:398\n113#2:443\n113#2:449\n113#2:462\n113#2:463\n113#2:474\n113#2:475\n113#2:476\n113#2:477\n1282#3,6:287\n1282#3,6:293\n1282#3,6:299\n1282#3,6:305\n1282#3,6:311\n1282#3,6:392\n1282#3,6:399\n1282#3,6:450\n1282#3,6:456\n1282#3,6:464\n99#4:318\n96#4,9:319\n106#4:482\n80#5,6:328\n87#5,3:343\n90#5,2:352\n80#5,6:365\n87#5,3:380\n90#5,2:389\n80#5,6:415\n87#5,3:430\n90#5,2:439\n94#5:447\n94#5:472\n94#5:481\n391#6,9:334\n400#6:354\n391#6,9:371\n400#6:391\n391#6,9:421\n400#6:441\n401#6,2:445\n401#6,2:470\n401#6,2:479\n4360#7,6:346\n4360#7,6:383\n4360#7,6:433\n87#8:355\n84#8,9:356\n87#8:405\n84#8,9:406\n94#8:448\n94#8:473\n1869#9:442\n1870#9:444\n75#10:478\n*S KotlinDebug\n*F\n+ 1 StoreCard.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreCardKt\n*L\n113#1:285\n114#1:286\n125#1:317\n141#1:398\n153#1:443\n161#1:449\n187#1:462\n188#1:463\n196#1:474\n201#1:475\n202#1:476\n204#1:477\n236#1:287,6\n252#1:293,6\n266#1:299,6\n281#1:305,6\n120#1:311,6\n135#1:392,6\n142#1:399,6\n165#1:450,6\n170#1:456,6\n189#1:464,6\n117#1:318\n117#1:319,9\n117#1:482\n117#1:328,6\n117#1:343,3\n117#1:352,2\n129#1:365,6\n129#1:380,3\n129#1:389,2\n142#1:415,6\n142#1:430,3\n142#1:439,2\n142#1:447\n129#1:472\n117#1:481\n117#1:334,9\n117#1:354\n129#1:371,9\n129#1:391\n142#1:421,9\n142#1:441\n142#1:445,2\n129#1:470,2\n117#1:479,2\n117#1:346,6\n129#1:383,6\n142#1:433,6\n129#1:355\n129#1:356,9\n142#1:405\n142#1:406,9\n142#1:448\n129#1:473\n150#1:442\n150#1:444\n211#1:478\n*E\n"})
public final class StoreCardKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b A[PHI: r2 r6
  0x009b: PHI (r2v13 int) = (r2v7 int), (r2v15 int) binds: [B:59:0x00a7, B:53:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x009b: PHI (r6v8 androidx.compose.ui.e) = (r6v3 androidx.compose.ui.e), (r6v11 androidx.compose.ui.e) binds: [B:59:0x00a7, B:53:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00db  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:71:0x0127  */
    /* JADX WARN: Code duplicated, block: B:73:0x012c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0137  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x00a9, please report this as an issue */
    public static final void StoreCard(@NotNull final StoreCardModel storeCardModel, @Nullable androidx.compose.ui.e eVar, @Nullable String str, @NotNull final Function1<? super StoreClickEvent, Unit> function1, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        String str2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final String str3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int i4;
        final String str4;
        int i5;
        Intrinsics.checkNotNullParameter(storeCardModel, "model");
        Intrinsics.checkNotNullParameter(function1, "onClick");
        n1.m mVarA = mVar.A(-987536892);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(storeCardModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    str2 = str;
                    int i7 = mVarA.changed(str2) ? 256 : 128;
                    i3 |= i7;
                } else {
                    str2 = str;
                }
                i3 |= i7;
            } else {
                str2 = str;
            }
            if ((i & 3072) == 0) {
                if (mVarA.P(function1)) {
                    i5 = 2048;
                } else {
                    i5 = ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i6 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 4) != 0) {
                        i4 = i3 & (-897);
                        eVar3 = eVar4;
                        str4 = StoreListTestTags.STORE_CARD_PREFIX + storeCardModel.getStoreId();
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-987536892, i4, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreCard (StoreCard.kt:105)");
                    }
                    String buttonLabel = storeCardModel.getButtonLabel();
                    final boolean z2 = !(buttonLabel != null || StringsKt.isBlank(buttonLabel));
                    androidx.compose.ui.e eVarA = x2.a(i3.h(eVar3, 0.0f, 1, (Object) null), str4);
                    o0.g gVarD = o0.h.d(x3.h.h(8));
                    float fH = x3.h.h(4);
                    long jK = androidx.compose.ui.graphics.i0.b.k();
                    v1.b bVarE = v1.v.e(-2065348799, true, new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.n
                        public final Object invoke(Object obj, Object obj2) {
                            return StoreCardKt.StoreCard$lambda$0(storeCardModel, function1, z2, str4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54);
                    String str5 = str4;
                    c1.k0.a(eVarA, gVarD, jK, 0L, (androidx.compose.foundation.t) null, fH, bVarE, mVarA, 1769856, 24);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str3 = str5;
                } else {
                    mVarA.n();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    eVar4 = eVar2;
                }
                i4 = i3;
                eVar3 = eVar4;
                str4 = str2;
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-987536892, i4, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreCard (StoreCard.kt:105)");
                }
                String buttonLabel2 = storeCardModel.getButtonLabel();
                final boolean z3 = !(buttonLabel2 != null || StringsKt.isBlank(buttonLabel2));
                androidx.compose.ui.e eVarA2 = x2.a(i3.h(eVar3, 0.0f, 1, (Object) null), str4);
                o0.g gVarD2 = o0.h.d(x3.h.h(8));
                float fH2 = x3.h.h(4);
                long jK2 = androidx.compose.ui.graphics.i0.b.k();
                v1.b bVarE2 = v1.v.e(-2065348799, true, new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.n
                    public final Object invoke(Object obj, Object obj2) {
                        return StoreCardKt.StoreCard$lambda$0(storeCardModel, function1, z3, str4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54);
                String str6 = str4;
                c1.k0.a(eVarA2, gVarD2, jK2, 0L, (androidx.compose.foundation.t) null, fH2, bVarE2, mVarA, 1769856, 24);
                if (n1.w.P()) {
                    n1.w.X();
                }
                str3 = str6;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                str3 = str2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.t
                    public final Object invoke(Object obj, Object obj2) {
                        return StoreCardKt.StoreCard$lambda$1(storeCardModel, eVar3, str3, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                str2 = str;
                if (mVarA.changed(str2)) {
                }
                i3 |= i7;
            } else {
                str2 = str;
            }
            i3 |= i7;
        } else {
            str2 = str;
        }
        if ((i & 3072) == 0) {
            if (mVarA.P(function1)) {
                i5 = 2048;
            } else {
                i5 = ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE;
            }
            i3 |= i5;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 4) != 0) {
                    i4 = i3 & (-897);
                    eVar3 = eVar4;
                    str4 = StoreListTestTags.STORE_CARD_PREFIX + storeCardModel.getStoreId();
                } else {
                    i4 = i3;
                    eVar3 = eVar4;
                    str4 = str2;
                }
            } else {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 4) != 0) {
                    i4 = i3 & (-897);
                    eVar3 = eVar4;
                    str4 = StoreListTestTags.STORE_CARD_PREFIX + storeCardModel.getStoreId();
                } else {
                    i4 = i3;
                    eVar3 = eVar4;
                    str4 = str2;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-987536892, i4, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreCard (StoreCard.kt:105)");
            }
            String buttonLabel3 = storeCardModel.getButtonLabel();
            final boolean z4 = !(buttonLabel3 != null || StringsKt.isBlank(buttonLabel3));
            androidx.compose.ui.e eVarA3 = x2.a(i3.h(eVar3, 0.0f, 1, (Object) null), str4);
            o0.g gVarD3 = o0.h.d(x3.h.h(8));
            float fH3 = x3.h.h(4);
            long jK3 = androidx.compose.ui.graphics.i0.b.k();
            v1.b bVarE3 = v1.v.e(-2065348799, true, new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.n
                public final Object invoke(Object obj, Object obj2) {
                    return StoreCardKt.StoreCard$lambda$0(storeCardModel, function1, z4, str4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54);
            String str7 = str4;
            c1.k0.a(eVarA3, gVarD3, jK3, 0L, (androidx.compose.foundation.t) null, fH3, bVarE3, mVarA, 1769856, 24);
            if (n1.w.P()) {
                n1.w.X();
            }
            str3 = str7;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            str3 = str2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.t
                public final Object invoke(Object obj, Object obj2) {
                    return StoreCardKt.StoreCard$lambda$1(storeCardModel, eVar3, str3, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCard$lambda$0(final StoreCardModel storeCardModel, final Function1 function1, boolean z, String str, n1.m mVar, int i) {
        int i2;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2065348799, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreCard.<anonymous> (StoreCard.kt:116)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
            String storeId = storeCardModel.getStoreId();
            boolean zChanged = mVar.changed(function1) | mVar.P(storeCardModel);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new StoreCardKt$StoreCard$1$1$1(function1, storeCardModel);
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarC = t2.t0.c(eVarH, storeId, (PointerInputEventHandler) objN);
            float f = 12;
            androidx.compose.ui.e eVarN = p2.n(eVarC, x3.h.h(f));
            b2.e.a aVar2 = b2.e.a;
            b2.e.c cVarI = aVar2.i();
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarB = c3.b(jVar.j(), cVarI, mVar, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarN);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA, d0VarB, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.ui.e eVarD = f3.d(g3.a, aVar, 1.0f, false, 2, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar2.k(), mVar, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarD);
            Function0 function0A2 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            n1.m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e eVarA = x2.a(aVar, str + StoreListTestTags.STORE_CARD_SUFFIX_NAME);
            boolean zP = mVar.P(storeCardModel);
            Object objN2 = mVar.N();
            if (zP || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.a0
                    public final Object invoke(Object obj) {
                        return StoreCardKt.StoreCard$lambda$0$1$0$0$0(storeCardModel, (g3.g0) obj);
                    }
                };
                mVar.G(objN2);
            }
            androidx.compose.ui.e eVarF = g3.u.f(eVarA, false, (Function1) objN2, 1, (Object) null);
            String storeName = storeCardModel.getStoreName();
            j3.g3 g3VarE = xp.b.e();
            u3.v.a aVar4 = u3.v.a;
            oa.l(storeName, eVarF, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, aVar4.b(), false, 1, 0, (Function1) null, g3VarE, mVar, 0, 3120, 55292);
            l3.a(i3.i(aVar, x3.h.h(4)), mVar, 6);
            Object objN3 = mVar.N();
            if (objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.b0
                    public final Object invoke(Object obj) {
                        return StoreCardKt.StoreCard$lambda$0$1$0$1$0((g3.g0) obj);
                    }
                };
                mVar.G(objN3);
            }
            androidx.compose.ui.e eVarE3 = g3.u.e(aVar, true, (Function1) objN3);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar2.k(), mVar, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF3 = mVar.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVar, eVarE3);
            Function0 function0A3 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A3);
            } else {
                mVar.g();
            }
            n1.m mVarA3 = z4.a(mVar);
            z4.b(mVarA3, d0VarA2, aVar3.e());
            z4.b(mVarA3, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE4, aVar3.f());
            oa.l(storeCardModel.getParkName(), x2.a(aVar, str + StoreListTestTags.STORE_CARD_SUFFIX_PARK), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, aVar4.b(), false, 1, 0, (Function1) null, xp.b.c(), mVar, 0, 3120, 55292);
            n1.m mVar2 = mVar;
            mVar2.s(1619186852);
            Iterator<T> it = storeCardModel.getScheduledHours().iterator();
            while (it.hasNext()) {
                oa.l((String) it.next(), x2.a(p2.r(androidx.compose.ui.e.a, 0.0f, x3.h.h(2), 0.0f, 0.0f, 13, (Object) null), str + StoreListTestTags.STORE_CARD_SUFFIX_HOURS), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.d(), mVar, 0, 0, 65532);
                mVar2 = mVar;
            }
            mVar2.q();
            mVar2.i();
            if (z) {
                mVar2.s(545679670);
                androidx.compose.ui.e.a aVar5 = androidx.compose.ui.e.a;
                l3.a(i3.i(aVar5, x3.h.h(f)), mVar2, 6);
                androidx.compose.ui.e eVarA2 = x2.a(aVar5, str + StoreListTestTags.STORE_CARD_SUFFIX_CTA);
                Object objN4 = mVar2.N();
                n1.m.a aVar6 = n1.m.a;
                if (objN4 == aVar6.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.o
                        public final Object invoke(Object obj) {
                            return StoreCardKt.StoreCard$lambda$0$1$0$3$0((g3.g0) obj);
                        }
                    };
                    mVar2.G(objN4);
                }
                androidx.compose.ui.e eVarF2 = g3.u.f(eVarA2, false, (Function1) objN4, 1, (Object) null);
                String buttonLabel = storeCardModel.getButtonLabel();
                j3.g3 g3VarF = xp.b.f();
                boolean zChanged2 = mVar2.changed(function1) | mVar2.P(storeCardModel);
                Object objN5 = mVar2.N();
                if (zChanged2 || objN5 == aVar6.a()) {
                    objN5 = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.p
                        public final Object invoke() {
                            return StoreCardKt.StoreCard$lambda$0$1$0$4$0(function1, storeCardModel);
                        }
                    };
                    mVar2.G(objN5);
                }
                pp.r.c(eVarF2, (s2) null, buttonLabel, 0L, (Function0) objN5, false, false, g3VarF, mVar2, 0, 106);
                mVar2.q();
                i2 = 0;
            } else {
                mVar2.s(546372334);
                final String strB = e3.h.b(R.string.scanngo_accessibility_link, new Object[]{storeCardModel.getStoreName()}, mVar2, 0);
                androidx.compose.ui.e eVarI = i3.i(i3.v(androidx.compose.ui.e.a, x3.h.h(120), 0.0f, 0.0f, 0.0f, 14, (Object) null), x3.h.h(1));
                boolean zChanged3 = mVar2.changed(strB);
                Object objN6 = mVar2.N();
                if (zChanged3 || objN6 == n1.m.a.a()) {
                    objN6 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.q
                        public final Object invoke(Object obj) {
                            return StoreCardKt.StoreCard$lambda$0$1$0$5$0(strB, (g3.g0) obj);
                        }
                    };
                    mVar2.G(objN6);
                }
                i2 = 0;
                oa.l("", g3.u.c(eVarI, (Function1) objN6), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar, 6, 0, 131068);
                mVar2 = mVar;
                mVar2.q();
            }
            mVar2.i();
            androidx.compose.ui.e.a aVar7 = androidx.compose.ui.e.a;
            l3.a(i3.w(aVar7, x3.h.h(f)), mVar2, 6);
            ib.t.b(yb.g.a(yb.j.d(new yb.f.a((Context) mVar2.l(AndroidCompositionLocals_androidKt.g())).c(storeCardModel.getImageUrl()), R.drawable.ic_store_card_placeholder), true).a(), e3.h.b(R.string.scanngo_store_list_uplift_accessibility_role_store_image, new Object[]{storeCardModel.getStoreName()}, mVar2, i2), x2.a(f2.e.a(aVar7.then(z ? i3.t(aVar7, x3.h.h(96), x3.h.h(128)) : i3.r(aVar7, x3.h.h(80))), o0.h.d(x3.h.h(8))), str + StoreListTestTags.STORE_CARD_SUFFIX_IMAGE), e3.d.c(R.drawable.ic_store_card_placeholder, mVar2, i2), (l2.d) null, (l2.d) null, (Function1) null, (Function1) null, (Function1) null, (b2.e) null, x2.h.a.a(), 0.0f, (androidx.compose.ui.graphics.j0) null, 0, false, mVar, 0, 6, 31728);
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
    public static final Unit StoreCard$lambda$0$1$0$0$0(StoreCardModel storeCardModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, storeCardModel.getStoreName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCard$lambda$0$1$0$1$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCard$lambda$0$1$0$3$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCard$lambda$0$1$0$4$0(Function1 function1, StoreCardModel storeCardModel) {
        function1.invoke(new StoreClickEvent(storeCardModel.getStoreId(), storeCardModel.getStoreName(), true));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCard$lambda$0$1$0$5$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCard$lambda$1(StoreCardModel storeCardModel, androidx.compose.ui.e eVar, String str, Function1 function1, int i, int i2, n1.m mVar, int i3) {
        StoreCard(storeCardModel, eVar, str, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void StoreCardFeaturedNoOperatingHoursPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-747553536);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-747553536, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreCardFeaturedNoOperatingHoursPreview (StoreCard.kt:271)");
            }
            StoreCardModel storeCardModel = new StoreCardModel("", "Tomorrowland Launch Depot", "Magic Kingdom Park", null, "", "Start Scanning Items", 8, null);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.w
                    public final Object invoke(Object obj) {
                        return StoreCardKt.StoreCardFeaturedNoOperatingHoursPreview$lambda$0$0((StoreClickEvent) obj);
                    }
                };
                mVarA.G(objN);
            }
            StoreCard(storeCardModel, null, null, (Function1) objN, mVarA, 3072, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.x
                public final Object invoke(Object obj, Object obj2) {
                    return StoreCardKt.StoreCardFeaturedNoOperatingHoursPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCardFeaturedNoOperatingHoursPreview$lambda$0$0(StoreClickEvent storeClickEvent) {
        Intrinsics.checkNotNullParameter(storeClickEvent, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCardFeaturedNoOperatingHoursPreview$lambda$1(int i, n1.m mVar, int i2) {
        StoreCardFeaturedNoOperatingHoursPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void StoreCardFeaturedPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(418807857);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(418807857, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreCardFeaturedPreview (StoreCard.kt:241)");
            }
            StoreCardModel storeCardModel = new StoreCardModel("", "Tomorrowland Launch Depot", "Magic Kingdom Park", CollectionsKt.listOf("Operating – 8:00 AM to 7:00 PM"), "", "Start Scanning Items");
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.y
                    public final Object invoke(Object obj) {
                        return StoreCardKt.StoreCardFeaturedPreview$lambda$0$0((StoreClickEvent) obj);
                    }
                };
                mVarA.G(objN);
            }
            StoreCard(storeCardModel, null, null, (Function1) objN, mVarA, 3072, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.z
                public final Object invoke(Object obj, Object obj2) {
                    return StoreCardKt.StoreCardFeaturedPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCardFeaturedPreview$lambda$0$0(StoreClickEvent storeClickEvent) {
        Intrinsics.checkNotNullParameter(storeClickEvent, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCardFeaturedPreview$lambda$1(int i, n1.m mVar, int i2) {
        StoreCardFeaturedPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void StoreCardNoOperatingHoursPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1734547662);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1734547662, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreCardNoOperatingHoursPreview (StoreCard.kt:257)");
            }
            StoreCardModel storeCardModel = new StoreCardModel("", "Star Traders", "Magic Kingdom Park", null, "", null, 40, null);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.r
                    public final Object invoke(Object obj) {
                        return StoreCardKt.StoreCardNoOperatingHoursPreview$lambda$0$0((StoreClickEvent) obj);
                    }
                };
                mVarA.G(objN);
            }
            StoreCard(storeCardModel, null, null, (Function1) objN, mVarA, 3072, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.s
                public final Object invoke(Object obj, Object obj2) {
                    return StoreCardKt.StoreCardNoOperatingHoursPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCardNoOperatingHoursPreview$lambda$0$0(StoreClickEvent storeClickEvent) {
        Intrinsics.checkNotNullParameter(storeClickEvent, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCardNoOperatingHoursPreview$lambda$1(int i, n1.m mVar, int i2) {
        StoreCardNoOperatingHoursPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void StoreCardPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1330695779);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1330695779, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreCardPreview (StoreCard.kt:226)");
            }
            StoreCardModel storeCardModel = new StoreCardModel("", "Star Traders", "Magic Kingdom Park", CollectionsKt.listOf("Operating – 9:00 AM to 6:00 PM"), "", null, 32, null);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.u
                    public final Object invoke(Object obj) {
                        return StoreCardKt.StoreCardPreview$lambda$0$0((StoreClickEvent) obj);
                    }
                };
                mVarA.G(objN);
            }
            StoreCard(storeCardModel, null, null, (Function1) objN, mVarA, 3072, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.v
                public final Object invoke(Object obj, Object obj2) {
                    return StoreCardKt.StoreCardPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCardPreview$lambda$0$0(StoreClickEvent storeClickEvent) {
        Intrinsics.checkNotNullParameter(storeClickEvent, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoreCardPreview$lambda$1(int i, n1.m mVar, int i2) {
        StoreCardPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
