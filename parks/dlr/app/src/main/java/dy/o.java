package dy;

import com.disney.wdpro.hawkeye.ui.link.pairing.HawkeyePairingFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Ldy/o;", "", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingFragment;", "pairingFragment", "", "a", "(Lcom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingFragment;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface o {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Ldy/o$a;", "", "Ldy/g;", "paringFragmentModule", "b", "(Ldy/g;)Ldy/o$a;", "Llu/a;", "permissionsModule", "a", "(Llu/a;)Ldy/o$a;", "Ldy/o;", "build", "()Ldy/o;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        @NotNull
        a a(@NotNull lu.a permissionsModule);

        @NotNull
        a b(@NotNull g paringFragmentModule);

        @NotNull
        o build();
    }

    void a(@NotNull HawkeyePairingFragment pairingFragment);
}
