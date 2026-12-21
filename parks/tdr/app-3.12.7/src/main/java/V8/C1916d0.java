package V8;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestInfoActivity;

/* JADX INFO: renamed from: V8.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestInfoActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C1916d0 {
    public static void a(EntryRequestInfoActivity entryRequestInfoActivity, p296w8.M m10) {
        entryRequestInfoActivity.actionCreator = m10;
    }

    public static void b(EntryRequestInfoActivity entryRequestInfoActivity, p283v8.d dVar) {
        entryRequestInfoActivity.dispatcher = dVar;
    }

    public static void c(EntryRequestInfoActivity entryRequestInfoActivity, EntryRequestInfoScreenStore entryRequestInfoScreenStore) {
        entryRequestInfoActivity.sharedStore = entryRequestInfoScreenStore;
    }
}
