package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperiences;
import com.disney.wdpro.ma.orion.services.tipboard.client.OrionVASTipBoardApiClient;
import com.disney.wdpro.ma.orion.services.tipboard.client.availability.AvailabilityResource;
import com.disney.wdpro.ma.orion.services.tipboard.client.availability.GetFlexModificationExperiencesPayload;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ModificationExperienceResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JR\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\u0006\u0010\u0010\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsExperiencesAvailabilityRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsExperiencesAvailabilityRepository;", "apiClient", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/OrionVASTipBoardApiClient;", "responseMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/OrionVASTipBoardApiClient;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper;)V", "experienceCache", "", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperienceResponse;", "getExperiences", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "parkId", EADetailsManagerImpl.GUEST_IDS, "", EADetailsManagerImpl.ONBOARDED_GUEST_IDS, "experienceId", "useServiceCache", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsExperiencesAvailabilityRepositoryImpl implements OrionFlexModsExperiencesAvailabilityRepository {

    @NotNull
    private final OrionVASTipBoardApiClient apiClient;

    @NotNull
    private final Map<String, ModificationExperienceResponse> experienceCache;

    @NotNull
    private final OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper responseMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsExperiencesAvailabilityRepositoryImpl$getExperiences$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsExperiencesAvailabilityRepositoryImpl$getExperiences$2", f = "OrionFlexModsExperiencesAvailabilityRepository.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {47, 62}, m = "invokeSuspend", n = {"cacheHash", "cachedExperiences", "cacheHash", "cachedExperiences", "experiencesResult", "$this$map$iv", "modResponse", "$i$f$map", "$i$a$-map-OrionFlexModsExperiencesAvailabilityRepositoryImpl$getExperiences$2$1"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$5", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionFlexModsExperiencesAvailabilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsExperiencesAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsExperiencesAvailabilityRepositoryImpl$getExperiences$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,74:1\n1#2:75\n92#3,3:76\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsExperiencesAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/mods/OrionFlexModsExperiencesAvailabilityRepositoryImpl$getExperiences$2\n*L\n61#1:76,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionModificationExperiences>>, Object> {
        final /* synthetic */ String $experienceId;
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ List<String> $onboardedGuestIds;
        final /* synthetic */ String $parkId;
        final /* synthetic */ boolean $useServiceCache;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ OrionFlexModsExperiencesAvailabilityRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, List<String> list, List<String> list2, OrionFlexModsExperiencesAvailabilityRepositoryImpl orionFlexModsExperiencesAvailabilityRepositoryImpl, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$parkId = str;
            this.$experienceId = str2;
            this.$guestIds = list;
            this.$onboardedGuestIds = list2;
            this.this$0 = orionFlexModsExperiencesAvailabilityRepositoryImpl;
            this.$useServiceCache = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$parkId, this.$experienceId, this.$guestIds, this.$onboardedGuestIds, this.this$0, this.$useServiceCache, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String str;
            OrionFlexModsExperiencesAvailabilityRepositoryImpl orionFlexModsExperiencesAvailabilityRepositoryImpl;
            ModificationExperienceResponse modificationExperienceResponse;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str2 = this.$parkId + this.$experienceId + this.$guestIds.hashCode() + this.$onboardedGuestIds.hashCode();
                    ModificationExperienceResponse modificationExperienceResponse2 = (ModificationExperienceResponse) this.this$0.experienceCache.get(str2);
                    if (!this.$useServiceCache || modificationExperienceResponse2 == null) {
                        AvailabilityResource availabilityResource = this.this$0.apiClient.availabilityResource();
                        GetFlexModificationExperiencesPayload.PathParameters pathParameters = new GetFlexModificationExperiencesPayload.PathParameters(this.$parkId, this.$experienceId);
                        List<String> listEmptyList = this.$guestIds;
                        if (listEmptyList.isEmpty()) {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List<String> list = this.$onboardedGuestIds;
                        if (list.isEmpty()) {
                            list = null;
                        }
                        f0 flexModificationExperiences = availabilityResource.getFlexModificationExperiences(new GetFlexModificationExperiencesPayload(pathParameters, new GetFlexModificationExperiencesPayload.QueryParameters(listEmptyList, list, (LocalDate) null)));
                        Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(flexModificationExperiences);
                        OrionFlexModsExperiencesAvailabilityRepositoryImpl orionFlexModsExperiencesAvailabilityRepositoryImpl2 = this.this$0;
                        if (!(result instanceof Result.Success)) {
                            if (result instanceof Result.Failure) {
                                return new Result.Failure(((Result.Failure) result).getException());
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        ModificationExperienceResponse modificationExperienceResponse3 = (ModificationExperienceResponse) result.getData();
                        OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper orionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper = orionFlexModsExperiencesAvailabilityRepositoryImpl2.responseMapper;
                        this.L$0 = str2;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(modificationExperienceResponse2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(flexModificationExperiences);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(result);
                        this.L$4 = orionFlexModsExperiencesAvailabilityRepositoryImpl2;
                        this.L$5 = modificationExperienceResponse3;
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 2;
                        Object objInvoke = orionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper.invoke(modificationExperienceResponse3, this);
                        if (objInvoke != coroutine_suspended) {
                            obj = objInvoke;
                            str = str2;
                            orionFlexModsExperiencesAvailabilityRepositoryImpl = orionFlexModsExperiencesAvailabilityRepositoryImpl2;
                            modificationExperienceResponse = modificationExperienceResponse3;
                        }
                    } else {
                        OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper orionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper2 = this.this$0.responseMapper;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(modificationExperienceResponse2);
                        this.label = 1;
                        Object objInvoke2 = orionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper2.invoke(modificationExperienceResponse2, this);
                        if (objInvoke2 != coroutine_suspended) {
                            return objInvoke2;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                modificationExperienceResponse = (ModificationExperienceResponse) this.L$5;
                orionFlexModsExperiencesAvailabilityRepositoryImpl = (OrionFlexModsExperiencesAvailabilityRepositoryImpl) this.L$4;
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                Result result2 = (Result) obj;
                orionFlexModsExperiencesAvailabilityRepositoryImpl.experienceCache.clear();
                orionFlexModsExperiencesAvailabilityRepositoryImpl.experienceCache.put(str, modificationExperienceResponse);
                return result2;
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionModificationExperiences>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionFlexModsExperiencesAvailabilityRepositoryImpl(@NotNull OrionVASTipBoardApiClient orionVASTipBoardApiClient, @NotNull OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper orionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper) {
        Intrinsics.checkNotNullParameter(orionVASTipBoardApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(orionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper, "responseMapper");
        this.apiClient = orionVASTipBoardApiClient;
        this.responseMapper = orionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper;
        this.experienceCache = new LinkedHashMap();
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods.OrionFlexModsExperiencesAvailabilityRepository
    @Nullable
    public Object getExperiences(@NotNull String str, @NotNull List<String> list, @NotNull List<String> list2, @NotNull String str2, boolean z, @NotNull Continuation<? super Result<OrionModificationExperiences>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, str2, list, list2, this, z, null), continuation);
    }
}
