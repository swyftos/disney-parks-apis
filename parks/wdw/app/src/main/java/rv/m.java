package rv;

import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lrv/m;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headless", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/b;", "mbpTokensRepository", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/a;", "mbpConfigurationRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lbt/b;", "reporter", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;", "d", "(Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/b;Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/a;Lcom/disney/wdpro/analytics/o;Lbt/b;)Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;", "Lfv/h;", "c", "(Lfv/h;)Lbt/b;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/a;", "a", "(Lcom/disney/wdpro/hawkeye/domain/media/mbp/repository/a;Lcom/disney/wdpro/hawkeye/headless/api/c;)Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/a;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;", "tokensDao", "getMbpWithTokensExpiring", "Lbt/e;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/e;", "e", "(Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/a;Lcom/disney/wdpro/analytics/o;Lbt/e;)Lcom/disney/wdpro/hawkeye/domain/media/mbp/token/e;", "b", "(Lfv/h;)Lbt/e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final com.disney.wdpro.hawkeye.domain.media.mbp.token.a a(@NotNull com.disney.wdpro.hawkeye.domain.media.mbp.repository.a mbpConfigurationRepository, @NotNull com.disney.wdpro.hawkeye.headless.api.c headless) {
        Intrinsics.checkNotNullParameter(mbpConfigurationRepository, "mbpConfigurationRepository");
        Intrinsics.checkNotNullParameter(headless, "headless");
        return new com.disney.wdpro.hawkeye.domain.media.mbp.token.a(mbpConfigurationRepository, headless);
    }

    @NotNull
    public final bt.e b(@NotNull fv.h reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return reporter;
    }

    @NotNull
    public final bt.b c(@NotNull fv.h reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return reporter;
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k d(@NotNull com.disney.wdpro.hawkeye.headless.api.c headless, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.repository.b mbpTokensRepository, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.repository.a mbpConfigurationRepository, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull bt.b reporter) {
        Intrinsics.checkNotNullParameter(headless, "headless");
        Intrinsics.checkNotNullParameter(mbpTokensRepository, "mbpTokensRepository");
        Intrinsics.checkNotNullParameter(mbpConfigurationRepository, "mbpConfigurationRepository");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return new com.disney.wdpro.hawkeye.domain.media.mbp.usecase.l(headless, mbpTokensRepository, mbpConfigurationRepository, crashHelper, reporter);
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.hawkeye.domain.media.mbp.token.e e(@NotNull com.disney.wdpro.hawkeye.headless.api.c headless, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.db.b tokensDao, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.token.a getMbpWithTokensExpiring, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull bt.e reporter) {
        Intrinsics.checkNotNullParameter(headless, "headless");
        Intrinsics.checkNotNullParameter(tokensDao, "tokensDao");
        Intrinsics.checkNotNullParameter(getMbpWithTokensExpiring, "getMbpWithTokensExpiring");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return new com.disney.wdpro.hawkeye.domain.media.mbp.token.e(headless, tokensDao, getMbpWithTokensExpiring, crashHelper, reporter);
    }
}
