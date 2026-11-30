package lu;

import com.disney.wdpro.hawkeye.ui.common.permissions.HawkeyeFTUEPermissionsModalInput;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class c implements tk0.e<HawkeyeFTUEPermissionsModalInput> {
    private final a module;

    private c(a aVar) {
        this.module = aVar;
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static HawkeyeFTUEPermissionsModalInput c(a aVar) {
        return (HawkeyeFTUEPermissionsModalInput) i.e(aVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeFTUEPermissionsModalInput get() {
        return c(this.module);
    }
}
