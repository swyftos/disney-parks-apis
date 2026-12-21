package P8;

import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;

/* JADX INFO: compiled from: ContentTimeSelectFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class t {
    public static void a(s sVar, p322y8.b bVar) {
        sVar.actionCreator = bVar;
    }

    public static void b(s sVar, ContentTimeSelectScreenShareStore contentTimeSelectScreenShareStore) {
        sVar.sharedStore = contentTimeSelectScreenShareStore;
    }

    public static void c(s sVar, ContentTimeSelectScreenStore contentTimeSelectScreenStore) {
        sVar.store = contentTimeSelectScreenStore;
    }

    public static void d(s sVar, A a10) {
        sVar.timeSelectAdapter = a10;
    }
}
