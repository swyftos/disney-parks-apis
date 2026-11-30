package du;

import com.disney.wdpro.hawkeye.services.adapters.LocalDateTimeTypeAdapter;
import com.disney.wdpro.hawkeye.services.adapters.LocalDateTypeAdapter;
import com.disney.wdpro.hawkeye.services.adapters.LocalTimeTypeAdapter;
import com.disney.wdpro.httpclient.OptionalTypeAdapterFactory;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.google.gson.GsonBuilder;
import fp.Breadcrumb;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ldu/a;", StringUtils.EMPTY, "<init>", "()V", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/hawkeye/services/environment/a;", Breadcrumb.ENVIRONMENT, "Lcom/disney/wdpro/ma/services/commons/DeviceTime;", "deviceTime", "Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "authInterceptorProvider", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "headerProvider", "Lxt/a;", "a", "(Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/hawkeye/services/environment/a;Lcom/disney/wdpro/ma/services/commons/DeviceTime;Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;)Lxt/a;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    @Singleton
    @NotNull
    public final xt.a a(@NotNull l httpApiClient, @NotNull com.disney.wdpro.hawkeye.services.environment.a environment, @NotNull DeviceTime deviceTime, @NotNull AuthInterceptorProvider authInterceptorProvider, @NotNull MAHeaderProvider headerProvider) {
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(environment, Breadcrumb.ENVIRONMENT);
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        Intrinsics.checkNotNullParameter(authInterceptorProvider, "authInterceptorProvider");
        Intrinsics.checkNotNullParameter(headerProvider, "headerProvider");
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(new OptionalTypeAdapterFactory());
        gsonBuilder.registerTypeAdapter(LocalDateTime.class, new LocalDateTimeTypeAdapter().nullSafe());
        gsonBuilder.registerTypeAdapter(LocalDate.class, new LocalDateTypeAdapter().nullSafe());
        gsonBuilder.registerTypeAdapter(LocalTime.class, new LocalTimeTypeAdapter().nullSafe());
        j.b bVar = new j.b(gsonBuilder);
        return new xt.b(httpApiClient, com.disney.wdpro.hawkeye.services.environment.b.a(environment), new h.a(gsonBuilder), bVar, deviceTime, authInterceptorProvider, headerProvider, null, 128, null);
    }
}
