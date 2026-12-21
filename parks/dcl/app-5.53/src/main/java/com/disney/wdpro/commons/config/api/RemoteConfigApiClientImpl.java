package com.disney.wdpro.commons.config.api;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteConfigApiClientImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commons/config/api/RemoteConfigApiClientImpl;", "Lcom/disney/wdpro/commons/config/api/RemoteConfigApiClient;", "Lcom/disney/wdpro/commons/config/model/RemoteConfigEnvironment;", "vendomaticEnvironment", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "oAuthApiClient", "<init>", "(Lcom/disney/wdpro/commons/config/model/RemoteConfigEnvironment;Lcom/disney/wdpro/httpclient/OAuthApiClient;)V", "Lcom/disney/wdpro/commons/config/model/RemoteConfigEnvironment;", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class RemoteConfigApiClientImpl implements RemoteConfigApiClient {
    private final OAuthApiClient oAuthApiClient;
    private final RemoteConfigEnvironment vendomaticEnvironment;

    @Inject
    public RemoteConfigApiClientImpl(RemoteConfigEnvironment remoteConfigEnvironment, OAuthApiClient oAuthApiClient) {
        Intrinsics.checkNotNullParameter(remoteConfigEnvironment, "vendomaticEnvironment");
        Intrinsics.checkNotNullParameter(oAuthApiClient, "oAuthApiClient");
        this.vendomaticEnvironment = remoteConfigEnvironment;
        this.oAuthApiClient = oAuthApiClient;
    }
}
