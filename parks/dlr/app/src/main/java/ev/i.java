package ev;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\tJC\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u001a\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00120\u0010H\u0001¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lev/i;", "", "<init>", "()V", "Ltq/b;", "Lxq/a$b$a;", "configurationContentRepository", "Lhs/a;", "a", "(Ltq/b;)Lhs/a;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;", "tokensDao", "Lcu/m;", "productsResource", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lfu/k;", "", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/a;", "mbpTokensMapper", "Lhs/b;", "b", "(Lcom/disney/wdpro/hawkeye/domain/media/mbp/db/b;Lcu/m;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)Lhs/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i {
    public static final int $stable = 0;

    @NotNull
    public final hs.a a(@NotNull tq.b<xq.a.b.a> configurationContentRepository) {
        Intrinsics.checkNotNullParameter(configurationContentRepository, "configurationContentRepository");
        return new ly.a(configurationContentRepository);
    }

    @NotNull
    public final hs.b b(@NotNull com.disney.wdpro.hawkeye.domain.media.mbp.db.b tokensDao, @NotNull cu.m productsResource, @NotNull o crashHelper, @NotNull ModelMapper<fu.k, List<com.disney.wdpro.hawkeye.domain.media.mbp.db.a>> mbpTokensMapper) {
        Intrinsics.checkNotNullParameter(tokensDao, "tokensDao");
        Intrinsics.checkNotNullParameter(productsResource, "productsResource");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(mbpTokensMapper, "mbpTokensMapper");
        return new hs.c(tokensDao, productsResource, mbpTokensMapper, crashHelper);
    }
}
