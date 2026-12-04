package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.AvatarSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.avatar.AvatarSelectActivity;

/* JADX INFO: compiled from: AvatarSelectModule_ProvideAvatarSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class F0 implements p015f7.d<AvatarSelectScreenStore> {
    private final D0 a;
    private final p042o7.b<AvatarSelectActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public F0(D0 d0, p042o7.b<AvatarSelectActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = d0;
        this.b = bVar;
        this.c = bVar2;
    }

    public static F0 a(D0 d0, p042o7.b<AvatarSelectActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new F0(d0, bVar, bVar2);
    }

    public static AvatarSelectScreenStore c(D0 d0, AvatarSelectActivity avatarSelectActivity, androidx.lifecycle.K.b bVar) {
        return (AvatarSelectScreenStore) p015f7.g.e(d0.b(avatarSelectActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AvatarSelectScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
