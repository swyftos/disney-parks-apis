package com.disney.wdpro.ma.orion.domain.repositories.plans;

import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.general.GetPlansV2Payload;
import com.disney.wdpro.ma.orion.services.ea.models.response.Plan;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J@\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepository;", "apiClient", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;)V", "getPlans", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlan;", "userId", "", EADetailsManagerImpl.GUEST_IDS, "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "(Ljava/lang/String;Ljava/util/List;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPlanRepositoryImpl implements OrionPlanRepository {

    @NotNull
    private final OrionVASEaApiClient apiClient;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepositoryImpl$getPlans$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlan;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepositoryImpl$getPlans$2", f = "OrionPlanRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionPlanRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPlanRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepositoryImpl$getPlans$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n92#2,2:87\n94#2:93\n1563#3:89\n1634#3,3:90\n*S KotlinDebug\n*F\n+ 1 OrionPlanRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/plans/OrionPlanRepositoryImpl$getPlans$2\n*L\n61#1:87,2\n61#1:93\n62#1:89\n62#1:90,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends List<? extends OrionPlan>>>, Object> {
        final /* synthetic */ LocalDateTime $endDateTime;
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ LocalDateTime $startDateTime;
        final /* synthetic */ String $userId;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepositoryImpl$getPlans$2$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Plan.Type.values().length];
                try {
                    iArr[Plan.Type.DINE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Plan.Type.ACTIVITY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Plan.Type.NON_BOOKABLE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Plan.Type.GUEST_NOTE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Plan.Type.INDIVIDUAL.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Plan.Type.FLEX.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Plan.Type.VQ.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Plan.Type.MOBILE_ORDER.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[Plan.Type.OTHER.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, List<String> list, LocalDateTime localDateTime, LocalDateTime localDateTime2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$guestIds = list;
            this.$startDateTime = localDateTime;
            this.$endDateTime = localDateTime2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPlanRepositoryImpl.this.new AnonymousClass2(this.$userId, this.$guestIds, this.$startDateTime, this.$endDateTime, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Collection collectionEmptyList;
            OrionPlanType orionPlanType;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Success result = com.disney.wdpro.ma.support.core.result.ResultKt.toResult(OrionPlanRepositoryImpl.this.apiClient.generalResource().getPlansV2(new GetPlansV2Payload(new GetPlansV2Payload.PathParameters(this.$userId, this.$guestIds), new GetPlansV2Payload.QueryParameters(this.$startDateTime, this.$endDateTime))));
                if (!(result instanceof Result.Success)) {
                    if (result instanceof Result.Failure) {
                        return new Result.Failure(((Result.Failure) result).getException());
                    }
                    throw new NoWhenBranchMatchedException();
                }
                List plans = ((PlanResponse) result.getData()).getPlans();
                if (plans != null) {
                    List<Plan> list = plans;
                    collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (Plan plan : list) {
                        Plan.Type type = plan.getType();
                        switch (type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                            case 1:
                                orionPlanType = OrionPlanType.DINE;
                                break;
                            case 2:
                                orionPlanType = OrionPlanType.ACTIVITY;
                                break;
                            case 3:
                                orionPlanType = OrionPlanType.NON_BOOKABLE;
                                break;
                            case 4:
                                orionPlanType = OrionPlanType.GUEST_NOTE;
                                break;
                            case 5:
                                orionPlanType = OrionPlanType.INDIVIDUAL;
                                break;
                            case 6:
                                orionPlanType = OrionPlanType.FLEX;
                                break;
                            case 7:
                                orionPlanType = OrionPlanType.VQ;
                                break;
                            case 8:
                                orionPlanType = OrionPlanType.MOBILE_ORDER;
                                break;
                            case 9:
                                orionPlanType = OrionPlanType.OTHER;
                                break;
                            default:
                                orionPlanType = OrionPlanType.UNKNOWN;
                                break;
                        }
                        collectionEmptyList.add(new OrionPlan(plan.getFacilityId(), orionPlanType, plan.getStartDateTime(), plan.getEndDateTime()));
                    }
                } else {
                    collectionEmptyList = CollectionsKt.emptyList();
                }
                return new Result.Success(collectionEmptyList);
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends List<OrionPlan>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionPlanRepositoryImpl(@NotNull OrionVASEaApiClient orionVASEaApiClient) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "apiClient");
        this.apiClient = orionVASEaApiClient;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.plans.OrionPlanRepository
    @Nullable
    public Object getPlans(@NotNull String str, @NotNull List<String> list, @NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2, @NotNull Continuation<? super Result<? extends List<OrionPlan>>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, list, localDateTime, localDateTime2, null), continuation);
    }
}
