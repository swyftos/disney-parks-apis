package lu;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.hawkeye.ui.common.permissions.HawkeyeFTUEPermissionsModalInput;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Llu/a;", "", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "Lqu/b;", "a", "()Lqu/b;", "Lcom/disney/wdpro/hawkeye/ui/common/permissions/HawkeyeFTUEPermissionsModalInput;", "b", "()Lcom/disney/wdpro/hawkeye/ui/common/permissions/HawkeyeFTUEPermissionsModalInput;", "contract", "input", "Lqu/e$a;", "c", "(Lqu/b;Lcom/disney/wdpro/hawkeye/ui/common/permissions/HawkeyeFTUEPermissionsModalInput;)Lqu/e$a;", "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private static final String HAWKEYE_MB_PLUS_LOB_ID = "MagicBandPlus";

    @NotNull
    private final Fragment fragment;
    public static final int $stable = 8;

    public a(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @NotNull
    public final qu.b a() {
        return new qu.b();
    }

    @NotNull
    public final HawkeyeFTUEPermissionsModalInput b() {
        return new HawkeyeFTUEPermissionsModalInput("ftue_start_lob", HAWKEYE_MB_PLUS_LOB_ID);
    }

    @NotNull
    public final qu.e.a c(@NotNull qu.b contract, @NotNull HawkeyeFTUEPermissionsModalInput input) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(input, "input");
        return new qu.e.a(this.fragment, contract, input);
    }
}
