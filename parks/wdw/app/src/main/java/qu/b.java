package qu;

import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class b implements e<ku.a> {
    private final j<AuthInterceptorProvider> authInterceptorProvider;
    private final j<DeviceTime> deviceTimeProvider;
    private final j<com.disney.wdpro.hawkeye.services.environment.a> environmentProvider;
    private final j<MAHeaderProvider> headerProvider;
    private final j<l> httpApiClientProvider;
    private final a module;

    private b(a aVar, j<l> jVar, j<com.disney.wdpro.hawkeye.services.environment.a> jVar2, j<DeviceTime> jVar3, j<AuthInterceptorProvider> jVar4, j<MAHeaderProvider> jVar5) {
        this.module = aVar;
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.deviceTimeProvider = jVar3;
        this.authInterceptorProvider = jVar4;
        this.headerProvider = jVar5;
    }

    public static b a(a aVar, j<l> jVar, j<com.disney.wdpro.hawkeye.services.environment.a> jVar2, j<DeviceTime> jVar3, j<AuthInterceptorProvider> jVar4, j<MAHeaderProvider> jVar5) {
        return new b(aVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ku.a c(a aVar, l lVar, com.disney.wdpro.hawkeye.services.environment.a aVar2, DeviceTime deviceTime, AuthInterceptorProvider authInterceptorProvider, MAHeaderProvider mAHeaderProvider) {
        return (ku.a) i.e(aVar.a(lVar, aVar2, deviceTime, authInterceptorProvider, mAHeaderProvider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ku.a get() {
        return c(this.module, (l) this.httpApiClientProvider.get(), (com.disney.wdpro.hawkeye.services.environment.a) this.environmentProvider.get(), (DeviceTime) this.deviceTimeProvider.get(), (AuthInterceptorProvider) this.authInterceptorProvider.get(), (MAHeaderProvider) this.headerProvider.get());
    }
}
