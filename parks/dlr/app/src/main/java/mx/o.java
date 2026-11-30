package mx;

import com.disney.wdpro.ma.coroutines.MADispatchers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lmx/o;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/guest/repository/g;", "hubGuestRepository", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "maDispatchers", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/i;", "a", "(Lcom/disney/wdpro/hawkeye/domain/guest/repository/g;Lcom/disney/wdpro/ma/coroutines/MADispatchers;)Lcom/disney/wdpro/hawkeye/domain/guest/usecase/i;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class o {
    public static final int $stable = 0;

    @NotNull
    public final com.disney.wdpro.hawkeye.domain.guest.usecase.i a(@NotNull com.disney.wdpro.hawkeye.domain.guest.repository.g hubGuestRepository, @NotNull MADispatchers maDispatchers) {
        Intrinsics.checkNotNullParameter(hubGuestRepository, "hubGuestRepository");
        Intrinsics.checkNotNullParameter(maDispatchers, "maDispatchers");
        return new com.disney.wdpro.hawkeye.domain.guest.usecase.j(hubGuestRepository, maDispatchers);
    }
}
