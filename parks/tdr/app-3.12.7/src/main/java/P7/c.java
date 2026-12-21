package P7;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationExperienceShareService;
import jp.tokyodisneyresort.portalapp.domain.apis.ExperienceShareService;
import p022b7.d;

/* JADX INFO: compiled from: ExperienceShareLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c implements d<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<ExperienceShareService> f9877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<AuthorizationExperienceShareService> f9878b;

    public c(p139k7.b<ExperienceShareService> bVar, p139k7.b<AuthorizationExperienceShareService> bVar2) {
        this.f9877a = bVar;
        this.f9878b = bVar2;
    }

    public static c a(p139k7.b<ExperienceShareService> bVar, p139k7.b<AuthorizationExperienceShareService> bVar2) {
        return new c(bVar, bVar2);
    }

    public static b c(ExperienceShareService experienceShareService, AuthorizationExperienceShareService authorizationExperienceShareService) {
        return new b(experienceShareService, authorizationExperienceShareService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.f9877a.get(), this.f9878b.get());
    }
}
