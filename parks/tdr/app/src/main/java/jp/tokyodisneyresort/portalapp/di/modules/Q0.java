package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.DebugSettingsScreenStore;
import jp.tokyodisneyresort.portalapp.ui.otherInformation.DebugSettingsActivity;

/* JADX INFO: compiled from: DebugSettingsScreenModule_ProvideDebugSettingsScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Q0 implements p015f7.d<DebugSettingsScreenStore> {
    private final O0 a;
    private final p042o7.b<DebugSettingsActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public Q0(O0 o0, p042o7.b<DebugSettingsActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = o0;
        this.b = bVar;
        this.c = bVar2;
    }

    public static Q0 a(O0 o0, p042o7.b<DebugSettingsActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new Q0(o0, bVar, bVar2);
    }

    public static DebugSettingsScreenStore c(O0 o0, DebugSettingsActivity debugSettingsActivity, androidx.lifecycle.K.b bVar) {
        return (DebugSettingsScreenStore) p015f7.g.e(o0.b(debugSettingsActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DebugSettingsScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
