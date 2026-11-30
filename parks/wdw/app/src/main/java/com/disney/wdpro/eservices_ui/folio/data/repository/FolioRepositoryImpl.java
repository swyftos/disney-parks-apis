package com.disney.wdpro.eservices_ui.folio.data.repository;

import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.folio.data.dto.FolioDetails;
import com.disney.wdpro.eservices_ui.folio.data.dto.FolioDetailsData;
import com.disney.wdpro.eservices_ui.folio.data.service.FolioApiClient;
import com.disney.wdpro.eservices_ui.folio.utils.FolioAnalyticsUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/data/repository/FolioRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/folio/data/repository/FolioRepository;", "reservationRetriever", "Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;", "folioApiClient", "Lcom/disney/wdpro/eservices_ui/folio/data/service/FolioApiClient;", "analyticsUtils", "Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAnalyticsUtils;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;Lcom/disney/wdpro/eservices_ui/folio/data/service/FolioApiClient;Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "fetchFolio", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetailsData;", "reservationNumber", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FolioRepositoryImpl implements FolioRepository {

    @NotNull
    private final FolioAnalyticsUtils analyticsUtils;

    @NotNull
    private final Executor executor;

    @NotNull
    private final FolioApiClient folioApiClient;

    @NotNull
    private final ReservationRetriever reservationRetriever;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.folio.data.repository.FolioRepositoryImpl$fetchFolio$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetailsData;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.folio.data.repository.FolioRepositoryImpl$fetchFolio$2", f = "FolioRepositoryImpl.kt", i = {0, 0, 0}, l = {32}, m = "invokeSuspend", n = {"resortItem", "it", "$i$a$-let-FolioRepositoryImpl$fetchFolio$2$folioDetails$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends FolioDetailsData>>, Object> {
        final /* synthetic */ String $reservationNumber;
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ FolioRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, FolioRepositoryImpl folioRepositoryImpl, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$reservationNumber = str;
            this.this$0 = folioRepositoryImpl;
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
                    String str = this.$reservationNumber;
                    if (str == null || str.length() == 0) {
                        return new Result.Failure(new IllegalArgumentException("ReservationNumber cannot be null or empty"));
                    }
                    DisneyResortItem disneyResortItemFetchResortItemFromItinerary$default = ReservationRetriever.fetchResortItemFromItinerary$default(this.this$0.reservationRetriever, this.$reservationNumber, 0, 2, (Object) null);
                    if (disneyResortItemFetchResortItemFromItinerary$default == null || (resortItem = disneyResortItemFetchResortItemFromItinerary$default.getResortItem()) == null) {
                        throw new NullPointerException("ResortItem is null so no valid reservation was found");
                    }
                    String travelPlanId = resortItem.getTravelPlanId();
                    if (travelPlanId != null) {
                        w0<FolioDetails> w0VarFetchFolioDetails = this.this$0.folioApiClient.fetchFolioDetails(travelPlanId);
                        this.L$0 = resortItem;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(travelPlanId);
                        this.I$0 = 0;
                        this.label = 1;
                        Object objAwait = w0VarFetchFolioDetails.await(this);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        resortItem2 = resortItem;
                        obj = objAwait;
                    }
                    throw new NullPointerException("No valid folio details was found");
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                resortItem2 = (ResortItem) this.L$0;
                ResultKt.throwOnFailure(obj);
                FolioDetails folioDetails = (FolioDetails) obj;
                if (folioDetails != null) {
                    this.this$0.analyticsUtils.trackFolioDetails(resortItem2);
                    return new Result.Success(new FolioDetailsData(folioDetails, resortItem2));
                }
                throw new NullPointerException("No valid folio details was found");
            } catch (Exception e) {
                e.getLocalizedMessage();
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<? extends FolioDetailsData>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public FolioRepositoryImpl(@NotNull ReservationRetriever reservationRetriever, @NotNull FolioApiClient folioApiClient, @NotNull FolioAnalyticsUtils folioAnalyticsUtils, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(reservationRetriever, "reservationRetriever");
        Intrinsics.checkNotNullParameter(folioApiClient, "folioApiClient");
        Intrinsics.checkNotNullParameter(folioAnalyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.reservationRetriever = reservationRetriever;
        this.folioApiClient = folioApiClient;
        this.analyticsUtils = folioAnalyticsUtils;
        this.executor = executor;
    }

    @Override // com.disney.wdpro.eservices_ui.folio.data.repository.FolioRepository
    @Nullable
    public Object fetchFolio(@Nullable String str, @NotNull Continuation<? super Result<? extends FolioDetailsData>> continuation) {
        return this.executor.launchInNetWorkThread(new AnonymousClass2(str, this, null), continuation);
    }
}
