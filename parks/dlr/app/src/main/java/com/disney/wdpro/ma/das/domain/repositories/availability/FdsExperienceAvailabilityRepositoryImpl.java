package com.disney.wdpro.ma.das.domain.repositories.availability;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.model.DasExperienceAvailabilityResponse;
import com.disney.wdpro.ma.das.domain.repositories.availability.mapper.FdsAvailabilityResponseMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma.das.services.di.DasGuestAuth;
import com.disney.wdpro.ma.support.core.result.MAResultExtensions;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ4\u0010\u000b\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r`\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/availability/FdsExperienceAvailabilityRepositoryImpl;", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/FdsExperienceAvailabilityRepository;", "Lcom/disney/wdpro/ma/support/core/result/MAResultExtensions;", "apiClient", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "guestSwidProvider", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "responseMapper", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/mapper/FdsAvailabilityResponseMapper;", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;Lcom/disney/wdpro/ma/das/domain/repositories/availability/mapper/FdsAvailabilityResponseMapper;)V", "getAllAvailability", "Lcom/disney/wdpro/ma/support/core/result/Result;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/model/DasExperienceAvailabilityResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "parkId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFdsExperienceAvailabilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FdsExperienceAvailabilityRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/availability/FdsExperienceAvailabilityRepositoryImpl\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,47:1\n138#2,4:48\n*S KotlinDebug\n*F\n+ 1 FdsExperienceAvailabilityRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/availability/FdsExperienceAvailabilityRepositoryImpl\n*L\n29#1:48,4\n*E\n"})
public final class FdsExperienceAvailabilityRepositoryImpl implements FdsExperienceAvailabilityRepository, MAResultExtensions {

    @NotNull
    private final DasVasApiClient apiClient;

    @NotNull
    private final DisneyMagicAccessAuthProvider guestSwidProvider;

    @NotNull
    private final FdsAvailabilityResponseMapper responseMapper;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.domain.repositories.availability.FdsExperienceAvailabilityRepositoryImpl$getAllAvailability$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.domain.repositories.availability.FdsExperienceAvailabilityRepositoryImpl", f = "FdsExperienceAvailabilityRepository.kt", i = {0, 0, 0, 0}, l = {30}, m = "getAllAvailability", n = {"parkId", "$this$runCatching$iv", "$i$f$runCatching", "$i$a$-runCatching-FdsExperienceAvailabilityRepositoryImpl$getAllAvailability$2"}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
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
            return FdsExperienceAvailabilityRepositoryImpl.this.getAllAvailability(null, this);
        }
    }

    @Inject
    public FdsExperienceAvailabilityRepositoryImpl(@NotNull DasVasApiClient dasVasApiClient, @DasGuestAuth @NotNull DisneyMagicAccessAuthProvider disneyMagicAccessAuthProvider, @NotNull FdsAvailabilityResponseMapper fdsAvailabilityResponseMapper) {
        Intrinsics.checkNotNullParameter(dasVasApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(disneyMagicAccessAuthProvider, "guestSwidProvider");
        Intrinsics.checkNotNullParameter(fdsAvailabilityResponseMapper, "responseMapper");
        this.apiClient = dasVasApiClient;
        this.guestSwidProvider = disneyMagicAccessAuthProvider;
        this.responseMapper = fdsAvailabilityResponseMapper;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.das.domain.repositories.availability.FdsExperienceAvailabilityRepository
    @Nullable
    public Object getAllAvailability(@Nullable String str, @NotNull Continuation<? super Result<? extends List<DasExperienceAvailabilityResponse>>> continuation) {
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
                FdsExperienceAvailabilityRepositoryImpl$getAllAvailability$2$1 fdsExperienceAvailabilityRepositoryImpl$getAllAvailability$2$1 = new FdsExperienceAvailabilityRepositoryImpl$getAllAvailability$2$1(this, str, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(this);
                anonymousClass1.I$0 = 0;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                objG = i.g(l0VarB, fdsExperienceAvailabilityRepositoryImpl$getAllAvailability$2$1, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            return new Result.Success((List) objG);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }

    @NotNull
    public /* bridge */ <R> Result<R> runCatchingWith(@NotNull o oVar, @NotNull Function0<? extends R> function0) {
        return super.runCatchingWith(oVar, function0);
    }
}
