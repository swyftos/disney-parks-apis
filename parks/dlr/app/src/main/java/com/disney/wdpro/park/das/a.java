package com.disney.wdpro.park.das;

import com.disney.wdpro.flutter.park.das.DasEligibilityProvider;
import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.ma.das.api.model.DasError;
import com.disney.wdpro.ma.das.api.model.DasResult;
import com.disney.wdpro.ma.das.api.model.response.DasEligibilityResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/park/das/a;", "Lcom/disney/wdpro/flutter/park/das/DasEligibilityProvider;", "Lcom/disney/wdpro/ma/das/api/DasApi;", "dasApi", "<init>", "(Lcom/disney/wdpro/ma/das/api/DasApi;)V", "", "isEligible", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/das/api/DasApi;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements DasEligibilityProvider {

    @NotNull
    private static final String TAG = "DasEligibility";

    @NotNull
    private final DasApi dasApi;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.das.ParkLibDasEligibilityProvider", f = "ParkLibDasEligibilityProvider.kt", i = {}, l = {26}, m = "isEligible", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.isEligible(this);
        }
    }

    @Inject
    public a(@NotNull DasApi dasApi) {
        Intrinsics.checkNotNullParameter(dasApi, "dasApi");
        this.dasApi = dasApi;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public Object isEligible(@NotNull Continuation<? super Boolean> continuation) throws NoWhenBranchMatchedException {
        b bVar;
        String str;
        boolean zIsEligible;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object eligibility = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(eligibility);
            DasApi dasApi = this.dasApi;
            bVar.label = 1;
            eligibility = dasApi.getEligibility(bVar);
            if (eligibility == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(eligibility);
        }
        DasResult.Success success = (DasResult) eligibility;
        if (success instanceof DasResult.Success) {
            zIsEligible = ((DasEligibilityResponse) success.getData()).isEligible();
            StringBuilder sb = new StringBuilder();
            sb.append("isEligible: DasApi returned Success - isEligible=");
            sb.append(zIsEligible);
        } else {
            if (!(success instanceof DasResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            DasError.ServiceError serviceError = (DasError) ((DasResult.Failure) success).getError();
            if (serviceError instanceof DasError.NotEligible) {
                str = "NotEligible";
            } else if (serviceError instanceof DasError.ServiceError) {
                str = "ServiceError(" + serviceError.getStatusCode() + ")";
            } else {
                if (!(serviceError instanceof DasError.UnknownError)) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "UnknownError";
            }
            String primaryMessage = serviceError.getErrorBody().getPrimaryMessage();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("isEligible: DasApi returned Failure - errorType=");
            sb2.append(str);
            sb2.append(", primaryMessage=");
            sb2.append(primaryMessage);
            zIsEligible = false;
        }
        return Boxing.boxBoolean(zIsEligible);
    }
}
