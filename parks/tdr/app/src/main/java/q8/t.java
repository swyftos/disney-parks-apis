package Q8;

import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenStore;

/* JADX INFO: compiled from: ContentTimeSelectFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class t {
    public static void a(s sVar, p077z8.b bVar) {
        sVar.actionCreator = bVar;
    }

    public static void b(s sVar, ContentTimeSelectScreenShareStore contentTimeSelectScreenShareStore) {
        sVar.sharedStore = contentTimeSelectScreenShareStore;
    }

    public static void c(s sVar, ContentTimeSelectScreenStore contentTimeSelectScreenStore) {
        sVar.store = contentTimeSelectScreenStore;
    }

    public static void d(s sVar, A a) {
        sVar.timeSelectAdapter = a;
    }
}
