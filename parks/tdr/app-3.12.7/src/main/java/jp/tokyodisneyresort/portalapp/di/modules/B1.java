package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.ExperienceShareScreenStore;
import jp.tokyodisneyresort.portalapp.ui.experienceshare.ExperienceShareActivity;

/* JADX INFO: compiled from: ExperienceShareModule_ProvideExperienceShareScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class B1 implements p022b7.d<ExperienceShareScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3863w1 f37783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<ExperienceShareActivity> f37784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f37785c;

    public B1(C3863w1 c3863w1, p139k7.b<ExperienceShareActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f37783a = c3863w1;
        this.f37784b = bVar;
        this.f37785c = bVar2;
    }

    public static B1 a(C3863w1 c3863w1, p139k7.b<ExperienceShareActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new B1(c3863w1, bVar, bVar2);
    }

    public static ExperienceShareScreenStore c(C3863w1 c3863w1, ExperienceShareActivity experienceShareActivity, androidx.lifecycle.K.b bVar) {
        return (ExperienceShareScreenStore) p022b7.g.e(c3863w1.b(experienceShareActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ExperienceShareScreenStore get() {
        return c(this.f37783a, this.f37784b.get(), this.f37785c.get());
    }
}
