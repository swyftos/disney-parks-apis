package com.disney.wdpro.ma.das.domain.repositories.review_confirm;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma.support.core.result.Result;
import java.time.LocalDateTime;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JT\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/review_confirm/CreateDASBookingRepositoryImpl;", "Lcom/disney/wdpro/ma/das/domain/repositories/review_confirm/CreateDASBookingRepository;", "apiClient", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;)V", "createDasBooking", "Lcom/disney/wdpro/ma/support/core/result/Result;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "bookingGuestId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "primaryGuestId", "guestIds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "experienceId", "startTime", "Ljava/time/LocalDateTime;", "endTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreateDASBookingRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateDASBookingRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/review_confirm/CreateDASBookingRepositoryImpl\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,64:1\n138#2,4:65\n*S KotlinDebug\n*F\n+ 1 CreateDASBookingRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/review_confirm/CreateDASBookingRepositoryImpl\n*L\n40#1:65,4\n*E\n"})
public final class CreateDASBookingRepositoryImpl implements CreateDASBookingRepository {

    @NotNull
    private final DasVasApiClient apiClient;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.review_confirm.CreateDASBookingRepositoryImpl$createDasBooking$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.review_confirm.CreateDASBookingRepositoryImpl", f = "CreateDASBookingRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {41}, m = "createDasBooking", n = {"bookingGuestId", "primaryGuestId", "guestIds", "experienceId", "startTime", "endTime", "$this$runCatching$iv", "$i$f$runCatching", "$i$a$-runCatching-CreateDASBookingRepositoryImpl$createDasBooking$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CreateDASBookingRepositoryImpl.this.createDasBooking(null, null, null, null, null, null, this);
        }
    }

    @Inject
    public CreateDASBookingRepositoryImpl(@NotNull DasVasApiClient dasVasApiClient) {
        Intrinsics.checkNotNullParameter(dasVasApiClient, "apiClient");
        this.apiClient = dasVasApiClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.disney.wdpro.ma.das.domain.repositories.review_confirm.CreateDASBookingRepository
    @Nullable
    public Object createDasBooking(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull String str3, @NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2, @NotNull Continuation<? super Result<Unit>> continuation) {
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarB = g1.b();
                CreateDASBookingRepositoryImpl$createDasBooking$2$1 createDASBookingRepositoryImpl$createDasBooking$2$1 = new CreateDASBookingRepositoryImpl$createDasBooking$2$1(this, list, str, str2, str3, localDateTime, localDateTime2, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str3);
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(localDateTime);
                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(localDateTime2);
                anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(this);
                anonymousClass1.I$0 = 0;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                if (i.g(l0VarB, createDASBookingRepositoryImpl$createDasBooking$2$1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
