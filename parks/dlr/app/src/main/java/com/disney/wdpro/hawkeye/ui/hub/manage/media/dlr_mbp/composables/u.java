package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c1.oa;
import c1.v7;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import gw.MagicBandPlusImageModel;
import j3.g3;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a5\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\u000e²\u0006\u000e\u0010\u000b\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function1;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/c1;", "", "onPageChange", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/b1;", "data", "h", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/b1;Ln1/m;II)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "pageIndicator", "", "accessibilityScrolledPosition", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusCarousel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusCarousel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/HawkeyeMagicBandPlusCarouselKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,207:1\n1282#2,6:208\n1282#2,3:221\n1285#2,3:225\n1282#2,6:229\n1282#2,6:235\n1282#2,6:241\n1282#2,6:289\n1282#2,6:296\n1282#2,6:310\n1282#2,6:316\n1282#2,6:359\n607#3:214\n604#3,6:215\n605#4:224\n75#5:228\n113#6:247\n113#6:295\n113#6:302\n113#6:365\n113#6:366\n85#7:248\n117#7,2:249\n85#7:307\n117#7,2:308\n87#8:251\n83#8,10:252\n94#8:306\n87#8:322\n84#8,9:323\n94#8:370\n80#9,6:262\n87#9,3:277\n90#9,2:286\n94#9:305\n80#9,6:332\n87#9,3:347\n90#9,2:356\n94#9:369\n391#10,9:268\n400#10:288\n401#10,2:303\n391#10,9:338\n400#10:358\n401#10,2:367\n4360#11,6:280\n4360#11,6:350\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusCarousel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/HawkeyeMagicBandPlusCarouselKt\n*L\n67#1:208,6\n68#1:221,3\n68#1:225,3\n70#1:229,6\n74#1:235,6\n79#1:241,6\n112#1:289,6\n117#1:296,6\n136#1:310,6\n143#1:316,6\n161#1:359,6\n68#1:214\n68#1:215,6\n68#1:224\n69#1:228\n97#1:247\n115#1:295\n122#1:302\n176#1:365\n181#1:366\n67#1:248\n67#1:249,2\n117#1:307\n117#1:308,2\n101#1:251\n101#1:252,10\n101#1:306\n133#1:322\n133#1:323,9\n133#1:370\n101#1:262,6\n101#1:277,3\n101#1:286,2\n101#1:305\n133#1:332,6\n133#1:347,3\n133#1:356,2\n133#1:369\n101#1:268,9\n101#1:288\n101#1:303,2\n133#1:338,9\n133#1:358\n133#1:367,2\n101#1:280,6\n133#1:350,6\n*E\n"})
public final class u {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusCarouselKt$HawkeyeMagicBandPlusCarousel$1$1", f = "HawkeyeMagicBandPlusCarousel.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MBPlusCarouselModel $data;
        final /* synthetic */ b2<TextWithAccessibility> $pageIndicator$delegate;
        final /* synthetic */ r80.f $pagerState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(r80.f fVar, MBPlusCarouselModel mBPlusCarouselModel, b2<TextWithAccessibility> b2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$pagerState = fVar;
            this.$data = mBPlusCarouselModel;
            this.$pageIndicator$delegate = b2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$pagerState, this.$data, this.$pageIndicator$delegate, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a aVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r80.f fVar = this.$pagerState;
                int defaultPosition = this.$data.getDefaultPosition();
                this.label = 1;
                aVar = this;
                if (r80.f.q(fVar, defaultPosition, 0.0f, aVar, 2, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                aVar = this;
            }
            u.j(aVar.$pageIndicator$delegate, (TextWithAccessibility) aVar.$data.a().invoke(Boxing.boxInt(aVar.$data.getDefaultPosition() + 1), Boxing.boxInt(aVar.$pagerState.k())));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusCarouselKt$HawkeyeMagicBandPlusCarousel$2$1", f = "HawkeyeMagicBandPlusCarousel.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MADefaultAccessibilityManager $accessibilityManager;
        final /* synthetic */ MBPlusCarouselModel $data;
        final /* synthetic */ Function1<MBPlusCarouselPageChangeModel, Unit> $onPageChange;
        final /* synthetic */ b2<TextWithAccessibility> $pageIndicator$delegate;
        final /* synthetic */ r80.f $pagerState;
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class a<T> implements zm0.j {
            final /* synthetic */ MADefaultAccessibilityManager $accessibilityManager;
            final /* synthetic */ MBPlusCarouselModel $data;
            final /* synthetic */ Function1<MBPlusCarouselPageChangeModel, Unit> $onPageChange;
            final /* synthetic */ b2<TextWithAccessibility> $pageIndicator$delegate;
            final /* synthetic */ r80.f $pagerState;

            /* JADX WARN: Multi-variable type inference failed */
            a(MADefaultAccessibilityManager mADefaultAccessibilityManager, MBPlusCarouselModel mBPlusCarouselModel, r80.f fVar, Function1<? super MBPlusCarouselPageChangeModel, Unit> function1, b2<TextWithAccessibility> b2Var) {
                this.$accessibilityManager = mADefaultAccessibilityManager;
                this.$data = mBPlusCarouselModel;
                this.$pagerState = fVar;
                this.$onPageChange = function1;
                this.$pageIndicator$delegate = b2Var;
            }

            public final Object a(int i, Continuation<? super Unit> continuation) {
                if (!this.$accessibilityManager.isScreenReaderOn()) {
                    u.j(this.$pageIndicator$delegate, (TextWithAccessibility) this.$data.a().invoke(Boxing.boxInt(i + 1), Boxing.boxInt(this.$pagerState.k())));
                    this.$onPageChange.invoke(new MBPlusCarouselPageChangeModel(i, this.$pagerState.k(), this.$data.c().get(i)));
                }
                return Unit.INSTANCE;
            }

            @Override // zm0.j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(r80.f fVar, MADefaultAccessibilityManager mADefaultAccessibilityManager, MBPlusCarouselModel mBPlusCarouselModel, Function1<? super MBPlusCarouselPageChangeModel, Unit> function1, b2<TextWithAccessibility> b2Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$pagerState = fVar;
            this.$accessibilityManager = mADefaultAccessibilityManager;
            this.$data = mBPlusCarouselModel;
            this.$onPageChange = function1;
            this.$pageIndicator$delegate = b2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int c(r80.f fVar) {
            return fVar.f();
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$pagerState, this.$accessibilityManager, this.$data, this.$onPageChange, this.$pageIndicator$delegate, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final r80.f fVar = this.$pagerState;
                zm0.i iVarP = j4.p(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.v
                    public final Object invoke() {
                        return Integer.valueOf(u.b.c(fVar));
                    }
                });
                a aVar = new a(this.$accessibilityManager, this.$data, this.$pagerState, this.$onPageChange, this.$pageIndicator$delegate);
                this.label = 1;
                if (iVarP.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusCarouselKt$HawkeyeMagicBandPlusCarousel$3$1$2$2$1$1", f = "HawkeyeMagicBandPlusCarousel.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ b2<Integer> $accessibilityScrolledPosition$delegate;
        final /* synthetic */ MagicBandPlusImageModel $currentPageModel;
        final /* synthetic */ MBPlusCarouselModel $data;
        final /* synthetic */ Function1<MBPlusCarouselPageChangeModel, Unit> $onPageChange;
        final /* synthetic */ b2<TextWithAccessibility> $pageIndicator$delegate;
        final /* synthetic */ r80.f $pagerState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(MagicBandPlusImageModel magicBandPlusImageModel, r80.f fVar, MBPlusCarouselModel mBPlusCarouselModel, Function1<? super MBPlusCarouselPageChangeModel, Unit> function1, b2<Integer> b2Var, b2<TextWithAccessibility> b2Var2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$currentPageModel = magicBandPlusImageModel;
            this.$pagerState = fVar;
            this.$data = mBPlusCarouselModel;
            this.$onPageChange = function1;
            this.$accessibilityScrolledPosition$delegate = b2Var;
            this.$pageIndicator$delegate = b2Var2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$currentPageModel, this.$pagerState, this.$data, this.$onPageChange, this.$accessibilityScrolledPosition$delegate, this.$pageIndicator$delegate, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            c cVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                u.n(this.$accessibilityScrolledPosition$delegate, this.$currentPageModel.getCurrentPosition());
                r80.f fVar = this.$pagerState;
                int currentPosition = this.$currentPageModel.getCurrentPosition();
                this.label = 1;
                cVar = this;
                if (r80.f.e(fVar, currentPosition, 0.0f, cVar, 2, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                cVar = this;
            }
            u.j(cVar.$pageIndicator$delegate, (TextWithAccessibility) cVar.$data.a().invoke(Boxing.boxInt(cVar.$pagerState.f() + 1), Boxing.boxInt(cVar.$pagerState.k())));
            cVar.$onPageChange.invoke(new MBPlusCarouselPageChangeModel(cVar.$pagerState.f(), cVar.$pagerState.k(), cVar.$data.c().get(cVar.$pagerState.f())));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void h(@Nullable androidx.compose.ui.e eVar, @NotNull final Function1<? super MBPlusCarouselPageChangeModel, Unit> function1, @NotNull final MBPlusCarouselModel mBPlusCarouselModel, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        b2 b2Var;
        Intrinsics.checkNotNullParameter(function1, "onPageChange");
        Intrinsics.checkNotNullParameter(mBPlusCarouselModel, "data");
        n1.m mVarA = mVar.A(-1318320883);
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
            i3 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(mBPlusCarouselModel) ? 256 : Uuid.SIZE_BITS;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1318320883, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusCarousel (HawkeyeMagicBandPlusCarousel.kt:63)");
            }
            final List<MagicBandPlusImageModel> listC = mBPlusCarouselModel.c();
            final r80.f fVarA = r80.g.a(0, mVarA, 0, 1);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(TextWithAccessibility.Companion.empty(), (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            b2 b2Var2 = (b2) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN2);
            }
            final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN2;
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                Object systemService = context.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                objN3 = new MADefaultAccessibilityManager((AccessibilityManager) systemService);
                mVarA.G(objN3);
            }
            MADefaultAccessibilityManager mADefaultAccessibilityManager = (MADefaultAccessibilityManager) objN3;
            List<MagicBandPlusImageModel> listC2 = mBPlusCarouselModel.c();
            boolean zChanged = mVarA.changed(fVarA) | mVarA.P(mBPlusCarouselModel);
            Object objN4 = mVarA.N();
            if (zChanged || objN4 == aVar.a()) {
                objN4 = new a(fVarA, mBPlusCarouselModel, b2Var2, null);
                mVarA.G(objN4);
            }
            n1.z0.g(listC2, (Function2) objN4, mVarA, 0);
            boolean zChanged2 = mVarA.changed(fVarA) | mVarA.P(mADefaultAccessibilityManager) | mVarA.P(mBPlusCarouselModel) | ((i3 & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE) == 32);
            Object objN5 = mVarA.N();
            if (zChanged2 || objN5 == aVar.a()) {
                b2Var = b2Var2;
                b bVar = new b(fVarA, mADefaultAccessibilityManager, mBPlusCarouselModel, function1, b2Var, null);
                mVarA.G(bVar);
                objN5 = bVar;
            } else {
                b2Var = b2Var2;
            }
            n1.z0.g(fVarA, (Function2) objN5, mVarA, 0);
            androidx.compose.ui.e eVarA = f2.e.a(i3.i(i3.h(eVar4, 0.0f, 1, (Object) null), x3.h.h(249)), new dw.a());
            long jD = androidx.compose.ui.graphics.k0.d(4293324271L);
            final b2 b2Var3 = b2Var;
            v1.b bVarE = v1.v.e(-18231727, true, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.n
                public final Object invoke(Object obj, Object obj2) {
                    return u.k(listC, fVarA, b2Var3, mBPlusCarouselModel, p0Var, function1, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54);
            eVar3 = eVar4;
            mVar2 = mVarA;
            v7.c(eVarA, (x1) null, jD, 0L, (androidx.compose.foundation.t) null, 0.0f, bVarE, mVar2, 1573248, 58);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.o
                public final Object invoke(Object obj, Object obj2) {
                    return u.s(eVar3, function1, mBPlusCarouselModel, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TextWithAccessibility i(b2<TextWithAccessibility> b2Var) {
        return (TextWithAccessibility) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(b2<TextWithAccessibility> b2Var, TextWithAccessibility textWithAccessibility) {
        b2Var.setValue(textWithAccessibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(final List list, final r80.f fVar, final b2 b2Var, final MBPlusCarouselModel mBPlusCarouselModel, final kotlinx.coroutines.p0 p0Var, final Function1 function1, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-18231727, i, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusCarousel.<anonymous> (HawkeyeMagicBandPlusCarousel.kt:100)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.foundation.layout.j.m mVarK = androidx.compose.foundation.layout.j.a.k();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar2.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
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
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            String text = i(b2Var).getText();
            int iA = u3.j.b.a();
            g3 g3Var = MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 21, 8, (Object) null);
            Object objN = mVar.N();
            n1.m.a aVar4 = n1.m.a;
            if (objN == aVar4.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.p
                    public final Object invoke(Object obj) {
                        return u.l((g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            oa.l(text, p2.r(i3.C(g0Var.b(g3.u.c(aVar, (Function1) objN), aVar2.k()), (b2.e) null, false, 3, (Object) null), x3.h.h(16), x3.h.h(20), 0.0f, 0.0f, 12, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, g3Var, mVar, 0, 0, 65020);
            Object objN2 = mVar.N();
            if (objN2 == aVar4.a()) {
                objN2 = j4.i(Integer.valueOf(mBPlusCarouselModel.getDefaultPosition()), (i4) null, 2, (Object) null);
                mVar.G(objN2);
            }
            final b2 b2Var2 = (b2) objN2;
            float f = 120;
            r80.b.a(list.size(), aVar, fVar, false, 0.0f, p2.h(x3.h.h(f), x3.h.h(12), x3.h.h(f), x3.h.h(10)), (b2.e.c) null, (d0.w0) null, (Function1) null, false, v1.v.e(-1209390580, true, new Function4() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.q
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return u.o(list, fVar, p0Var, mBPlusCarouselModel, function1, b2Var2, b2Var, (r80.d) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }, mVar, 54), mVar, 196656, 6, 984);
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
    public static final Unit l(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    private static final int m(b2<Integer> b2Var) {
        return ((Number) b2Var.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(b2<Integer> b2Var, int i) {
        b2Var.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(List list, final r80.f fVar, final kotlinx.coroutines.p0 p0Var, final MBPlusCarouselModel mBPlusCarouselModel, final Function1 function1, final b2 b2Var, final b2 b2Var2, final r80.d dVar, final int i, n1.m mVar, int i2) {
        int i3;
        Object obj;
        Intrinsics.checkNotNullParameter(dVar, "$this$HorizontalPager");
        if ((i2 & 6) == 0) {
            i3 = i2 | (mVar.changed(dVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= mVar.w(i) ? 32 : 16;
        }
        if (mVar.e((i3 & 147) != 146, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1209390580, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMagicBandPlusCarousel.<anonymous>.<anonymous>.<anonymous> (HawkeyeMagicBandPlusCarousel.kt:123)");
            }
            final MagicBandPlusImageModel magicBandPlusImageModel = (MagicBandPlusImageModel) list.get(i);
            final boolean z = m(b2Var) == magicBandPlusImageModel.getCurrentPosition();
            final String str = (String) magicBandPlusImageModel.c().invoke(magicBandPlusImageModel.getProductName(), Boolean.valueOf(z), Boolean.valueOf(magicBandPlusImageModel.getIsActivated()), Integer.valueOf(magicBandPlusImageModel.getCurrentPosition() + 1), Integer.valueOf(fVar.k()));
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = i3.f(aVar, 0.0f, 1, (Object) null);
            boolean zChanged = mVar.changed(str) | mVar.t(z);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.r
                    public final Object invoke(Object obj2) {
                        return u.p(str, z, (g3.g0) obj2);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF2 = g3.u.f(eVarF, false, (Function1) objN, 1, (Object) null);
            boolean zP = mVar.P(p0Var) | mVar.P(magicBandPlusImageModel) | mVar.changed(fVar) | mVar.P(mBPlusCarouselModel) | mVar.changed(function1);
            Object objN2 = mVar.N();
            if (zP || objN2 == n1.m.a.a()) {
                obj = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.s
                    public final Object invoke() {
                        return u.q(p0Var, magicBandPlusImageModel, fVar, mBPlusCarouselModel, function1, b2Var, b2Var2);
                    }
                };
                mVar.G(obj);
            } else {
                obj = objN2;
            }
            androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarF2, true, (String) null, (g3.j) null, (f0.m) null, (Function0) obj, 14, (Object) null);
            androidx.compose.foundation.layout.j.m mVarK = androidx.compose.foundation.layout.j.a.k();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar2.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarJ);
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
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            boolean z2 = ((i3 & 14) == 4) | ((i3 & DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE) == 32);
            Object objN3 = mVar.N();
            if (z2 || objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.t
                    public final Object invoke(Object obj2) {
                        return u.r(dVar, i, (androidx.compose.ui.graphics.x0) obj2);
                    }
                };
                mVar.G(objN3);
            }
            MAAssetComposableKt.MAAssetComposable(f2.a.a(g0Var.b(i3.i(i3.h(androidx.compose.ui.graphics.w0.a(aVar, (Function1) objN3), 0.0f, 1, (Object) null), x3.h.h(170)), aVar2.g()), magicBandPlusImageModel.getIsSemiTransparent() ? 0.5f : 1.0f), magicBandPlusImageModel.getImage(), (String) null, (x2.h) null, mVar, 0, 12);
            l3.a(i3.i(aVar, x3.h.h(10)), mVar, 6);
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
    public static final Unit p(String str, boolean z, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        g3.d0.a0(g0Var);
        g3.d0.r0(g0Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(kotlinx.coroutines.p0 p0Var, MagicBandPlusImageModel magicBandPlusImageModel, r80.f fVar, MBPlusCarouselModel mBPlusCarouselModel, Function1 function1, b2 b2Var, b2 b2Var2) {
        kotlinx.coroutines.k.d(p0Var, null, null, new c(magicBandPlusImageModel, fVar, mBPlusCarouselModel, function1, b2Var, b2Var2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(r80.d dVar, int i, androidx.compose.ui.graphics.x0 x0Var) {
        Intrinsics.checkNotNullParameter(x0Var, "$this$graphicsLayer");
        float fB = z3.c.b(0.7f, 1.0f, 1.0f - RangesKt.coerceIn(Math.abs(r80.b.e(dVar, i)), 0.0f, 1.0f));
        x0Var.z(fB);
        x0Var.D(fB);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(androidx.compose.ui.e eVar, Function1 function1, MBPlusCarouselModel mBPlusCarouselModel, int i, int i2, n1.m mVar, int i3) {
        h(eVar, function1, mBPlusCarouselModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
