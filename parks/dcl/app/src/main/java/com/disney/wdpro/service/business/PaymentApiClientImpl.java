package com.disney.wdpro.service.business;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.service.model.ProfileEnvironment;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentApiClientImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "This class should no longer be used, since payment method functionality has moved to Wallet UI.")
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/business/PaymentApiClientImpl;", "Lcom/disney/wdpro/service/business/PaymentApiClient;", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", AssuranceConstants.AssuranceEventType.CLIENT, "Lcom/disney/wdpro/service/model/ProfileEnvironment;", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/service/model/ProfileEnvironment;)V", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Companion", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentApiClientImpl implements PaymentApiClient {
    private final OAuthApiClient client;
    private final ProfileEnvironment environment;

    @Inject
    public PaymentApiClientImpl(OAuthApiClient client, ProfileEnvironment environment) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.client = client;
        this.environment = environment;
    }
}
