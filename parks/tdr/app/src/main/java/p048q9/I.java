package p048q9;

import f7.d;
import jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import o7.b;
import p070x8.E;
import w7.U;

/* JADX INFO: compiled from: EatTabScreenDelegateImp_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class I implements d<H> {
    private final b<EatTabScreenStore> a;
    private final b<E> b;
    private final b<p066w8.d> c;
    private final b<LocationStoreWrapper> d;
    private final b<UserStoreWrapper> e;
    private final b<U> f;

    public I(b<EatTabScreenStore> bVar, b<E> bVar2, b<p066w8.d> bVar3, b<LocationStoreWrapper> bVar4, b<UserStoreWrapper> bVar5, b<U> bVar6) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = bVar4;
        this.e = bVar5;
        this.f = bVar6;
    }

    public static I a(b<EatTabScreenStore> bVar, b<E> bVar2, b<p066w8.d> bVar3, b<LocationStoreWrapper> bVar4, b<UserStoreWrapper> bVar5, b<U> bVar6) {
        return new I(bVar, bVar2, bVar3, bVar4, bVar5, bVar6);
    }

    public static H c() {
        return new H();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public H get() {
        H hC = c();
        J.e(hC, (EatTabScreenStore) this.a.get());
        J.a(hC, (E) this.b.get());
        J.b(hC, (p066w8.d) this.c.get());
        J.d(hC, (LocationStoreWrapper) this.d.get());
        J.f(hC, (UserStoreWrapper) this.e.get());
        J.c(hC, (U) this.f.get());
        return hC;
    }
}
