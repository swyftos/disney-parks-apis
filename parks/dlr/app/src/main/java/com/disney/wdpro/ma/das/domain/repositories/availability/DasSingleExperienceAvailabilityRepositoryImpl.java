package com.disney.wdpro.ma.das.domain.repositories.availability;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasExperienceAvailabilityResponse;
import com.disney.wdpro.ma.das.domain.repositories.availability.mapper.SingleExperienceAvailabilityResponseForGuestsMapper;
import com.disney.wdpro.ma.das.domain.repositories.availability.mapper.SingleExperienceAvailabilityResponseMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ.\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0011J<\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015H\u0096@¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/availability/DasSingleExperienceAvailabilityRepositoryImpl;", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/DasSingleExperienceAvailabilityRepository;", "apiClient", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "responseMapper", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/mapper/SingleExperienceAvailabilityResponseMapper;", "responseForGuestsMapper", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/mapper/SingleExperienceAvailabilityResponseForGuestsMapper;", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;Lcom/disney/wdpro/ma/das/domain/repositories/availability/mapper/SingleExperienceAvailabilityResponseMapper;Lcom/disney/wdpro/ma/das/domain/repositories/availability/mapper/SingleExperienceAvailabilityResponseForGuestsMapper;)V", "getSingleExperienceAvailability", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/domain/model/DasExperienceAvailabilityResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "parkId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "experienceId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSingleExperienceAvailabilityForGuests", "primaryGuestId", "guestIds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasSingleExperienceAvailabilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasSingleExperienceAvailabilityRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/availability/DasSingleExperienceAvailabilityRepositoryImpl\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,89:1\n138#2,4:90\n138#2,4:94\n*S KotlinDebug\n*F\n+ 1 DasSingleExperienceAvailabilityRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/availability/DasSingleExperienceAvailabilityRepositoryImpl\n*L\n42#1:90,4\n57#1:94,4\n*E\n"})
public final class DasSingleExperienceAvailabilityRepositoryImpl implements DasSingleExperienceAvailabilityRepository {

    @NotNull
    private final DasVasApiClient apiClient;

    @NotNull
    private final SingleExperienceAvailabilityResponseForGuestsMapper responseForGuestsMapper;

    @NotNull
    private final SingleExperienceAvailabilityResponseMapper responseMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.availability.DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailability$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.availability.DasSingleExperienceAvailabilityRepositoryImpl", f = "DasSingleExperienceAvailabilityRepository.kt", i = {0, 0, 0, 0, 0}, l = {43}, m = "getSingleExperienceAvailability", n = {"parkId", "experienceId", "$this$runCatching$iv", "$i$f$runCatching", "$i$a$-runCatching-DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailability$2"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DasSingleExperienceAvailabilityRepositoryImpl.this.getSingleExperienceAvailability(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.availability.DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailabilityForGuests$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.availability.DasSingleExperienceAvailabilityRepositoryImpl", f = "DasSingleExperienceAvailabilityRepository.kt", i = {0, 0, 0, 0, 0, 0}, l = {58}, m = "getSingleExperienceAvailabilityForGuests", n = {"experienceId", "primaryGuestId", "guestIds", "$this$runCatching$iv", "$i$f$runCatching", "$i$a$-runCatching-DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailabilityForGuests$2"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1"}, v = 1)
    static final class C00551 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00551(Continuation<? super C00551> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DasSingleExperienceAvailabilityRepositoryImpl.this.getSingleExperienceAvailabilityForGuests(null, null, null, this);
        }
    }

    @Inject
    public DasSingleExperienceAvailabilityRepositoryImpl(@NotNull DasVasApiClient dasVasApiClient, @NotNull SingleExperienceAvailabilityResponseMapper singleExperienceAvailabilityResponseMapper, @NotNull SingleExperienceAvailabilityResponseForGuestsMapper singleExperienceAvailabilityResponseForGuestsMapper) {
        Intrinsics.checkNotNullParameter(dasVasApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(singleExperienceAvailabilityResponseMapper, "responseMapper");
        Intrinsics.checkNotNullParameter(singleExperienceAvailabilityResponseForGuestsMapper, "responseForGuestsMapper");
        this.apiClient = dasVasApiClient;
        this.responseMapper = singleExperienceAvailabilityResponseMapper;
        this.responseForGuestsMapper = singleExperienceAvailabilityResponseForGuestsMapper;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.das.domain.repositories.availability.DasSingleExperienceAvailabilityRepository
    @Nullable
    public Object getSingleExperienceAvailability(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<DasExperienceAvailabilityResponse>> continuation) {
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
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 l0VarB = g1.b();
                DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailability$2$1 dasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailability$2$1 = new DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailability$2$1(this, str, str2, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(this);
                anonymousClass1.I$0 = 0;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                objG = i.g(l0VarB, dasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailability$2$1, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return new Result.Success((DasExperienceAvailabilityResponse) objG);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.das.domain.repositories.availability.DasSingleExperienceAvailabilityRepository
    @Nullable
    public Object getSingleExperienceAvailabilityForGuests(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull Continuation<? super Result<DasExperienceAvailabilityResponse>> continuation) {
        C00551 c00551;
        if (continuation instanceof C00551) {
            c00551 = (C00551) continuation;
            int i = c00551.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00551.label = i - Integer.MIN_VALUE;
            } else {
                c00551 = new C00551(continuation);
            }
        } else {
            c00551 = new C00551(continuation);
        }
        Object objG = c00551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00551.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                l0 l0VarB = g1.b();
                DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailabilityForGuests$2$1 dasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailabilityForGuests$2$1 = new DasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailabilityForGuests$2$1(this, str, str2, list, null);
                c00551.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c00551.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                c00551.L$2 = SpillingKt.nullOutSpilledVariable(list);
                c00551.L$3 = SpillingKt.nullOutSpilledVariable(this);
                c00551.I$0 = 0;
                c00551.I$1 = 0;
                c00551.label = 1;
                objG = i.g(l0VarB, dasSingleExperienceAvailabilityRepositoryImpl$getSingleExperienceAvailabilityForGuests$2$1, c00551);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return new Result.Success((DasExperienceAvailabilityResponse) objG);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
