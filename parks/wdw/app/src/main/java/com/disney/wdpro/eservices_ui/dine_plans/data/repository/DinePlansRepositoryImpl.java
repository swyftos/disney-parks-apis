package com.disney.wdpro.eservices_ui.dine_plans.data.repository;

import android.text.TextUtils;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansDetails;
import com.disney.wdpro.eservices_ui.dine_plans.data.service.DinePlansApiClient;
import com.disney.wdpro.eservices_ui.dine_plans.utils.DiningAnalyticsUtils;
import com.disney.wdpro.eservices_ui.dine_plans.utils.EmptyDinePlansException;
import com.disney.wdpro.service.model.resort.OlciEligibility;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/data/repository/DinePlansRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/repository/DinePlansRepository;", "reservationRetriever", "Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;", "dinePlansApiClient", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/service/DinePlansApiClient;", "analyticsUtils", "Lcom/disney/wdpro/eservices_ui/dine_plans/utils/DiningAnalyticsUtils;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;Lcom/disney/wdpro/eservices_ui/dine_plans/data/service/DinePlansApiClient;Lcom/disney/wdpro/eservices_ui/dine_plans/utils/DiningAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "fetchDinePlans", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;", "reservationNumber", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dinePlansAvailable", "", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "Companion", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlansRepositoryImpl implements DinePlansRepository {

    @NotNull
    private static final String BOOKED_STATUS = "Booked";

    @NotNull
    private static final String CHECKED_IN_STATUS = "Checked In";

    @NotNull
    private static final String NOT_APPLICABLE = "Not Applicable";

    @NotNull
    private static final String PAST_VISIT_STATUS = "Past Visit";

    @NotNull
    private final DiningAnalyticsUtils analyticsUtils;

    @NotNull
    private final DinePlansApiClient dinePlansApiClient;

    @NotNull
    private final Executor executor;

    @NotNull
    private final ReservationRetriever reservationRetriever;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.dine_plans.data.repository.DinePlansRepositoryImpl$fetchDinePlans$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.dine_plans.data.repository.DinePlansRepositoryImpl$fetchDinePlans$2", f = "DinePlansRepositoryImpl.kt", i = {0}, l = {39}, m = "invokeSuspend", n = {"resortItem"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends DinePlansDetails>>, Object> {
        final /* synthetic */ String $reservationNumber;
        Object L$0;
        int label;
        final /* synthetic */ DinePlansRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, DinePlansRepositoryImpl dinePlansRepositoryImpl, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$reservationNumber = str;
            this.this$0 = dinePlansRepositoryImpl;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$reservationNumber, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            ResortItem resortItem;
            ResortItem resortItem2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (TextUtils.isEmpty(this.$reservationNumber)) {
                        return new Result.Failure(new IllegalArgumentException("ReservationNumber cannot be null or empty"));
                    }
                    DisneyResortItem disneyResortItemFetchResortItemFromItinerary$default = ReservationRetriever.fetchResortItemFromItinerary$default(this.this$0.reservationRetriever, this.$reservationNumber, 0, 2, (Object) null);
                    if (disneyResortItemFetchResortItemFromItinerary$default == null || (resortItem = disneyResortItemFetchResortItemFromItinerary$default.getResortItem()) == null) {
                        throw new NullPointerException("ResortItem is null so no valid reservation was found");
                    }
                    if (!this.this$0.dinePlansAvailable(resortItem)) {
                        throw new EmptyDinePlansException();
                    }
                    w0<DinePlansDetails> w0VarFetchDinePlansDetails = this.this$0.dinePlansApiClient.fetchDinePlansDetails(resortItem.getTravelPlanId());
                    this.L$0 = resortItem;
                    this.label = 1;
                    Object objAwait = w0VarFetchDinePlansDetails.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    resortItem2 = resortItem;
                    obj = objAwait;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    resortItem2 = (ResortItem) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.analyticsUtils.trackDiningPlanDetailFragment(resortItem2, this.this$0.getClass().getSimpleName());
                return new Result.Success((DinePlansDetails) obj);
            } catch (Exception e) {
                e.getLocalizedMessage();
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<? extends DinePlansDetails>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DinePlansRepositoryImpl(@NotNull ReservationRetriever reservationRetriever, @NotNull DinePlansApiClient dinePlansApiClient, @NotNull DiningAnalyticsUtils diningAnalyticsUtils, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(reservationRetriever, "reservationRetriever");
        Intrinsics.checkNotNullParameter(dinePlansApiClient, "dinePlansApiClient");
        Intrinsics.checkNotNullParameter(diningAnalyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.reservationRetriever = reservationRetriever;
        this.dinePlansApiClient = dinePlansApiClient;
        this.analyticsUtils = diningAnalyticsUtils;
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x0028 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x002f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0038 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047 A[RETURN] */
    public final boolean dinePlansAvailable(ResortItem resortItem) throws IOException {
        String status;
        OlciEligibility olciEligibility;
        if (StringsKt.equals(NOT_APPLICABLE, (resortItem == null || (olciEligibility = resortItem.getOlciEligibility()) == null) ? null : olciEligibility.getStatus(), true)) {
            if (!StringsKt.equals(BOOKED_STATUS, resortItem != null ? resortItem.getStatus() : null, true)) {
                if (resortItem != null) {
                    status = resortItem.getStatus();
                } else {
                    status = null;
                }
                if (!StringsKt.equals(CHECKED_IN_STATUS, status, true)) {
                    if (StringsKt.equals(PAST_VISIT_STATUS, resortItem != null ? resortItem.getStatus() : null, true)) {
                        return false;
                    }
                }
            }
        } else {
            if (resortItem != null) {
                status = resortItem.getStatus();
            } else {
                status = null;
            }
            if (!StringsKt.equals(CHECKED_IN_STATUS, status, true)) {
                if (StringsKt.equals(PAST_VISIT_STATUS, resortItem != null ? resortItem.getStatus() : null, true)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.eservices_ui.dine_plans.data.repository.DinePlansRepository
    @Nullable
    public Object fetchDinePlans(@Nullable String str, @NotNull Continuation<? super Result<? extends DinePlansDetails>> continuation) {
        return this.executor.launchInNetWorkThread(new AnonymousClass2(str, this, null), continuation);
    }
}
