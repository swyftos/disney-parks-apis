package com.disney.wdpro.mmdp.common.analytics.error;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/common/analytics/error/MmdpUiErrorsAnalyticsTracker;", "", "trackError", "", "error", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "errorCode", "", "(Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;Ljava/lang/Integer;)V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface MmdpUiErrorsAnalyticsTracker {
    static /* synthetic */ void trackError$default(MmdpUiErrorsAnalyticsTracker mmdpUiErrorsAnalyticsTracker, MmdpUiErrors mmdpUiErrors, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackError");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        mmdpUiErrorsAnalyticsTracker.trackError(mmdpUiErrors, num);
    }

    void trackError(@NotNull MmdpUiErrors error, @Nullable Integer errorCode);
}
