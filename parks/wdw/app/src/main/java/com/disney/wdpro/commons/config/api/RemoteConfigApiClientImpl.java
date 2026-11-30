package com.disney.wdpro.commons.config.api;

import com.disney.wdpro.commons.config.model.RemoteConfig;
import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.x;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Deprecated(message = "Use RemoteConfiguration class instead")
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commons/config/api/RemoteConfigApiClientImpl;", "Lcom/disney/wdpro/commons/config/api/RemoteConfigApiClient;", "Lcom/disney/wdpro/commons/config/model/RemoteConfigEnvironment;", "vendomaticEnvironment", "Lcom/disney/wdpro/httpclient/x;", "oAuthApiClient", "<init>", "(Lcom/disney/wdpro/commons/config/model/RemoteConfigEnvironment;Lcom/disney/wdpro/httpclient/x;)V", "Lcom/disney/wdpro/commons/config/model/RemoteConfig;", "fetchConfiguration", "()Lcom/disney/wdpro/commons/config/model/RemoteConfig;", "Lcom/disney/wdpro/commons/config/model/RemoteConfigEnvironment;", "Lcom/disney/wdpro/httpclient/x;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RemoteConfigApiClientImpl implements RemoteConfigApiClient {

    @NotNull
    private final x oAuthApiClient;

    @NotNull
    private final RemoteConfigEnvironment vendomaticEnvironment;

    @Inject
    public RemoteConfigApiClientImpl(@NotNull RemoteConfigEnvironment remoteConfigEnvironment, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(remoteConfigEnvironment, "vendomaticEnvironment");
        Intrinsics.checkNotNullParameter(xVar, "oAuthApiClient");
        this.vendomaticEnvironment = remoteConfigEnvironment;
        this.oAuthApiClient = xVar;
    }

    @Override // com.disney.wdpro.commons.config.api.RemoteConfigApiClient
    @NotNull
    public RemoteConfig fetchConfiguration() throws IOException {
        Object objC = x.a.g(this.oAuthApiClient.c(this.vendomaticEnvironment.getServiceBaseUrl(), RemoteConfig.class), (List) null, 1, (Object) null).f(this.vendomaticEnvironment.getRemoteConfigurationUrl()).y(new h.a()).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (RemoteConfig) objC;
    }
}
