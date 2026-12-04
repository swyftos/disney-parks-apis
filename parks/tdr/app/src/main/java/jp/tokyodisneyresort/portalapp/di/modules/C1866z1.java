package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.ExperienceShareActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExperienceShareModule_ProvideExperienceShareScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1866z1 implements p015f7.d<ExperienceShareScreenStore> {
    private final C1821u1 a;
    private final p042o7.b<ExperienceShareActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1866z1(C1821u1 c1821u1, p042o7.b<ExperienceShareActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1821u1;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1866z1 a(C1821u1 c1821u1, p042o7.b<ExperienceShareActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1866z1(c1821u1, bVar, bVar2);
    }

    public static ExperienceShareScreenStore c(C1821u1 c1821u1, ExperienceShareActivity experienceShareActivity, androidx.lifecycle.K.b bVar) {
        return (ExperienceShareScreenStore) p015f7.g.e(c1821u1.b(experienceShareActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ExperienceShareScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
