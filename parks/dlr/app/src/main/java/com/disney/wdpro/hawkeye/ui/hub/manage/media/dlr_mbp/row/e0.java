package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsRowSubtitle;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsSectionRowCtaConfiguration;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.h0;
import zm0.j0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010 R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001d0%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/e0;", "Landroidx/lifecycle/r1;", "", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "updateProductStateUseCase", "Lnv/f;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;Lnv/f;Lcom/disney/wdpro/analytics/o;)V", "Liw/b$b;", "rowData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "z", "(Liw/b$b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "", "y", "()V", "Liw/b;", "x", "(Liw/b;)V", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "Lnv/f;", "Lcom/disney/wdpro/analytics/o;", "Landroidx/lifecycle/r0;", "_rowStateLiveData", "Landroidx/lifecycle/r0;", "Lzm0/c0;", "Liw/c;", "_actionRowEvent", "Lzm0/c0;", "Liw/b;", "Landroidx/lifecycle/m0;", "w", "()Landroidx/lifecycle/m0;", "rowStateLiveData", "Lzm0/h0;", "v", "()Lzm0/h0;", "actionRowEvent", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e0 extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final zm0.c0<iw.c> _actionRowEvent;

    @NotNull
    private final r0<y0> _rowStateLiveData;

    @NotNull
    private final nv.f analyticsHelper;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @Nullable
    private iw.b rowData;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.products.usecase.d updateProductStateUseCase;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.HawkeyeMbpReportLostRowViewModel$reportAsLost$1", f = "HawkeyeMbpReportLostRowViewModel.kt", i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 3}, l = {82, 84, 93, 97}, m = "invokeSuspend", n = {"xbandId", "reportLostStatus", "xbandId", "reportLostStatus", "xbandId", "reportLostStatus", "changeToLostResult", "xbandId", "reportLostStatus", "changeToLostResult"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ iw.b.VisibleRow $visibleRow;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ e0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(iw.b.VisibleRow visibleRow, e0 e0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$visibleRow = visibleRow;
            this.this$0 = e0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$visibleRow, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:28:0x00be  */
        /* JADX WARN: Code duplicated, block: B:31:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:33:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:38:0x013c  */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00ea, code lost:
        
            if (r2.emit(r7, r10) == r0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0136, code lost:
        
            if (r3.emit(r7, r10) == r0) goto L35;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String strF;
            is.a aVar;
            String str;
            Result.Success success;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = this.$visibleRow.getSelectedMbp().getInfo().getDetailsInfo();
                if (detailsInfo == null || (strF = detailsInfo.f()) == null) {
                    return Unit.INSTANCE;
                }
                aVar = is.a.LOST;
                zm0.c0 c0Var = this.this$0._actionRowEvent;
                iw.c.AbstractC0127c.StatusUpdateInProgress statusUpdateInProgress = new iw.c.AbstractC0127c.StatusUpdateInProgress(aVar, null, 2, null);
                this.L$0 = strF;
                this.L$1 = aVar;
                this.label = 1;
                if (c0Var.emit(statusUpdateInProgress, this) != coroutine_suspended) {
                    str = strF;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                aVar = (is.a) this.L$1;
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                aVar = (is.a) this.L$1;
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                success = (Result) obj;
                if (success instanceof Result.Success) {
                    zm0.c0 c0Var2 = this.this$0._actionRowEvent;
                    iw.c.AbstractC0127c.StatusChanged statusChanged = new iw.c.AbstractC0127c.StatusChanged((HawkeyeProduct) success.getData(), null, 2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 3;
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.this$0.crashHelper.recordHandledException(((Result.Failure) success).getException());
                    zm0.c0 c0Var3 = this.this$0._actionRowEvent;
                    iw.c.AbstractC0127c.FailedToChange failedToChange = new iw.c.AbstractC0127c.FailedToChange(this.$visibleRow.getSelectedMbp().getInfo().getBaseInfo().g(), null, 2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 4;
                }
            } else {
                if (i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            com.disney.wdpro.hawkeye.domain.products.usecase.d dVar = this.this$0.updateProductStateUseCase;
            com.disney.wdpro.hawkeye.domain.products.usecase.c cVar = new com.disney.wdpro.hawkeye.domain.products.usecase.c(this.$visibleRow.getGuestSwid(), str, this.$visibleRow.getSelectedMbp().getInfo().getBaseInfo().g(), aVar);
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
            this.label = 2;
            obj = dVar.a(cVar, this);
            if (obj != coroutine_suspended) {
                success = (Result) obj;
                if (success instanceof Result.Success) {
                    zm0.c0 c0Var4 = this.this$0._actionRowEvent;
                    iw.c.AbstractC0127c.StatusChanged statusChanged2 = new iw.c.AbstractC0127c.StatusChanged((HawkeyeProduct) success.getData(), null, 2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 3;
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.this$0.crashHelper.recordHandledException(((Result.Failure) success).getException());
                    zm0.c0 c0Var5 = this.this$0._actionRowEvent;
                    iw.c.AbstractC0127c.FailedToChange failedToChange2 = new iw.c.AbstractC0127c.FailedToChange(this.$visibleRow.getSelectedMbp().getInfo().getBaseInfo().g(), null, 2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 4;
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
        b(Object obj) {
            super(0, obj, e0.class, "reportAsLost", "reportAsLost()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m621invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m621invoke() {
            ((e0) ((CallableReference) this).receiver).y();
        }
    }

    @Inject
    public e0(@NotNull com.disney.wdpro.hawkeye.domain.products.usecase.d dVar, @NotNull nv.f fVar, @NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(dVar, "updateProductStateUseCase");
        Intrinsics.checkNotNullParameter(fVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.updateProductStateUseCase = dVar;
        this.analyticsHelper = fVar;
        this.crashHelper = oVar;
        this._rowStateLiveData = new r0<>();
        this._actionRowEvent = j0.b(0, 0, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() {
        iw.b bVar = this.rowData;
        if (bVar != null && (bVar instanceof iw.b.VisibleRow)) {
            iw.b.VisibleRow visibleRow = (iw.b.VisibleRow) bVar;
            this.analyticsHelper.f(nv.c.MAGIC_BAND_PLUS, true, visibleRow.getAnalyticsData().b());
            kotlinx.coroutines.k.d(s1.a(this), null, null, new a(visibleRow, this, null), 3, null);
        }
    }

    private final y0 z(iw.b.VisibleRow rowData) {
        if (rowData.getSelectedMbp().getInfo().getBaseInfo().c() != bs.c.ACTIVATED) {
            return null;
        }
        ir.c cVarD = rowData.getCmsContent().d();
        return new y0.SectionWithCta(new HawkeyeMediaDetailsSectionRowCtaConfiguration(cVarD.a(), true, new b(this)), cVarD.d(), new HawkeyeMediaDetailsRowSubtitle(cVarD.c(), null, 2, null), null, null, 24, null);
    }

    @NotNull
    public h0<iw.c> v() {
        return this._actionRowEvent;
    }

    @NotNull
    public m0<y0> w() {
        return this._rowStateLiveData;
    }

    public void x(@NotNull iw.b rowData) {
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        this.rowData = rowData;
        if (Intrinsics.areEqual(rowData, iw.b.a.INSTANCE)) {
            this._rowStateLiveData.setValue((Object) null);
        } else if (rowData instanceof iw.b.VisibleRow) {
            this._rowStateLiveData.setValue(z((iw.b.VisibleRow) rowData));
        }
    }
}
