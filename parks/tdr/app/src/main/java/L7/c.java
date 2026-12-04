package L7;

import jp.tokyodisneyresort.portalapp.domain.apis.AvatarService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenAvatarService;
import p015f7.d;

/* JADX INFO: compiled from: AvatarLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c implements d<b> {
    private final p042o7.b<AvatarService> a;
    private final p042o7.b<CtokenAvatarService> b;

    public c(p042o7.b<AvatarService> bVar, p042o7.b<CtokenAvatarService> bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public static c a(p042o7.b<AvatarService> bVar, p042o7.b<CtokenAvatarService> bVar2) {
        return new c(bVar, bVar2);
    }

    public static b c(AvatarService avatarService, CtokenAvatarService ctokenAvatarService) {
        return new b(avatarService, ctokenAvatarService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.a.get(), this.b.get());
    }
}
