package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassTimeSelectFragment;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.u7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StandbyPassTimeSelectScreenModule_ProvideStandbyPassTimeSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3851u7 implements p022b7.d<ContentTimeSelectScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3842t7 f38322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<StandbyPassTimeSelectFragment> f38323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<D8.b> f38324c;

    public C3851u7(C3842t7 c3842t7, p139k7.b<StandbyPassTimeSelectFragment> bVar, p139k7.b<D8.b> bVar2) {
        this.f38322a = c3842t7;
        this.f38323b = bVar;
        this.f38324c = bVar2;
    }

    public static C3851u7 a(C3842t7 c3842t7, p139k7.b<StandbyPassTimeSelectFragment> bVar, p139k7.b<D8.b> bVar2) {
        return new C3851u7(c3842t7, bVar, bVar2);
    }

    public static ContentTimeSelectScreenStore c(C3842t7 c3842t7, StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, D8.b bVar) {
        return (ContentTimeSelectScreenStore) p022b7.g.e(c3842t7.a(standbyPassTimeSelectFragment, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContentTimeSelectScreenStore get() {
        return c(this.f38322a, this.f38323b.get(), this.f38324c.get());
    }
}
