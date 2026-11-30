package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsRowSubtitle;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsSectionRowCtaConfiguration;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.navigation.HawkeyeMbpNavigationDestination;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.h0;
import po0.j0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B7\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$R\u001c\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020)028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/t;", "Landroidx/lifecycle/r1;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lhr/b;", "Llr/a$b$a;", "mbpConfigurationRepository", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/f;", "unlinkProductUseCase", "Luw/b;", "mbpNavigator", "Law/a;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;Lhr/b;Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/f;Luw/b;Law/a;)V", "Lvw/b$b;", "rowData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "B", "(Lvw/b$b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "", uy.c.EXTERNAL_NUMBER, "Lkr/c;", "errorBannerContent", "", "D", "(Ljava/lang/String;Lkr/c;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "x", "(Ljava/lang/String;Lkr/c;)Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "Lvw/b;", "A", "(Lvw/b;)V", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/f;", "Luw/b;", "Law/a;", "Landroidx/lifecycle/r0;", "_rowStateLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Lvw/c;", "_actionRowEvent", "Lpo0/c0;", "magicBandPlusConfig", "Llr/a$b$a;", "Landroidx/lifecycle/m0;", "z", "()Landroidx/lifecycle/m0;", "rowStateLiveData", "Lpo0/h0;", "w", "()Lpo0/h0;", "actionRowEvent", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMBPLinkedBandRowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMBPLinkedBandRowViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/HawkeyeMBPLinkedBandRowViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,131:1\n295#2,2:132\n*S KotlinDebug\n*F\n+ 1 HawkeyeMBPLinkedBandRowViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/HawkeyeMBPLinkedBandRowViewModel\n*L\n88#1:132,2\n*E\n"})
public final class t extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final po0.c0<vw.c> _actionRowEvent;

    @NotNull
    private final r0<y0> _rowStateLiveData;

    @NotNull
    private final aw.a analyticsHelper;

    @Nullable
    private final lr.a.b.a magicBandPlusConfig;

    @NotNull
    private final uw.b mbpNavigator;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f unlinkProductUseCase;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.HawkeyeMBPLinkedBandRowViewModel$unlink$1", f = "HawkeyeMBPLinkedBandRowViewModel.kt", i = {}, l = {101, 102, 104, 107}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ kr.c $errorBannerContent;
        final /* synthetic */ String $externalNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, kr.c cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$externalNumber = str;
            this.$errorBannerContent = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return t.this.new a(this.$externalNumber, this.$errorBannerContent, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:22:0x005e  */
        /* JADX WARN: Code duplicated, block: B:25:0x0074  */
        /* JADX WARN: Code duplicated, block: B:27:0x0078  */
        /* JADX WARN: Code duplicated, block: B:32:0x0099  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
        
            if (r13.emit(r14, r10) == r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0093, code lost:
        
            if (r13.emit(r14, r10) == r0) goto L29;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            a aVar;
            Result result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.c0 c0Var = t.this._actionRowEvent;
                vw.c.d.UnlinkInProgress unlinkInProgress = new vw.c.d.UnlinkInProgress(null, 1, null);
                this.label = 1;
                if (c0Var.emit(unlinkInProgress, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                aVar = this;
                result = (Result) obj;
                if (result instanceof Result.Success) {
                    po0.c0 c0Var2 = t.this._actionRowEvent;
                    vw.c.d.Unlinked unlinked = new vw.c.d.Unlinked(aVar.$externalNumber, null, 2, null);
                    aVar.label = 3;
                } else {
                    if (result instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    po0.c0 c0Var3 = t.this._actionRowEvent;
                    vw.c.d.UnlinkFailed unlinkFailed = new vw.c.d.UnlinkFailed(t.this.x(aVar.$externalNumber, aVar.$errorBannerContent), null, 2, null);
                    aVar.label = 4;
                }
            } else {
                if (i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f fVar = t.this.unlinkProductUseCase;
            String str = this.$externalNumber;
            this.label = 2;
            aVar = this;
            obj = com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f.b(fVar, str, (Boolean) null, aVar, 2, (Object) null);
            if (obj != coroutine_suspended) {
                result = (Result) obj;
                if (result instanceof Result.Success) {
                    po0.c0 c0Var4 = t.this._actionRowEvent;
                    vw.c.d.Unlinked unlinked2 = new vw.c.d.Unlinked(aVar.$externalNumber, null, 2, null);
                    aVar.label = 3;
                } else {
                    if (result instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    po0.c0 c0Var5 = t.this._actionRowEvent;
                    vw.c.d.UnlinkFailed unlinkFailed2 = new vw.c.d.UnlinkFailed(t.this.x(aVar.$externalNumber, aVar.$errorBannerContent), null, 2, null);
                    aVar.label = 4;
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public t(@NotNull com.disney.wdpro.analytics.o oVar, @NotNull hr.b<lr.a.b.a> bVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.f fVar, @NotNull uw.b bVar2, @NotNull aw.a aVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar, "mbpConfigurationRepository");
        Intrinsics.checkNotNullParameter(fVar, "unlinkProductUseCase");
        Intrinsics.checkNotNullParameter(bVar2, "mbpNavigator");
        Intrinsics.checkNotNullParameter(aVar, "analyticsHelper");
        this.unlinkProductUseCase = fVar;
        this.mbpNavigator = bVar2;
        this.analyticsHelper = aVar;
        this._rowStateLiveData = new r0<>();
        this._actionRowEvent = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
        this.magicBandPlusConfig = (lr.a.b.a) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull(bVar.getContent(), oVar);
    }

    private final y0 B(final vw.b.VisibleRow rowData) {
        wr.c cVarZ = rowData.getCmsContent().z();
        if (cVarZ == null) {
            return null;
        }
        return new y0.SectionWithCta(new HawkeyeMediaDetailsSectionRowCtaConfiguration(cVarZ.a(), true, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.r
            public final Object invoke() {
                return t.C(rowData, this);
            }
        }), cVarZ.d(), new HawkeyeMediaDetailsRowSubtitle(rowData.getCmsContent().B(rowData.getOwnerName()), null, 2, null), null, null, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(vw.b.VisibleRow visibleRow, t tVar) {
        Object next;
        String strG = visibleRow.getSelectedMbp().getInfo().getBaseInfo().g();
        lr.a.b.a aVar = tVar.magicBandPlusConfig;
        if (aVar == null || !aVar.h()) {
            tVar.D(strG, visibleRow.getCmsContent().A());
        } else {
            tVar.mbpNavigator.a(new HawkeyeMbpNavigationDestination.DLRPhotoPassPopupScreen(strG));
        }
        Iterator<T> it = visibleRow.getAnalyticsData().b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((HawkeyeMbpBaseInfoWithPhysicalDevice) next).c().g(), visibleRow.getSelectedMbp().getInfo().getBaseInfo().g()));
        HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) next;
        if (hawkeyeMbpBaseInfoWithPhysicalDevice != null) {
            tVar.analyticsHelper.i(hawkeyeMbpBaseInfoWithPhysicalDevice);
        }
        return Unit.INSTANCE;
    }

    private final void D(String externalNumber, kr.c errorBannerContent) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(externalNumber, errorBannerContent, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MABannerConfig x(final String externalNumber, final kr.c errorBannerContent) {
        return new MABannerConfig(errorBannerContent.a().getText(), errorBannerContent.b().getText(), new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.s
            public final Object invoke(Object obj) {
                return t.y(this.a, externalNumber, errorBannerContent, (MABannerAction) obj);
            }
        }), (Throwable) null, 8, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(t tVar, String str, kr.c cVar, MABannerAction mABannerAction) {
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        if (mABannerAction instanceof MABannerAction.Retry) {
            tVar.D(str, cVar);
        }
        return Unit.INSTANCE;
    }

    public void A(@NotNull vw.b rowData) {
        y0 y0VarB;
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        r0<y0> r0Var = this._rowStateLiveData;
        if (Intrinsics.areEqual(rowData, vw.b.a.INSTANCE)) {
            y0VarB = null;
        } else {
            if (!(rowData instanceof vw.b.VisibleRow)) {
                throw new NoWhenBranchMatchedException();
            }
            y0VarB = B((vw.b.VisibleRow) rowData);
        }
        r0Var.setValue(y0VarB);
    }

    @NotNull
    public h0<vw.c> w() {
        return this._actionRowEvent;
    }

    @NotNull
    public m0<y0> z() {
        return this._rowStateLiveData;
    }
}
