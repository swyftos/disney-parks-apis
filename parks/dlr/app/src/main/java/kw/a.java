package kw;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00192\b\b\u0001\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\"\u0010#J)\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020!H\u0001¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lkw/a;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/g;", "productRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Los/a;", "reporter", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/d;", "g", "(Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/g;Lcom/disney/wdpro/analytics/o;Los/a;)Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/d;", "Lsu/d;", "b", "(Lsu/d;)Los/a;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lcom/disney/wdpro/hawkeye/domain/media/a;", "getProductUseCase", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/f;", "a", "(Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/hawkeye/domain/media/a;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/f;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/a;", "maDispatchers", "Los/c;", "d", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/a;Lcom/disney/wdpro/ma/coroutines/MADispatchers;Los/c;)Lcom/disney/wdpro/hawkeye/domain/media/a;", "manageReporter", "c", "(Lsu/d;)Los/c;", "Los/e;", "e", "(Lsu/d;)Los/e;", "Lcom/disney/wdpro/hawkeye/domain/products/repository/e;", "repository", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "f", "(Lcom/disney/wdpro/hawkeye/domain/products/repository/e;Lcom/disney/wdpro/ma/coroutines/MADispatchers;Los/e;)Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f a(@NotNull com.disney.wdpro.hawkeye.headless.api.c headlessApi, @NotNull com.disney.wdpro.hawkeye.domain.media.a getProductUseCase, @NotNull MADispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(headlessApi, "headlessApi");
        Intrinsics.checkNotNullParameter(getProductUseCase, "getProductUseCase");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        return new com.disney.wdpro.hawkeye.domain.media.mbp.usecase.g(getProductUseCase, headlessApi, dispatchers);
    }

    @NotNull
    public final os.a b(@NotNull su.d reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return reporter;
    }

    @NotNull
    public final os.c c(@NotNull su.d manageReporter) {
        Intrinsics.checkNotNullParameter(manageReporter, "manageReporter");
        return manageReporter;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.media.a d(@NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.a productRepository, @NotNull MADispatchers maDispatchers, @NotNull os.c reporter) {
        Intrinsics.checkNotNullParameter(productRepository, "productRepository");
        Intrinsics.checkNotNullParameter(maDispatchers, "maDispatchers");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return new com.disney.wdpro.hawkeye.domain.media.b(productRepository, maDispatchers, reporter);
    }

    @NotNull
    public final os.e e(@NotNull su.d reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return reporter;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.products.usecase.d f(@NotNull com.disney.wdpro.hawkeye.domain.products.repository.e repository, @NotNull MADispatchers dispatchers, @NotNull os.e reporter) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return new com.disney.wdpro.hawkeye.domain.products.usecase.e(repository, dispatchers, reporter);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d g(@NotNull MADispatchers dispatchers, @NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.g productRepository, @NotNull o crashHelper, @NotNull os.a reporter) {
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(productRepository, "productRepository");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return new com.disney.wdpro.hawkeye.domain.media.mbp.usecase.e(dispatchers, productRepository, crashHelper, reporter);
    }
}
