package ev;

import com.disney.wdpro.analytics.o;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lev/l;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headless", "Lhs/b;", "mbpTokensRepository", "Lhs/a;", "mbpConfigurationRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Los/b;", "reporter", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;", "b", "(Lcom/disney/wdpro/hawkeye/headless/api/c;Lhs/b;Lhs/a;Lcom/disney/wdpro/analytics/o;Los/b;)Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/k;", "Lsu/h;", "a", "(Lsu/h;)Los/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l {
    public static final int $stable = 0;

    @NotNull
    public final os.b a(@NotNull su.h reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return reporter;
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.k b(@NotNull com.disney.wdpro.hawkeye.headless.api.c headless, @NotNull hs.b mbpTokensRepository, @NotNull hs.a mbpConfigurationRepository, @NotNull o crashHelper, @NotNull os.b reporter) {
        Intrinsics.checkNotNullParameter(headless, "headless");
        Intrinsics.checkNotNullParameter(mbpTokensRepository, "mbpTokensRepository");
        Intrinsics.checkNotNullParameter(mbpConfigurationRepository, "mbpConfigurationRepository");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return new com.disney.wdpro.hawkeye.domain.media.mbp.usecase.l(headless, mbpTokensRepository, mbpConfigurationRepository, crashHelper, reporter);
    }
}
