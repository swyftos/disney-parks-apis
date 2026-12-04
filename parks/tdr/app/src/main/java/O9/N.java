package O9;

import jp.tokyodisneyresort.portalapp.flux.stores.ParkInfoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.ParkInformationActivity;
import p070x8.C1726e3;

/* JADX INFO: compiled from: ParkInformationActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class N {
    public static void a(ParkInformationActivity parkInformationActivity, p066w8.d dVar) {
        parkInformationActivity.dispatcher = dVar;
    }

    public static void b(ParkInformationActivity parkInformationActivity, C1726e3 c1726e3) {
        parkInformationActivity.sharedActionCreator = c1726e3;
    }

    public static void c(ParkInformationActivity parkInformationActivity, ParkInfoScreenStore parkInfoScreenStore) {
        parkInformationActivity.sharedStore = parkInfoScreenStore;
    }
}
