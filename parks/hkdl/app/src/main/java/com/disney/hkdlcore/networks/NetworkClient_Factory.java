package com.disney.hkdlcore.networks;

import com.disney.hkdlcore.data.datasource.interceptor.UserAgentHeaderInterceptor;
import com.disney.wdpro.httpclient.l;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class NetworkClient_Factory implements e<NetworkClient> {
    private final j<ErrorMessageHelper> errorMessageHelperProvider;
    private final j<l> httpApiClientProvider;
    private final j<UserAgentHeaderInterceptor> userAgentHeaderInterceptorProvider;

    private NetworkClient_Factory(j<l> jVar, j<UserAgentHeaderInterceptor> jVar2, j<ErrorMessageHelper> jVar3) {
        this.httpApiClientProvider = jVar;
        this.userAgentHeaderInterceptorProvider = jVar2;
        this.errorMessageHelperProvider = jVar3;
    }

    public static NetworkClient_Factory create(j<l> jVar, j<UserAgentHeaderInterceptor> jVar2, j<ErrorMessageHelper> jVar3) {
        return new NetworkClient_Factory(jVar, jVar2, jVar3);
    }

    public static NetworkClient newInstance(l lVar, UserAgentHeaderInterceptor userAgentHeaderInterceptor, ErrorMessageHelper errorMessageHelper) {
        return new NetworkClient(lVar, userAgentHeaderInterceptor, errorMessageHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NetworkClient m331get() {
        return newInstance((l) this.httpApiClientProvider.get(), (UserAgentHeaderInterceptor) this.userAgentHeaderInterceptorProvider.get(), (ErrorMessageHelper) this.errorMessageHelperProvider.get());
    }
}
