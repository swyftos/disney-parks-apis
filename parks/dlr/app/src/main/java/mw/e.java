package mw;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lmw/e;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/h;", "repo", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/g;", "b", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/h;)Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/g;", "Lcs/a;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "c", "()Lcs/a;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/b;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/a;", "a", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/b;)Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/a;", "Lxt/a;", "apiClient", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/x;", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "mapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Lcom/disney/wdpro/hawkeye/domain/products/repository/e;", "d", "(Lxt/a;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/products/repository/e;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final int $stable = 0;
    private static final long TTL_MAGIC_BAND_PLUS_DETAILS_CACHE = 60;

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest_products.repository.a a(@NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.b repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return repo;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest_products.repository.g b(@NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.h repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return repo;
    }

    @NotNull
    public final cs.a<HawkeyeMagicBandPlusDetails> c() {
        return new cs.b(TTL_MAGIC_BAND_PLUS_DETAILS_CACHE);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.products.repository.e d(@NotNull xt.a apiClient, @NotNull ModelMapper<x, HawkeyeProduct> mapper, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull MADispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        return new com.disney.wdpro.hawkeye.domain.products.repository.f(apiClient, mapper, crashHelper, dispatchers);
    }
}
