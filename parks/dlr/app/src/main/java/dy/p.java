package dy;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ldy/p;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/g;", "productRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Los/a;", "reporter", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/d;", "a", "(Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/g;Lcom/disney/wdpro/analytics/o;Los/a;)Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/d;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "b", "(Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/hawkeye/headless/api/c;)Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class p {
    public static final int $stable = 0;

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d a(@NotNull MADispatchers dispatchers, @NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.g productRepository, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull os.a reporter) {
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(productRepository, "productRepository");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return new com.disney.wdpro.hawkeye.domain.media.mbp.usecase.e(dispatchers, productRepository, crashHelper, reporter);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.mbp.update.b b(@NotNull MADispatchers dispatchers, @NotNull com.disney.wdpro.hawkeye.headless.api.c headlessApi) {
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(headlessApi, "headlessApi");
        return new com.disney.wdpro.hawkeye.domain.mbp.update.b(dispatchers, headlessApi);
    }
}
