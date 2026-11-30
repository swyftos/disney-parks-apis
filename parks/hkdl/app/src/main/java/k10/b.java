package k10;

import androidx.lifecycle.i;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.ma.das.api.model.DasError;
import com.disney.wdpro.ma.das.api.model.DasResult;
import com.disney.wdpro.ma.das.api.model.asset.DasContent;
import com.disney.wdpro.ma.das.api.model.asset.DasContentType;
import com.disney.wdpro.ma.das.api.model.response.DasAvailabilityResponse;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, d2 = {"Lk10/b;", "Lhu/a;", "Lcom/disney/wdpro/ma/das/api/DasApi;", "dasApi", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lcom/disney/wdpro/ma/das/api/DasApi;Lkotlinx/coroutines/l0;)V", "Lcom/disney/wdpro/ma/das/api/model/DasResult;", "Lcom/disney/wdpro/ma/das/api/model/response/DasAvailabilityResponse;", "Lcom/disney/wdpro/ma/das/api/model/DasError;", "result", "Let/a;", "d", "(Lcom/disney/wdpro/ma/das/api/model/DasResult;)Let/a;", "", "facilityId", "parkId", "Landroidx/lifecycle/m0;", "a", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/das/api/DasApi;", "Lkotlinx/coroutines/l0;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class b implements hu.a {
    private final DasApi dasApi;
    private final l0 ioDispatcher;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/n0;", "Let/a;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.das.ParkLibFacilityAvailabilitySource$getFacilityCta$1", f = "ParkLibFacilityAvailabilitySource.kt", i = {0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {33, 33}, m = "invokeSuspend", n = {"$this$liveData", "$this$liveData"}, s = {"L$0", "L$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class a extends SuspendLambda implements Function2<n0<et.a>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $facilityId;
        final /* synthetic */ String $parkId;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$parkId = str2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<et.a> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = b.this.new a(this.$facilityId, this.$parkId, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0064, code lost:
        
            if (r4.emit(r10, r9) == r1) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            b bVar;
            n0 n0Var;
            n0 n0Var2 = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    bVar = (b) this.L$2;
                    n0Var = (n0) this.L$1;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            bVar = b.this;
            DasApi dasApi = bVar.dasApi;
            String str = this.$facilityId;
            DasContentType dasContentType = DasContentType.FACILITY_DETAILS;
            String str2 = this.$parkId;
            this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var2);
            this.L$1 = n0Var2;
            this.L$2 = bVar;
            this.label = 1;
            obj = dasApi.getFacilities(str, dasContentType, str2, this);
            if (obj != coroutine_suspended) {
                n0Var = n0Var2;
            }
            return coroutine_suspended;
            et.a aVarD = bVar.d((DasResult) obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var2);
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
        }
    }

    @Inject
    public b(DasApi dasApi, @Named("ioDispatcher") l0 l0Var) {
        Intrinsics.checkNotNullParameter(dasApi, "dasApi");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        this.dasApi = dasApi;
        this.ioDispatcher = l0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final et.a d(DasResult<DasAvailabilityResponse, DasError> result) {
        DasAvailabilityResponse dasAvailabilityResponse;
        DasResult.Success success = result instanceof DasResult.Success ? (DasResult.Success) result : null;
        if (success == null || (dasAvailabilityResponse = (DasAvailabilityResponse) success.getData()) == null) {
            return null;
        }
        DasResult.Success contentResult = dasAvailabilityResponse.getContentResult();
        DasResult.Success success2 = contentResult instanceof DasResult.Success ? contentResult : null;
        DasContent dasContent = success2 != null ? (DasContent) success2.getData() : null;
        DasContent.FacilityDetails facilityDetails = dasContent instanceof DasContent.FacilityDetails ? (DasContent.FacilityDetails) dasContent : null;
        if (facilityDetails == null) {
            return null;
        }
        return new et.a(facilityDetails.getIcon(), facilityDetails.getTitle(), facilityDetails.getTitleBold(), facilityDetails.getSubtitle(), facilityDetails.getSubtitleBold(), facilityDetails.getCtaAnalytics(), facilityDetails.getCtaAnalyticsContext(), facilityDetails.getDeeplink());
    }

    public m0<et.a> a(String facilityId, String parkId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return i.c(this.ioDispatcher, 0L, new a(facilityId, parkId, null), 2, (Object) null);
    }
}
