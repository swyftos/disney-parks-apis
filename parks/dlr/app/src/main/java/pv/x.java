package pv;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0004H\u0001¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lpv/x;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/theme/repository/a;", "repo", "Lts/a;", "a", "(Lcom/disney/wdpro/hawkeye/domain/theme/repository/a;)Lts/a;", "Lcom/disney/wdpro/hawkeye/domain/media/a;", "getProducts", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "dispatchers", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/f;", "b", "(Lcom/disney/wdpro/hawkeye/domain/media/a;Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/f;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "f", "(Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/a;", "productRepository", "maDispatchers", "Los/c;", "reporter", "d", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/a;Lcom/disney/wdpro/ma/coroutines/MADispatchers;Los/c;)Lcom/disney/wdpro/hawkeye/domain/media/a;", "Lsu/d;", "manageReporter", "c", "(Lsu/d;)Los/c;", "uploadNewMbpThemeToBandUseCase", "mbpAssetRepository", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/h;", "e", "(Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;Lcom/disney/wdpro/hawkeye/domain/theme/repository/a;)Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/h;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class x {
    public static final int $stable = 0;

    @NotNull
    public final ts.a a(@NotNull com.disney.wdpro.hawkeye.domain.theme.repository.a repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return new ts.b(repo);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.f b(@NotNull com.disney.wdpro.hawkeye.domain.media.a getProducts, @NotNull com.disney.wdpro.hawkeye.headless.api.c headlessApi, @NotNull MADispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(getProducts, "getProducts");
        Intrinsics.checkNotNullParameter(headlessApi, "headlessApi");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        return new com.disney.wdpro.hawkeye.domain.media.mbp.usecase.g(getProducts, headlessApi, dispatchers);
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
    public final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h e(@NotNull com.disney.wdpro.hawkeye.domain.mbp.update.b uploadNewMbpThemeToBandUseCase, @NotNull com.disney.wdpro.hawkeye.domain.theme.repository.a mbpAssetRepository) {
        Intrinsics.checkNotNullParameter(uploadNewMbpThemeToBandUseCase, "uploadNewMbpThemeToBandUseCase");
        Intrinsics.checkNotNullParameter(mbpAssetRepository, "mbpAssetRepository");
        return new com.disney.wdpro.hawkeye.domain.media.mbp.usecase.i(uploadNewMbpThemeToBandUseCase, mbpAssetRepository);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.mbp.update.b f(@NotNull com.disney.wdpro.hawkeye.headless.api.c headlessApi, @NotNull MADispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(headlessApi, "headlessApi");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        return new com.disney.wdpro.hawkeye.domain.mbp.update.b(dispatchers, headlessApi);
    }
}
