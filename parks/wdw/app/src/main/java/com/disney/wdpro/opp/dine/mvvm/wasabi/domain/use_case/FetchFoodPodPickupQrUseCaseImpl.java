package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.model.PickupTokenMaterialResponse;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.mapper.PickupMaterialErrorMapper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.FoodPodPickupMaterialResult;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.FoodPodPickupQrData;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.PickupMaterialError;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.WasabiDateUtilsKt;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.repository.FoodPodPickupQrRepository;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096B¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\rJ\"\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u0016H\u0002J \u0010\u0017\u001a\u00020\u00182\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u0016H\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/FetchFoodPodPickupQrUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/FetchFoodPodPickupQrUseCase;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/repository/FoodPodPickupQrRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/repository/FoodPodPickupQrRepository;)V", "invoke", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupQrData;", WasabiAnalyticsHelper.KEY_ORDER_ID, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "locationId", "invoke-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "issuePickupMaterial", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupMaterialResult;", "mapOppResponseFailure", "response", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/PickupTokenMaterialResponse;", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "resolveHttpStatusCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "parseSuccessBody", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/FoodPodPickupMaterialResult$Success;", "body", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFetchFoodPodPickupQrUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FetchFoodPodPickupQrUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/FetchFoodPodPickupQrUseCaseImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
public final class FetchFoodPodPickupQrUseCaseImpl implements FetchFoodPodPickupQrUseCase {
    public static final int DEFAULT_REFRESH_SECONDS = 60;
    public static final int ERROR_RETRY_SECONDS = 30;
    public static final int MAX_TTL_SECONDS = 30;
    public static final int MIN_TTL_SECONDS = 15;

