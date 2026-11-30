package z30;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.w;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u000e2\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0013\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"¨\u0006#"}, d2 = {"Lz30/b;", "Lcom/disney/wdpro/httpclient/w;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/settings/f;", "secretConfig", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/settings/f;Lcom/disney/wdpro/commons/n;)V", "Ljava/net/URL;", "url", "", "a", "(Ljava/net/URL;)V", "Lcom/disney/wdpro/httpclient/d0;", "request", "intercept", "(Lcom/disney/wdpro/httpclient/d0;)V", "Lcom/disney/wdpro/httpclient/f0;", "response", "(Lcom/disney/wdpro/httpclient/f0;)V", "", "statusCode", "", "interceptResponse", "(I)Z", "shouldRetryRequest", "()Z", "Landroid/content/Context;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/settings/f;", "Lcom/disney/wdpro/commons/n;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements w {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final com.disney.wdpro.commons.settings.f secretConfig;

    public b(@NotNull Context context, @NotNull o oVar, @NotNull com.disney.wdpro.commons.settings.f fVar, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(fVar, "secretConfig");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.context = context;
        this.crashHelper = oVar;
        this.secretConfig = fVar;
        this.parkAppConfiguration = nVar;
    }

    private final void a(URL url) throws Exception {
        url.getHost();
        url.getPath();
        boolean z = this.secretConfig.getForceConnectivityInterceptorFailure() && !this.parkAppConfiguration.j();
        if (!com.disney.wdpro.commons.utils.g.INSTANCE.a(this.context) || z) {
            Exception exc = new Exception("DeviceConnectivityInterceptor: Device without connectivity (forced=" + z + "). Endpoint: " + url.getHost() + url.getPath());
            this.crashHelper.recordHandledException(exc);
            throw exc;
        }
    }

    public void intercept(@NotNull d0<?> request) throws Exception {
        Intrinsics.checkNotNullParameter(request, "request");
        URL urlI = request.i();
        Intrinsics.checkNotNullExpressionValue(urlI, "getUrl(...)");
        a(urlI);
    }

    public boolean interceptResponse(int statusCode) {
        return false;
    }

    public boolean shouldRetryRequest() {
        return false;
    }

    public void intercept(@Nullable f0<?> response) {
    }
}
