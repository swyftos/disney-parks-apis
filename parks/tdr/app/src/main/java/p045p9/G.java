package p045p9;

import f7.d;
import jp.tokyodisneyresort.portalapp.flux.stores.BuyTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import o7.b;
import p070x8.C1814p;
import w7.U;

/* JADX INFO: compiled from: BuyTabScreenDelegateImp_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class G implements d<F> {
    private final b<BuyTabScreenStore> a;
    private final b<C1814p> b;
    private final b<p066w8.d> c;
    private final b<LocationStoreWrapper> d;
    private final b<U> e;

    public G(b<BuyTabScreenStore> bVar, b<C1814p> bVar2, b<p066w8.d> bVar3, b<LocationStoreWrapper> bVar4, b<U> bVar5) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = bVar4;
        this.e = bVar5;
    }

    public static G a(b<BuyTabScreenStore> bVar, b<C1814p> bVar2, b<p066w8.d> bVar3, b<LocationStoreWrapper> bVar4, b<U> bVar5) {
        return new G(bVar, bVar2, bVar3, bVar4, bVar5);
    }

    public static F c() {
        return new F();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public F get() {
        F fC = c();
        H.e(fC, (BuyTabScreenStore) this.a.get());
        H.a(fC, (C1814p) this.b.get());
        H.b(fC, (p066w8.d) this.c.get());
        H.d(fC, (LocationStoreWrapper) this.d.get());
        H.c(fC, (U) this.e.get());
        return fC;
    }
}
