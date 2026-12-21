package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTimeSelectFragment;

/* JADX INFO: compiled from: PremierAccessTimeSelectScreenModule_ProvidePremierAccessTimeSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class D5 implements p022b7.d<ContentTimeSelectScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B5 f37820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<PremierAccessTimeSelectFragment> f37821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<D8.b> f37822c;

    public D5(B5 b10, p139k7.b<PremierAccessTimeSelectFragment> bVar, p139k7.b<D8.b> bVar2) {
        this.f37820a = b10;
        this.f37821b = bVar;
        this.f37822c = bVar2;
    }

    public static D5 a(B5 b10, p139k7.b<PremierAccessTimeSelectFragment> bVar, p139k7.b<D8.b> bVar2) {
        return new D5(b10, bVar, bVar2);
    }

    public static ContentTimeSelectScreenStore c(B5 b10, PremierAccessTimeSelectFragment premierAccessTimeSelectFragment, D8.b bVar) {
        return (ContentTimeSelectScreenStore) p022b7.g.e(b10.b(premierAccessTimeSelectFragment, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContentTimeSelectScreenStore get() {
        return c(this.f37820a, this.f37821b.get(), this.f37822c.get());
    }
}
