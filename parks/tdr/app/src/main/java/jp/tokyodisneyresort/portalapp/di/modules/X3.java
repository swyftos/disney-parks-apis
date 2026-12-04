package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.NicknameChangeScreenStore;
import jp.tokyodisneyresort.portalapp.ui.nicknamechange.NicknameChangeActivity;

/* JADX INFO: compiled from: NicknameChangeScreenModule_ProvideNicknameChangeScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X3 implements p015f7.d<NicknameChangeScreenStore> {
    private final V3 a;
    private final p042o7.b<NicknameChangeActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public X3(V3 v3, p042o7.b<NicknameChangeActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = v3;
        this.b = bVar;
        this.c = bVar2;
    }

    public static X3 a(V3 v3, p042o7.b<NicknameChangeActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new X3(v3, bVar, bVar2);
    }

    public static NicknameChangeScreenStore c(V3 v3, NicknameChangeActivity nicknameChangeActivity, androidx.lifecycle.K.b bVar) {
        return (NicknameChangeScreenStore) p015f7.g.e(v3.b(nicknameChangeActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NicknameChangeScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
