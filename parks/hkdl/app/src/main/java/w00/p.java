package w00;

import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.ma.das.api.model.DasError;
import com.disney.wdpro.ma.das.api.model.DasResult;
import com.disney.wdpro.ma.das.api.model.asset.DasContentType;
import com.disney.wdpro.ma.das.api.model.response.DasAvailabilityResponse;
import com.disney.wdpro.ma.das.api.model.response.DasFacilityResponse;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, d2 = {"Lw00/p;", "Lk20/a;", "Lcom/disney/wdpro/ma/das/api/DasApi;", "dasApi", "<init>", "(Lcom/disney/wdpro/ma/das/api/DasApi;)V", "", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/das/api/DasApi;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFDSFacilityProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FDSFacilityProviderImpl.kt\ncom/disney/wdpro/park/FDSFacilityProviderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,37:1\n1563#2:38\n1634#2,3:39\n*S KotlinDebug\n*F\n+ 1 FDSFacilityProviderImpl.kt\ncom/disney/wdpro/park/FDSFacilityProviderImpl\n*L\n20#1:38\n20#1:39,3\n*E\n"})
public final class p implements k20.a {
    private final DasApi dasApi;

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.FDSFacilityProviderImpl", f = "FDSFacilityProviderImpl.kt", i = {}, l = {18}, m = "getFacilityIds", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class a extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return p.this.a(this);
        }
    }

    @Inject
    public p(DasApi dasApi) {
        Intrinsics.checkNotNullParameter(dasApi, "dasApi");
        this.dasApi = dasApi;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // k20.a
    public Object a(Continuation<? super List<String>> continuation) throws NoWhenBranchMatchedException, k20.b {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.label = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        a aVar2 = aVar;
        Object facilities$default = aVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(facilities$default);
            DasApi dasApi = this.dasApi;
            aVar2.label = 1;
            facilities$default = DasApi.getFacilities$default(dasApi, (String) null, (DasContentType) null, (String) null, aVar2, 6, (Object) null);
            if (facilities$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(facilities$default);
        }
        DasResult.Success success = (DasResult) facilities$default;
        if (success instanceof DasResult.Success) {
            List facilities = ((DasAvailabilityResponse) success.getData()).getFacilities();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(facilities, 10));
            Iterator it = facilities.iterator();
            while (it.hasNext()) {
                arrayList.add(((DasFacilityResponse) it.next()).getDbId());
            }
            return arrayList;
        }
        if (!(success instanceof DasResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        DasError.ServiceError serviceError = (DasError) ((DasResult.Failure) success).getError();
        if ((serviceError instanceof DasError.NotEligible) || (serviceError instanceof DasError.UnknownError)) {
            throw new k20.b(null, serviceError.getErrorBody().getPrimaryMessage(), serviceError.getErrorBody().getSecondaryMessage());
        }
        if (!(serviceError instanceof DasError.ServiceError)) {
            throw new NoWhenBranchMatchedException();
        }
        DasError.ServiceError serviceError2 = serviceError;
        throw new k20.b(Boxing.boxInt(serviceError2.getStatusCode()), serviceError2.getErrorBody().getPrimaryMessage(), serviceError2.getErrorBody().getSecondaryMessage());
    }
}
