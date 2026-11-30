package com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.support.banner.BannerContent;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000e\u0010\rJQ\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyAlertsAnalyticsHelper;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;", "bannerMessagesDataSource", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;)V", "", "", "contextMap", "", "trackActionMaxPartySizeExceeded", "(Ljava/util/Map;)V", "trackActionUserAlert", "linkCategory", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "error", "alertTitle", "alertMessage", "productString", "oneSourceId", "flowName", "getOrionMaxPartySizeExceededContextMap", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "getOrionUserAlertContextMap", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionChoosePartyAlertsAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionChoosePartyAlertsAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyAlertsAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
public final class OrionChoosePartyAlertsAnalyticsHelper {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final OrionErrorBannerMsgsDataSource bannerMessagesDataSource;

    @Inject
    public OrionChoosePartyAlertsAnalyticsHelper(@NotNull k kVar, @NotNull OrionErrorBannerMsgsDataSource orionErrorBannerMsgsDataSource) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionErrorBannerMsgsDataSource, "bannerMessagesDataSource");
        this.analyticsHelper = kVar;
        this.bannerMessagesDataSource = orionErrorBannerMsgsDataSource;
    }

    @NotNull
    public final Map<String, String> getOrionMaxPartySizeExceededContextMap(@NotNull String linkCategory, @NotNull OrionErrors error, @NotNull String alertTitle, @NotNull String alertMessage, @NotNull String productString, @NotNull String oneSourceId, @NotNull String flowName) {
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        String message = this.bannerMessagesDataSource.getBannerContentForMessageType(error).getMessage();
        if (message == null) {
            message = "";
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", linkCategory), TuplesKt.to("&&products", productString), TuplesKt.to("alert.title", alertTitle), TuplesKt.to("alert.message", alertMessage), TuplesKt.to("conflict.message", message), TuplesKt.to("flow.name", flowName)});
        if (oneSourceId.length() <= 0) {
            oneSourceId = null;
        }
        if (oneSourceId != null) {
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, oneSourceId);
        }
        return mapMutableMapOf;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Map<String, String> getOrionUserAlertContextMap(@NotNull String linkCategory, @NotNull OrionErrors error, @NotNull String productString, @NotNull String oneSourceId) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        BannerContent bannerContentForMessageType = this.bannerMessagesDataSource.getBannerContentForMessageType(error);
        String title = bannerContentForMessageType.getTitle();
        if (title == null) {
            title = "";
        }
        String message = bannerContentForMessageType.getMessage();
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", linkCategory), TuplesKt.to("alert.title", title), TuplesKt.to("alert.message", message != null ? message : ""), TuplesKt.to("&&products", productString)});
        if (oneSourceId.length() <= 0) {
            oneSourceId = null;
        }
        if (oneSourceId != null) {
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, oneSourceId);
        }
        return mapMutableMapOf;
    }

    public final void trackActionMaxPartySizeExceeded(@NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        this.analyticsHelper.b("User Alert", contextMap);
    }

    public final void trackActionUserAlert(@NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        this.analyticsHelper.b("User Alert", contextMap);
    }
}
