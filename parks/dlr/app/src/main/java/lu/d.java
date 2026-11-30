package lu;

import com.disney.wdpro.hawkeye.ui.common.permissions.HawkeyeFTUEPermissionsModalInput;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class d implements tk0.e<qu.e.a> {
    private final j<qu.b> contractProvider;
    private final j<HawkeyeFTUEPermissionsModalInput> inputProvider;
    private final a module;

    private d(a aVar, j<qu.b> jVar, j<HawkeyeFTUEPermissionsModalInput> jVar2) {
        this.module = aVar;
        this.contractProvider = jVar;
        this.inputProvider = jVar2;
    }

    public static d a(a aVar, j<qu.b> jVar, j<HawkeyeFTUEPermissionsModalInput> jVar2) {
        return new d(aVar, jVar, jVar2);
    }

    public static qu.e.a c(a aVar, qu.b bVar, HawkeyeFTUEPermissionsModalInput hawkeyeFTUEPermissionsModalInput) {
        return (qu.e.a) i.e(aVar.c(bVar, hawkeyeFTUEPermissionsModalInput));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qu.e.a get() {
        return c(this.module, (qu.b) this.contractProvider.get(), (HawkeyeFTUEPermissionsModalInput) this.inputProvider.get());
    }
}
