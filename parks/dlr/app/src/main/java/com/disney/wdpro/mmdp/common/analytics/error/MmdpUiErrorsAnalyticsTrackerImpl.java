package com.disney.wdpro.mmdp.common.analytics.error;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.mmdp.common.analytics.MmdpBaseAnalytics;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b \u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH$¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/mmdp/common/analytics/error/MmdpUiErrorsAnalyticsTrackerImpl;", "Lcom/disney/wdpro/mmdp/common/analytics/error/MmdpUiErrorsAnalyticsTracker;", "Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics;", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "bannerMessagesDataSource", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;Lcom/disney/wdpro/analytics/k;)V", "error", "", "errorCode", "", "mapErrorCode", "(Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;Ljava/lang/Integer;)Ljava/lang/String;", "", "trackError", "(Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;Ljava/lang/Integer;)V", "getPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class MmdpUiErrorsAnalyticsTrackerImpl extends MmdpBaseAnalytics implements MmdpUiErrorsAnalyticsTracker {

    @NotNull
    private final BannerMessagesDataSource<MmdpUiErrors> bannerMessagesDataSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MmdpUiErrorsAnalyticsTrackerImpl(@NotNull BannerMessagesDataSource<MmdpUiErrors> bannerMessagesDataSource, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(bannerMessagesDataSource, "bannerMessagesDataSource");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.bannerMessagesDataSource = bannerMessagesDataSource;
    }

    private final String mapErrorCode(MmdpUiErrors error, Integer errorCode) {
        if ((!(error instanceof MmdpUiErrors.General) && !Intrinsics.areEqual(error, MmdpUiErrors.CantChangeDesign.INSTANCE) && !Intrinsics.areEqual(error, MmdpUiErrors.FailToAddToWallet.INSTANCE)) || errorCode == null) {
            return "DP-ERROR";
        }
        return "DP-ERROR-HTTP-" + errorCode;
    }

    @NotNull
    protected abstract String getPageName();

    @Override // com.disney.wdpro.mmdp.common.analytics.error.MmdpUiErrorsAnalyticsTracker
    public void trackError(@NotNull MmdpUiErrors error, @Nullable Integer errorCode) {
        Intrinsics.checkNotNullParameter(error, "error");
        Map defaultAnalyticsMap$default = MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null);
        String message = this.bannerMessagesDataSource.getBannerContentForMessageType(error).getMessage();
        if (message == null) {
            message = "Unknown Error Message";
        }
        defaultAnalyticsMap$default.put("alert.message", message);
        defaultAnalyticsMap$default.put("error.code", mapErrorCode(error, errorCode));
        getAnalyticsHelper().b(getPageName() + "_" + UiErrorAnalyticsExtensionsKt.toAnalyticsConstant(error), defaultAnalyticsMap$default);
    }
}
