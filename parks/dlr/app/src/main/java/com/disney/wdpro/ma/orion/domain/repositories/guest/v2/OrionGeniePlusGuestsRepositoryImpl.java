package com.disney.wdpro.ma.orion.domain.repositories.guest.v2;

import com.disney.wdpro.ma.orion.domain.repositories.guest.v2.mapper.GuestsResponseToOrionGuestsV2Mapper;
import com.disney.wdpro.ma.orion.domain.repositories.guest.v2.model.OrionGeniePlusGuests;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieGetGuestsPayload;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/v2/OrionGeniePlusGuestsRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/v2/OrionGeniePlusGuestsRepository;", "genieResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResource;", "mapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/v2/mapper/GuestsResponseToOrionGuestsV2Mapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResource;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/v2/mapper/GuestsResponseToOrionGuestsV2Mapper;)V", "getGuests", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/v2/model/OrionGeniePlusGuests;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "productId", "", EADetailsManagerImpl.ORDER_ID, "productDate", "Ljava/time/LocalDate;", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusGuestsRepositoryImpl implements OrionGeniePlusGuestsRepository {

    @NotNull
    private final GenieResource genieResource;

    @NotNull
    private final GuestsResponseToOrionGuestsV2Mapper mapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.guest.v2.OrionGeniePlusGuestsRepositoryImpl$getGuests$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/v2/model/OrionGeniePlusGuests;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.guest.v2.OrionGeniePlusGuestsRepositoryImpl$getGuests$2", f = "OrionGeniePlusGuestsRepository.kt", i = {0}, l = {50}, m = "invokeSuspend", n = {"result"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionGeniePlusGuests>>, Object> {
        final /* synthetic */ String $orderId;
        final /* synthetic */ LocalDate $productDate;
        final /* synthetic */ String $productId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, LocalDate localDate, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$productId = str;
            this.$orderId = str2;
            this.$productDate = localDate;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusGuestsRepositoryImpl.this.new AnonymousClass2(this.$productId, this.$orderId, this.$productDate, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionGeniePlusGuestsRepositoryImpl.this.genieResource.getGuestsV1(new GenieGetGuestsPayload(new GenieGetGuestsPayload.QueryParameters(this.$productId, this.$orderId, this.$productDate))));
                    if (result instanceof Result.Failure) {
                        return result;
                    }
                    if (!(result instanceof Result.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    GuestsResponseToOrionGuestsV2Mapper guestsResponseToOrionGuestsV2Mapper = OrionGeniePlusGuestsRepositoryImpl.this.mapper;
                    GuestResponse guestResponse = (GuestResponse) result.getData();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.label = 1;
                    obj = guestsResponseToOrionGuestsV2Mapper.invoke(guestResponse, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new Result.Success(obj);
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionGeniePlusGuests>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionGeniePlusGuestsRepositoryImpl(@NotNull GenieResource genieResource, @NotNull GuestsResponseToOrionGuestsV2Mapper guestsResponseToOrionGuestsV2Mapper) {
        Intrinsics.checkNotNullParameter(genieResource, "genieResource");
        Intrinsics.checkNotNullParameter(guestsResponseToOrionGuestsV2Mapper, "mapper");
        this.genieResource = genieResource;
        this.mapper = guestsResponseToOrionGuestsV2Mapper;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.guest.v2.OrionGeniePlusGuestsRepository
    @Nullable
    public Object getGuests(@NotNull String str, @Nullable String str2, @Nullable LocalDate localDate, @NotNull Continuation<? super Result<OrionGeniePlusGuests>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, str2, localDate, null), continuation);
    }
}
