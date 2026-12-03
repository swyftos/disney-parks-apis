package p063v9;

import f7.d;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PlayTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import o7.b;
import p070x8.C1787l3;
import w7.U;

/* JADX INFO: compiled from: PlayTabScreenDelegateImp_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class B implements d<A> {
    private final b<PlayTabScreenStore> a;
    private final b<C1787l3> b;
    private final b<p066w8.d> c;
    private final b<LocationStoreWrapper> d;
    private final b<UserStoreWrapper> e;
    private final b<U> f;

    public B(b<PlayTabScreenStore> bVar, b<C1787l3> bVar2, b<p066w8.d> bVar3, b<LocationStoreWrapper> bVar4, b<UserStoreWrapper> bVar5, b<U> bVar6) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = bVar4;
        this.e = bVar5;
        this.f = bVar6;
    }

    public static B a(b<PlayTabScreenStore> bVar, b<C1787l3> bVar2, b<p066w8.d> bVar3, b<LocationStoreWrapper> bVar4, b<UserStoreWrapper> bVar5, b<U> bVar6) {
        return new B(bVar, bVar2, bVar3, bVar4, bVar5, bVar6);
    }

    public static A c() {
        return new A();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public A get() {
        A aC = c();
        C.e(aC, (PlayTabScreenStore) this.a.get());
        C.a(aC, (C1787l3) this.b.get());
        C.b(aC, (p066w8.d) this.c.get());
        C.d(aC, (LocationStoreWrapper) this.d.get());
        C.f(aC, (UserStoreWrapper) this.e.get());
        C.c(aC, (U) this.f.get());
        return aC;
    }
}
