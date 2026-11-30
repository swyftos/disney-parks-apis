package kv;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.coroutines.MAKotlinCoroutinesDispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.x;
import fu.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000e0\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lkv/a;", "", "<init>", "()V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/x;", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "c", "(Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lns/b;", "impl", "Lfu/z;", "", "d", "(Lns/b;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/hawkeye/domain/products/repository/c;", "Lcom/disney/wdpro/hawkeye/domain/products/repository/b;", "b", "(Lcom/disney/wdpro/hawkeye/domain/products/repository/c;)Lcom/disney/wdpro/hawkeye/domain/products/repository/b;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "a", "()Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @NotNull
    public final MADispatchers a() {
        return new MAKotlinCoroutinesDispatchers();
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.products.repository.b b(@NotNull com.disney.wdpro.hawkeye.domain.products.repository.c impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ModelMapper<x, HawkeyeProduct> c(@NotNull com.disney.wdpro.analytics.o crashHelper) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new ns.a(gu.j.hawkeye_mb_fpo, crashHelper);
    }

    @NotNull
    public final ModelMapper<z, List<HawkeyeProduct>> d(@NotNull ns.b impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
