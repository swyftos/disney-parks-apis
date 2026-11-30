package com.disney.wdpro.mmdp.data.use_case.enrollment;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.eligibility.MmdpGuestEligibilityInformation;
import com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpEligibilityInformationRepository;
import com.disney.wdpro.mmdp.data.task.di.MmdpEligibilityCacheTtl;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0096B¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase;", "Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetGuestEligibilityInformation;", "eligibilityInformationRepository", "Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository;", "cacheTtlInMillis", "", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository;Ljava/lang/Long;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/model/eligibility/MmdpGuestEligibilityInformation;", "swid", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase implements MmdpGetGuestEligibilityInformation {
    private static final long defaultTtlInMillis;
    private static final long minimumTtlInMillis;
    private final long cacheTtlInMillis;

    @NotNull
    private final MmdpEligibilityInformationRepository eligibilityInformationRepository;

    static {
        TimeUnit timeUnit = TimeUnit.HOURS;
        defaultTtlInMillis = timeUnit.toMillis(12L);
        minimumTtlInMillis = timeUnit.toMillis(4L);
    }

    @Inject
    public MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase(@NotNull MmdpEligibilityInformationRepository mmdpEligibilityInformationRepository, @MmdpEligibilityCacheTtl @Nullable Long l) {
        Intrinsics.checkNotNullParameter(mmdpEligibilityInformationRepository, "eligibilityInformationRepository");
        this.eligibilityInformationRepository = mmdpEligibilityInformationRepository;
        this.cacheTtlInMillis = l != null ? RangesKt.coerceAtLeast(l.longValue(), minimumTtlInMillis) : defaultTtlInMillis;
    }

    @Override // com.disney.wdpro.mmdp.data.use_case.enrollment.MmdpGetGuestEligibilityInformation
    @Nullable
    public Object invoke(@NotNull String str, @NotNull Continuation<? super Result<MmdpGuestEligibilityInformation>> continuation) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.toMinutes(this.cacheTtlInMillis);
        long lastCacheRefreshInMillis = this.eligibilityInformationRepository.getLastCacheRefreshInMillis();
        long time = x.v().getTime() - lastCacheRefreshInMillis;
        timeUnit.toMinutes(time);
        MmdpEligibilityInformationRepository.CacheBehavior cacheBehavior = (lastCacheRefreshInMillis == 0 || time > this.cacheTtlInMillis) ? MmdpEligibilityInformationRepository.CacheBehavior.ForceCacheRefresh.INSTANCE : MmdpEligibilityInformationRepository.CacheBehavior.UseCacheIfAvailable.INSTANCE;
        cacheBehavior.getClass();
        return this.eligibilityInformationRepository.getGuestEligibilityInformation(str, cacheBehavior, continuation);
    }
}
