package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import gw.SelectedMbpBaseInfo;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.ReaderJsonLexerKt;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a£\u0001\u0010\u0016\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u001c\u001a\u00020\u000f*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "Lgw/g;", "carouselState", "Lgw/c;", "selectedMbpBaseDetailsState", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "updateRow", "bluetoothRow", "lightUpThemeRow", "settingsRow", "Lkotlin/Function1;", "", "", "mbpSelectionChangedListener", "linkedBandRow", "assignAdmissionRow", "reportLostRow", "activateRowState", "linkedStatusRow", "m", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/layout/s2;Lgw/g;Lgw/c;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;Ln1/m;III)V", "Landroidx/compose/foundation/lazy/LazyListScope;", "data", "", "showLeadingDivider", "y", "(Landroidx/compose/foundation/lazy/LazyListScope;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;Z)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusDetailsScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusDetailsScreenComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/HawkeyeMagicBandPlusDetailsScreenComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,204:1\n1282#2,6:205\n1282#2,6:215\n1878#3,3:211\n113#4:214\n113#4:221\n113#4:222\n113#4:223\n113#4:224\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusDetailsScreenComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/HawkeyeMagicBandPlusDetailsScreenComposableKt\n*L\n50#1:205,6\n82#1:215,6\n148#1:211,3\n68#1:214\n92#1:221\n104#1:222\n127#1:223\n166#1:224\n*E\n"})
public final class l0 {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit A(y0 y0Var, i0.h hVar, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2124770779, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.addSectionItems.<anonymous> (HawkeyeMagicBandPlusDetailsScreenComposable.kt:194)");
            }
            w0.j(null, y0Var, mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    public static final void m(@Nullable androidx.compose.ui.e eVar, @NotNull final s2 s2Var, @Nullable final gw.g gVar, @Nullable final gw.c cVar, @Nullable final y0 y0Var, @Nullable final y0 y0Var2, @Nullable final y0 y0Var3, @Nullable final y0 y0Var4, @NotNull final Function1<? super Integer, Unit> function1, @Nullable final y0 y0Var5, @Nullable final y0 y0Var6, @Nullable final y0 y0Var7, @Nullable final y0 y0Var8, @Nullable final y0 y0Var9, @Nullable n1.m mVar, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        n1.m mVar2;
        final androidx.compose.ui.e eVar2;
        n1.m mVar3;
        Intrinsics.checkNotNullParameter(s2Var, "contentPadding");
        Intrinsics.checkNotNullParameter(function1, "mbpSelectionChangedListener");
        n1.m mVarA = mVar.A(-307140918);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = i | (mVarA.changed(eVar) ? 4 : 2);
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= mVarA.changed(s2Var) ? 32 : 16;
        }
        int i7 = i & 384;
        int i8 = Uuid.SIZE_BITS;
        if (i7 == 0) {
            i4 |= mVarA.changed(gVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= mVarA.changed(cVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= mVarA.P(y0Var) ? ReaderJsonLexerKt.BATCH_SIZE : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= mVarA.P(y0Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= mVarA.P(y0Var3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= mVarA.P(y0Var4) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= mVarA.P(function1) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i4 |= mVarA.P(y0Var5) ? 536870912 : 268435456;
        }
        int i9 = i4;
        if ((i2 & 6) == 0) {
            i5 = i2 | (mVarA.P(y0Var6) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= mVarA.P(y0Var7) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if (mVarA.P(y0Var8)) {
                i8 = 256;
            }
            i5 |= i8;
        }
        if ((i2 & 3072) == 0) {
            i5 |= mVarA.P(y0Var9) ? 2048 : 1024;
        }
        int i10 = i5;
        if (mVarA.e(((i9 & 306783379) == 306783378 && (i10 & 1171) == 1170) ? false : true, i9 & 1)) {
            androidx.compose.ui.e eVar3 = i6 != 0 ? androidx.compose.ui.e.a : eVar;
            if (n1.w.P()) {
                n1.w.Y(-307140918, i9, i10, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusDetailsScreenComposable (HawkeyeMagicBandPlusDetailsScreenComposable.kt:45)");
            }
            boolean zP = ((i9 & 896) == 256) | ((234881024 & i9) == 67108864) | ((i9 & 7168) == 2048) | mVarA.P(y0Var9) | mVarA.P(y0Var6) | mVarA.P(y0Var2) | mVarA.P(y0Var4) | mVarA.P(y0Var3) | mVarA.P(y0Var) | mVarA.P(y0Var5) | mVarA.P(y0Var7) | mVarA.P(y0Var8);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                mVar3 = mVarA;
                objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.z
                    public final Object invoke(Object obj) {
                        return l0.n(gVar, cVar, y0Var9, y0Var6, y0Var2, y0Var4, y0Var3, y0Var, y0Var5, y0Var7, y0Var8, function1, (LazyListScope) obj);
                    }
                };
                mVar3.G(objN);
            } else {
                mVar3 = mVarA;
            }
            n1.m mVar4 = mVar3;
            androidx.compose.ui.e eVar4 = eVar3;
            LazyDslKt.LazyColumn(eVar4, (LazyListState) null, s2Var, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (d0.w0) null, false, (OverscrollEffect) null, (Function1) objN, mVar4, (i9 & 14) | ((i9 << 3) & 896), 506);
            mVar2 = mVar4;
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar2 = eVar;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.c0
                public final Object invoke(Object obj, Object obj2) {
                    return l0.x(eVar2, s2Var, gVar, cVar, y0Var, y0Var2, y0Var3, y0Var4, function1, y0Var5, y0Var6, y0Var7, y0Var8, y0Var9, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:25:0x00d1  */
    public static final Unit n(final gw.g gVar, final gw.c cVar, y0 y0Var, y0 y0Var2, y0 y0Var3, y0 y0Var4, y0 y0Var5, y0 y0Var6, y0 y0Var7, y0 y0Var8, y0 y0Var9, final Function1 function1, LazyListScope lazyListScope) throws NoWhenBranchMatchedException {
        LazyListScope lazyListScope2;
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        if (gVar instanceof gw.g.EmptyState) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1936622615, true, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.d0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return l0.o(gVar, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
        } else if (gVar instanceof gw.g.Loading) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(684689152, true, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.e0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return l0.p(gVar, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
        } else if (gVar instanceof gw.g.MagicBandsLoaded) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-1889253345, true, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.f0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return l0.q(gVar, function1, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
            if (cVar != null) {
                final SelectedMbpBaseInfo baseMbpInfo = cVar.getBaseMbpInfo();
                LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(1155392304, true, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.g0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return l0.s(baseMbpInfo, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }), 3, (Object) null);
                if (cVar instanceof gw.c.DetailsLoadFailed) {
                    lazyListScope2 = lazyListScope;
                    LazyListScope.item$default(lazyListScope2, (Object) null, (Object) null, v1.v.c(655024157, true, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.h0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return l0.t(cVar, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }), 3, (Object) null);
                } else if (cVar instanceof gw.c.LoadingDetails) {
                    lazyListScope2 = lazyListScope;
                    LazyListScope.item$default(lazyListScope2, (Object) null, (Object) null, v1.v.c(-1214244396, true, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.i0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return l0.u(cVar, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }), 3, (Object) null);
                } else {
                    if (!(cVar instanceof gw.c.DetailsFetched)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    final TextWithAccessibility connectionLoaderMessage = ((gw.c.DetailsFetched) cVar).getConnectionLoaderMessage();
                    if (connectionLoaderMessage != null) {
                        lazyListScope2 = lazyListScope;
                        LazyListScope.item$default(lazyListScope2, (Object) null, (Object) null, v1.v.c(-1989651905, true, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.j0
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return l0.v(connectionLoaderMessage, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }), 3, (Object) null);
                    } else {
                        lazyListScope2 = lazyListScope;
                    }
                }
            } else {
                lazyListScope2 = lazyListScope;
            }
            int i = 0;
            for (Object obj : CollectionsKt.listOfNotNull(new y0[]{y0Var, y0Var2, y0Var3, y0Var4, y0Var5, y0Var6, y0Var7, y0Var8})) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                y(lazyListScope2, (y0) obj, i > 0);
                i = i2;
            }
            if (y0Var9 != null) {
                z(lazyListScope2, y0Var9, false, 2, null);
                LazyListScope.item$default(lazyListScope2, (Object) null, (Object) null, c.INSTANCE.d(), 3, (Object) null);
            }
        } else if (gVar instanceof gw.g.FullScreenError) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v1.v.c(-168228546, true, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.k0
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return l0.w(gVar, (i0.h) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(gw.g gVar, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1936622615, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusDetailsScreenComposable.<anonymous>.<anonymous>.<anonymous> (HawkeyeMagicBandPlusDetailsScreenComposable.kt:53)");
            }
            gw.g.EmptyState emptyState = (gw.g.EmptyState) gVar;
            h.e(null, new MBPlusEmptyStateModel(emptyState.getEmptyAsset(), emptyState.getEmptyAssetAccessibilityText(), null, null, emptyState.getEmptyMessage(), 12, null), mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(gw.g gVar, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(684689152, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusDetailsScreenComposable.<anonymous>.<anonymous>.<anonymous> (HawkeyeMagicBandPlusDetailsScreenComposable.kt:64)");
            }
            ku.d.d(p2.r(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), 0.0f, x3.h.h(247), 0.0f, 0.0f, 13, (Object) null), new MAAssetType.MALottieAsset.MALocalLottieAsset(gu.o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), ((gw.g.Loading) gVar).getLoaderCopy(), (ku.f) null, mVar, 6, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(gw.g gVar, final Function1 function1, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1889253345, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusDetailsScreenComposable.<anonymous>.<anonymous>.<anonymous> (HawkeyeMagicBandPlusDetailsScreenComposable.kt:75)");
            }
            gw.g.MagicBandsLoaded magicBandsLoaded = (gw.g.MagicBandsLoaded) gVar;
            MBPlusCarouselModel mBPlusCarouselModel = new MBPlusCarouselModel(magicBandsLoaded.getDefaultPosition(), magicBandsLoaded.a(), magicBandsLoaded.c(), null, null, 24, null);
            boolean zChanged = mVar.changed(function1);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.a0
                    public final Object invoke(Object obj) {
                        return l0.r(function1, (MBPlusCarouselPageChangeModel) obj);
                    }
                };
                mVar.G(objN);
            }
            u.h(null, (Function1) objN, mBPlusCarouselModel, mVar, 0, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function1 function1, MBPlusCarouselPageChangeModel mBPlusCarouselPageChangeModel) {
        Intrinsics.checkNotNullParameter(mBPlusCarouselPageChangeModel, "it");
        function1.invoke(Integer.valueOf(mBPlusCarouselPageChangeModel.getCurrentPage()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(SelectedMbpBaseInfo selectedMbpBaseInfo, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1155392304, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusDetailsScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HawkeyeMagicBandPlusDetailsScreenComposable.kt:90)");
            }
            y.c(p2.r(androidx.compose.ui.e.a, 0.0f, x3.h.h(24), 0.0f, 0.0f, 13, (Object) null), new HawkeyeMBPDescriptionModel(selectedMbpBaseInfo.getMagicBandPlusName()), mVar, 6, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(gw.c cVar, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(655024157, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusDetailsScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HawkeyeMagicBandPlusDetailsScreenComposable.kt:102)");
            }
            gw.c.DetailsLoadFailed detailsLoadFailed = (gw.c.DetailsLoadFailed) cVar;
            m.d(p2.r(androidx.compose.ui.e.a, 0.0f, x3.h.h(40), 0.0f, 0.0f, 13, (Object) null), new HawkeyeSelectionsNotLoadingModel(detailsLoadFailed.getErrorIcon(), detailsLoadFailed.getErrorMessage()), mVar, 6, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(gw.c cVar, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1214244396, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusDetailsScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HawkeyeMagicBandPlusDetailsScreenComposable.kt:113)");
            }
            ku.d.d(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), new MAAssetType.MALottieAsset.MALocalLottieAsset(gu.o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), ((gw.c.LoadingDetails) cVar).getLoaderCopy(), (ku.f) null, mVar, 6, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(TextWithAccessibility textWithAccessibility, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1989651905, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusDetailsScreenComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HawkeyeMagicBandPlusDetailsScreenComposable.kt:123)");
            }
            ku.d.d(p2.p(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), x3.h.h(16), 0.0f, 2, (Object) null), new MAAssetType.MALottieAsset.MALocalLottieAsset(gu.o.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), textWithAccessibility, (ku.f) null, mVar, 6, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(gw.g gVar, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-168228546, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusDetailsScreenComposable.<anonymous>.<anonymous>.<anonymous> (HawkeyeMagicBandPlusDetailsScreenComposable.kt:164)");
            }
            gw.g.FullScreenError fullScreenError = (gw.g.FullScreenError) gVar;
            m.d(p2.r(androidx.compose.ui.e.a, 0.0f, x3.h.h(62), 0.0f, 0.0f, 13, (Object) null), new HawkeyeSelectionsNotLoadingModel(fullScreenError.getTextWithIcon().c(), fullScreenError.getTextWithIcon().d()), mVar, 6, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(androidx.compose.ui.e eVar, s2 s2Var, gw.g gVar, gw.c cVar, y0 y0Var, y0 y0Var2, y0 y0Var3, y0 y0Var4, Function1 function1, y0 y0Var5, y0 y0Var6, y0 y0Var7, y0 y0Var8, y0 y0Var9, int i, int i2, int i3, n1.m mVar, int i4) {
        m(eVar, s2Var, gVar, cVar, y0Var, y0Var2, y0Var3, y0Var4, function1, y0Var5, y0Var6, y0Var7, y0Var8, y0Var9, mVar, b3.a(i | 1), b3.a(i2), i3);
        return Unit.INSTANCE;
    }

    private static final void y(LazyListScope lazyListScope, final y0 y0Var, boolean z) {
        LazyListScope lazyListScope2;
        if (z) {
            lazyListScope2 = lazyListScope;
            LazyListScope.item$default(lazyListScope2, (Object) null, (Object) null, c.INSTANCE.c(), 3, (Object) null);
        } else {
            lazyListScope2 = lazyListScope;
        }
        LazyListScope.item$default(lazyListScope2, (Object) null, (Object) null, v1.v.c(-2124770779, true, new Function3() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.b0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return l0.A(y0Var, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
    }

    static /* synthetic */ void z(LazyListScope lazyListScope, y0 y0Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        y(lazyListScope, y0Var, z);
    }
}
