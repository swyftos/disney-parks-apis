package p114i8;

import jp.tokyodisneyresort.portalapp.domain.apis.RadioNodeService;
import p139k7.b;

/* JADX INFO: compiled from: RadioNodeLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class d implements p022b7.d<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<RadioNodeService> f34443a;

    public d(b<RadioNodeService> bVar) {
        this.f34443a = bVar;
    }

    public static d a(b<RadioNodeService> bVar) {
        return new d(bVar);
    }

    public static c c(RadioNodeService radioNodeService) {
        return new c(radioNodeService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c(this.f34443a.get());
    }
}
