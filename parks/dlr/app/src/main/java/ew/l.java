package ew;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.coroutines.MAKotlinCoroutinesDispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J=\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\t2\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0001\u0010\u001a\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lew/l;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "a", "()Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "Lxt/a;", "vasApi", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/o;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "mapper", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/b;", "d", "(Lxt/a;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/b;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/d;", "repo", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/c;", "b", "(Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/d;)Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/repository/c;", "apiClient", "Lfu/x;", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "dispatchers", "Lcom/disney/wdpro/hawkeye/domain/products/repository/e;", "c", "(Lxt/a;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/products/repository/e;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l {
    public static final int $stable = 0;
    private static final long TTL_MAGIC_BAND_PLUS_DETAILS_CACHE = 60;

    @NotNull
    public final MADispatchers a() {
        return new MAKotlinCoroutinesDispatchers();
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c b(@NotNull com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return repo;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.products.repository.e c(@NotNull xt.a apiClient, @NotNull ModelMapper<fu.x, HawkeyeProduct> mapper, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull MADispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        return new com.disney.wdpro.hawkeye.domain.products.repository.f(apiClient, mapper, crashHelper, dispatchers);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.b d(@NotNull xt.a vasApi, @NotNull ModelMapper<fu.o, HawkeyeMagicBandPlusDetails> mapper) {
        Intrinsics.checkNotNullParameter(vasApi, "vasApi");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.a(vasApi.a(), mapper);
    }
}
