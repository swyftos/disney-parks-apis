package I7;

import jp.tokyodisneyresort.portalapp.domain.apis.AvatarService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenAvatarService;
import p022b7.d;

/* JADX INFO: compiled from: AvatarLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c implements d<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<AvatarService> f2976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<CtokenAvatarService> f2977b;

    public c(p139k7.b<AvatarService> bVar, p139k7.b<CtokenAvatarService> bVar2) {
        this.f2976a = bVar;
        this.f2977b = bVar2;
    }

    public static c a(p139k7.b<AvatarService> bVar, p139k7.b<CtokenAvatarService> bVar2) {
        return new c(bVar, bVar2);
    }

    public static b c(AvatarService avatarService, CtokenAvatarService ctokenAvatarService) {
        return new b(avatarService, ctokenAvatarService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.f2976a.get(), this.f2977b.get());
    }
}
