package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper.OrionDiningExperienceAvailabilityResponseMapper;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiences;
import com.disney.wdpro.ma.orion.services.tipboard.client.OrionVASTipBoardApiClient;
import com.disney.wdpro.ma.orion.services.tipboard.client.availability.GetDiningPayload;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.DineResponse;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.EligibilityV2;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.Experience;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.GeniePlusBannerDisplayV2;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.LightningLaneBannerDisplay;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.LightningLanePremierBannerDisplay;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.TipboardExperiencesResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataContent;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0014*\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019Jn\u0010(\u001a\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e2\u0006\u0010!\u001a\u00020 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001e2\u0006\u0010#\u001a\u00020 2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001eH\u0096@¢\u0006\u0004\b(\u0010)JF\u0010+\u001a\u0012\u0012\u0004\u0012\u00020*0%j\b\u0012\u0004\u0012\u00020*`'2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e2\u0006\u0010!\u001a\u00020 H\u0096@¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00100R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00102R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0010038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R \u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u000206038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardExperiencesAvailabilityRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardExperiencesAvailabilityRepository;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/OrionVASTipBoardApiClient;", "apiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper;", "responseMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/OrionDiningExperienceAvailabilityResponseMapper;", "diningResponseMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardItineraryCacheProvider;", "orionItineraryCacheProvider", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/OrionVASTipBoardApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/OrionDiningExperienceAvailabilityResponseMapper;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardItineraryCacheProvider;)V", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse;", "experienceResponseV2", "getLightningExperiences", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/TipboardExperiencesResponse;", "T", "Lkotlinx/coroutines/w0;", "", "timeout", "awaitWithTimeout", "(Lkotlinx/coroutines/w0;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/time/LocalDate;", "date", "", "parkId", "", EADetailsManagerImpl.GUEST_IDS, "", "useServiceCache", "eligibilityGuestIds", "lightningToggle", "additionalEligibilityGuestIds", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getExperiences", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/util/List;ZLjava/util/List;ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperiences;", "getDiningExperiences", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/OrionVASTipBoardApiClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/ExperienceAvailabilityResponseToOrionExperienceMapper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/OrionDiningExperienceAvailabilityResponseMapper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardItineraryCacheProvider;", "", "experienceCache", "Ljava/util/Map;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineResponse;", "diningExperienceCache", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardExperiencesAvailabilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardExperiencesAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardExperiencesAvailabilityRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,216:1\n27#2,5:217\n865#3,2:222\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardExperiencesAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardExperiencesAvailabilityRepositoryImpl\n*L\n172#1:217,5\n159#1:222,2\n*E\n"})
public final class OrionTipBoardExperiencesAvailabilityRepositoryImpl implements OrionTipBoardExperiencesAvailabilityRepository {

    @NotNull
    private final OrionVASTipBoardApiClient apiClient;

    @NotNull
    private final AuthenticationManager authManager;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final Map<String, DineResponse> diningExperienceCache;

    @NotNull
    private final OrionDiningExperienceAvailabilityResponseMapper diningResponseMapper;

    @NotNull
    private final Map<String, TipboardExperiencesResponse> experienceCache;

    @NotNull
    private final OrionTipBoardItineraryCacheProvider orionItineraryCacheProvider;

    @NotNull
    private final ExperienceAvailabilityResponseToOrionExperienceMapper responseMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepositoryImpl$awaitWithTimeout$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepositoryImpl", f = "OrionTipBoardExperiencesAvailabilityRepository.kt", i = {0, 0, 0, 0, 0}, l = {173}, m = "awaitWithTimeout", n = {"$this$awaitWithTimeout", "crashHelper$iv", "timeout", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionTipBoardExperiencesAvailabilityRepositoryImpl$awaitWithTimeout$2"}, s = {"L$0", "L$1", "J$0", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.awaitWithTimeout(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepositoryImpl$getDiningExperiences$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperiences;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepositoryImpl$getDiningExperiences$2", f = "OrionTipBoardExperiencesAvailabilityRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionTipBoardExperiencesAvailabilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardExperiencesAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardExperiencesAvailabilityRepositoryImpl$getDiningExperiences$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n27#2,2:217\n29#2,3:220\n1#3:219\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardExperiencesAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardExperiencesAvailabilityRepositoryImpl$getDiningExperiences$2\n*L\n183#1:217,2\n183#1:220,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionDiningExperiences>>, Object> {
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ String $parkId;
        final /* synthetic */ boolean $useServiceCache;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, List<String> list, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$parkId = str;
            this.$guestIds = list;
            this.$useServiceCache = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.new AnonymousClass2(this.$parkId, this.$guestIds, this.$useServiceCache, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            o oVar = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.crashHelper;
            OrionTipBoardExperiencesAvailabilityRepositoryImpl orionTipBoardExperiencesAvailabilityRepositoryImpl = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this;
            String str = this.$parkId;
            List<String> list = this.$guestIds;
            boolean z = this.$useServiceCache;
            try {
                String userSwid = orionTipBoardExperiencesAvailabilityRepositoryImpl.authManager.getUserSwid();
                if (userSwid == null) {
                    throw new IllegalStateException("User is not logged-in");
                }
                String str2 = str + list.hashCode();
                DineResponse dineResponse = (DineResponse) orionTipBoardExperiencesAvailabilityRepositoryImpl.diningExperienceCache.get(str2);
                if (z && dineResponse != null) {
                    return new Result.Success(orionTipBoardExperiencesAvailabilityRepositoryImpl.diningResponseMapper.invoke(dineResponse, list));
                }
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(orionTipBoardExperiencesAvailabilityRepositoryImpl.apiClient.availabilityResource().getDining(new GetDiningPayload(new GetDiningPayload.PathParameters(str), new GetDiningPayload.QueryParameters(userSwid, !list.isEmpty() ? list : null, Boxing.boxBoolean(false)))));
                if (!(result instanceof Result.Success)) {
                    if (result instanceof Result.Failure) {
                        throw ((Result.Failure) result).getException();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                DineResponse dineResponse2 = (DineResponse) result.getData();
                orionTipBoardExperiencesAvailabilityRepositoryImpl.diningExperienceCache.clear();
                orionTipBoardExperiencesAvailabilityRepositoryImpl.diningExperienceCache.put(str2, dineResponse2);
                return new Result.Success(orionTipBoardExperiencesAvailabilityRepositoryImpl.diningResponseMapper.invoke(dineResponse2, list));
            } catch (Exception e) {
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionDiningExperiences>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2", f = "OrionTipBoardExperiencesAvailabilityRepository.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {84, 87, 92, 127, 128, 129, 137}, m = "invokeSuspend", n = {"$this$withContext", "userSwid", "cacheHash", "cachedExperiences", "$this$withContext", "userSwid", "cacheHash", "cachedExperiences", "cachedItineraryMap", "$this$withContext", "userSwid", "cacheHash", "cachedExperiences", "cachedItineraryMap", "cachedItineraryPlanList", "itineraryCacheMap", "itineraryPlanCacheList", "lightningCachedExperiences", "$this$withContext", "userSwid", "cacheHash", "cachedExperiences", "experiencesJob", "itineraryCacheJob", "itineraryCachePlanJob", "$this$withContext", "userSwid", "cacheHash", "cachedExperiences", "experiencesJob", "itineraryCacheJob", "itineraryCachePlanJob", "experiencesResult", "$this$withContext", "userSwid", "cacheHash", "cachedExperiences", "experiencesJob", "itineraryCacheJob", "itineraryCachePlanJob", "experiencesResult", "itineraryCacheResult", "$this$withContext", "userSwid", "cacheHash", "cachedExperiences", "experiencesJob", "itineraryCacheJob", "itineraryCachePlanJob", "experiencesResult", "itineraryCacheResult", "itineraryCachePlanResult", "itineraryCacheMap", "itineraryPlanList", "$this$map$iv", "it", "experiencesBaseOnLightningToggle", "$i$f$map", "$i$a$-map-OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$14", "L$15", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionTipBoardExperiencesAvailabilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardExperiencesAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,216:1\n92#2,3:217\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardExperiencesAvailabilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2\n*L\n135#1:217,3\n*E\n"})
    static final class C01422 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionExperiences>>, Object> {
        final /* synthetic */ List<String> $additionalEligibilityGuestIds;
        final /* synthetic */ List<String> $eligibilityGuestIds;
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ boolean $lightningToggle;
        final /* synthetic */ String $parkId;
        final /* synthetic */ boolean $useServiceCache;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01422(String str, List<String> list, boolean z, boolean z2, List<String> list2, List<String> list3, Continuation<? super C01422> continuation) {
            super(2, continuation);
            this.$parkId = str;
            this.$guestIds = list;
            this.$useServiceCache = z;
            this.$lightningToggle = z2;
            this.$eligibilityGuestIds = list2;
            this.$additionalEligibilityGuestIds = list3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C01422 c01422 = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.new C01422(this.$parkId, this.$guestIds, this.$useServiceCache, this.$lightningToggle, this.$eligibilityGuestIds, this.$additionalEligibilityGuestIds, continuation);
            c01422.L$0 = obj;
            return c01422;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:100:0x0406 A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:39:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:40:0x01b9 A[Catch: Exception -> 0x0414, PHI: r0 r1 r2 r3 r4 r11
  0x01b9: PHI (r0v22 com.disney.wdpro.ma.support.core.result.Result) = (r0v18 com.disney.wdpro.ma.support.core.result.Result), (r0v31 com.disney.wdpro.ma.support.core.result.Result) binds: [B:38:0x01b5, B:23:0x010f] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r1v16 com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2) = 
  (r3v0 com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2)
  (r1v19 com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2)
 binds: [B:38:0x01b5, B:23:0x010f] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r2v15 java.lang.String) = (r2v11 java.lang.String), (r2v19 java.lang.String) binds: [B:38:0x01b5, B:23:0x010f] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r3v13 java.lang.Object) = (r3v12 java.lang.Object), (r3v15 java.lang.Object) binds: [B:38:0x01b5, B:23:0x010f] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r4v8 java.lang.String) = (r4v6 java.lang.String), (r4v11 java.lang.String) binds: [B:38:0x01b5, B:23:0x010f] A[DONT_GENERATE, DONT_INLINE]
  0x01b9: PHI (r11v6 com.disney.wdpro.ma.orion.services.tipboard.models.response.TipboardExperiencesResponse) = 
  (r11v4 com.disney.wdpro.ma.orion.services.tipboard.models.response.TipboardExperiencesResponse)
  (r11v7 com.disney.wdpro.ma.orion.services.tipboard.models.response.TipboardExperiencesResponse)
 binds: [B:38:0x01b5, B:23:0x010f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:42:0x01c3 A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:44:0x01c9 A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:47:0x01d5 A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:49:0x01db A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:52:0x01e3 A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:53:0x01ea  */
        /* JADX WARN: Code duplicated, block: B:56:0x0235  */
        /* JADX WARN: Code duplicated, block: B:57:0x0237 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:64:0x02da  */
        /* JADX WARN: Code duplicated, block: B:65:0x02dc  */
        /* JADX WARN: Code duplicated, block: B:68:0x031a  */
        /* JADX WARN: Code duplicated, block: B:69:0x031c  */
        /* JADX WARN: Code duplicated, block: B:72:0x0326 A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:76:0x0334 A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:78:0x033a A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:82:0x0348 A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:85:0x035c A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:87:0x0367 A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:89:0x036e  */
        /* JADX WARN: Code duplicated, block: B:93:0x03e0  */
        /* JADX WARN: Code duplicated, block: B:96:0x03f6 A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:98:0x03fa A[Catch: Exception -> 0x0414, TryCatch #0 {Exception -> 0x0414, blocks: (B:7:0x0056, B:94:0x03e5, B:10:0x007e, B:70:0x0322, B:72:0x0326, B:74:0x032e, B:78:0x033a, B:80:0x0342, B:83:0x034c, B:85:0x035c, B:87:0x0367, B:90:0x0370, B:96:0x03f6, B:98:0x03fa, B:100:0x0406, B:101:0x040b, B:82:0x0348, B:76:0x0334, B:13:0x00a7, B:66:0x02e3, B:16:0x00cd, B:62:0x02a9, B:19:0x00f8, B:22:0x010c, B:40:0x01b9, B:42:0x01c3, B:45:0x01cd, B:47:0x01d5, B:50:0x01df, B:52:0x01e3, B:54:0x01eb, B:49:0x01db, B:44:0x01c9, B:25:0x0121, B:37:0x0190, B:28:0x012e, B:30:0x013a, B:33:0x0164, B:58:0x0238, B:102:0x040c, B:103:0x0413), top: B:107:0x000f }] */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String userSwid;
            TipboardExperiencesResponse tipboardExperiencesResponse;
            p0 p0Var;
            C01422 c01422;
            w0 w0VarB;
            Object objAwait;
            String str;
            w0 w0Var;
            w0 w0Var2;
            TipboardExperiencesResponse tipboardExperiencesResponse2;
            Object itineraryCache$default;
            String str2;
            String str3;
            Result result;
            Object itineraryPLanData;
            MAItinerary.MAItineraryResponse mAItineraryResponse;
            Map mapEmptyMap;
            MAPlanDataContent mAPlanDataContent;
            List listEmptyList;
            TipboardExperiencesResponse lightningExperiences;
            Object objInvoke;
            e0 e0Var;
            Object objAwaitWithTimeout;
            String str4;
            String str5;
            w0 w0Var3;
            w0 w0Var4;
            e0 e0Var2;
            TipboardExperiencesResponse tipboardExperiencesResponse3;
            w0 w0Var5;
            Result result2;
            Object objAwaitWithTimeout2;
            e0 e0Var3;
            Result result3;
            TipboardExperiencesResponse tipboardExperiencesResponse4;
            w0 w0Var6;
            String str6;
            Result result4;
            Map mapEmptyMap2;
            List listEmptyList2;
            Result.Success result5;
            boolean z;
            Result result6;
            OrionTipBoardExperiencesAvailabilityRepositoryImpl orionTipBoardExperiencesAvailabilityRepositoryImpl;
            p0 p0Var2;
            TipboardExperiencesResponse tipboardExperiencesResponse5;
            TipboardExperiencesResponse lightningExperiences2;
            Object objInvoke2;
            OrionTipBoardExperiencesAvailabilityRepositoryImpl orionTipBoardExperiencesAvailabilityRepositoryImpl2;
            TipboardExperiencesResponse tipboardExperiencesResponse6;
            MAPlanDataContent mAPlanDataContent2;
            MAItinerary.MAItineraryResponse mAItineraryResponse2;
            C01422 c01423 = this;
            p0 p0Var3 = (p0) c01423.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (c01423.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        userSwid = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.authManager.getUserSwid();
                        if (userSwid == null) {
                            throw new IllegalStateException("User is not logged-in");
                        }
                        String str7 = c01423.$parkId + c01423.$guestIds.hashCode();
                        tipboardExperiencesResponse = (TipboardExperiencesResponse) OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.experienceCache.get(str7);
                        if (!c01423.$useServiceCache || tipboardExperiencesResponse == null) {
                            p0Var = p0Var3;
                            c01422 = this;
                            w0 w0VarB2 = i.b(p0Var, (CoroutineContext) null, (r0) null, new OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2$experiencesJob$1(OrionTipBoardExperiencesAvailabilityRepositoryImpl.this, c01423.$parkId, userSwid, c01423.$guestIds, c01423.$eligibilityGuestIds, c01423.$additionalEligibilityGuestIds, null), 3, (Object) null);
                            w0VarB = i.b(p0Var, (CoroutineContext) null, (r0) null, new OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2$itineraryCacheJob$1(OrionTipBoardExperiencesAvailabilityRepositoryImpl.this, null), 3, (Object) null);
                            w0 w0VarB3 = i.b(p0Var, (CoroutineContext) null, (r0) null, new OrionTipBoardExperiencesAvailabilityRepositoryImpl$getExperiences$2$itineraryCachePlanJob$1(OrionTipBoardExperiencesAvailabilityRepositoryImpl.this, null), 3, (Object) null);
                            c01422.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            c01422.L$1 = SpillingKt.nullOutSpilledVariable(userSwid);
                            c01422.L$2 = str7;
                            c01422.L$3 = SpillingKt.nullOutSpilledVariable(tipboardExperiencesResponse);
                            c01422.L$4 = SpillingKt.nullOutSpilledVariable(w0VarB2);
                            c01422.L$5 = w0VarB;
                            c01422.L$6 = w0VarB3;
                            c01422.label = 4;
                            objAwait = w0VarB2.await(c01422);
                            if (objAwait != coroutine_suspended) {
                                str = str7;
                                w0Var = w0VarB3;
                                w0Var2 = w0VarB2;
                                tipboardExperiencesResponse2 = tipboardExperiencesResponse;
                                e0Var = (e0) objAwait;
                                OrionTipBoardExperiencesAvailabilityRepositoryImpl orionTipBoardExperiencesAvailabilityRepositoryImpl3 = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this;
                                c01422.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                c01422.L$1 = SpillingKt.nullOutSpilledVariable(userSwid);
                                c01422.L$2 = str;
                                c01422.L$3 = SpillingKt.nullOutSpilledVariable(tipboardExperiencesResponse2);
                                c01422.L$4 = SpillingKt.nullOutSpilledVariable(w0Var2);
                                c01422.L$5 = SpillingKt.nullOutSpilledVariable(w0VarB);
                                c01422.L$6 = w0Var;
                                c01422.L$7 = e0Var;
                                c01422.label = 5;
                                objAwaitWithTimeout = orionTipBoardExperiencesAvailabilityRepositoryImpl3.awaitWithTimeout(w0VarB, 5000L, c01422);
                                if (objAwaitWithTimeout == coroutine_suspended) {
                                    str4 = str;
                                    str5 = userSwid;
                                    w0Var3 = w0Var2;
                                    w0Var4 = w0Var;
                                    e0Var2 = e0Var;
                                    tipboardExperiencesResponse3 = tipboardExperiencesResponse2;
                                    w0Var5 = w0VarB;
                                    result2 = (Result) objAwaitWithTimeout;
                                    OrionTipBoardExperiencesAvailabilityRepositoryImpl orionTipBoardExperiencesAvailabilityRepositoryImpl4 = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this;
                                    c01422.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    c01422.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                                    c01422.L$2 = str4;
                                    c01422.L$3 = SpillingKt.nullOutSpilledVariable(tipboardExperiencesResponse3);
                                    c01422.L$4 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                    c01422.L$5 = SpillingKt.nullOutSpilledVariable(w0Var5);
                                    c01422.L$6 = SpillingKt.nullOutSpilledVariable(w0Var4);
                                    c01422.L$7 = e0Var2;
                                    c01422.L$8 = result2;
                                    c01422.label = 6;
                                    objAwaitWithTimeout2 = orionTipBoardExperiencesAvailabilityRepositoryImpl4.awaitWithTimeout(w0Var4, 5000L, c01422);
                                    if (objAwaitWithTimeout2 != coroutine_suspended) {
                                        w0 w0Var7 = w0Var4;
                                        e0Var3 = e0Var2;
                                        result3 = result2;
                                        tipboardExperiencesResponse4 = tipboardExperiencesResponse3;
                                        w0Var6 = w0Var7;
                                        str6 = str4;
                                        result4 = (Result) objAwaitWithTimeout2;
                                        if (result3 != null || (mAItineraryResponse2 = (MAItinerary.MAItineraryResponse) com.disney.wdpro.ma.support.core.result.ResultKt.getData(result3)) == null || (mapEmptyMap2 = mAItineraryResponse2.getFacilityIdToPlans()) == null) {
                                            mapEmptyMap2 = MapsKt.emptyMap();
                                        }
                                        if (result4 != null || (mAPlanDataContent2 = (MAPlanDataContent) com.disney.wdpro.ma.support.core.result.ResultKt.getData(result4)) == null || (listEmptyList2 = mAPlanDataContent2.getEntitlements()) == null) {
                                            listEmptyList2 = CollectionsKt.emptyList();
                                        }
                                        result5 = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(e0Var3);
                                        z = c01422.$lightningToggle;
                                        result6 = result3;
                                        orionTipBoardExperiencesAvailabilityRepositoryImpl = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this;
                                        p0Var2 = p0Var;
                                        if (result5 instanceof Result.Success) {
                                            if (result5 instanceof Result.Failure) {
                                                return new Result.Failure(((Result.Failure) result5).getException());
                                            }
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        tipboardExperiencesResponse5 = (TipboardExperiencesResponse) result5.getData();
                                        if (z) {
                                            lightningExperiences2 = orionTipBoardExperiencesAvailabilityRepositoryImpl.getLightningExperiences(tipboardExperiencesResponse5);
                                        } else {
                                            lightningExperiences2 = tipboardExperiencesResponse5;
                                        }
                                        e0 e0Var4 = e0Var3;
                                        ExperienceAvailabilityResponseToOrionExperienceMapper experienceAvailabilityResponseToOrionExperienceMapper = orionTipBoardExperiencesAvailabilityRepositoryImpl.responseMapper;
                                        w0 w0Var8 = w0Var6;
                                        ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData availabilityResponseData = new ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData(lightningExperiences2, mapEmptyMap2, listEmptyList2);
                                        c01422.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                        c01422.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                                        c01422.L$2 = str6;
                                        c01422.L$3 = SpillingKt.nullOutSpilledVariable(tipboardExperiencesResponse4);
                                        c01422.L$4 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                        c01422.L$5 = SpillingKt.nullOutSpilledVariable(w0Var5);
                                        c01422.L$6 = SpillingKt.nullOutSpilledVariable(w0Var8);
                                        c01422.L$7 = SpillingKt.nullOutSpilledVariable(e0Var4);
                                        c01422.L$8 = SpillingKt.nullOutSpilledVariable(result6);
                                        c01422.L$9 = SpillingKt.nullOutSpilledVariable(result4);
                                        c01422.L$10 = SpillingKt.nullOutSpilledVariable(mapEmptyMap2);
                                        c01422.L$11 = SpillingKt.nullOutSpilledVariable(listEmptyList2);
                                        c01422.L$12 = SpillingKt.nullOutSpilledVariable(result5);
                                        c01422.L$13 = orionTipBoardExperiencesAvailabilityRepositoryImpl;
                                        c01422.L$14 = tipboardExperiencesResponse5;
                                        c01422.L$15 = SpillingKt.nullOutSpilledVariable(lightningExperiences2);
                                        c01422.I$0 = 0;
                                        c01422.I$1 = 0;
                                        c01422.label = 7;
                                        objInvoke2 = experienceAvailabilityResponseToOrionExperienceMapper.invoke(availabilityResponseData, c01422);
                                        if (objInvoke2 != coroutine_suspended) {
                                            orionTipBoardExperiencesAvailabilityRepositoryImpl2 = orionTipBoardExperiencesAvailabilityRepositoryImpl;
                                            tipboardExperiencesResponse6 = tipboardExperiencesResponse5;
                                            Result result7 = (Result) objInvoke2;
                                            orionTipBoardExperiencesAvailabilityRepositoryImpl2.experienceCache.clear();
                                            orionTipBoardExperiencesAvailabilityRepositoryImpl2.experienceCache.put(str6, tipboardExperiencesResponse6);
                                            return result7;
                                        }
                                    }
                                }
                            }
                        } else {
                            OrionTipBoardItineraryCacheProvider orionTipBoardItineraryCacheProvider = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.orionItineraryCacheProvider;
                            c01423.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                            c01423.L$1 = SpillingKt.nullOutSpilledVariable(userSwid);
                            c01423.L$2 = SpillingKt.nullOutSpilledVariable(str7);
                            c01423.L$3 = tipboardExperiencesResponse;
                            c01423.label = 1;
                            itineraryCache$default = OrionTipBoardItineraryCacheProvider.getItineraryCache$default(orionTipBoardItineraryCacheProvider, false, null, c01423, 2, null);
                            if (itineraryCache$default != coroutine_suspended) {
                                str2 = str7;
                                str3 = userSwid;
                                result = (Result) itineraryCache$default;
                                OrionTipBoardItineraryCacheProvider orionTipBoardItineraryCacheProvider2 = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.orionItineraryCacheProvider;
                                c01423.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                c01423.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                c01423.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                c01423.L$3 = tipboardExperiencesResponse;
                                c01423.L$4 = result;
                                c01423.label = 2;
                                itineraryPLanData = orionTipBoardItineraryCacheProvider2.getItineraryPLanData(c01423);
                                if (itineraryPLanData == coroutine_suspended) {
                                    Result result8 = (Result) itineraryPLanData;
                                    mAItineraryResponse = (MAItinerary.MAItineraryResponse) com.disney.wdpro.ma.support.core.result.ResultKt.getData(result);
                                    if (mAItineraryResponse != null || (mapEmptyMap = mAItineraryResponse.getFacilityIdToPlans()) == null) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    }
                                    mAPlanDataContent = (MAPlanDataContent) com.disney.wdpro.ma.support.core.result.ResultKt.getData(result8);
                                    if (mAPlanDataContent != null || (listEmptyList = mAPlanDataContent.getEntitlements()) == null) {
                                        listEmptyList = CollectionsKt.emptyList();
                                    }
                                    if (c01423.$lightningToggle) {
                                        lightningExperiences = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.getLightningExperiences(tipboardExperiencesResponse);
                                    } else {
                                        lightningExperiences = tipboardExperiencesResponse;
                                    }
                                    ExperienceAvailabilityResponseToOrionExperienceMapper experienceAvailabilityResponseToOrionExperienceMapper2 = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.responseMapper;
                                    ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData availabilityResponseData2 = new ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData(lightningExperiences, mapEmptyMap, listEmptyList);
                                    c01423.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    c01423.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                    c01423.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    c01423.L$3 = SpillingKt.nullOutSpilledVariable(tipboardExperiencesResponse);
                                    c01423.L$4 = SpillingKt.nullOutSpilledVariable(result);
                                    c01423.L$5 = SpillingKt.nullOutSpilledVariable(result8);
                                    c01423.L$6 = SpillingKt.nullOutSpilledVariable(mapEmptyMap);
                                    c01423.L$7 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                    c01423.L$8 = SpillingKt.nullOutSpilledVariable(lightningExperiences);
                                    c01423.label = 3;
                                    objInvoke = experienceAvailabilityResponseToOrionExperienceMapper2.invoke(availabilityResponseData2, c01423);
                                    if (objInvoke == coroutine_suspended) {
                                        return objInvoke;
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        TipboardExperiencesResponse tipboardExperiencesResponse7 = (TipboardExperiencesResponse) c01423.L$3;
                        String str8 = (String) c01423.L$2;
                        String str9 = (String) c01423.L$1;
                        ResultKt.throwOnFailure(obj);
                        tipboardExperiencesResponse = tipboardExperiencesResponse7;
                        str3 = str9;
                        itineraryCache$default = obj;
                        str2 = str8;
                        result = (Result) itineraryCache$default;
                        OrionTipBoardItineraryCacheProvider orionTipBoardItineraryCacheProvider3 = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.orionItineraryCacheProvider;
                        c01423.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                        c01423.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        c01423.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                        c01423.L$3 = tipboardExperiencesResponse;
                        c01423.L$4 = result;
                        c01423.label = 2;
                        itineraryPLanData = orionTipBoardItineraryCacheProvider3.getItineraryPLanData(c01423);
                        if (itineraryPLanData == coroutine_suspended) {
                            Result result9 = (Result) itineraryPLanData;
                            mAItineraryResponse = (MAItinerary.MAItineraryResponse) com.disney.wdpro.ma.support.core.result.ResultKt.getData(result);
                            if (mAItineraryResponse != null) {
                                mapEmptyMap = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap = MapsKt.emptyMap();
                            }
                            mAPlanDataContent = (MAPlanDataContent) com.disney.wdpro.ma.support.core.result.ResultKt.getData(result9);
                            if (mAPlanDataContent != null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            if (c01423.$lightningToggle) {
                                lightningExperiences = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.getLightningExperiences(tipboardExperiencesResponse);
                            } else {
                                lightningExperiences = tipboardExperiencesResponse;
                            }
                            ExperienceAvailabilityResponseToOrionExperienceMapper experienceAvailabilityResponseToOrionExperienceMapper3 = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.responseMapper;
                            ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData availabilityResponseData3 = new ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData(lightningExperiences, mapEmptyMap, listEmptyList);
                            c01423.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                            c01423.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            c01423.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                            c01423.L$3 = SpillingKt.nullOutSpilledVariable(tipboardExperiencesResponse);
                            c01423.L$4 = SpillingKt.nullOutSpilledVariable(result);
                            c01423.L$5 = SpillingKt.nullOutSpilledVariable(result9);
                            c01423.L$6 = SpillingKt.nullOutSpilledVariable(mapEmptyMap);
                            c01423.L$7 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                            c01423.L$8 = SpillingKt.nullOutSpilledVariable(lightningExperiences);
                            c01423.label = 3;
                            objInvoke = experienceAvailabilityResponseToOrionExperienceMapper3.invoke(availabilityResponseData3, c01423);
                            if (objInvoke == coroutine_suspended) {
                                return objInvoke;
                            }
                        }
                        return coroutine_suspended;
                    case 2:
                        result = (Result) c01423.L$4;
                        TipboardExperiencesResponse tipboardExperiencesResponse8 = (TipboardExperiencesResponse) c01423.L$3;
                        str2 = (String) c01423.L$2;
                        str3 = (String) c01423.L$1;
                        ResultKt.throwOnFailure(obj);
                        tipboardExperiencesResponse = tipboardExperiencesResponse8;
                        c01423 = c01423;
                        itineraryPLanData = obj;
                        Result result10 = (Result) itineraryPLanData;
                        mAItineraryResponse = (MAItinerary.MAItineraryResponse) com.disney.wdpro.ma.support.core.result.ResultKt.getData(result);
                        if (mAItineraryResponse != null) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                        mAPlanDataContent = (MAPlanDataContent) com.disney.wdpro.ma.support.core.result.ResultKt.getData(result10);
                        if (mAPlanDataContent != null) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        if (c01423.$lightningToggle) {
                            lightningExperiences = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.getLightningExperiences(tipboardExperiencesResponse);
                        } else {
                            lightningExperiences = tipboardExperiencesResponse;
                        }
                        ExperienceAvailabilityResponseToOrionExperienceMapper experienceAvailabilityResponseToOrionExperienceMapper4 = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this.responseMapper;
                        ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData availabilityResponseData4 = new ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData(lightningExperiences, mapEmptyMap, listEmptyList);
                        c01423.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                        c01423.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        c01423.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                        c01423.L$3 = SpillingKt.nullOutSpilledVariable(tipboardExperiencesResponse);
                        c01423.L$4 = SpillingKt.nullOutSpilledVariable(result);
                        c01423.L$5 = SpillingKt.nullOutSpilledVariable(result10);
                        c01423.L$6 = SpillingKt.nullOutSpilledVariable(mapEmptyMap);
                        c01423.L$7 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                        c01423.L$8 = SpillingKt.nullOutSpilledVariable(lightningExperiences);
                        c01423.label = 3;
                        objInvoke = experienceAvailabilityResponseToOrionExperienceMapper4.invoke(availabilityResponseData4, c01423);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objInvoke;
                    case 3:
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    case 4:
                        w0Var = (w0) c01423.L$6;
                        w0 w0Var9 = (w0) c01423.L$5;
                        w0Var2 = (w0) c01423.L$4;
                        tipboardExperiencesResponse2 = (TipboardExperiencesResponse) c01423.L$3;
                        str = (String) c01423.L$2;
                        String str10 = (String) c01423.L$1;
                        ResultKt.throwOnFailure(obj);
                        w0VarB = w0Var9;
                        p0Var = p0Var3;
                        userSwid = str10;
                        c01422 = c01423;
                        objAwait = obj;
                        e0Var = (e0) objAwait;
                        OrionTipBoardExperiencesAvailabilityRepositoryImpl orionTipBoardExperiencesAvailabilityRepositoryImpl5 = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this;
                        c01422.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        c01422.L$1 = SpillingKt.nullOutSpilledVariable(userSwid);
                        c01422.L$2 = str;
                        c01422.L$3 = SpillingKt.nullOutSpilledVariable(tipboardExperiencesResponse2);
                        c01422.L$4 = SpillingKt.nullOutSpilledVariable(w0Var2);
                        c01422.L$5 = SpillingKt.nullOutSpilledVariable(w0VarB);
                        c01422.L$6 = w0Var;
                        c01422.L$7 = e0Var;
                        c01422.label = 5;
                        objAwaitWithTimeout = orionTipBoardExperiencesAvailabilityRepositoryImpl5.awaitWithTimeout(w0VarB, 5000L, c01422);
                        if (objAwaitWithTimeout == coroutine_suspended) {
                            str4 = str;
                            str5 = userSwid;
                            w0Var3 = w0Var2;
                            w0Var4 = w0Var;
                            e0Var2 = e0Var;
                            tipboardExperiencesResponse3 = tipboardExperiencesResponse2;
                            w0Var5 = w0VarB;
                            result2 = (Result) objAwaitWithTimeout;
                            OrionTipBoardExperiencesAvailabilityRepositoryImpl orionTipBoardExperiencesAvailabilityRepositoryImpl6 = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this;
                            c01422.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            c01422.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                            c01422.L$2 = str4;
                            c01422.L$3 = SpillingKt.nullOutSpilledVariable(tipboardExperiencesResponse3);
                            c01422.L$4 = SpillingKt.nullOutSpilledVariable(w0Var3);
                            c01422.L$5 = SpillingKt.nullOutSpilledVariable(w0Var5);
                            c01422.L$6 = SpillingKt.nullOutSpilledVariable(w0Var4);
                            c01422.L$7 = e0Var2;
                            c01422.L$8 = result2;
                            c01422.label = 6;
                            objAwaitWithTimeout2 = orionTipBoardExperiencesAvailabilityRepositoryImpl6.awaitWithTimeout(w0Var4, 5000L, c01422);
                            if (objAwaitWithTimeout2 != coroutine_suspended) {
                                w0 w0Var10 = w0Var4;
                                e0Var3 = e0Var2;
                                result3 = result2;
                                tipboardExperiencesResponse4 = tipboardExperiencesResponse3;
                                w0Var6 = w0Var10;
                                str6 = str4;
                                result4 = (Result) objAwaitWithTimeout2;
                                if (result3 != null) {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                }
                                if (result4 != null) {
                                    listEmptyList2 = CollectionsKt.emptyList();
                                } else {
                                    listEmptyList2 = CollectionsKt.emptyList();
                                }
                                result5 = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(e0Var3);
                                z = c01422.$lightningToggle;
                                result6 = result3;
                                orionTipBoardExperiencesAvailabilityRepositoryImpl = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this;
                                p0Var2 = p0Var;
                                if (result5 instanceof Result.Success) {
                                    if (result5 instanceof Result.Failure) {
                                        return new Result.Failure(((Result.Failure) result5).getException());
                                    }
                                    throw new NoWhenBranchMatchedException();
                                }
                                tipboardExperiencesResponse5 = (TipboardExperiencesResponse) result5.getData();
                                if (z) {
                                    lightningExperiences2 = orionTipBoardExperiencesAvailabilityRepositoryImpl.getLightningExperiences(tipboardExperiencesResponse5);
                                } else {
                                    lightningExperiences2 = tipboardExperiencesResponse5;
                                }
                                e0 e0Var5 = e0Var3;
                                ExperienceAvailabilityResponseToOrionExperienceMapper experienceAvailabilityResponseToOrionExperienceMapper5 = orionTipBoardExperiencesAvailabilityRepositoryImpl.responseMapper;
                                w0 w0Var11 = w0Var6;
                                ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData availabilityResponseData5 = new ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData(lightningExperiences2, mapEmptyMap2, listEmptyList2);
                                c01422.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                                c01422.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                                c01422.L$2 = str6;
                                c01422.L$3 = SpillingKt.nullOutSpilledVariable(tipboardExperiencesResponse4);
                                c01422.L$4 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                c01422.L$5 = SpillingKt.nullOutSpilledVariable(w0Var5);
                                c01422.L$6 = SpillingKt.nullOutSpilledVariable(w0Var11);
                                c01422.L$7 = SpillingKt.nullOutSpilledVariable(e0Var5);
                                c01422.L$8 = SpillingKt.nullOutSpilledVariable(result6);
                                c01422.L$9 = SpillingKt.nullOutSpilledVariable(result4);
                                c01422.L$10 = SpillingKt.nullOutSpilledVariable(mapEmptyMap2);
                                c01422.L$11 = SpillingKt.nullOutSpilledVariable(listEmptyList2);
                                c01422.L$12 = SpillingKt.nullOutSpilledVariable(result5);
                                c01422.L$13 = orionTipBoardExperiencesAvailabilityRepositoryImpl;
                                c01422.L$14 = tipboardExperiencesResponse5;
                                c01422.L$15 = SpillingKt.nullOutSpilledVariable(lightningExperiences2);
                                c01422.I$0 = 0;
                                c01422.I$1 = 0;
                                c01422.label = 7;
                                objInvoke2 = experienceAvailabilityResponseToOrionExperienceMapper5.invoke(availabilityResponseData5, c01422);
                                if (objInvoke2 != coroutine_suspended) {
                                    orionTipBoardExperiencesAvailabilityRepositoryImpl2 = orionTipBoardExperiencesAvailabilityRepositoryImpl;
                                    tipboardExperiencesResponse6 = tipboardExperiencesResponse5;
                                    Result result11 = (Result) objInvoke2;
                                    orionTipBoardExperiencesAvailabilityRepositoryImpl2.experienceCache.clear();
                                    orionTipBoardExperiencesAvailabilityRepositoryImpl2.experienceCache.put(str6, tipboardExperiencesResponse6);
                                    return result11;
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 5:
                        e0Var2 = (e0) c01423.L$7;
                        w0 w0Var12 = (w0) c01423.L$6;
                        w0 w0Var13 = (w0) c01423.L$5;
                        w0 w0Var14 = (w0) c01423.L$4;
                        TipboardExperiencesResponse tipboardExperiencesResponse9 = (TipboardExperiencesResponse) c01423.L$3;
                        String str11 = (String) c01423.L$2;
                        str5 = (String) c01423.L$1;
                        ResultKt.throwOnFailure(obj);
                        str4 = str11;
                        c01422 = c01423;
                        tipboardExperiencesResponse3 = tipboardExperiencesResponse9;
                        w0Var3 = w0Var14;
                        w0Var5 = w0Var13;
                        w0Var4 = w0Var12;
                        p0Var = p0Var3;
                        objAwaitWithTimeout = obj;
                        result2 = (Result) objAwaitWithTimeout;
                        OrionTipBoardExperiencesAvailabilityRepositoryImpl orionTipBoardExperiencesAvailabilityRepositoryImpl7 = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this;
                        c01422.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        c01422.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                        c01422.L$2 = str4;
                        c01422.L$3 = SpillingKt.nullOutSpilledVariable(tipboardExperiencesResponse3);
                        c01422.L$4 = SpillingKt.nullOutSpilledVariable(w0Var3);
                        c01422.L$5 = SpillingKt.nullOutSpilledVariable(w0Var5);
                        c01422.L$6 = SpillingKt.nullOutSpilledVariable(w0Var4);
                        c01422.L$7 = e0Var2;
                        c01422.L$8 = result2;
                        c01422.label = 6;
                        objAwaitWithTimeout2 = orionTipBoardExperiencesAvailabilityRepositoryImpl7.awaitWithTimeout(w0Var4, 5000L, c01422);
                        if (objAwaitWithTimeout2 != coroutine_suspended) {
                            w0 w0Var15 = w0Var4;
                            e0Var3 = e0Var2;
                            result3 = result2;
                            tipboardExperiencesResponse4 = tipboardExperiencesResponse3;
                            w0Var6 = w0Var15;
                            str6 = str4;
                            result4 = (Result) objAwaitWithTimeout2;
                            if (result3 != null) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            }
                            if (result4 != null) {
                                listEmptyList2 = CollectionsKt.emptyList();
                            } else {
                                listEmptyList2 = CollectionsKt.emptyList();
                            }
                            result5 = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(e0Var3);
                            z = c01422.$lightningToggle;
                            result6 = result3;
                            orionTipBoardExperiencesAvailabilityRepositoryImpl = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this;
                            p0Var2 = p0Var;
                            if (result5 instanceof Result.Success) {
                                if (result5 instanceof Result.Failure) {
                                    return new Result.Failure(((Result.Failure) result5).getException());
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            tipboardExperiencesResponse5 = (TipboardExperiencesResponse) result5.getData();
                            if (z) {
                                lightningExperiences2 = orionTipBoardExperiencesAvailabilityRepositoryImpl.getLightningExperiences(tipboardExperiencesResponse5);
                            } else {
                                lightningExperiences2 = tipboardExperiencesResponse5;
                            }
                            e0 e0Var6 = e0Var3;
                            ExperienceAvailabilityResponseToOrionExperienceMapper experienceAvailabilityResponseToOrionExperienceMapper6 = orionTipBoardExperiencesAvailabilityRepositoryImpl.responseMapper;
                            w0 w0Var16 = w0Var6;
                            ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData availabilityResponseData6 = new ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData(lightningExperiences2, mapEmptyMap2, listEmptyList2);
                            c01422.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                            c01422.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                            c01422.L$2 = str6;
                            c01422.L$3 = SpillingKt.nullOutSpilledVariable(tipboardExperiencesResponse4);
                            c01422.L$4 = SpillingKt.nullOutSpilledVariable(w0Var3);
                            c01422.L$5 = SpillingKt.nullOutSpilledVariable(w0Var5);
                            c01422.L$6 = SpillingKt.nullOutSpilledVariable(w0Var16);
                            c01422.L$7 = SpillingKt.nullOutSpilledVariable(e0Var6);
                            c01422.L$8 = SpillingKt.nullOutSpilledVariable(result6);
                            c01422.L$9 = SpillingKt.nullOutSpilledVariable(result4);
                            c01422.L$10 = SpillingKt.nullOutSpilledVariable(mapEmptyMap2);
                            c01422.L$11 = SpillingKt.nullOutSpilledVariable(listEmptyList2);
                            c01422.L$12 = SpillingKt.nullOutSpilledVariable(result5);
                            c01422.L$13 = orionTipBoardExperiencesAvailabilityRepositoryImpl;
                            c01422.L$14 = tipboardExperiencesResponse5;
                            c01422.L$15 = SpillingKt.nullOutSpilledVariable(lightningExperiences2);
                            c01422.I$0 = 0;
                            c01422.I$1 = 0;
                            c01422.label = 7;
                            objInvoke2 = experienceAvailabilityResponseToOrionExperienceMapper6.invoke(availabilityResponseData6, c01422);
                            if (objInvoke2 != coroutine_suspended) {
                                orionTipBoardExperiencesAvailabilityRepositoryImpl2 = orionTipBoardExperiencesAvailabilityRepositoryImpl;
                                tipboardExperiencesResponse6 = tipboardExperiencesResponse5;
                                Result result12 = (Result) objInvoke2;
                                orionTipBoardExperiencesAvailabilityRepositoryImpl2.experienceCache.clear();
                                orionTipBoardExperiencesAvailabilityRepositoryImpl2.experienceCache.put(str6, tipboardExperiencesResponse6);
                                return result12;
                            }
                        }
                        return coroutine_suspended;
                    case 6:
                        result3 = (Result) c01423.L$8;
                        e0 e0Var7 = (e0) c01423.L$7;
                        w0 w0Var17 = (w0) c01423.L$6;
                        w0Var5 = (w0) c01423.L$5;
                        w0Var3 = (w0) c01423.L$4;
                        TipboardExperiencesResponse tipboardExperiencesResponse10 = (TipboardExperiencesResponse) c01423.L$3;
                        str6 = (String) c01423.L$2;
                        String str12 = (String) c01423.L$1;
                        ResultKt.throwOnFailure(obj);
                        str5 = str12;
                        c01422 = c01423;
                        w0Var6 = w0Var17;
                        e0Var3 = e0Var7;
                        p0Var = p0Var3;
                        tipboardExperiencesResponse4 = tipboardExperiencesResponse10;
                        objAwaitWithTimeout2 = obj;
                        result4 = (Result) objAwaitWithTimeout2;
                        if (result3 != null) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        }
                        if (result4 != null) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        } else {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        result5 = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(e0Var3);
                        z = c01422.$lightningToggle;
                        result6 = result3;
                        orionTipBoardExperiencesAvailabilityRepositoryImpl = OrionTipBoardExperiencesAvailabilityRepositoryImpl.this;
                        p0Var2 = p0Var;
                        if (result5 instanceof Result.Success) {
                            if (result5 instanceof Result.Failure) {
                                return new Result.Failure(((Result.Failure) result5).getException());
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        tipboardExperiencesResponse5 = (TipboardExperiencesResponse) result5.getData();
                        if (z) {
                            lightningExperiences2 = orionTipBoardExperiencesAvailabilityRepositoryImpl.getLightningExperiences(tipboardExperiencesResponse5);
                        } else {
                            lightningExperiences2 = tipboardExperiencesResponse5;
                        }
                        e0 e0Var8 = e0Var3;
                        ExperienceAvailabilityResponseToOrionExperienceMapper experienceAvailabilityResponseToOrionExperienceMapper7 = orionTipBoardExperiencesAvailabilityRepositoryImpl.responseMapper;
                        w0 w0Var18 = w0Var6;
                        ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData availabilityResponseData7 = new ExperienceAvailabilityResponseToOrionExperienceMapper.AvailabilityResponseData(lightningExperiences2, mapEmptyMap2, listEmptyList2);
                        c01422.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                        c01422.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                        c01422.L$2 = str6;
                        c01422.L$3 = SpillingKt.nullOutSpilledVariable(tipboardExperiencesResponse4);
                        c01422.L$4 = SpillingKt.nullOutSpilledVariable(w0Var3);
                        c01422.L$5 = SpillingKt.nullOutSpilledVariable(w0Var5);
                        c01422.L$6 = SpillingKt.nullOutSpilledVariable(w0Var18);
                        c01422.L$7 = SpillingKt.nullOutSpilledVariable(e0Var8);
                        c01422.L$8 = SpillingKt.nullOutSpilledVariable(result6);
                        c01422.L$9 = SpillingKt.nullOutSpilledVariable(result4);
                        c01422.L$10 = SpillingKt.nullOutSpilledVariable(mapEmptyMap2);
                        c01422.L$11 = SpillingKt.nullOutSpilledVariable(listEmptyList2);
                        c01422.L$12 = SpillingKt.nullOutSpilledVariable(result5);
                        c01422.L$13 = orionTipBoardExperiencesAvailabilityRepositoryImpl;
                        c01422.L$14 = tipboardExperiencesResponse5;
                        c01422.L$15 = SpillingKt.nullOutSpilledVariable(lightningExperiences2);
                        c01422.I$0 = 0;
                        c01422.I$1 = 0;
                        c01422.label = 7;
                        objInvoke2 = experienceAvailabilityResponseToOrionExperienceMapper7.invoke(availabilityResponseData7, c01422);
                        if (objInvoke2 != coroutine_suspended) {
                            orionTipBoardExperiencesAvailabilityRepositoryImpl2 = orionTipBoardExperiencesAvailabilityRepositoryImpl;
                            tipboardExperiencesResponse6 = tipboardExperiencesResponse5;
                            Result result13 = (Result) objInvoke2;
                            orionTipBoardExperiencesAvailabilityRepositoryImpl2.experienceCache.clear();
                            orionTipBoardExperiencesAvailabilityRepositoryImpl2.experienceCache.put(str6, tipboardExperiencesResponse6);
                            return result13;
                        }
                        return coroutine_suspended;
                    case 7:
                        tipboardExperiencesResponse6 = (TipboardExperiencesResponse) c01423.L$14;
                        orionTipBoardExperiencesAvailabilityRepositoryImpl2 = (OrionTipBoardExperiencesAvailabilityRepositoryImpl) c01423.L$13;
                        String str13 = (String) c01423.L$2;
                        ResultKt.throwOnFailure(obj);
                        str6 = str13;
                        objInvoke2 = obj;
                        Result result14 = (Result) objInvoke2;
                        orionTipBoardExperiencesAvailabilityRepositoryImpl2.experienceCache.clear();
                        orionTipBoardExperiencesAvailabilityRepositoryImpl2.experienceCache.put(str6, tipboardExperiencesResponse6);
                        return result14;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionExperiences>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionTipBoardExperiencesAvailabilityRepositoryImpl(@NotNull OrionVASTipBoardApiClient orionVASTipBoardApiClient, @NotNull AuthenticationManager authenticationManager, @NotNull o oVar, @NotNull ExperienceAvailabilityResponseToOrionExperienceMapper experienceAvailabilityResponseToOrionExperienceMapper, @NotNull OrionDiningExperienceAvailabilityResponseMapper orionDiningExperienceAvailabilityResponseMapper, @NotNull OrionTipBoardItineraryCacheProvider orionTipBoardItineraryCacheProvider) {
        Intrinsics.checkNotNullParameter(orionVASTipBoardApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(experienceAvailabilityResponseToOrionExperienceMapper, "responseMapper");
        Intrinsics.checkNotNullParameter(orionDiningExperienceAvailabilityResponseMapper, "diningResponseMapper");
        Intrinsics.checkNotNullParameter(orionTipBoardItineraryCacheProvider, "orionItineraryCacheProvider");
        this.apiClient = orionVASTipBoardApiClient;
        this.authManager = authenticationManager;
        this.crashHelper = oVar;
        this.responseMapper = experienceAvailabilityResponseToOrionExperienceMapper;
        this.diningResponseMapper = orionDiningExperienceAvailabilityResponseMapper;
        this.orionItineraryCacheProvider = orionTipBoardItineraryCacheProvider;
        this.experienceCache = new LinkedHashMap();
        this.diningExperienceCache = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <T> Object awaitWithTimeout(w0<? extends T> w0Var, long j, Continuation<? super T> continuation) {
        AnonymousClass1 anonymousClass1;
        Result.Success failure;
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
        Object objC = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objC);
                this = this.crashHelper;
                OrionTipBoardExperiencesAvailabilityRepositoryImpl$awaitWithTimeout$2$1 orionTipBoardExperiencesAvailabilityRepositoryImpl$awaitWithTimeout$2$1 = new OrionTipBoardExperiencesAvailabilityRepositoryImpl$awaitWithTimeout$2$1(w0Var, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(w0Var);
                anonymousClass1.L$1 = this;
                anonymousClass1.J$0 = j;
                anonymousClass1.I$0 = 0;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                objC = m3.c(j, orionTipBoardExperiencesAvailabilityRepositoryImpl$awaitWithTimeout$2$1, anonymousClass1);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (o) anonymousClass1.L$1;
                ResultKt.throwOnFailure(objC);
            }
            failure = new Result.Success(objC);
        } catch (Exception e) {
            this.recordHandledException(e);
            failure = new Result.Failure(e);
        }
        return com.disney.wdpro.ma.support.core.result.ResultKt.getData(failure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TipboardExperiencesResponse getLightningExperiences(TipboardExperiencesResponse experienceResponseV2) {
        List preferredExperiences = experienceResponseV2.getPreferredExperiences();
        List<Experience> lightningExperiences$filterLightingLanes = preferredExperiences != null ? getLightningExperiences$filterLightingLanes(preferredExperiences, this) : null;
        List availableExperiences = experienceResponseV2.getAvailableExperiences();
        return TipboardExperiencesResponse.copy$default(experienceResponseV2, (LightningLaneBannerDisplay) null, (LightningLanePremierBannerDisplay) null, (TipboardExperiencesResponse.FlexSelectionNavigation) null, (EligibilityV2) null, (GeniePlusBannerDisplayV2) null, lightningExperiences$filterLightingLanes, availableExperiences != null ? getLightningExperiences$filterLightingLanes(availableExperiences, this) : null, (List) null, 159, (Object) null);
    }

    private static final List<Experience> getLightningExperiences$filterLightingLanes(Iterable<Experience> iterable, OrionTipBoardExperiencesAvailabilityRepositoryImpl orionTipBoardExperiencesAvailabilityRepositoryImpl) {
        ArrayList arrayList = new ArrayList();
        for (Experience experience : iterable) {
            Experience experience2 = experience;
            if (orionTipBoardExperiencesAvailabilityRepositoryImpl.isLightning(experience2) || orionTipBoardExperiencesAvailabilityRepositoryImpl.isILL(experience2)) {
                arrayList.add(experience);
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepository
    @Nullable
    public Object getDiningExperiences(@NotNull LocalDate localDate, @NotNull String str, @NotNull List<String> list, boolean z, @NotNull Continuation<? super Result<OrionDiningExperiences>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, list, z, null), continuation);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepository
    @Nullable
    public Object getExperiences(@NotNull LocalDate localDate, @NotNull String str, @NotNull List<String> list, boolean z, @Nullable List<String> list2, boolean z2, @Nullable List<String> list3, @NotNull Continuation<? super Result<OrionExperiences>> continuation) {
        return i.g(g1.b(), new C01422(str, list, z, z2, list2, list3, null), continuation);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepository
    public /* bridge */ boolean isILL(@NotNull Experience experience) {
        return super.isILL(experience);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepository
    public /* bridge */ boolean isLightning(@NotNull Experience experience) {
        return super.isLightning(experience);
    }
}
