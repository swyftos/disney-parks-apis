package S7;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationExperienceShareService;
import jp.tokyodisneyresort.portalapp.domain.apis.ExperienceShareService;
import p015f7.d;

/* JADX INFO: compiled from: ExperienceShareLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c implements d<b> {
    private final p042o7.b<ExperienceShareService> a;
    private final p042o7.b<AuthorizationExperienceShareService> b;

    public c(p042o7.b<ExperienceShareService> bVar, p042o7.b<AuthorizationExperienceShareService> bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public static c a(p042o7.b<ExperienceShareService> bVar, p042o7.b<AuthorizationExperienceShareService> bVar2) {
        return new c(bVar, bVar2);
    }

    public static b c(ExperienceShareService experienceShareService, AuthorizationExperienceShareService authorizationExperienceShareService) {
        return new b(experienceShareService, authorizationExperienceShareService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.a.get(), this.b.get());
    }
}
