package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.DebugSettingsScreenStore;
import jp.tokyodisneyresort.portalapp.ui.otherInformation.DebugSettingsActivity;

/* JADX INFO: compiled from: DebugSettingsScreenModule_ProvideDebugSettingsScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class S0 implements p022b7.d<DebugSettingsScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q0 f37988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<DebugSettingsActivity> f37989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f37990c;

    public S0(Q0 q10, p139k7.b<DebugSettingsActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f37988a = q10;
        this.f37989b = bVar;
        this.f37990c = bVar2;
    }

    public static S0 a(Q0 q10, p139k7.b<DebugSettingsActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new S0(q10, bVar, bVar2);
    }

    public static DebugSettingsScreenStore c(Q0 q10, DebugSettingsActivity debugSettingsActivity, androidx.lifecycle.K.b bVar) {
        return (DebugSettingsScreenStore) p022b7.g.e(q10.b(debugSettingsActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DebugSettingsScreenStore get() {
        return c(this.f37988a, this.f37989b.get(), this.f37990c.get());
    }
}
