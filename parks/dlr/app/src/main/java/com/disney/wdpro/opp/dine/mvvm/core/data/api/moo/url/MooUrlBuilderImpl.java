package com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url;

import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderOrchestrationEnvironment;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.model.MooApiPath;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.model.MooApiQueryParameter;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.model.MooApiVersion;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0016J \u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\tH\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0007H\u0016J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0016J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilderImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;", "mooEnvironment", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/MobileOrderOrchestrationEnvironment;", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/MobileOrderOrchestrationEnvironment;)V", "buildGetAvailabilityUrl", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "next", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(Ljava/lang/Boolean;)Ljava/lang/String;", "buildOrderTotalUrl", "swid", "buildDdpEntitlementsUrl", "xid", "startDate", "buildApplicabilityUrl", "customApplicability", "buildOrdersUrl", "buildInventoryUrl", "buildIssuePickupMaterialUrl", WasabiAnalyticsHelper.KEY_ORDER_ID, "buildMutateOrderStatusUrl", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MooUrlBuilderImpl implements MooUrlBuilder {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderOrchestrationEnvironment mooEnvironment;

    @Inject
    public MooUrlBuilderImpl(@NotNull MobileOrderOrchestrationEnvironment mobileOrderOrchestrationEnvironment) {
        Intrinsics.checkNotNullParameter(mobileOrderOrchestrationEnvironment, "mooEnvironment");
        this.mooEnvironment = mobileOrderOrchestrationEnvironment;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder
    @NotNull
    public String buildApplicabilityUrl(boolean customApplicability) {
        String string = new k0.c().h(this.mooEnvironment.getMobileOrderOrchestrationUrl()).a(MooApiVersion.V1.getVersion()).a(MooApiPath.DESTINATIONS.getPath()).a(this.mooEnvironment.getDestinationCode()).a((customApplicability ? MooApiPath.CUSTOM_APPLICABILITY : MooApiPath.DEFAULT_APPLICABILITY).getPath()).g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder
    @NotNull
    public String buildDdpEntitlementsUrl(@NotNull String swid, @NotNull String xid, @NotNull String startDate) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(xid, "xid");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        String string = new k0.c().h(this.mooEnvironment.getMobileOrderOrchestrationUrl()).a(MooApiVersion.V1.getVersion()).a(MooApiPath.DDP_ENTITLEMENTS.getPath()).b(swid).c(MooApiQueryParameter.DESTINATION.getParam(), this.mooEnvironment.getDestinationCode()).c(MooApiQueryParameter.XID.getParam(), xid).c(MooApiQueryParameter.START_DATE.getParam(), startDate).g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder
    @NotNull
    public String buildGetAvailabilityUrl(@Nullable Boolean next) {
        k0.c cVarA = new k0.c().h(this.mooEnvironment.getMobileOrderOrchestrationUrl()).b(MooApiVersion.V1.getVersion()).a(MooApiPath.AVAILABILITY.getPath());
        if (next != null) {
            cVarA.c(MooApiQueryParameter.NEXT.getParam(), String.valueOf(next.booleanValue()));
        }
        String string = cVarA.g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder
    @NotNull
    public String buildInventoryUrl() {
        String string = new k0.c().h(this.mooEnvironment.getMobileOrderOrchestrationUrl()).a(MooApiVersion.V1.getVersion()).a(MooApiPath.MENU_ITEMS.getPath()).a(MooApiPath.INVENTORY.getPath()).g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder
    @NotNull
    public String buildIssuePickupMaterialUrl(@NotNull String orderId) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        String string = new k0.c().h(this.mooEnvironment.getMobileOrderOrchestrationUrl()).a(MooApiVersion.V1.getVersion()).a(MooApiPath.ORDERS.getPath()).b(orderId).a(MooApiPath.PICKUP_MATERIAL.getPath()).g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder
    @NotNull
    public String buildMutateOrderStatusUrl(@NotNull String orderId) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        String string = new k0.c().h(this.mooEnvironment.getMobileOrderOrchestrationUrl()).a(MooApiVersion.V1.getVersion()).a(MooApiPath.ORDERS.getPath()).b(orderId).a(MooApiPath.ORDER_STATUS.getPath()).g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder
    @NotNull
    public String buildOrderTotalUrl(@NotNull String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        String string = new k0.c().h(this.mooEnvironment.getMobileOrderOrchestrationUrl()).a(MooApiVersion.V5.getVersion()).a(MooApiPath.DESTINATIONS.getPath()).a(this.mooEnvironment.getDestinationCode()).a(MooApiPath.GUEST.getPath()).b(swid).a(MooApiPath.ORDER_TOTAL.getPath()).g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder
    @NotNull
    public String buildOrdersUrl() {
        String string = new k0.c().h(this.mooEnvironment.getMobileOrderOrchestrationUrl()).a(MooApiVersion.V1.getVersion()).a(MooApiPath.ORDERS.getPath()).g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
