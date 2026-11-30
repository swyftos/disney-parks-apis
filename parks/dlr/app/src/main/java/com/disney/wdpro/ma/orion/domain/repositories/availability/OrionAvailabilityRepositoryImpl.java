package com.disney.wdpro.ma.orion.domain.repositories.availability;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableTimesWithGuestStatus;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.GetIndividualAvailableTimesPayload;
import com.disney.wdpro.ma.orion.services.ea.models.response.AvailableTimesResponse;
import com.disney.wdpro.ma.support.core.result.MAResultExtensions;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJF\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u0010\u0011\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/availability/OrionAvailabilityRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/OrionAvailabilityRepository;", "Lcom/disney/wdpro/ma/support/core/result/MAResultExtensions;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "apiClient", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/OrionProductAvailabilityMapper;", "mapper", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/availability/OrionProductAvailabilityMapper;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productType", "", "productId", "", EADetailsManagerImpl.GUEST_IDS, "parkId", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTimesWithGuestStatus;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getAvailableTimes", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/OrionProductAvailabilityMapper;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionAvailabilityRepositoryImpl implements OrionAvailabilityRepository, MAResultExtensions {

    @NotNull
    private final OrionVASEaApiClient apiClient;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionProductAvailabilityMapper mapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.availability.OrionAvailabilityRepositoryImpl$getAvailableTimes$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTimesWithGuestStatus;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.availability.OrionAvailabilityRepositoryImpl$getAvailableTimes$2", f = "OrionAvailabilityRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionAvailabilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/availability/OrionAvailabilityRepositoryImpl$getAvailableTimes$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,72:1\n92#2,3:73\n*S KotlinDebug\n*F\n+ 1 OrionAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/availability/OrionAvailabilityRepositoryImpl$getAvailableTimes$2\n*L\n56#1:73,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionAvailableTimesWithGuestStatus>>, Object> {
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ String $parkId;
        final /* synthetic */ String $productId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, List<String> list, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$productId = str;
            this.$guestIds = list;
            this.$parkId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionAvailabilityRepositoryImpl.this.new AnonymousClass2(this.$productId, this.$guestIds, this.$parkId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionAvailabilityRepositoryImpl.this.apiClient.individualsResource().getIndividualAvailableTimes(new GetIndividualAvailableTimesPayload(new GetIndividualAvailableTimesPayload.PathParameters(this.$productId), new GetIndividualAvailableTimesPayload.QueryParameters(this.$guestIds, (String) CollectionsKt.firstOrNull(StringsKt.split$default(this.$parkId, new String[]{";"}, false, 0, 6, (Object) null)), (LocalDate) null))));
                OrionAvailabilityRepositoryImpl orionAvailabilityRepositoryImpl = OrionAvailabilityRepositoryImpl.this;
                if (result instanceof Result.Success) {
                    return new Result.Success(orionAvailabilityRepositoryImpl.mapper.invoke((AvailableTimesResponse) result.getData()));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (j0 e) {
                if (e.getStatusCode() == 410) {
                    return new Result.Failure(new InventorySoldOutException("Inventory Sold Out"));
                }
                OrionAvailabilityRepositoryImpl.this.crashHelper.recordHandledException(e);
                return new Result.Failure(e);
            } catch (Exception e2) {
                OrionAvailabilityRepositoryImpl.this.crashHelper.recordHandledException(e2);
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionAvailableTimesWithGuestStatus>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionAvailabilityRepositoryImpl(@NotNull OrionVASEaApiClient orionVASEaApiClient, @NotNull o oVar, @NotNull OrionProductAvailabilityMapper orionProductAvailabilityMapper) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionProductAvailabilityMapper, "mapper");
        this.apiClient = orionVASEaApiClient;
        this.crashHelper = oVar;
        this.mapper = orionProductAvailabilityMapper;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.availability.OrionAvailabilityRepository
    @Nullable
    public Object getAvailableTimes(@NotNull OrionProductType orionProductType, @NotNull String str, @NotNull List<String> list, @NotNull String str2, @NotNull Continuation<? super Result<OrionAvailableTimesWithGuestStatus>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, list, str2, null), continuation);
    }

    @NotNull
    public /* bridge */ <R> Result<R> runCatchingWith(@NotNull o oVar, @NotNull Function0<? extends R> function0) {
        return super.runCatchingWith(oVar, function0);
    }
}
