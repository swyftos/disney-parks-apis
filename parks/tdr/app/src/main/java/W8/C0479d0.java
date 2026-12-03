package W8;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestInfoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestInfoActivity;

/* JADX INFO: renamed from: W8.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestInfoActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0479d0 {
    public static void a(EntryRequestInfoActivity entryRequestInfoActivity, p070x8.M m) {
        entryRequestInfoActivity.actionCreator = m;
    }

    public static void b(EntryRequestInfoActivity entryRequestInfoActivity, p066w8.d dVar) {
        entryRequestInfoActivity.dispatcher = dVar;
    }

    public static void c(EntryRequestInfoActivity entryRequestInfoActivity, EntryRequestInfoScreenStore entryRequestInfoScreenStore) {
        entryRequestInfoActivity.sharedStore = entryRequestInfoScreenStore;
    }
}
