package rv;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.app_setup.foreground.MAForegroundTask;
import com.squareup.otto.StickyEventBus;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000bJU\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lrv/a;", "", "<init>", "()V", "Lhr/b;", "Llr/a;", "configurationRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Llr/a$b$a;", "a", "(Lhr/b;Lcom/disney/wdpro/analytics/o;)Lhr/b;", "mbpConfigurationRepository", "Landroid/content/Context;", "context", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;", "updateTokenCacheUseCase", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/e;", "uploadTokensToMbpsUseCase", "Liv/a;", "minAppVersionEnabledUseCase", "Lcom/disney/wdpro/ma/support/app_setup/foreground/MAForegroundTask;", "b", "(Lcom/disney/wdpro/analytics/o;Lhr/b;Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/e;Liv/a;)Lcom/disney/wdpro/ma/support/app_setup/foreground/MAForegroundTask;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final hr.b<lr.a.b.a> a(@NotNull hr.b<lr.a> configurationRepository, @NotNull com.disney.wdpro.analytics.o crashHelper) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new cs.a(configurationRepository, crashHelper);
    }

    @Singleton
    @NotNull
    public final MAForegroundTask b(@NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull hr.b<lr.a.b.a> mbpConfigurationRepository, @NotNull Context context, @NotNull StickyEventBus bus, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k updateTokenCacheUseCase, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.token.e uploadTokensToMbpsUseCase, @NotNull iv.a minAppVersionEnabledUseCase) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(mbpConfigurationRepository, "mbpConfigurationRepository");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bus, "bus");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(updateTokenCacheUseCase, "updateTokenCacheUseCase");
        Intrinsics.checkNotNullParameter(uploadTokensToMbpsUseCase, "uploadTokensToMbpsUseCase");
        Intrinsics.checkNotNullParameter(minAppVersionEnabledUseCase, "minAppVersionEnabledUseCase");
        return new com.disney.wdpro.hawkeye.ui.token_refresh.a(mbpConfigurationRepository, crashHelper, authenticationManager, bus, updateTokenCacheUseCase, uploadTokensToMbpsUseCase, minAppVersionEnabledUseCase, context);
    }
}
