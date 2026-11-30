package com.disney.wdpro.mmdp.data.repositories.enrollment;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.eligibility.MmdpGuestEligibilityInformation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u000eJ&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository;", "", "lastCacheRefreshInMillis", "", "getLastCacheRefreshInMillis", "()J", "getGuestEligibilityInformation", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/model/eligibility/MmdpGuestEligibilityInformation;", "swid", "", "cacheBehavior", "Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository$CacheBehavior;", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository$CacheBehavior;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CacheBehavior", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface MmdpEligibilityInformationRepository {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository$CacheBehavior;", "", "<init>", "()V", "ForceCacheRefresh", "UseCacheIfAvailable", "Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository$CacheBehavior$ForceCacheRefresh;", "Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository$CacheBehavior$UseCacheIfAvailable;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class CacheBehavior {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository$CacheBehavior$ForceCacheRefresh;", "Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository$CacheBehavior;", "<init>", "()V", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class ForceCacheRefresh extends CacheBehavior {

            @NotNull
            public static final ForceCacheRefresh INSTANCE = new ForceCacheRefresh();

            private ForceCacheRefresh() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository$CacheBehavior$UseCacheIfAvailable;", "Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository$CacheBehavior;", "<init>", "()V", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class UseCacheIfAvailable extends CacheBehavior {

            @NotNull
            public static final UseCacheIfAvailable INSTANCE = new UseCacheIfAvailable();

            private UseCacheIfAvailable() {
                super(null);
            }
        }

        public /* synthetic */ CacheBehavior(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private CacheBehavior() {
        }
    }

    static /* synthetic */ Object getGuestEligibilityInformation$default(MmdpEligibilityInformationRepository mmdpEligibilityInformationRepository, String str, CacheBehavior cacheBehavior, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGuestEligibilityInformation");
        }
        if ((i & 2) != 0) {
            cacheBehavior = CacheBehavior.UseCacheIfAvailable.INSTANCE;
        }
        return mmdpEligibilityInformationRepository.getGuestEligibilityInformation(str, cacheBehavior, continuation);
    }

    @Nullable
    Object getGuestEligibilityInformation(@NotNull String str, @NotNull CacheBehavior cacheBehavior, @NotNull Continuation<? super Result<MmdpGuestEligibilityInformation>> continuation);

    long getLastCacheRefreshInMillis();
}
