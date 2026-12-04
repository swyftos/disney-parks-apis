package p071x9;

import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderConflictScreenStore;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderConflictActivity;
import p066w8.d;
import p070x8.N1;

/* JADX INFO: renamed from: x9.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderConflictActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C1872e {
    public static void a(MobileOrderConflictActivity mobileOrderConflictActivity, N1 n1) {
        mobileOrderConflictActivity.actionCreate = n1;
    }

    public static void b(MobileOrderConflictActivity mobileOrderConflictActivity, d dVar) {
        mobileOrderConflictActivity.dispatcher = dVar;
    }

    public static void c(MobileOrderConflictActivity mobileOrderConflictActivity, MobileOrderConflictScreenStore mobileOrderConflictScreenStore) {
        mobileOrderConflictActivity.store = mobileOrderConflictScreenStore;
    }
}
