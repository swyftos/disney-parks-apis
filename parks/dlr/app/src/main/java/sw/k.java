package sw;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u00020\b2\u0011\u0010\u0007\u001a\r\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u00060\u0004H\u0001¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lsw/k;", "", "<init>", "()V", "", "Lms/a;", "Lkotlin/jvm/JvmSuppressWildcards;", "rules", "Lks/a;", "a", "(Ljava/util/Set;)Lks/a;", "ruleValidator", "Lls/b;", "repository", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "maDispatchers", "Lcom/disney/wdpro/hawkeye/domain/pin/usecase/a;", "b", "(Lks/a;Lls/b;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/pin/usecase/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k {
    public static final int $stable = 0;

    @NotNull
    public final ks.a a(@NotNull Set<ms.a> rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        return new ks.a(rules);
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.pin.usecase.a b(@NotNull ks.a ruleValidator, @NotNull ls.b repository, @NotNull MADispatchers maDispatchers) {
        Intrinsics.checkNotNullParameter(ruleValidator, "ruleValidator");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(maDispatchers, "maDispatchers");
        return new com.disney.wdpro.hawkeye.domain.pin.usecase.b(repository, ruleValidator, maDispatchers);
    }
}
