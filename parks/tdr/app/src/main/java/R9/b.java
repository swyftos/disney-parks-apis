package R9;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.cdlabel.CdLabelFragment;
import w7.U;

/* JADX INFO: compiled from: CdLabelFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class b {
    public static void a(CdLabelFragment cdLabelFragment, U u) {
        cdLabelFragment.gaTracker = u;
    }

    public static void b(CdLabelFragment cdLabelFragment, PhotoScreenStore photoScreenStore) {
        cdLabelFragment.sharedStore = photoScreenStore;
    }
}
