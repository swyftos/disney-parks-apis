package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper.ParkAvailabilityResponseToOrionParksMapper;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionPark;
import com.disney.wdpro.ma.orion.services.tipboard.client.OrionVASTipBoardApiClient;
import com.disney.wdpro.ma.orion.services.tipboard.client.availability.GetParksPayload;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ParksResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import java.time.LocalDate;
import java.util.List;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ,\u0010\u0010\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r`\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardParksAvailabilityRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardParksAvailabilityRepository;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/OrionVASTipBoardApiClient;", "apiClient", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/ParkAvailabilityResponseToOrionParksMapper;", "responseMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionParkSelectionPreferenceHelper;", "parkSelectionHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/OrionVASTipBoardApiClient;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/ParkAvailabilityResponseToOrionParksMapper;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionParkSelectionPreferenceHelper;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionPark;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getParks", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/OrionVASTipBoardApiClient;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/ParkAvailabilityResponseToOrionParksMapper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionParkSelectionPreferenceHelper;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardParksAvailabilityRepositoryImpl implements OrionTipBoardParksAvailabilityRepository {

    @NotNull
    private final OrionVASTipBoardApiClient apiClient;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final OrionParkSelectionPreferenceHelper parkSelectionHelper;

    @NotNull
    private final ParkAvailabilityResponseToOrionParksMapper responseMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardParksAvailabilityRepositoryImpl$getParks$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionPark;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardParksAvailabilityRepositoryImpl$getParks$2", f = "OrionTipBoardParksAvailabilityRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionTipBoardParksAvailabilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardParksAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardParksAvailabilityRepositoryImpl$getParks$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,53:1\n92#2,3:54\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardParksAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardParksAvailabilityRepositoryImpl$getParks$2\n*L\n44#1:54,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends List<? extends OrionPark>>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionTipBoardParksAvailabilityRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                String userSwid = OrionTipBoardParksAvailabilityRepositoryImpl.this.authenticationManager.getUserSwid();
                if (userSwid == null) {
                    throw new IllegalStateException("User not logged-in");
                }
                OrionTipBoardParkPreference orionTipBoardParkPreference = (OrionTipBoardParkPreference) com.disney.wdpro.ma.support.core.result.ResultKt.getData(OrionTipBoardParksAvailabilityRepositoryImpl.this.parkSelectionHelper.getPreference());
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionTipBoardParksAvailabilityRepositoryImpl.this.apiClient.availabilityResource().getParks(new GetParksPayload(new GetParksPayload.QueryParameters(userSwid, orionTipBoardParkPreference != null ? orionTipBoardParkPreference.getParkId() : null, orionTipBoardParkPreference != null ? orionTipBoardParkPreference.getLocalDateTime() : null, (LocalDate) null))));
                OrionTipBoardParksAvailabilityRepositoryImpl orionTipBoardParksAvailabilityRepositoryImpl = OrionTipBoardParksAvailabilityRepositoryImpl.this;
                if (result instanceof Result.Success) {
                    return new Result.Success(orionTipBoardParksAvailabilityRepositoryImpl.responseMapper.invoke((ParksResponse) result.getData()));
                }
                if (result instanceof Result.Failure) {
                    return new Result.Failure(((Result.Failure) result).getException());
                }
                throw new NoWhenBranchMatchedException();
            } catch (Exception e) {
                return new Result.Failure(e);
            } catch (j0 e2) {
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends List<OrionPark>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionTipBoardParksAvailabilityRepositoryImpl(@NotNull OrionVASTipBoardApiClient orionVASTipBoardApiClient, @NotNull f fVar, @NotNull ParkAvailabilityResponseToOrionParksMapper parkAvailabilityResponseToOrionParksMapper, @NotNull OrionParkSelectionPreferenceHelper orionParkSelectionPreferenceHelper) {
        Intrinsics.checkNotNullParameter(orionVASTipBoardApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(parkAvailabilityResponseToOrionParksMapper, "responseMapper");
        Intrinsics.checkNotNullParameter(orionParkSelectionPreferenceHelper, "parkSelectionHelper");
        this.apiClient = orionVASTipBoardApiClient;
        this.authenticationManager = fVar;
        this.responseMapper = parkAvailabilityResponseToOrionParksMapper;
        this.parkSelectionHelper = orionParkSelectionPreferenceHelper;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardParksAvailabilityRepository
    @Nullable
    public Object getParks(@NotNull Continuation<? super Result<? extends List<OrionPark>>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(null), continuation);
    }
}
