package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ThawArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000bH\u0086B¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/ThawRecommendedOfferUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "arrivalWindowRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;)V", "thawedRequestId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/ThawRecommendedOfferUseCase$ThawRecommendedOfferResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ThawRecommendedOfferResponse", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ThawRecommendedOfferUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderArrivalWindowsRepository arrivalWindowRepository;

    @NotNull
    private final MobileOrderArrivalWindowErrorRepository repository;

    @Nullable
    private String thawedRequestId;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/ThawRecommendedOfferUseCase$ThawRecommendedOfferResponse;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "success", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ThawArrivalWindowResponseModel;", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ThawArrivalWindowResponseModel;Ljava/lang/Exception;)V", "getSuccess", "()Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ThawArrivalWindowResponseModel;", "getError", "()Ljava/lang/Exception;", "component1", "component2", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ThawRecommendedOfferResponse {
        public static final int $stable = 8;

        @Nullable
        private final Exception error;

        @Nullable
        private final ThawArrivalWindowResponseModel success;

        public ThawRecommendedOfferResponse(@Nullable ThawArrivalWindowResponseModel thawArrivalWindowResponseModel, @Nullable Exception exc) {
            this.success = thawArrivalWindowResponseModel;
            this.error = exc;
        }

        public static /* synthetic */ ThawRecommendedOfferResponse copy$default(ThawRecommendedOfferResponse thawRecommendedOfferResponse, ThawArrivalWindowResponseModel thawArrivalWindowResponseModel, Exception exc, int i, Object obj) {
            if ((i & 1) != 0) {
                thawArrivalWindowResponseModel = thawRecommendedOfferResponse.success;
            }
            if ((i & 2) != 0) {
                exc = thawRecommendedOfferResponse.error;
            }
            return thawRecommendedOfferResponse.copy(thawArrivalWindowResponseModel, exc);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ThawArrivalWindowResponseModel getSuccess() {
            return this.success;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Exception getError() {
            return this.error;
        }

        @NotNull
        public final ThawRecommendedOfferResponse copy(@Nullable ThawArrivalWindowResponseModel success, @Nullable Exception error) {
            return new ThawRecommendedOfferResponse(success, error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ThawRecommendedOfferResponse)) {
                return false;
            }
            ThawRecommendedOfferResponse thawRecommendedOfferResponse = (ThawRecommendedOfferResponse) other;
            return Intrinsics.areEqual(this.success, thawRecommendedOfferResponse.success) && Intrinsics.areEqual(this.error, thawRecommendedOfferResponse.error);
        }

        @Nullable
        public final Exception getError() {
            return this.error;
        }

        @Nullable
        public final ThawArrivalWindowResponseModel getSuccess() {
            return this.success;
        }

        public int hashCode() {
            ThawArrivalWindowResponseModel thawArrivalWindowResponseModel = this.success;
            int iHashCode = (thawArrivalWindowResponseModel == null ? 0 : thawArrivalWindowResponseModel.hashCode()) * 31;
            Exception exc = this.error;
            return iHashCode + (exc != null ? exc.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ThawRecommendedOfferResponse(success=" + this.success + ", error=" + this.error + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.ThawRecommendedOfferUseCase$invoke$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.ThawRecommendedOfferUseCase", f = "ThawRecommendedOfferUseCase.kt", i = {0}, l = {31}, m = "invoke", n = {"requestId"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ThawRecommendedOfferUseCase.this.invoke(this);
        }
    }

    @Inject
    public ThawRecommendedOfferUseCase(@NotNull MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, @NotNull MobileOrderArrivalWindowErrorRepository mobileOrderArrivalWindowErrorRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowsRepository, "arrivalWindowRepository");
        Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowErrorRepository, "repository");
        this.arrivalWindowRepository = mobileOrderArrivalWindowsRepository;
        this.repository = mobileOrderArrivalWindowErrorRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object invoke(@NotNull Continuation<? super ThawRecommendedOfferResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        String str;
        IOException e;
        Pair pair;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                ArrivalWindowErrorModel recommendedArrivalWindowModel = this.repository.getRecommendedArrivalWindowModel();
                String requestId = recommendedArrivalWindowModel != null ? recommendedArrivalWindowModel.getRequestId() : null;
                if (Intrinsics.areEqual(this.thawedRequestId, requestId)) {
                    throw new IOException("RequestId " + requestId + " already thawed");
                }
                if (requestId == null || StringsKt.isBlank(requestId)) {
                    throw new IOException("RequestId must not be null or empty");
                }
                MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository = this.arrivalWindowRepository;
                anonymousClass1.L$0 = requestId;
                anonymousClass1.label = 1;
                Object objThawArrivalWindow = mobileOrderArrivalWindowsRepository.thawArrivalWindow(requestId, anonymousClass1);
                if (objThawArrivalWindow == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = requestId;
                obj = objThawArrivalWindow;
            } catch (IOException e2) {
                str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                e = e2;
                pair = new Pair((Object) null, e);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (IOException e3) {
                e = e3;
                pair = new Pair((Object) null, e);
            }
        }
        pair = new Pair(obj, (Object) null);
        ThawArrivalWindowResponseModel thawArrivalWindowResponseModel = (ThawArrivalWindowResponseModel) pair.component1();
        IOException iOException = (IOException) pair.component2();
        if (thawArrivalWindowResponseModel != null) {
            this.thawedRequestId = str;
        }
        return new ThawRecommendedOfferResponse(thawArrivalWindowResponseModel, iOException);
    }
}
