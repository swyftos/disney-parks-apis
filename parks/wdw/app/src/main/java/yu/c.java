package yu;

import com.disney.wdpro.hawkeye.ui.common.permissions.HawkeyeFTUEPermissionsModalInput;
import jm0.i;

/* JADX INFO: loaded from: classes37.dex */
public final class c implements jm0.e<HawkeyeFTUEPermissionsModalInput> {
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
