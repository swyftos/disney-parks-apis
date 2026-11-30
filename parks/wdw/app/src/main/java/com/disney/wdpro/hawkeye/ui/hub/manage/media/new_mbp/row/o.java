package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import bx.HawkeyeMbpInfoWithDetails;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import dx.HawkeyeAnalyticsRowData;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import po0.c0;
import po0.h0;
import po0.j0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B7\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ:\u0010$\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u001b0\u001fH\u0002¢\u0006\u0004\b$\u0010%J/\u0010)\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00104R\u0016\u00106\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0016\u00107\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00104R\u001c\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0012088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001c\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120?8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020<0C8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/o;", "Landroidx/lifecycle/r1;", "", "Lhr/b;", "Llr/a;", "magicbandPlusConfigurationRepository", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;", "mapToUiSection", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "updateProductStateUseCase", "Law/f;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lhr/b;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;Law/f;Lcom/disney/wdpro/analytics/o;)V", "Ldx/c$b;", "rowData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "G", "(Ldx/c$b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "Ldx/a;", "analyticsPassThrough", "Lbx/e;", "mbpInfo", "", uy.c.GUEST_ID, "", "B", "(Ldx/a;Lbx/e;Ljava/lang/String;)V", "E", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "xbandId", "onFound", "y", "(Lbx/e;Lkotlin/jvm/functions/Function1;)V", "vid", "Lvs/a;", "action", "x", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvs/a;)V", "Ldx/c;", "D", "(Ldx/c;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "Law/f;", "Lcom/disney/wdpro/analytics/o;", "", "isReportAsLostEnabled", "Z", "isDeactivateEnabled", "isActivateEnabled", "isFoundEnabled", "Landroidx/lifecycle/r0;", "_rowStateLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Ldx/d;", "_actionRowEvent", "Lpo0/c0;", "Landroidx/lifecycle/m0;", "A", "()Landroidx/lifecycle/m0;", "rowStateLiveData", "Lpo0/h0;", "z", "()Lpo0/h0;", "actionRowEvent", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMBPMediaSecondaryStatusRowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMBPMediaSecondaryStatusRowViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/HawkeyeMBPMediaSecondaryStatusRowViewModel\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,200:1\n62#2,2:201\n71#2,2:203\n1#3:205\n*S KotlinDebug\n*F\n+ 1 HawkeyeMBPMediaSecondaryStatusRowViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/HawkeyeMBPMediaSecondaryStatusRowViewModel\n*L\n67#1:201,2\n75#1:203,2\n*E\n"})
public final class o extends r1 {
    public static final int $stable = 8;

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
    private final com.disney.wdpro.hawkeye.domain.products.usecase.d updateProductStateUseCase;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ps.c.values().length];
            try {
                iArr[ps.c.ACTIVATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ps.c.LOST_STOLEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ps.c.DEACTIVATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.HawkeyeMBPMediaSecondaryStatusRowViewModel$callUpdateProductState$1", f = "HawkeyeMBPMediaSecondaryStatusRowViewModel.kt", i = {2, 2, 3}, l = {180, 181, 191, 194}, m = "invokeSuspend", n = {"updateProductResult", "updatedProductStatus", "updateProductResult"}, s = {"L$0", "L$1", "L$0"}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ vs.a $action;
        final /* synthetic */ String $guestId;
        final /* synthetic */ String $vid;
        final /* synthetic */ String $xbandId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(vs.a aVar, String str, String str2, String str3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$action = aVar;
            this.$guestId = str;
            this.$xbandId = str2;
            this.$vid = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o.this.new b(this.$action, this.$guestId, this.$xbandId, this.$vid, continuation);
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
                c0 c0Var = o.this._actionRowEvent;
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
                    c0 c0Var2 = o.this._actionRowEvent;
                    dx.d.StatusChanged statusChanged = new dx.d.StatusChanged(this.$vid, hawkeyeProductStatusC.toHawkeyeMediaTypeStatus(), null, 4, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeProductStatusC);
                    this.label = 3;
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c0 c0Var3 = o.this._actionRowEvent;
                    dx.d.GeneralErrorEvent generalErrorEvent = new dx.d.GeneralErrorEvent(null, this.$vid, 1, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 4;
                }
            }
            return Unit.INSTANCE;
            com.disney.wdpro.hawkeye.domain.products.usecase.d dVar = o.this.updateProductStateUseCase;
            com.disney.wdpro.hawkeye.domain.products.usecase.c cVar = new com.disney.wdpro.hawkeye.domain.products.usecase.c(this.$guestId, this.$xbandId, this.$vid, this.$action);
            this.label = 2;
            obj = dVar.a(cVar, this);
            if (obj != coroutine_suspended) {
                success = (Result) obj;
                if (success instanceof Result.Success) {
                    HawkeyeProduct.HawkeyeProductStatus hawkeyeProductStatusC2 = ((HawkeyeProduct) success.getData()).c();
                    c0 c0Var4 = o.this._actionRowEvent;
                    dx.d.StatusChanged statusChanged2 = new dx.d.StatusChanged(this.$vid, hawkeyeProductStatusC2.toHawkeyeMediaTypeStatus(), null, 4, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeProductStatusC2);
                    this.label = 3;
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c0 c0Var5 = o.this._actionRowEvent;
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
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.HawkeyeMBPMediaSecondaryStatusRowViewModel$findXbandId$2$1", f = "HawkeyeMBPMediaSecondaryStatusRowViewModel.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HawkeyeMbpInfoWithDetails $mbpInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$mbpInfo = hawkeyeMbpInfoWithDetails;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o.this.new c(this.$mbpInfo, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = o.this._actionRowEvent;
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
    public o(@NotNull hr.b<lr.a> bVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, @NotNull com.disney.wdpro.hawkeye.domain.products.usecase.d dVar, @NotNull aw.f fVar, @NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(bVar, "magicbandPlusConfigurationRepository");
        Intrinsics.checkNotNullParameter(lVar, "mapToUiSection");
        Intrinsics.checkNotNullParameter(dVar, "updateProductStateUseCase");
        Intrinsics.checkNotNullParameter(fVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.mapToUiSection = lVar;
        this.updateProductStateUseCase = dVar;
        this.analyticsHelper = fVar;
        this.crashHelper = oVar;
        this._rowStateLiveData = new r0<>();
        this._actionRowEvent = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
        Result.Success content = bVar.getContent();
        if (content instanceof Result.Success) {
            lr.a.b bVar2 = (lr.a.b) ((lr.a) content.getData()).a().get("MAGICBAND_PLUS");
            lr.a.b.a aVar = bVar2 instanceof lr.a.b.a ? (lr.a.b.a) bVar2 : null;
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

    private final void B(HawkeyeAnalyticsRowData analyticsPassThrough, final HawkeyeMbpInfoWithDetails mbpInfo, final String guestId) {
        this.analyticsHelper.c(aw.c.MAGIC_BAND_PLUS, analyticsPassThrough.getGuest().getIsPrimary(), analyticsPassThrough.b());
        y(mbpInfo, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.n
            public final Object invoke(Object obj) {
                return o.C(this.a, mbpInfo, guestId, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(o oVar, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "xbandId");
        oVar.x(str2, hawkeyeMbpInfoWithDetails.getBaseInfo().g(), str, vs.a.ACTIVATE);
        return Unit.INSTANCE;
    }

    private final void E(HawkeyeAnalyticsRowData analyticsPassThrough, final HawkeyeMbpInfoWithDetails mbpInfo, final String guestId) {
        this.analyticsHelper.f(aw.c.MAGIC_BAND_PLUS, analyticsPassThrough.getGuest().getIsPrimary(), analyticsPassThrough.b());
        y(mbpInfo, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.m
            public final Object invoke(Object obj) {
                return o.F(this.a, mbpInfo, guestId, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(o oVar, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "xbandId");
        oVar.x(str2, hawkeyeMbpInfoWithDetails.getBaseInfo().g(), str, vs.a.LOST);
        return Unit.INSTANCE;
    }

    private final HawkeyeManageDetailsSectionView.d G(dx.c.VisibleRow rowData) {
        Pair pair;
        Map mapA = rowData.getCmsContent().a();
        final HawkeyeMbpInfoWithDetails info = rowData.getSelectedMbp().getInfo();
        final String strB = rowData.getGuest().d().b();
        ps.c cVarC = info.getBaseInfo().c();
        final HawkeyeAnalyticsRowData analyticsData = rowData.getAnalyticsData();
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.k
            public final Object invoke() {
                return o.H(this.a, analyticsData, info, strB);
            }
        };
        Function0 function1 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.l
            public final Object invoke() {
                return o.I(this.a, analyticsData, info, strB);
            }
        };
        int i = cVarC == null ? -1 : a.$EnumSwitchMapping$0[cVarC.ordinal()];
        if (i != 1) {
            if (i == 2) {
                wr.c cVar = (wr.c) mapA.get(cVarC.name());
                if (cVar == null) {
                    return null;
                }
                pair = new Pair(cVar, function0);
            } else {
                if (i != 3) {
                    return null;
                }
                pair = new Pair(rowData.getCmsContent().d(), function1);
            }
        } else {
            if (!this.isReportAsLostEnabled) {
                return null;
            }
            pair = new Pair(rowData.getCmsContent().d(), function1);
        }
        wr.c cVar2 = (wr.c) pair.component1();
        Function0 function2 = (Function0) pair.component2();
        TextWithAccessibility textWithAccessibilityD = cVar2.d();
        TextWithAccessibility textWithAccessibilityC = cVar2.c();
        return this.mapToUiSection.a(new dx.b.RowWithButton(textWithAccessibilityD, !StringsKt.isBlank(textWithAccessibilityC.getText()) ? textWithAccessibilityC : null, true, cVar2.a(), null, function2, null, null, 208, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(o oVar, HawkeyeAnalyticsRowData hawkeyeAnalyticsRowData, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, String str) {
        oVar.B(hawkeyeAnalyticsRowData, hawkeyeMbpInfoWithDetails, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(o oVar, HawkeyeAnalyticsRowData hawkeyeAnalyticsRowData, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, String str) {
        oVar.E(hawkeyeAnalyticsRowData, hawkeyeMbpInfoWithDetails, str);
        return Unit.INSTANCE;
    }

    private final void x(String xbandId, String vid, String guestId, vs.a action) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(action, guestId, xbandId, vid, null), 3, (Object) null);
    }

    private final void y(HawkeyeMbpInfoWithDetails mbpInfo, Function1<? super String, Unit> onFound) {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = mbpInfo.getDetailsInfo();
        if (detailsInfo != null) {
            onFound.invoke(detailsInfo.f());
        } else {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(mbpInfo, null), 3, (Object) null);
        }
    }

    @NotNull
    public m0<HawkeyeManageDetailsSectionView.d> A() {
        return this._rowStateLiveData;
    }

    public void D(@NotNull dx.c rowData) {
        HawkeyeManageDetailsSectionView.d dVarG;
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        r0<HawkeyeManageDetailsSectionView.d> r0Var = this._rowStateLiveData;
        if (Intrinsics.areEqual(rowData, dx.c.a.INSTANCE)) {
            dVarG = null;
        } else {
            if (!(rowData instanceof dx.c.VisibleRow)) {
                throw new NoWhenBranchMatchedException();
            }
            dVarG = G((dx.c.VisibleRow) rowData);
        }
        r0Var.setValue(dVarG);
    }

    @NotNull
    public h0<dx.d> z() {
        return this._actionRowEvent;
    }
}
