package p001aa;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.ConvenienceStoreFragment;
import p066w8.d;
import p070x8.C1741h3;
import w7.U;

/* JADX INFO: renamed from: aa.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConvenienceStoreFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0635e {
    public static void a(ConvenienceStoreFragment convenienceStoreFragment, d dVar) {
        convenienceStoreFragment.dispatcher = dVar;
    }

    public static void b(ConvenienceStoreFragment convenienceStoreFragment, U u) {
        convenienceStoreFragment.gaTracker = u;
    }

    public static void c(ConvenienceStoreFragment convenienceStoreFragment, C1741h3 c1741h3) {
        convenienceStoreFragment.sharedActionCreator = c1741h3;
    }

    public static void d(ConvenienceStoreFragment convenienceStoreFragment, PhotoScreenStore photoScreenStore) {
        convenienceStoreFragment.sharedStore = photoScreenStore;
    }
}
