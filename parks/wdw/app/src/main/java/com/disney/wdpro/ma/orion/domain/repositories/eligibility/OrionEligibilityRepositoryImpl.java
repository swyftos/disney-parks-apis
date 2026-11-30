package com.disney.wdpro.ma.orion.domain.repositories.eligibility;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.model.OrionYourGuestsModel;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionConflict;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionConflictConstantsKt;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.services.client.eligibility.GetGuestsEligibilityPayload;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.general.GetUserEligibilityPayload;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.GetIndividualTimeSelectionEligibilityPayload;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestEligibilityResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.UserConflict;
import com.disney.wdpro.ma.orion.services.ea.models.response.UserEligibilityResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ^\u0010\u0018\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015`\u00172\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0014j\b\u0012\u0004\u0012\u00020\u001a`\u0017H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u0014j\b\u0012\u0004\u0012\u00020\u001f`\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b \u0010!JF\u0010%\u001a\u0012\u0012\u0004\u0012\u00020$0\u0014j\b\u0012\u0004\u0012\u00020$`\u00172\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0096@¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepository;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "apiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "locationMonitor", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;)V", "", "activeGuestId", "", EADetailsManagerImpl.GUEST_IDS, "productId", "parkId", "Ljava/time/LocalDate;", "date", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionConflict;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getGroupAndProductEligibility", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;", "getActiveUserEligibility", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/model/OrionYourGuestsModel;", "getGuestsEligibility", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/time/LocalDateTime;", "selectedDateTime", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestEligibilityResponse;", "getTimeSelectionEligibilityForAProduct", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionEligibilityRepositoryImpl implements OrionEligibilityRepository {

    @NotNull
    private final OrionVASEaApiClient apiClient;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DisneyLocationRegionsMonitor locationMonitor;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepositoryImpl$getActiveUserEligibility$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepositoryImpl$getActiveUserEligibility$2", f = "OrionEligibilityRepository.kt", i = {0, 0, 0, 0}, l = {107}, m = "invokeSuspend", n = {"crashHelper$iv", "userId", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-OrionEligibilityRepositoryImpl$getActiveUserEligibility$2$1"}, s = {"L$0", "L$2", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionEligibilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionEligibilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepositoryImpl$getActiveUserEligibility$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,163:1\n27#2,5:164\n*S KotlinDebug\n*F\n+ 1 OrionEligibilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepositoryImpl$getActiveUserEligibility$2\n*L\n102#1:164,5\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionUserEligibility>>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepositoryImpl$getActiveUserEligibility$2$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[UserConflict.Type.values().length];
                try {
                    iArr[UserConflict.Type.UNDERAGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[UserConflict.Type.COUNTRY_RESTRICTED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[UserConflict.Type.ELIGIBLE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionEligibilityRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:21:0x0082 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0017, B:19:0x0057, B:21:0x0082, B:23:0x0090, B:26:0x0098, B:32:0x00a8, B:37:0x00c5, B:33:0x00b0, B:34:0x00b5, B:35:0x00b6, B:36:0x00be, B:39:0x00cb, B:40:0x00d2, B:41:0x00d3, B:43:0x00d7, B:44:0x00dd, B:45:0x00de, B:46:0x00e3), top: B:53:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0090 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0017, B:19:0x0057, B:21:0x0082, B:23:0x0090, B:26:0x0098, B:32:0x00a8, B:37:0x00c5, B:33:0x00b0, B:34:0x00b5, B:35:0x00b6, B:36:0x00be, B:39:0x00cb, B:40:0x00d2, B:41:0x00d3, B:43:0x00d7, B:44:0x00dd, B:45:0x00de, B:46:0x00e3), top: B:53:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0095  */
        /* JADX WARN: Code duplicated, block: B:26:0x0098 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0017, B:19:0x0057, B:21:0x0082, B:23:0x0090, B:26:0x0098, B:32:0x00a8, B:37:0x00c5, B:33:0x00b0, B:34:0x00b5, B:35:0x00b6, B:36:0x00be, B:39:0x00cb, B:40:0x00d2, B:41:0x00d3, B:43:0x00d7, B:44:0x00dd, B:45:0x00de, B:46:0x00e3), top: B:53:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a8 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0017, B:19:0x0057, B:21:0x0082, B:23:0x0090, B:26:0x0098, B:32:0x00a8, B:37:0x00c5, B:33:0x00b0, B:34:0x00b5, B:35:0x00b6, B:36:0x00be, B:39:0x00cb, B:40:0x00d2, B:41:0x00d3, B:43:0x00d7, B:44:0x00dd, B:45:0x00de, B:46:0x00e3), top: B:53:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x00b0 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0017, B:19:0x0057, B:21:0x0082, B:23:0x0090, B:26:0x0098, B:32:0x00a8, B:37:0x00c5, B:33:0x00b0, B:34:0x00b5, B:35:0x00b6, B:36:0x00be, B:39:0x00cb, B:40:0x00d2, B:41:0x00d3, B:43:0x00d7, B:44:0x00dd, B:45:0x00de, B:46:0x00e3), top: B:53:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00b6 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0017, B:19:0x0057, B:21:0x0082, B:23:0x0090, B:26:0x0098, B:32:0x00a8, B:37:0x00c5, B:33:0x00b0, B:34:0x00b5, B:35:0x00b6, B:36:0x00be, B:39:0x00cb, B:40:0x00d2, B:41:0x00d3, B:43:0x00d7, B:44:0x00dd, B:45:0x00de, B:46:0x00e3), top: B:53:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00be A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0017, B:19:0x0057, B:21:0x0082, B:23:0x0090, B:26:0x0098, B:32:0x00a8, B:37:0x00c5, B:33:0x00b0, B:34:0x00b5, B:35:0x00b6, B:36:0x00be, B:39:0x00cb, B:40:0x00d2, B:41:0x00d3, B:43:0x00d7, B:44:0x00dd, B:45:0x00de, B:46:0x00e3), top: B:53:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00cb A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0017, B:19:0x0057, B:21:0x0082, B:23:0x0090, B:26:0x0098, B:32:0x00a8, B:37:0x00c5, B:33:0x00b0, B:34:0x00b5, B:35:0x00b6, B:36:0x00be, B:39:0x00cb, B:40:0x00d2, B:41:0x00d3, B:43:0x00d7, B:44:0x00dd, B:45:0x00de, B:46:0x00e3), top: B:53:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00d3 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0017, B:19:0x0057, B:21:0x0082, B:23:0x0090, B:26:0x0098, B:32:0x00a8, B:37:0x00c5, B:33:0x00b0, B:34:0x00b5, B:35:0x00b6, B:36:0x00be, B:39:0x00cb, B:40:0x00d2, B:41:0x00d3, B:43:0x00d7, B:44:0x00dd, B:45:0x00de, B:46:0x00e3), top: B:53:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x00d7 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0017, B:19:0x0057, B:21:0x0082, B:23:0x0090, B:26:0x0098, B:32:0x00a8, B:37:0x00c5, B:33:0x00b0, B:34:0x00b5, B:35:0x00b6, B:36:0x00be, B:39:0x00cb, B:40:0x00d2, B:41:0x00d3, B:43:0x00d7, B:44:0x00dd, B:45:0x00de, B:46:0x00e3), top: B:53:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:45:0x00de A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:6:0x0017, B:19:0x0057, B:21:0x0082, B:23:0x0090, B:26:0x0098, B:32:0x00a8, B:37:0x00c5, B:33:0x00b0, B:34:0x00b5, B:35:0x00b6, B:36:0x00be, B:39:0x00cb, B:40:0x00d2, B:41:0x00d3, B:43:0x00d7, B:44:0x00dd, B:45:0x00de, B:46:0x00e3), top: B:53:0x0017 }] */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            OrionEligibilityRepositoryImpl orionEligibilityRepositoryImpl;
            Exception e;
            o oVar;
            String str;
            Result.Success result;
            UserConflict eligibility;
            UserConflict.Type type;
            int i;
            OrionUserEligibility orionUserEligibility;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$2;
                orionEligibilityRepositoryImpl = (OrionEligibilityRepositoryImpl) this.L$1;
                oVar = (o) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(orionEligibilityRepositoryImpl.apiClient.generalResource().getUserEligibility(new GetUserEligibilityPayload(new GetUserEligibilityPayload.PathParameters(str), new GetUserEligibilityPayload.QueryParameters((String) com.disney.wdpro.locationservices.location_regions.domain.common.ResultKt.getData((com.disney.wdpro.locationservices.location_regions.domain.common.Result) obj)))));
                    if (result instanceof Result.Success) {
                        if (result instanceof Result.Failure) {
                            throw ((Result.Failure) result).getException();
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    eligibility = ((UserEligibilityResponse) result.getData()).getEligibility();
                    if (eligibility != null) {
                        type = eligibility.getType();
                    } else {
                        type = null;
                    }
                    if (type != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                    if (i != 1) {
                        orionUserEligibility = new OrionUserEligibility(OrionUserEligibility.Type.UNDERAGE);
                    } else if (i != 2) {
                        orionUserEligibility = new OrionUserEligibility(OrionUserEligibility.Type.OUT_OF_COUNTRY);
                    } else {
                        if (i == 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        orionUserEligibility = new OrionUserEligibility(OrionUserEligibility.Type.ELIGIBLE);
                    }
                    return new Result.Success(orionUserEligibility);
                } catch (Exception e2) {
                    e = e2;
                    oVar.recordHandledException(e);
                    return new Result.Failure(e);
                }
            }
            ResultKt.throwOnFailure(obj);
            o oVar2 = OrionEligibilityRepositoryImpl.this.crashHelper;
            orionEligibilityRepositoryImpl = OrionEligibilityRepositoryImpl.this;
            try {
                String userSwid = orionEligibilityRepositoryImpl.authenticationManager.getUserSwid();
                if (userSwid == null) {
                    throw new IllegalStateException("User is not logged in");
                }
                DisneyLocationRegionsMonitor disneyLocationRegionsMonitor = orionEligibilityRepositoryImpl.locationMonitor;
                this.L$0 = oVar2;
                this.L$1 = orionEligibilityRepositoryImpl;
                this.L$2 = userSwid;
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                Object countryCode = disneyLocationRegionsMonitor.getCountryCode(this);
                if (countryCode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = countryCode;
                str = userSwid;
                result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(orionEligibilityRepositoryImpl.apiClient.generalResource().getUserEligibility(new GetUserEligibilityPayload(new GetUserEligibilityPayload.PathParameters(str), new GetUserEligibilityPayload.QueryParameters((String) com.disney.wdpro.locationservices.location_regions.domain.common.ResultKt.getData((com.disney.wdpro.locationservices.location_regions.domain.common.Result) obj)))));
                if (result instanceof Result.Success) {
                    if (result instanceof Result.Failure) {
                        throw ((Result.Failure) result).getException();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                eligibility = ((UserEligibilityResponse) result.getData()).getEligibility();
                if (eligibility != null) {
                    type = eligibility.getType();
                } else {
                    type = null;
                }
                if (type != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i != 1) {
                    orionUserEligibility = new OrionUserEligibility(OrionUserEligibility.Type.UNDERAGE);
                } else if (i != 2) {
                    orionUserEligibility = new OrionUserEligibility(OrionUserEligibility.Type.OUT_OF_COUNTRY);
                } else {
                    if (i == 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    orionUserEligibility = new OrionUserEligibility(OrionUserEligibility.Type.ELIGIBLE);
                }
                return new Result.Success(orionUserEligibility);
            } catch (Exception e3) {
                e = e3;
                oVar = oVar2;
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionUserEligibility>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepositoryImpl$getGroupAndProductEligibility$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionConflict;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepositoryImpl$getGroupAndProductEligibility$2", f = "OrionEligibilityRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionEligibilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionEligibilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepositoryImpl$getGroupAndProductEligibility$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,163:1\n1563#2:164\n1634#2,3:165\n*S KotlinDebug\n*F\n+ 1 OrionEligibilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepositoryImpl$getGroupAndProductEligibility$2\n*L\n91#1:164\n91#1:165,3\n*E\n"})
    static final class C01182 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Set<? extends OrionConflict>>>, Object> {
        final /* synthetic */ String $activeGuestId;
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ String $parkId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01182(String str, List<String> list, String str2, Continuation<? super C01182> continuation) {
            super(2, continuation);
            this.$activeGuestId = str;
            this.$guestIds = list;
            this.$parkId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01182(this.$activeGuestId, this.$guestIds, this.$parkId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                new GetGuestsEligibilityPayload.PathParameters(this.$activeGuestId, this.$guestIds);
                if (this.$parkId == null) {
                    throw new IllegalStateException("ParkId can not be NULL!");
                }
                List<String> list = this.$guestIds;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new OrionConflict((String) it.next(), OrionConflictConstantsKt.ELIGIBLE));
                }
                return new Result.Success(CollectionsKt.toSet(arrayList));
            } catch (i0 e) {
                return new Result.Failure(e);
            } catch (Exception e2) {
                return new Result.Failure(e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends Set<OrionConflict>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepositoryImpl$getTimeSelectionEligibilityForAProduct$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestEligibilityResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepositoryImpl$getTimeSelectionEligibilityForAProduct$2", f = "OrionEligibilityRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionEligibilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionEligibilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepositoryImpl$getTimeSelectionEligibilityForAProduct$2\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,163:1\n27#2,5:164\n*S KotlinDebug\n*F\n+ 1 OrionEligibilityRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepositoryImpl$getTimeSelectionEligibilityForAProduct$2\n*L\n142#1:164,5\n*E\n"})
    static final class C01192 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends GuestEligibilityResponse>>, Object> {
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ String $parkId;
        final /* synthetic */ String $productId;
        final /* synthetic */ LocalDateTime $selectedDateTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01192(String str, LocalDateTime localDateTime, List<String> list, String str2, Continuation<? super C01192> continuation) {
            super(2, continuation);
            this.$productId = str;
            this.$selectedDateTime = localDateTime;
            this.$guestIds = list;
            this.$parkId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionEligibilityRepositoryImpl.this.new C01192(this.$productId, this.$selectedDateTime, this.$guestIds, this.$parkId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            o oVar = OrionEligibilityRepositoryImpl.this.crashHelper;
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionEligibilityRepositoryImpl.this.apiClient.individualsResource().getIndividualTimeSelectionEligibility(new GetIndividualTimeSelectionEligibilityPayload(new GetIndividualTimeSelectionEligibilityPayload.PathParameters(this.$productId, this.$selectedDateTime), new GetIndividualTimeSelectionEligibilityPayload.QueryParameters(this.$guestIds, this.$parkId))));
                if (result instanceof Result.Success) {
                    return new Result.Success((GuestEligibilityResponse) result.getData());
                }
                if (result instanceof Result.Failure) {
                    throw ((Result.Failure) result).getException();
                }
                throw new NoWhenBranchMatchedException();
            } catch (Exception e) {
                oVar.recordHandledException(e);
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<GuestEligibilityResponse>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionEligibilityRepositoryImpl(@NotNull OrionVASEaApiClient orionVASEaApiClient, @NotNull AuthenticationManager authenticationManager, @NotNull o oVar, @NotNull DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(disneyLocationRegionsMonitor, "locationMonitor");
        this.apiClient = orionVASEaApiClient;
        this.authenticationManager = authenticationManager;
        this.crashHelper = oVar;
        this.locationMonitor = disneyLocationRegionsMonitor;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepository
    @Nullable
    public Object getActiveUserEligibility(@NotNull Continuation<? super Result<OrionUserEligibility>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(null), continuation);
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepository
    @Nullable
    public Object getGroupAndProductEligibility(@NotNull String str, @NotNull List<String> list, @Nullable String str2, @Nullable String str3, @NotNull LocalDate localDate, @NotNull Continuation<? super Result<? extends Set<OrionConflict>>> continuation) {
        return i.g(g1.b(), new C01182(str, list, str3, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepository
    @Nullable
    public Object getGuestsEligibility(@NotNull OrionProductType orionProductType, @NotNull Continuation<? super Result<OrionYourGuestsModel>> continuation) throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepository
    @Nullable
    public Object getTimeSelectionEligibilityForAProduct(@NotNull List<String> list, @NotNull String str, @NotNull String str2, @NotNull LocalDateTime localDateTime, @NotNull Continuation<? super Result<GuestEligibilityResponse>> continuation) {
        return i.g(g1.b(), new C01192(str, localDateTime, list, str2, null), continuation);
    }
}
