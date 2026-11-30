package com.disney.wdpro.ma.orion.domain.repositories.genieplus;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.mapper.OrionGeniePlusAvailabilityMapper;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.mapper.OrionGeniePlusAvailableDatesMapper;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailability;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailableDates;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GetProductsAvailabilityPayload;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GetProductsEligibleDatesPayload;
import com.disney.wdpro.ma.orion.services.ea.models.response.EligibleDatesResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.ProductsResponse;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ4\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J4\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0010j\b\u0012\u0004\u0012\u00020\u0016`\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/OrionGeniePlusAvailabilityRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/OrionGeniePlusAvailabilityRepository;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "apiClient", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailabilityMapper;", "mapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailableDatesMapper;", "availableDatesMapper", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailabilityMapper;Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailableDatesMapper;)V", "Ljava/time/LocalDate;", "date", "", EADetailsManagerImpl.ORDER_ID, "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getGeniePlusAvailability", "(Ljava/time/LocalDate;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dateToSelect", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates;", "getGeniePlusAvailableDates", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailabilityMapper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailableDatesMapper;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusAvailabilityRepositoryImpl implements OrionGeniePlusAvailabilityRepository {

    @NotNull
    private final OrionVASEaApiClient apiClient;

    @NotNull
    private final OrionGeniePlusAvailableDatesMapper availableDatesMapper;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionGeniePlusAvailabilityMapper mapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepositoryImpl$getGeniePlusAvailability$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepositoryImpl$getGeniePlusAvailability$2", f = "OrionGeniePlusAvailabilityRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGeniePlusAvailabilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/genieplus/OrionGeniePlusAvailabilityRepositoryImpl$getGeniePlusAvailability$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,70:1\n92#2,3:71\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/genieplus/OrionGeniePlusAvailabilityRepositoryImpl$getGeniePlusAvailability$2\n*L\n44#1:71,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionGeniePlusAvailability>>, Object> {
        final /* synthetic */ LocalDate $date;
        final /* synthetic */ String $orderId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LocalDate localDate, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$date = localDate;
            this.$orderId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusAvailabilityRepositoryImpl.this.new AnonymousClass2(this.$date, this.$orderId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionGeniePlusAvailabilityRepositoryImpl.this.apiClient.genieResource().getProductsAvailability(new GetProductsAvailabilityPayload(new GetProductsAvailabilityPayload.QueryParameters(this.$date, this.$orderId))));
                OrionGeniePlusAvailabilityMapper orionGeniePlusAvailabilityMapper = OrionGeniePlusAvailabilityRepositoryImpl.this.mapper;
                if (result instanceof Result.Success) {
                    return new Result.Success(orionGeniePlusAvailabilityMapper.invoke((ProductsResponse) result.getData()));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (Exception e) {
                OrionGeniePlusAvailabilityRepositoryImpl.this.crashHelper.recordHandledException(e);
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionGeniePlusAvailability>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepositoryImpl$getGeniePlusAvailableDates$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepositoryImpl$getGeniePlusAvailableDates$2", f = "OrionGeniePlusAvailabilityRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionGeniePlusAvailabilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/genieplus/OrionGeniePlusAvailabilityRepositoryImpl$getGeniePlusAvailableDates$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,70:1\n92#2,3:71\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/genieplus/OrionGeniePlusAvailabilityRepositoryImpl$getGeniePlusAvailableDates$2\n*L\n62#1:71,3\n*E\n"})
    static final class C00782 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionGeniePlusAvailableDates>>, Object> {
        final /* synthetic */ LocalDate $dateToSelect;
        final /* synthetic */ String $orderId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00782(LocalDate localDate, String str, Continuation<? super C00782> continuation) {
            super(2, continuation);
            this.$dateToSelect = localDate;
            this.$orderId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionGeniePlusAvailabilityRepositoryImpl.this.new C00782(this.$dateToSelect, this.$orderId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionGeniePlusAvailabilityRepositoryImpl.this.apiClient.genieResource().getProductsEligibleDates(new GetProductsEligibleDatesPayload(new GetProductsEligibleDatesPayload.QueryParameters(this.$dateToSelect, this.$orderId))));
                OrionGeniePlusAvailableDatesMapper orionGeniePlusAvailableDatesMapper = OrionGeniePlusAvailabilityRepositoryImpl.this.availableDatesMapper;
                if (result instanceof Result.Success) {
                    return new Result.Success(orionGeniePlusAvailableDatesMapper.invoke((EligibleDatesResponse) result.getData()));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (Exception e) {
                OrionGeniePlusAvailabilityRepositoryImpl.this.crashHelper.recordHandledException(e);
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionGeniePlusAvailableDates>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionGeniePlusAvailabilityRepositoryImpl(@NotNull OrionVASEaApiClient orionVASEaApiClient, @NotNull o oVar, @NotNull OrionGeniePlusAvailabilityMapper orionGeniePlusAvailabilityMapper, @NotNull OrionGeniePlusAvailableDatesMapper orionGeniePlusAvailableDatesMapper) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionGeniePlusAvailabilityMapper, "mapper");
        Intrinsics.checkNotNullParameter(orionGeniePlusAvailableDatesMapper, "availableDatesMapper");
        this.apiClient = orionVASEaApiClient;
        this.crashHelper = oVar;
        this.mapper = orionGeniePlusAvailabilityMapper;
        this.availableDatesMapper = orionGeniePlusAvailableDatesMapper;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepository
    @Nullable
    public Object getGeniePlusAvailability(@Nullable LocalDate localDate, @Nullable String str, @NotNull Continuation<? super Result<OrionGeniePlusAvailability>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(localDate, str, null), continuation);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepository
    @Nullable
    public Object getGeniePlusAvailableDates(@Nullable LocalDate localDate, @Nullable String str, @NotNull Continuation<? super Result<OrionGeniePlusAvailableDates>> continuation) {
        return i.g(g1.b(), new C00782(localDate, str, null), continuation);
    }
}
