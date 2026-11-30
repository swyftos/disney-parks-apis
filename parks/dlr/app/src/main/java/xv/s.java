package xv;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0012\u001a\u00020\u00072\b\b\u0001\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u00162\b\b\u0001\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lxv/s;", "", "<init>", "()V", "Lokhttp3/OkHttpClient;", "c", "()Lokhttp3/OkHttpClient;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/repository/c;", "firmwareRepository", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/a;", "a", "(Lcom/disney/wdpro/hawkeye/domain/mbp/update/repository/c;)Lcom/disney/wdpro/hawkeye/domain/mbp/update/a;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Lgs/a;", "fileSystemDatasource", "Lgs/c;", "networkDatasource", "b", "(Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lgs/a;Lgs/c;)Lcom/disney/wdpro/hawkeye/domain/mbp/update/repository/c;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "d", "(Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/hawkeye/headless/api/c;)Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class s {
    public static final int $stable = 0;

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.mbp.update.a a(@NotNull com.disney.wdpro.hawkeye.domain.mbp.update.repository.c firmwareRepository) {
        Intrinsics.checkNotNullParameter(firmwareRepository, "firmwareRepository");
        return new com.disney.wdpro.hawkeye.domain.mbp.update.a(firmwareRepository);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.mbp.update.repository.c b(@NotNull MADispatchers dispatchers, @NotNull gs.a fileSystemDatasource, @NotNull gs.c networkDatasource) {
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(fileSystemDatasource, "fileSystemDatasource");
        Intrinsics.checkNotNullParameter(networkDatasource, "networkDatasource");
        return new com.disney.wdpro.hawkeye.domain.mbp.update.repository.a(dispatchers, networkDatasource, fileSystemDatasource);
    }

    @NotNull
    public final OkHttpClient c() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        Duration durationOfSeconds = Duration.ofSeconds(30L);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds, "ofSeconds(...)");
        return builder.connectTimeout(durationOfSeconds).build();
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.mbp.update.b d(@NotNull MADispatchers dispatchers, @NotNull com.disney.wdpro.hawkeye.headless.api.c headlessApi) {
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(headlessApi, "headlessApi");
        return new com.disney.wdpro.hawkeye.domain.mbp.update.b(dispatchers, headlessApi);
    }
}
