package sx;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lsx/a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/d;", "guestProductRepository", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Lcom/disney/wdpro/hawkeye/domain/guest_products/usecase/a;", "e", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/d;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/guest_products/usecase/a;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/b;", "repository", "maDispatchers", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/e;", "c", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/b;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/guest/usecase/e;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/usecase/c;", "a", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/d;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/guest_products/usecase/c;", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/c;", "repo", "b", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/c;)Lcom/disney/wdpro/hawkeye/domain/guest/repository/b;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/e;", "d", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/e;)Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/d;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest_products.usecase.c a(@NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.d guestProductRepository, @NotNull MADispatchers maDispatchers) {
        Intrinsics.checkNotNullParameter(guestProductRepository, "guestProductRepository");
        Intrinsics.checkNotNullParameter(maDispatchers, "maDispatchers");
        return new com.disney.wdpro.hawkeye.domain.guest_products.usecase.d(guestProductRepository, maDispatchers);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest.repository.b b(@NotNull com.disney.wdpro.hawkeye.domain.guest.repository.c repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return repo;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest.usecase.e c(@NotNull com.disney.wdpro.hawkeye.domain.guest.repository.b repository, @NotNull MADispatchers maDispatchers) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(maDispatchers, "maDispatchers");
        return new com.disney.wdpro.hawkeye.domain.guest.usecase.f(repository, maDispatchers);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest_products.repository.d d(@NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.e repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return repo;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest_products.usecase.a e(@NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.d guestProductRepository, @NotNull MADispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(guestProductRepository, "guestProductRepository");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        return new com.disney.wdpro.hawkeye.domain.guest_products.usecase.b(guestProductRepository, dispatchers);
    }
}
