package tw;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ltw/f;", "", "<init>", "()V", "Lxt/a;", "apiClient", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/x;", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "mapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Lcom/disney/wdpro/hawkeye/domain/products/repository/e;", "a", "(Lxt/a;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/products/repository/e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f {
    public static final int $stable = 0;

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.products.repository.e a(@NotNull xt.a apiClient, @NotNull ModelMapper<x, HawkeyeProduct> mapper, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull MADispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        return new com.disney.wdpro.hawkeye.domain.products.repository.f(apiClient, mapper, crashHelper, dispatchers);
    }
}
