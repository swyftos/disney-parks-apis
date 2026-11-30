package dy;

import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ldy/a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/h;", "repo", "Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/g;", "a", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/h;)Lcom/disney/wdpro/hawkeye/domain/guest_products/repository/g;", "Lsu/d;", "reporter", "Los/a;", "c", "(Lsu/d;)Los/a;", "Lcs/a;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "b", "()Lcs/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest_products.repository.g a(@NotNull com.disney.wdpro.hawkeye.domain.guest_products.repository.h repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return repo;
    }

    @NotNull
    public final cs.a<HawkeyeMagicBandPlusDetails> b() {
        return new cs.b(30L);
    }

    @NotNull
    public final os.a c(@NotNull su.d reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return reporter;
    }
}
