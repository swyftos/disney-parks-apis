package com.disney.wdpro.ma.das.domain.repositories.availability;

import com.disney.wdpro.ma.das.domain.model.DasExperienceAvailabilityResponse;
import com.disney.wdpro.ma.das.domain.repositories.availability.mapper.FdsAvailabilityResponseMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import com.disney.wdpro.ma.das.services.di.DasGuestAuth;
import com.disney.wdpro.ma.support.core.result.MAResultExtensions;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ6\u0010\u0011\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e`\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/availability/FdsExperienceAvailabilityRepositoryImpl;", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/FdsExperienceAvailabilityRepository;", "Lcom/disney/wdpro/ma/support/core/result/MAResultExtensions;", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "apiClient", "Lnx/b;", "guestSwidProvider", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/mapper/FdsAvailabilityResponseMapper;", "responseMapper", "<init>", "(Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;Lnx/b;Lcom/disney/wdpro/ma/das/domain/repositories/availability/mapper/FdsAvailabilityResponseMapper;)V", "", "parkId", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/das/domain/model/DasExperienceAvailabilityResponse;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getAllAvailability", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "Lnx/b;", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/mapper/FdsAvailabilityResponseMapper;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFdsExperienceAvailabilityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FdsExperienceAvailabilityRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/availability/FdsExperienceAvailabilityRepositoryImpl\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,47:1\n138#2,4:48\n*S KotlinDebug\n*F\n+ 1 FdsExperienceAvailabilityRepository.kt\ncom/disney/wdpro/ma/das/domain/repositories/availability/FdsExperienceAvailabilityRepositoryImpl\n*L\n29#1:48,4\n*E\n"})
public final class FdsExperienceAvailabilityRepositoryImpl implements FdsExperienceAvailabilityRepository, MAResultExtensions {
    private final DasVasApiClient apiClient;
    private final nx.b guestSwidProvider;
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

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FdsExperienceAvailabilityRepositoryImpl.this.getAllAvailability(null, this);
        }
    }

    @Inject
    public FdsExperienceAvailabilityRepositoryImpl(DasVasApiClient dasVasApiClient, @DasGuestAuth nx.b bVar, FdsAvailabilityResponseMapper fdsAvailabilityResponseMapper) {
        Intrinsics.checkNotNullParameter(dasVasApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(bVar, "guestSwidProvider");
        Intrinsics.checkNotNullParameter(fdsAvailabilityResponseMapper, "responseMapper");
        this.apiClient = dasVasApiClient;
        this.guestSwidProvider = bVar;
        this.responseMapper = fdsAvailabilityResponseMapper;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.das.domain.repositories.availability.FdsExperienceAvailabilityRepository
    public Object getAllAvailability(String str, Continuation<? super Result<? extends List<DasExperienceAvailabilityResponse>>> continuation) {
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

    public /* bridge */ <R> Result<R> runCatchingWith(n nVar, Function0<? extends R> function0) {
        return super.runCatchingWith(nVar, function0);
    }
}
