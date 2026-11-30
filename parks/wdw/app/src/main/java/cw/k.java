package cw;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcw/k;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/theme/repository/b;", "repo", "Lcom/disney/wdpro/hawkeye/domain/theme/repository/a;", "b", "(Lcom/disney/wdpro/hawkeye/domain/theme/repository/b;)Lcom/disney/wdpro/hawkeye/domain/theme/repository/a;", "Let/a;", "mapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lsu/w;", "", "Lft/a;", "c", "(Let/a;)Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/b;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/a;", "a", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/b;)Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k {
    public static final int $stable = 0;

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest_products.repository.a a(@NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.b repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return repo;
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.theme.repository.a b(@NotNull com.disney.wdpro.hawkeye.domain.theme.repository.b repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return repo;
    }

    @NotNull
    public final ModelMapper<su.w, List<ft.a>> c(@NotNull et.a mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }
}
