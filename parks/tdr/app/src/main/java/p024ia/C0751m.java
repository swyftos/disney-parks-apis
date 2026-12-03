package p024ia;

import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessAuthorizeFragment;
import p066w8.d;
import p070x8.C1802o3;

/* JADX INFO: renamed from: ia.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessAuthorizeFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0751m {
    public static void a(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, C1802o3 c1802o3) {
        premierAccessAuthorizeFragment.actionCreator = c1802o3;
    }

    public static void b(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, d dVar) {
        premierAccessAuthorizeFragment.dispatcher = dVar;
    }

    public static void c(PremierAccessAuthorizeFragment premierAccessAuthorizeFragment, PremierAccessScreenStore premierAccessScreenStore) {
        premierAccessAuthorizeFragment.sharedStore = premierAccessScreenStore;
    }
}
