package com.go.disney.disneycruise.paymentmethod;

import com.disney.wdpro.analytics.AnalyticsEnvironment;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.ResourceProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclCommonsEnvironment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/paymentmethod/DclCommonsEnvironment;", "Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", "Lcom/disney/wdpro/commons/CommonsEnvironment;", "Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "Lcom/disney/wdpro/analytics/AnalyticsEnvironment;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "<init>", "(Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/util/ResourceProvider;)V", "getPaymentServiceEnvironment", "Lcom/disney/wdpro/payments/models/PaymentsEnvironment$PaymentServiceEnv;", "getServiceBaseUrl", "", "getAuthzClientId", "getAuthzServiceUrl", "getProfileServiceBaseUrl", "getUniqueAppId", "getSwid", "getVersionName", "getAppName", "getBuildVersion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DclCommonsEnvironment implements PaymentsEnvironment, CommonsEnvironment, AuthEnvironment, AnalyticsEnvironment {
    private final ParkAppConfiguration parkAppConfiguration;
    private final ResourceProvider resourceProvider;

    public String getSwid() {
        return null;
    }

    @Inject
    public DclCommonsEnvironment(ParkAppConfiguration parkAppConfiguration, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.parkAppConfiguration = parkAppConfiguration;
        this.resourceProvider = resourceProvider;
    }

    public PaymentsEnvironment.PaymentServiceEnv getPaymentServiceEnvironment() {
        return Intrinsics.areEqual(ResourceProvider.getString$default(this.resourceProvider, R$string.default_environment, null, 2, null), "PROD") ? PaymentsEnvironment.PaymentServiceEnv.PROD : PaymentsEnvironment.PaymentServiceEnv.STAGE;
    }

    public String getServiceBaseUrl() {
        return "";
    }

    public String getAuthzClientId() {
        return "";
    }

    public String getAuthzServiceUrl() {
        return "";
    }

    public String getProfileServiceBaseUrl() {
        return "";
    }

    public String getUniqueAppId() {
        return this.parkAppConfiguration.getAppId();
    }

    public String getVersionName() {
        return this.parkAppConfiguration.getAppVersionName();
    }

    public String getAppName() {
        return ResourceProvider.getString$default(this.resourceProvider, this.parkAppConfiguration.getAppNameResource(), null, 2, null);
    }

    public String getBuildVersion() {
        return this.parkAppConfiguration.getAppBuildInfo();
    }
}
