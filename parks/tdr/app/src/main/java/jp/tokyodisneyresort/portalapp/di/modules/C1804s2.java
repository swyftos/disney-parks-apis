package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.JoinGroupIdStore;
import jp.tokyodisneyresort.portalapp.ui.user.JoinGroupIdActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JoinGroupIdModule_ProvideJoinGroupIdStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1804s2 implements p015f7.d<JoinGroupIdStore> {
    private final C1787q2 a;
    private final p042o7.b<JoinGroupIdActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1804s2(C1787q2 c1787q2, p042o7.b<JoinGroupIdActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1787q2;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1804s2 a(C1787q2 c1787q2, p042o7.b<JoinGroupIdActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1804s2(c1787q2, bVar, bVar2);
    }

    public static JoinGroupIdStore c(C1787q2 c1787q2, JoinGroupIdActivity joinGroupIdActivity, androidx.lifecycle.K.b bVar) {
        return (JoinGroupIdStore) p015f7.g.e(c1787q2.b(joinGroupIdActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public JoinGroupIdStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