    @NotNull
    private final FoodPodPickupQrRepository repository;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0015\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/FetchFoodPodPickupQrUseCaseImpl$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "MIN_TTL_SECONDS", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "MAX_TTL_SECONDS", "ERROR_RETRY_SECONDS", "DEFAULT_REFRESH_SECONDS", "clampTtlSeconds", "ttl", "ttlSecondsUntilExpiry", "exp", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(Ljava/lang/Long;)I", "refreshIntervalSeconds", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int clampTtlSeconds(int ttl) {
            if (ttl <= 0) {
                return 0;
            }
            if (ttl < 15) {
                return 15;
            }
            if (ttl > 30) {
                return 30;
            }
            return ttl;
        }

        public final int refreshIntervalSeconds(@Nullable Long exp) {
            int iTtlSecondsUntilExpiry = ttlSecondsUntilExpiry(exp);
            if (iTtlSecondsUntilExpiry > 0) {
                return iTtlSecondsUntilExpiry;
            }
            return 60;
        }

        public final int ttlSecondsUntilExpiry(@Nullable Long exp) {
            if (exp == null || exp.longValue() <= 0) {
                return 0;
            }
            long jLongValue = exp.longValue() - (System.currentTimeMillis() / 1000);
            if (jLongValue <= 0) {
                return 0;
            }
            return clampTtlSeconds((int) RangesKt.coerceAtMost(jLongValue, 2147483647L));
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCaseImpl$issuePickupMaterial$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCaseImpl", f = "FetchFoodPodPickupQrUseCaseImpl.kt", i = {0, 0}, l = {38}, m = "issuePickupMaterial", n = {WasabiAnalyticsHelper.KEY_ORDER_ID, "locationId"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return FetchFoodPodPickupQrUseCaseImpl.this.issuePickupMaterial(null, null, this);
        }
    }

    @Inject
    public FetchFoodPodPickupQrUseCaseImpl(@NotNull FoodPodPickupQrRepository foodPodPickupQrRepository) {
        Intrinsics.checkNotNullParameter(foodPodPickupQrRepository, "repository");
        this.repository = foodPodPickupQrRepository;
    }

    private final FoodPodPickupMaterialResult mapOppResponseFailure(OppResponse<PickupTokenMaterialResponse> response, Exception cause) {
        PickupMaterialError pickupMaterialErrorFromServiceFailure;
        if ((!(cause instanceof IOException) || (cause instanceof i0)) && (pickupMaterialErrorFromServiceFailure = PickupMaterialErrorMapper.INSTANCE.fromServiceFailure(resolveHttpStatusCode(response, cause), cause)) != null) {
            return new FoodPodPickupMaterialResult.Failure(pickupMaterialErrorFromServiceFailure);
        }
        return new FoodPodPickupMaterialResult.TransportFailure(cause);
    }

    private final FoodPodPickupMaterialResult.Success parseSuccessBody(PickupTokenMaterialResponse body) {
        String token = body.getToken();
        if (token != null) {
            if (StringsKt.isBlank(token)) {
                token = null;
            }
            if (token != null) {
                int iRefreshIntervalSeconds = INSTANCE.refreshIntervalSeconds(body.getExp());
                String shortOrderId = body.getShortOrderId();
                Long exp = body.getExp();
                return new FoodPodPickupMaterialResult.Success(new FoodPodPickupQrData(token, iRefreshIntervalSeconds, shortOrderId, exp != null ? WasabiDateUtilsKt.toIso8601(exp.longValue()) : null));
            }
        }
        return null;
    }

    private final int resolveHttpStatusCode(OppResponse<?> response, Exception cause) {
        if (response.getHttpStatusCode() != 0) {
            return response.getHttpStatusCode();
        }
        if (cause instanceof i0) {
            return ((i0) cause).getStatusCode();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCase
    @Nullable
    /* JADX INFO: renamed from: invoke-0E7RQCE */
    public Object mo347invoke0E7RQCE(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<FoodPodPickupQrData>> continuation) {
        FetchFoodPodPickupQrUseCaseImpl$invoke$1 fetchFoodPodPickupQrUseCaseImpl$invoke$1;
        if (continuation instanceof FetchFoodPodPickupQrUseCaseImpl$invoke$1) {
            fetchFoodPodPickupQrUseCaseImpl$invoke$1 = (FetchFoodPodPickupQrUseCaseImpl$invoke$1) continuation;
            int i = fetchFoodPodPickupQrUseCaseImpl$invoke$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fetchFoodPodPickupQrUseCaseImpl$invoke$1.label = i - Integer.MIN_VALUE;
            } else {
                fetchFoodPodPickupQrUseCaseImpl$invoke$1 = new FetchFoodPodPickupQrUseCaseImpl$invoke$1(this, continuation);
            }
        } else {
            fetchFoodPodPickupQrUseCaseImpl$invoke$1 = new FetchFoodPodPickupQrUseCaseImpl$invoke$1(this, continuation);
        }
        Object objIssuePickupMaterial = fetchFoodPodPickupQrUseCaseImpl$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fetchFoodPodPickupQrUseCaseImpl$invoke$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIssuePickupMaterial);
            fetchFoodPodPickupQrUseCaseImpl$invoke$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            fetchFoodPodPickupQrUseCaseImpl$invoke$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            fetchFoodPodPickupQrUseCaseImpl$invoke$1.label = 1;
            objIssuePickupMaterial = issuePickupMaterial(str, str2, fetchFoodPodPickupQrUseCaseImpl$invoke$1);
            if (objIssuePickupMaterial == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objIssuePickupMaterial);
        }
        FoodPodPickupMaterialResult foodPodPickupMaterialResult = (FoodPodPickupMaterialResult) objIssuePickupMaterial;
        if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Success) {
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(((FoodPodPickupMaterialResult.Success) foodPodPickupMaterialResult).getData());
        }
        if (foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.Failure) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(new FoodPodPickupMaterialException(((FoodPodPickupMaterialResult.Failure) foodPodPickupMaterialResult).getError())));
        }
        if (!(foodPodPickupMaterialResult instanceof FoodPodPickupMaterialResult.TransportFailure)) {
            throw new NoWhenBranchMatchedException();
        }
        Result.Companion companion3 = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(((FoodPodPickupMaterialResult.TransportFailure) foodPodPickupMaterialResult).getCause()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCase
    @Nullable
    public Object issuePickupMaterial(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super FoodPodPickupMaterialResult> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objIssuePickupMaterial = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIssuePickupMaterial);
            if (StringsKt.isBlank(str) || StringsKt.isBlank(str2)) {
                return new FoodPodPickupMaterialResult.Failure(PickupMaterialError.OTHER);
            }
            FoodPodPickupQrRepository foodPodPickupQrRepository = this.repository;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.label = 1;
            objIssuePickupMaterial = foodPodPickupQrRepository.issuePickupMaterial(str, str2, anonymousClass1);
            if (objIssuePickupMaterial == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objIssuePickupMaterial);
        }
        OppResponse<PickupTokenMaterialResponse> oppResponse = (OppResponse) objIssuePickupMaterial;
        IOException error = oppResponse.getError();
        if (error != null) {
            return mapOppResponseFailure(oppResponse, error);
        }
        Exception failureException = oppResponse.getFailureException();
        if (failureException != null) {
            return mapOppResponseFailure(oppResponse, failureException);
        }
        PickupTokenMaterialResponse payload = oppResponse.getPayload();
        if (payload != null) {
            FoodPodPickupMaterialResult.Success successBody = parseSuccessBody(payload);
            return successBody != null ? successBody : new FoodPodPickupMaterialResult.Failure(PickupMaterialError.OTHER);
        }
        PickupMaterialError pickupMaterialErrorFromServiceFailure = PickupMaterialErrorMapper.INSTANCE.fromServiceFailure(oppResponse.getHttpStatusCode(), null);
        if (pickupMaterialErrorFromServiceFailure == null) {
            pickupMaterialErrorFromServiceFailure = PickupMaterialError.OTHER;
        }
        return new FoodPodPickupMaterialResult.Failure(pickupMaterialErrorFromServiceFailure);
    }
}
