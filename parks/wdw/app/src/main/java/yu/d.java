package yu;

import com.disney.wdpro.hawkeye.ui.common.permissions.HawkeyeFTUEPermissionsModalInput;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class d implements jm0.e<dv.e.a> {
    private final j<dv.b> contractProvider;
    private final j<HawkeyeFTUEPermissionsModalInput> inputProvider;
    private final a module;

    private d(a aVar, j<dv.b> jVar, j<HawkeyeFTUEPermissionsModalInput> jVar2) {
        this.module = aVar;
        this.contractProvider = jVar;
        this.inputProvider = jVar2;
    }

    public static d a(a aVar, j<dv.b> jVar, j<HawkeyeFTUEPermissionsModalInput> jVar2) {
        return new d(aVar, jVar, jVar2);
    }

    public static dv.e.a c(a aVar, dv.b bVar, HawkeyeFTUEPermissionsModalInput hawkeyeFTUEPermissionsModalInput) {
        return (dv.e.a) i.e(aVar.c(bVar, hawkeyeFTUEPermissionsModalInput));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public dv.e.a get() {
        return c(this.module, (dv.b) this.contractProvider.get(), (HawkeyeFTUEPermissionsModalInput) this.inputProvider.get());
    }
}
