package ev;

import com.disney.wdpro.analytics.o;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lev/a;", "", "<init>", "()V", "Ltq/b;", "Lxq/a;", "configurationRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lxq/a$b$a;", "a", "(Ltq/b;Lcom/disney/wdpro/analytics/o;)Ltq/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final tq.b<xq.a.b.a> a(@NotNull tq.b<xq.a> configurationRepository, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new or.a(configurationRepository, crashHelper);
    }
}
