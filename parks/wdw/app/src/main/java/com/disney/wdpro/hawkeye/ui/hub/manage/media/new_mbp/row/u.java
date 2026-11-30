package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import bx.HawkeyeMbpInfoWithDetails;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.navigation.HawkeyeMbpNavigationDestination;
import com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView;
import com.disney.wdpro.ma.support.core.result.Result;
import dx.HawkeyeAnalyticsRowData;
import dx.HawkeyeMbpRowSecondaryCta;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import po0.c0;
import po0.h0;
import po0.j0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 L2\u00020\u00012\u00020\u0002:\u0001MB?\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ:\u0010%\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192!\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u001d0 H\u0002¢\u0006\u0004\b%\u0010&J/\u0010*\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u0012H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00105R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00109R\u0016\u0010;\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010<\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00109R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001c\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140D8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020A0H8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006N"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/u;", "Landroidx/lifecycle/r1;", "", "Lhr/b;", "Llr/a;", "magicbandPlusConfigurationRepository", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;", "mapToUiSection", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "updateProductStateUseCase", "Law/f;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcx/b;", "mbpNavigator", "<init>", "(Lhr/b;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;Law/f;Lcom/disney/wdpro/analytics/o;Lcx/b;)V", "Ldx/c$b;", "rowData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "F", "(Ldx/c$b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "Ldx/a;", "analyticsPassThrough", "Lbx/e;", "mbpInfo", "", uy.c.GUEST_ID, "", "C", "(Ldx/a;Lbx/e;Ljava/lang/String;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "xbandId", "onFound", "z", "(Lbx/e;Lkotlin/jvm/functions/Function1;)V", "vid", "Lvs/a;", "action", "x", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvs/a;)V", "row", "y", "(Ldx/c$b;)Ljava/lang/String;", "Ldx/c;", "E", "(Ldx/c;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "Law/f;", "Lcom/disney/wdpro/analytics/o;", "Lcx/b;", "", "isReportAsLostEnabled", "Z", "isDeactivateEnabled", "isActivateEnabled", "isFoundEnabled", "Landroidx/lifecycle/r0;", "_rowStateLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Ldx/d;", "_actionRowEvent", "Lpo0/c0;", "Landroidx/lifecycle/m0;", "B", "()Landroidx/lifecycle/m0;", "rowStateLiveData", "Lpo0/h0;", "A", "()Lpo0/h0;", "actionRowEvent", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMBPMediaStatusRowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMBPMediaStatusRowViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/HawkeyeMBPMediaStatusRowViewModel\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,251:1\n62#2,2:252\n71#2,2:254\n*S KotlinDebug\n*F\n+ 1 HawkeyeMBPMediaStatusRowViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/HawkeyeMBPMediaStatusRowViewModel\n*L\n72#1:252,2\n80#1:254,2\n*E\n"})
public final class u extends r1 {

    @NotNull
    private static final String VARIANT_NOT_PAIRED = "notPaired";

    @NotNull
    private static final String VARIANT_PAIRED_NO_TICKET = "pairedNoTicket";

    @NotNull
    private static final String VARIANT_PAIRED_WITH_TICKET = "pairedWithTicket";

    @NotNull
    private final c0<dx.d> _actionRowEvent;

    @NotNull
    private final r0<HawkeyeManageDetailsSectionView.d> _rowStateLiveData;

    @NotNull
    private final aw.f analyticsHelper;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;
    private boolean isActivateEnabled;
    private boolean isDeactivateEnabled;
    private boolean isFoundEnabled;
    private boolean isReportAsLostEnabled;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l mapToUiSection;

    @NotNull
    private final cx.b mbpNavigator;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.products.usecase.d updateProductStateUseCase;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ps.c.values().length];
            try {
                iArr[ps.c.ACTIVATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ps.c.DEACTIVATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ps.c.LOST_STOLEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.HawkeyeMBPMediaStatusRowViewModel$callUpdateProductState$1", f = "HawkeyeMBPMediaStatusRowViewModel.kt", i = {2, 2, 3}, l = {215, 216, 226, 229}, m = "invokeSuspend", n = {"updateProductResult", "updatedProductStatus", "updateProductResult"}, s = {"L$0", "L$1", "L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ vs.a $action;
        final /* synthetic */ String $guestId;
        final /* synthetic */ String $vid;
        final /* synthetic */ String $xbandId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(vs.a aVar, String str, String str2, String str3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$action = aVar;
            this.$guestId = str;
            this.$xbandId = str2;
            this.$vid = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u.this.new c(this.$action, this.$guestId, this.$xbandId, this.$vid, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:23:0x006f  */
        /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00a2, code lost:
        
            if (r2.emit(r4, r11) == r0) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00c2, code lost:
        
            if (r1.emit(r3, r11) == r0) goto L30;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Result.Success success;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = u.this._actionRowEvent;
                dx.d.StatusUpdateInProgress statusUpdateInProgress = new dx.d.StatusUpdateInProgress(this.$action, null, 2, null);
                this.label = 1;
                if (c0Var.emit(statusUpdateInProgress, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i != 2) {
                if (i == 3) {
                } else if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                success = (Result) obj;
                if (success instanceof Result.Success) {
                    HawkeyeProduct.HawkeyeProductStatus hawkeyeProductStatusC = ((HawkeyeProduct) success.getData()).c();
                    c0 c0Var2 = u.this._actionRowEvent;
                    dx.d.StatusChanged statusChanged = new dx.d.StatusChanged(this.$vid, hawkeyeProductStatusC.toHawkeyeMediaTypeStatus(), null, 4, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeProductStatusC);
                    this.label = 3;
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c0 c0Var3 = u.this._actionRowEvent;
                    dx.d.GeneralErrorEvent generalErrorEvent = new dx.d.GeneralErrorEvent(null, this.$vid, 1, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 4;
                }
            }
            return Unit.INSTANCE;
            com.disney.wdpro.hawkeye.domain.products.usecase.d dVar = u.this.updateProductStateUseCase;
            com.disney.wdpro.hawkeye.domain.products.usecase.c cVar = new com.disney.wdpro.hawkeye.domain.products.usecase.c(this.$guestId, this.$xbandId, this.$vid, this.$action);
            this.label = 2;
            obj = dVar.a(cVar, this);
            if (obj != coroutine_suspended) {
                success = (Result) obj;
                if (success instanceof Result.Success) {
                    HawkeyeProduct.HawkeyeProductStatus hawkeyeProductStatusC2 = ((HawkeyeProduct) success.getData()).c();
                    c0 c0Var4 = u.this._actionRowEvent;
                    dx.d.StatusChanged statusChanged2 = new dx.d.StatusChanged(this.$vid, hawkeyeProductStatusC2.toHawkeyeMediaTypeStatus(), null, 4, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeProductStatusC2);
                    this.label = 3;
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c0 c0Var5 = u.this._actionRowEvent;
                    dx.d.GeneralErrorEvent generalErrorEvent2 = new dx.d.GeneralErrorEvent(null, this.$vid, 1, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 4;
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.HawkeyeMBPMediaStatusRowViewModel$findXbandId$2$1", f = "HawkeyeMBPMediaStatusRowViewModel.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HawkeyeMbpInfoWithDetails $mbpInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$mbpInfo = hawkeyeMbpInfoWithDetails;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u.this.new d(this.$mbpInfo, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = u.this._actionRowEvent;
                dx.d.GeneralErrorEvent generalErrorEvent = new dx.d.GeneralErrorEvent(null, this.$mbpInfo.getBaseInfo().g(), 1, null);
                this.label = 1;
                if (c0Var.emit(generalErrorEvent, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public u(@NotNull hr.b<lr.a> bVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, @NotNull com.disney.wdpro.hawkeye.domain.products.usecase.d dVar, @NotNull aw.f fVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull cx.b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "magicbandPlusConfigurationRepository");
        Intrinsics.checkNotNullParameter(lVar, "mapToUiSection");
        Intrinsics.checkNotNullParameter(dVar, "updateProductStateUseCase");
        Intrinsics.checkNotNullParameter(fVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar2, "mbpNavigator");
        this.mapToUiSection = lVar;
        this.updateProductStateUseCase = dVar;
        this.analyticsHelper = fVar;
        this.crashHelper = oVar;
        this.mbpNavigator = bVar2;
        this._rowStateLiveData = new r0<>();
        this._actionRowEvent = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
        Result.Success content = bVar.getContent();
        if (content instanceof Result.Success) {
            lr.a.b bVar3 = (lr.a.b) ((lr.a) content.getData()).a().get("MAGICBAND_PLUS");
            lr.a.b.a aVar = bVar3 instanceof lr.a.b.a ? (lr.a.b.a) bVar3 : null;
            if (aVar != null) {
                this.isReportAsLostEnabled = aVar.c();
                this.isDeactivateEnabled = aVar.b();
                this.isActivateEnabled = aVar.a();
                this.isFoundEnabled = aVar.g();
            }
        }
        if (content instanceof Result.Failure) {
            oVar.recordHandledException(new Exception(((Result.Failure) content).getException()));
        }
    }

    private final void C(HawkeyeAnalyticsRowData analyticsPassThrough, final HawkeyeMbpInfoWithDetails mbpInfo, final String guestId) {
        final vs.a aVar;
        this.analyticsHelper.c(aw.c.MAGIC_BAND_PLUS, analyticsPassThrough.getGuest().getIsPrimary(), analyticsPassThrough.b());
        ps.c cVarC = mbpInfo.getBaseInfo().c();
        int i = cVarC == null ? -1 : b.$EnumSwitchMapping$0[cVarC.ordinal()];
        if (i == 2) {
            aVar = vs.a.ACTIVATE;
        } else if (i != 3) {
            return;
        } else {
            aVar = vs.a.RECOVERED;
        }
        z(mbpInfo, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.t
            public final Object invoke(Object obj) {
                return u.D(this.a, mbpInfo, guestId, aVar, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(u uVar, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, String str, vs.a aVar, String str2) {
        Intrinsics.checkNotNullParameter(str2, "xbandId");
        uVar.x(str2, hawkeyeMbpInfoWithDetails.getBaseInfo().g(), str, aVar);
        return Unit.INSTANCE;
    }

    private final HawkeyeManageDetailsSectionView.d F(final dx.c.VisibleRow rowData) {
        final wr.e eVarB;
        wr.c cVar;
        wr.c cVar2;
        Map mapA = rowData.getCmsContent().a();
        final HawkeyeMbpInfoWithDetails info = rowData.getSelectedMbp().getInfo();
        final String strB = rowData.getGuest().d().b();
        ps.c cVarC = info.getBaseInfo().c();
        final HawkeyeAnalyticsRowData analyticsData = rowData.getAnalyticsData();
        int i = cVarC == null ? -1 : b.$EnumSwitchMapping$0[cVarC.ordinal()];
        HawkeyeMbpRowSecondaryCta hawkeyeMbpRowSecondaryCta = null;
        if (i == 1) {
            zr.b.d dVarK = rowData.getCmsContent().k();
            if (dVarK == null) {
                return null;
            }
            wr.c cVar3 = (wr.c) mapA.get("ACTIVATED");
            if (cVar3 != null && (eVarB = cVar3.b()) != null) {
                hawkeyeMbpRowSecondaryCta = new HawkeyeMbpRowSecondaryCta(eVarB.b(), new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.q
                    public final Object invoke() {
                        return u.G(this.a, eVarB, rowData);
                    }
                });
            }
            return this.mapToUiSection.a(new dx.b.RowWithEndTextAndIcon(dVarK.c(), dVarK.b(), dVarK.a().c(), dVarK.a().d().getText(), dVarK.a().d().getAccessibilityText(), hawkeyeMbpRowSecondaryCta));
        }
        if (i == 2) {
            if (this.isActivateEnabled && (cVar = (wr.c) mapA.get(cVarC.name())) != null) {
                return this.mapToUiSection.a(new dx.b.RowWithButton(cVar.d(), cVar.c(), true, cVar.a(), null, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.r
                    public final Object invoke() {
                        return u.H(this.a, analyticsData, info, strB);
                    }
                }, null, null, 208, null));
            }
            return null;
        }
        if (i == 3 && this.isFoundEnabled && (cVar2 = (wr.c) mapA.get(cVarC.name())) != null) {
            return this.mapToUiSection.a(new dx.b.RowWithButton(cVar2.d(), cVar2.c(), true, cVar2.a(), null, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.s
                public final Object invoke() {
                    return u.I(this.a, analyticsData, info, strB);
                }
            }, null, null, 208, null));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(u uVar, wr.e eVar, dx.c.VisibleRow visibleRow) {
        uVar.mbpNavigator.a(new HawkeyeMbpNavigationDestination.ActiveFeaturesScreen(eVar.a(), uVar.y(visibleRow)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(u uVar, HawkeyeAnalyticsRowData hawkeyeAnalyticsRowData, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, String str) {
        uVar.C(hawkeyeAnalyticsRowData, hawkeyeMbpInfoWithDetails, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(u uVar, HawkeyeAnalyticsRowData hawkeyeAnalyticsRowData, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, String str) {
        uVar.C(hawkeyeAnalyticsRowData, hawkeyeMbpInfoWithDetails, str);
        return Unit.INSTANCE;
    }

    private final void x(String xbandId, String vid, String guestId, vs.a action) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(action, guestId, xbandId, vid, null), 3, (Object) null);
    }

    private final String y(dx.c.VisibleRow row) {
        boolean z = row.getSelectedMbp().getInfo().getPhysicalDevice() != null;
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = row.getSelectedMbp().getInfo().getDetailsInfo();
        boolean z2 = (detailsInfo != null ? detailsInfo.a() : null) != null;
        if (z) {
            return !z2 ? VARIANT_PAIRED_NO_TICKET : VARIANT_PAIRED_WITH_TICKET;
        }
        return VARIANT_NOT_PAIRED;
    }

    private final void z(HawkeyeMbpInfoWithDetails mbpInfo, Function1<? super String, Unit> onFound) {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = mbpInfo.getDetailsInfo();
        if (detailsInfo != null) {
            onFound.invoke(detailsInfo.f());
        } else {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(mbpInfo, null), 3, (Object) null);
        }
    }

    @NotNull
    public h0<dx.d> A() {
        return this._actionRowEvent;
    }

    @NotNull
    public m0<HawkeyeManageDetailsSectionView.d> B() {
        return this._rowStateLiveData;
    }

    public void E(@NotNull dx.c rowData) {
        HawkeyeManageDetailsSectionView.d dVarF;
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        r0<HawkeyeManageDetailsSectionView.d> r0Var = this._rowStateLiveData;
        if (Intrinsics.areEqual(rowData, dx.c.a.INSTANCE)) {
            dVarF = null;
        } else {
            if (!(rowData instanceof dx.c.VisibleRow)) {
                throw new NoWhenBranchMatchedException();
            }
            dVarF = F((dx.c.VisibleRow) rowData);
        }
        r0Var.setValue(dVarF);
    }
}
