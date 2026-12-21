package N9;

import jp.tokyodisneyresort.portalapp.flux.stores.ParkInfoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.ParkInformationActivity;
import p296w8.E3;

/* JADX INFO: compiled from: ParkInformationActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class N {
    public static void a(ParkInformationActivity parkInformationActivity, p283v8.d dVar) {
        parkInformationActivity.dispatcher = dVar;
    }

    public static void b(ParkInformationActivity parkInformationActivity, E3 e10) {
        parkInformationActivity.sharedActionCreator = e10;
    }

    public static void c(ParkInformationActivity parkInformationActivity, ParkInfoScreenStore parkInfoScreenStore) {
        parkInformationActivity.sharedStore = parkInfoScreenStore;
    }
}
