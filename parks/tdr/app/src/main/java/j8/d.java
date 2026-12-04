package j8;

import jp.tokyodisneyresort.portalapp.domain.apis.RadioNodeService;

/* JADX INFO: compiled from: RadioNodeLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class d implements p015f7.d<c> {
    private final p042o7.b<RadioNodeService> a;

    public d(p042o7.b<RadioNodeService> bVar) {
        this.a = bVar;
    }

    public static d a(p042o7.b<RadioNodeService> bVar) {
        return new d(bVar);
    }

    public static c c(RadioNodeService radioNodeService) {
        return new c(radioNodeService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c(this.a.get());
    }
}
