package com.disney.wdpro.ma.orion.domain.repositories.guest.service;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.GuestsResponseToOrionGuestsMapper;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.general.GetGuestsPayload;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.UserConflict;
import com.disney.wdpro.ma.orion.services.ea.models.response.UserEligibilityResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.NewRelicUtils;
import java.time.LocalDate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JN\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0087@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/service/OrionGuestService;", "", "apiClient", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "responseMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/GuestsResponseToOrionGuestsMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/GuestsResponseToOrionGuestsMapper;)V", "getGuests", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", NewRelicUtils.AttributeName.ATTRIBUTE_SWID, "", "parkId", "productId", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "experienceId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGuestService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGuestService.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/service/OrionGuestService\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,53:1\n105#2,6:54\n*S KotlinDebug\n*F\n+ 1 OrionGuestService.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/service/OrionGuestService\n*L\n48#1:54,6\n*E\n"})
public final class OrionGuestService {

    @NotNull
    private final OrionVASEaApiClient apiClient;

    @NotNull
    private final GuestsResponseToOrionGuestsMapper responseMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.guest.service.OrionGuestService$getGuests$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.guest.service.OrionGuestService", f = "OrionGuestService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {49}, m = "getGuests", n = {NewRelicUtils.AttributeName.ATTRIBUTE_SWID, "parkId", "productId", "productType", "experienceId", "request", "partyResult", "eligibilityResult", "$this$combine$iv", "resultB$iv", "guest", "eligibility", "$i$f$combine", "$i$a$-combine-OrionGuestService$getGuests$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionGuestService.this.getGuests(null, null, null, null, null, this);
        }
    }

    @Inject
    public OrionGuestService(@NotNull OrionVASEaApiClient orionVASEaApiClient, @NotNull GuestsResponseToOrionGuestsMapper guestsResponseToOrionGuestsMapper) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(guestsResponseToOrionGuestsMapper, "responseMapper");
        this.apiClient = orionVASEaApiClient;
        this.responseMapper = guestsResponseToOrionGuestsMapper;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Nullable
    public final Object getGuests(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable OrionProductType orionProductType, @Nullable String str4, @NotNull Continuation<? super Result<OrionGuests>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            GetGuestsPayload getGuestsPayload = new GetGuestsPayload(new GetGuestsPayload.QueryParameters(str, orionProductType != null ? orionProductType.name() : null, str3, str4, str2, (LocalDate) null));
            Result.Failure result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(this.apiClient.generalResource().getGuests(getGuestsPayload));
            Result.Success success = new Result.Success(new UserEligibilityResponse(new UserConflict(str, UserConflict.Type.ELIGIBLE)));
            if (result instanceof Result.Failure) {
                return new Result.Failure(result.getException());
            }
            if (!(result instanceof Result.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            Object data = success.getData();
            GuestResponse guestResponse = (GuestResponse) ((Result.Success) result).getData();
            UserEligibilityResponse userEligibilityResponse = (UserEligibilityResponse) data;
            GuestsResponseToOrionGuestsMapper guestsResponseToOrionGuestsMapper = this.responseMapper;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(orionProductType);
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str4);
            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(getGuestsPayload);
            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(result);
            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(success);
            anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(success);
            anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(result);
            anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(guestResponse);
            anonymousClass1.L$11 = SpillingKt.nullOutSpilledVariable(userEligibilityResponse);
            anonymousClass1.I$0 = 0;
            anonymousClass1.I$1 = 0;
            anonymousClass1.label = 1;
            objInvoke = guestsResponseToOrionGuestsMapper.invoke(userEligibilityResponse, guestResponse, anonymousClass1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        return new Result.Success((OrionGuests) objInvoke);
    }
}
