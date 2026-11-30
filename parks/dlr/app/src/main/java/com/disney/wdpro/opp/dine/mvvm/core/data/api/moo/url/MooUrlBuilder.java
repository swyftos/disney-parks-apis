package com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H&J \u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0005H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "buildGetAvailabilityUrl", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "next", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(Ljava/lang/Boolean;)Ljava/lang/String;", "buildOrderTotalUrl", "swid", "buildDdpEntitlementsUrl", "xid", "startDate", "buildApplicabilityUrl", "customApplicability", "buildOrdersUrl", "buildInventoryUrl", "buildIssuePickupMaterialUrl", WasabiAnalyticsHelper.KEY_ORDER_ID, "buildMutateOrderStatusUrl", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MooUrlBuilder {
    static /* synthetic */ String buildGetAvailabilityUrl$default(MooUrlBuilder mooUrlBuilder, Boolean bool, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildGetAvailabilityUrl");
        }
        if ((i & 1) != 0) {
            bool = Boolean.FALSE;
        }
        return mooUrlBuilder.buildGetAvailabilityUrl(bool);
    }

    @NotNull
    String buildApplicabilityUrl(boolean customApplicability);

    @NotNull
    String buildDdpEntitlementsUrl(@NotNull String swid, @NotNull String xid, @NotNull String startDate);

    @NotNull
    String buildGetAvailabilityUrl(@Nullable Boolean next);

    @NotNull
    String buildInventoryUrl();

    @NotNull
    String buildIssuePickupMaterialUrl(@NotNull String orderId);

    @NotNull
    String buildMutateOrderStatusUrl(@NotNull String orderId);

    @NotNull
    String buildOrderTotalUrl(@NotNull String swid);

    @NotNull
    String buildOrdersUrl();
}
