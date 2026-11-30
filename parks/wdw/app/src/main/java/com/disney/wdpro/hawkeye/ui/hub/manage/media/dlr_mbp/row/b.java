package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.coroutines.InMobileRootLogCallback;
import com.disney.wdpro.eservices_ui.olci.viewmodels.ResortMessagingViewModel;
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
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import po0.h0;
import po0.j0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001d0$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/b;", "Landroidx/lifecycle/r1;", "", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "updateProductStatus", "Law/f;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;Law/f;Lcom/disney/wdpro/analytics/o;)V", "Lvw/b$b;", "rowData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "z", "(Lvw/b$b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "", "x", "(Lvw/b$b;)V", "Lvw/b;", "y", "(Lvw/b;)V", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "Law/f;", "Lcom/disney/wdpro/analytics/o;", "Landroidx/lifecycle/r0;", "_rowStateLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Lvw/c;", "_actionRowEvent", "Lpo0/c0;", "Landroidx/lifecycle/m0;", "w", "()Landroidx/lifecycle/m0;", "rowStateLiveData", "Lpo0/h0;", "v", "()Lpo0/h0;", "actionRowEvent", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final po0.c0<vw.c> _actionRowEvent;

    @NotNull
    private final r0<y0> _rowStateLiveData;

    @NotNull
    private final aw.f analyticsHelper;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.products.usecase.d updateProductStatus;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ps.c.values().length];
            try {
                iArr[ps.c.DEACTIVATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ps.c.LOST_STOLEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.HawkeyeActivateBandRowViewModel$onActivateRowClicked$1", f = "HawkeyeActivateBandRowViewModel.kt", i = {2, 3}, l = {InMobileRootLogCallback.f6004420442, 83, 92, ResortMessagingViewModel.EMAIL_MAX_LENGTH}, m = "invokeSuspend", n = {"statusChangeResult", "statusChangeResult"}, s = {"L$0", "L$0"}, v = 1)
    static final class C0055b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ vw.b.VisibleRow $rowData;
        final /* synthetic */ vw.b.VisibleRow.HawkeyeSelectedMagicBandPlus $selectedMbp;
        final /* synthetic */ vs.a $updateAction;
        final /* synthetic */ String $xbandId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0055b(vs.a aVar, vw.b.VisibleRow visibleRow, String str, vw.b.VisibleRow.HawkeyeSelectedMagicBandPlus hawkeyeSelectedMagicBandPlus, Continuation<? super C0055b> continuation) {
            super(2, continuation);
            this.$updateAction = aVar;
            this.$rowData = visibleRow;
            this.$xbandId = str;
            this.$selectedMbp = hawkeyeSelectedMagicBandPlus;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C0055b(this.$updateAction, this.$rowData, this.$xbandId, this.$selectedMbp, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:22:0x007b  */
        /* JADX WARN: Code duplicated, block: B:25:0x009e  */
        /* JADX WARN: Code duplicated, block: B:27:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:32:0x00dd  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x009b, code lost:
        
            if (r1.emit(r2, r10) == r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00d7, code lost:
        
            if (r1.emit(r3, r10) == r0) goto L29;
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
                po0.c0 c0Var = b.this._actionRowEvent;
                vw.c.AbstractC0209c.StatusUpdateInProgress statusUpdateInProgress = new vw.c.AbstractC0209c.StatusUpdateInProgress(this.$updateAction, null, 2, null);
                this.label = 1;
                if (c0Var.emit(statusUpdateInProgress, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                success = (Result) obj;
                if (success instanceof Result.Success) {
                    po0.c0 c0Var2 = b.this._actionRowEvent;
                    vw.c.AbstractC0209c.StatusChanged statusChanged = new vw.c.AbstractC0209c.StatusChanged((HawkeyeProduct) success.getData(), null, 2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 3;
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    b.this.crashHelper.recordHandledException(((Result.Failure) success).getException());
                    po0.c0 c0Var3 = b.this._actionRowEvent;
                    vw.c.AbstractC0209c.FailedToChange failedToChange = new vw.c.AbstractC0209c.FailedToChange(this.$selectedMbp.getInfo().getBaseInfo().g(), null, 2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 4;
                }
            } else {
                if (i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            com.disney.wdpro.hawkeye.domain.products.usecase.d dVar = b.this.updateProductStatus;
            com.disney.wdpro.hawkeye.domain.products.usecase.c cVar = new com.disney.wdpro.hawkeye.domain.products.usecase.c(this.$rowData.getGuestSwid(), this.$xbandId, this.$selectedMbp.getInfo().getBaseInfo().g(), this.$updateAction);
            this.label = 2;
            obj = dVar.a(cVar, this);
            if (obj != coroutine_suspended) {
                success = (Result) obj;
                if (success instanceof Result.Success) {
                    po0.c0 c0Var4 = b.this._actionRowEvent;
                    vw.c.AbstractC0209c.StatusChanged statusChanged2 = new vw.c.AbstractC0209c.StatusChanged((HawkeyeProduct) success.getData(), null, 2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                    this.label = 3;
                } else {
                    if (success instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    b.this.crashHelper.recordHandledException(((Result.Failure) success).getException());
                    po0.c0 c0Var5 = b.this._actionRowEvent;
                    vw.c.AbstractC0209c.FailedToChange failedToChange2 = new vw.c.AbstractC0209c.FailedToChange(this.$selectedMbp.getInfo().getBaseInfo().g(), null, 2, null);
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

    @Inject
    public b(@NotNull com.disney.wdpro.hawkeye.domain.products.usecase.d dVar, @NotNull aw.f fVar, @NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(dVar, "updateProductStatus");
        Intrinsics.checkNotNullParameter(fVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.updateProductStatus = dVar;
        this.analyticsHelper = fVar;
        this.crashHelper = oVar;
        this._rowStateLiveData = new r0<>();
        this._actionRowEvent = j0.b(0, 0, (oo0.a) null, 7, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(b bVar, vw.b.VisibleRow visibleRow) {
        bVar.x(visibleRow);
        return Unit.INSTANCE;
    }

    private final void x(vw.b.VisibleRow rowData) {
        vs.a aVar;
        String strF;
        vw.b.VisibleRow.HawkeyeSelectedMagicBandPlus selectedMbp = rowData.getSelectedMbp();
        ps.c cVarC = selectedMbp.getInfo().getBaseInfo().c();
        int i = cVarC == null ? -1 : a.$EnumSwitchMapping$0[cVarC.ordinal()];
        if (i == 1) {
            aVar = vs.a.ACTIVATE;
        } else if (i != 2) {
            return;
        } else {
            aVar = vs.a.RECOVERED;
        }
        vs.a aVar2 = aVar;
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = selectedMbp.getInfo().getDetailsInfo();
        if (detailsInfo == null || (strF = detailsInfo.f()) == null) {
            return;
        }
        this.analyticsHelper.c(aw.c.MAGIC_BAND_PLUS, true, rowData.getAnalyticsData().b());
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0055b(aVar2, rowData, strF, selectedMbp, null), 3, (Object) null);
    }

    private final y0 z(final vw.b.VisibleRow rowData) {
        wr.c cVar;
        ps.c cVarC = rowData.getSelectedMbp().getInfo().getBaseInfo().c();
        if ((cVarC == ps.c.DEACTIVATED || cVarC == ps.c.LOST_STOLEN) && (cVar = (wr.c) rowData.getCmsContent().a().get(cVarC.name())) != null) {
            return new y0.SectionWithCta(new HawkeyeMediaDetailsSectionRowCtaConfiguration(cVar.a(), true, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.a
                public final Object invoke() {
                    return b.A(this.a, rowData);
                }
            }), cVar.d(), new HawkeyeMediaDetailsRowSubtitle(cVar.c(), null, 2, null), null, null, 24, null);
        }
        return null;
    }

    @NotNull
    public h0<vw.c> v() {
        return this._actionRowEvent;
    }

    @NotNull
    public m0<y0> w() {
        return this._rowStateLiveData;
    }

    public void y(@NotNull vw.b rowData) {
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        if (Intrinsics.areEqual(rowData, vw.b.a.INSTANCE)) {
            this._rowStateLiveData.setValue((Object) null);
        } else {
            if (!(rowData instanceof vw.b.VisibleRow)) {
                throw new NoWhenBranchMatchedException();
            }
            this._rowStateLiveData.setValue(z((vw.b.VisibleRow) rowData));
        }
    }
}
