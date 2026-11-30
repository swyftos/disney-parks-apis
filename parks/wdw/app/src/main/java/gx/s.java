package gx;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0001\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lgx/s;", "", "Lix/b;", uy.c.MEDIA_TYPE, "<init>", "(Lix/b;)V", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/b;", "productRepository", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "maDispatchers", "Lbt/c;", "reporter", "Lcom/disney/wdpro/hawkeye/domain/media/a;", "a", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/b;Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lbt/c;)Lcom/disney/wdpro/hawkeye/domain/media/a;", "Lfv/d;", "manageReporter", "b", "(Lfv/d;)Lbt/c;", "Lbt/f;", "c", "(Lfv/d;)Lbt/f;", "Lcom/disney/wdpro/hawkeye/domain/products/repository/e;", "repository", "dispatchers", "Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "d", "(Lcom/disney/wdpro/hawkeye/domain/products/repository/e;Lcom/disney/wdpro/ma/coroutines/MADispatchers;Lbt/f;)Lcom/disney/wdpro/hawkeye/domain/products/usecase/d;", "Lix/b;", "getMediaType", "()Lix/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class s {
    public static final int $stable = 0;

    @NotNull
    private final ix.b mediaType;

    public s(@NotNull ix.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, uy.c.MEDIA_TYPE);
        this.mediaType = bVar;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.media.a a(@NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.b productRepository, @NotNull MADispatchers maDispatchers, @NotNull bt.c reporter) {
        Intrinsics.checkNotNullParameter(productRepository, "productRepository");
        Intrinsics.checkNotNullParameter(maDispatchers, "maDispatchers");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return new com.disney.wdpro.hawkeye.domain.media.b(productRepository, maDispatchers, reporter);
    }

    @NotNull
    public final bt.c b(@NotNull fv.d manageReporter) {
        Intrinsics.checkNotNullParameter(manageReporter, "manageReporter");
        return manageReporter;
    }

    @NotNull
    public final bt.f c(@NotNull fv.d reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return reporter;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.products.usecase.d d(@NotNull com.disney.wdpro.hawkeye.domain.products.repository.e repository, @NotNull MADispatchers dispatchers, @NotNull bt.f reporter) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return new com.disney.wdpro.hawkeye.domain.products.usecase.e(repository, dispatchers, reporter);
    }
}
