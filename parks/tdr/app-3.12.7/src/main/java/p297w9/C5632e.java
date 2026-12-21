package p297w9;

import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderConflictScreenStore;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderConflictActivity;
import p283v8.d;
import p296w8.Y1;

/* JADX INFO: renamed from: w9.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderConflictActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C5632e {
    public static void a(MobileOrderConflictActivity mobileOrderConflictActivity, Y1 y10) {
        mobileOrderConflictActivity.actionCreate = y10;
    }

    public static void b(MobileOrderConflictActivity mobileOrderConflictActivity, d dVar) {
        mobileOrderConflictActivity.dispatcher = dVar;
    }

    public static void c(MobileOrderConflictActivity mobileOrderConflictActivity, MobileOrderConflictScreenStore mobileOrderConflictScreenStore) {
        mobileOrderConflictActivity.store = mobileOrderConflictScreenStore;
    }
}
