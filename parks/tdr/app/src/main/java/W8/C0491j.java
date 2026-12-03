package W8;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;

/* JADX INFO: renamed from: W8.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0491j {
    public static void a(EntryRequestActivity entryRequestActivity, p070x8.P p) {
        entryRequestActivity.actionCreator = p;
    }

    public static void b(EntryRequestActivity entryRequestActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        entryRequestActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void c(EntryRequestActivity entryRequestActivity, p066w8.d dVar) {
        entryRequestActivity.dispatcher = dVar;
    }

    public static void d(EntryRequestActivity entryRequestActivity, E8.a aVar) {
        entryRequestActivity.storeFactory = aVar;
    }
}
