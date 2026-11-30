package com.disney.wdpro.eservices_ui.commons.data.repository;

import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.data.dto.CheckoutDetails;
import com.disney.wdpro.eservices_ui.commons.data.service.CheckoutApiClient;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.FacilityUtilsKt;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u000fJ(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/repository/CheckoutRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/commons/data/repository/CheckoutRepository;", "checkoutApiClient", "Lcom/disney/wdpro/eservices_ui/commons/data/service/CheckoutApiClient;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/data/service/CheckoutApiClient;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "fetchCheckout", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutDetails;", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "facilityId", "screenTitle", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCheckout", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckoutRepositoryImpl implements CheckoutRepository {
    private static final int STATUS_CODE_NOT_CONTENT = 204;

    @NotNull
    private final CheckoutApiClient checkoutApiClient;

    @NotNull
    private final Executor executor;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.data.repository.CheckoutRepositoryImpl$fetchCheckout$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutDetails;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.data.repository.CheckoutRepositoryImpl$fetchCheckout$2", f = "CheckoutRepositoryImpl.kt", i = {0, 0}, l = {29}, m = "invokeSuspend", n = {"it", "$i$a$-let-CheckoutRepositoryImpl$fetchCheckout$2$checkoutDetails$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends CheckoutDetails>>, Object> {
        final /* synthetic */ String $facilityId;
        final /* synthetic */ String $reservationNumber;
        final /* synthetic */ String $screenTitle;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ CheckoutRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, CheckoutRepositoryImpl checkoutRepositoryImpl, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$reservationNumber = str;
            this.$facilityId = str2;
            this.this$0 = checkoutRepositoryImpl;
            this.$screenTitle = str3;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$reservationNumber, this.$facilityId, this.this$0, this.$screenTitle, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str2 = this.$reservationNumber;
                    if (str2 == null || str2.length() == 0 || (str = this.$facilityId) == null || str.length() == 0) {
                        return new Result.Failure(new IllegalArgumentException("ReservationNumber cannot be null or empty"));
                    }
                    String facilityId = FacilityUtilsKt.getFacilityId(this.$facilityId);
                    if (facilityId != null) {
                        w0<CheckoutDetails> w0VarFetchCheckoutDetailsAsync = this.this$0.checkoutApiClient.fetchCheckoutDetailsAsync(this.$reservationNumber, facilityId, this.$screenTitle);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(facilityId);
                        this.I$0 = 0;
                        this.label = 1;
                        obj = w0VarFetchCheckoutDetailsAsync.await(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    throw new NullPointerException("No valid checkout details were found");
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                CheckoutDetails checkoutDetails = (CheckoutDetails) obj;
                if (checkoutDetails != null) {
                    return new Result.Success(checkoutDetails);
                }
                throw new NullPointerException("No valid checkout details were found");
            } catch (Exception e) {
                e.getLocalizedMessage();
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<? extends CheckoutDetails>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.data.repository.CheckoutRepositoryImpl$updateCheckout$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.data.repository.CheckoutRepositoryImpl$updateCheckout$2", f = "CheckoutRepositoryImpl.kt", i = {0, 0}, l = {47}, m = "invokeSuspend", n = {"it", "$i$a$-let-CheckoutRepositoryImpl$updateCheckout$2$checkoutDetails$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class C00142 extends SuspendLambda implements Function1<Continuation<? super Result<? extends Boolean>>, Object> {
        final /* synthetic */ String $facilityId;
        final /* synthetic */ String $reservationNumber;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ CheckoutRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00142(String str, String str2, CheckoutRepositoryImpl checkoutRepositoryImpl, Continuation<? super C00142> continuation) {
            super(1, continuation);
            this.$reservationNumber = str;
            this.$facilityId = str2;
            this.this$0 = checkoutRepositoryImpl;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C00142(this.$reservationNumber, this.$facilityId, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str2 = this.$reservationNumber;
                    if (str2 == null || str2.length() == 0 || (str = this.$facilityId) == null || str.length() == 0) {
                        return new Result.Failure(new IllegalArgumentException("ReservationNumber cannot be null or empty"));
                    }
                    String facilityId = FacilityUtilsKt.getFacilityId(this.$facilityId);
                    if (facilityId == null) {
                        throw new NullPointerException("No checkout update were successful");
                    }
                    w0<Integer> w0VarUpdateCheckoutAsync = this.this$0.checkoutApiClient.updateCheckoutAsync(this.$reservationNumber, facilityId);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(facilityId);
                    this.I$0 = 0;
                    this.label = 1;
                    obj = w0VarUpdateCheckoutAsync.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new Result.Success(Boxing.boxBoolean(((Number) obj).intValue() == CheckoutRepositoryImpl.STATUS_CODE_NOT_CONTENT));
            } catch (Exception e) {
                e.getLocalizedMessage();
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<Boolean>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public CheckoutRepositoryImpl(@NotNull CheckoutApiClient checkoutApiClient, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(checkoutApiClient, "checkoutApiClient");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.checkoutApiClient = checkoutApiClient;
        this.executor = executor;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.data.repository.CheckoutRepository
    @Nullable
    public Object fetchCheckout(@Nullable String str, @Nullable String str2, @NotNull String str3, @NotNull Continuation<? super Result<? extends CheckoutDetails>> continuation) {
        return this.executor.launchInNetWorkThread(new AnonymousClass2(str, str2, this, str3, null), continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.commons.data.repository.CheckoutRepository
    @Nullable
    public Object updateCheckout(@Nullable String str, @Nullable String str2, @NotNull Continuation<? super Result<Boolean>> continuation) {
        return this.executor.launchInNetWorkThread(new C00142(str, str2, this, null), continuation);
    }
}
