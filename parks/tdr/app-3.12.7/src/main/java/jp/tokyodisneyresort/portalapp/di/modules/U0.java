package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p296w8.C5618y;

/* JADX INFO: compiled from: DetailMapScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/U0;", "", "<init>", "()V", "Lv8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lv8/d;)Landroidx/lifecycle/I;", "LQ7/f;", "facilityLogic", "Lm8/e;", "reservationLogic", "LZ7/c;", "clusterItemCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "locationStoreWrapper", "Lw8/y;", "a", "(LQ7/f;Lm8/e;LZ7/c;Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)Lw8/y;", "Ljp/tokyodisneyresort/portalapp/ui/details/map/DetailMapActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/DetailMapScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/details/map/DetailMapActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/DetailMapScreenStore;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U0 {
    public final C5618y a(Q7.f facilityLogic, p167m8.e reservationLogic, Z7.c clusterItemCreator, LocationStoreWrapper locationStoreWrapper) {
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(reservationLogic, "reservationLogic");
        C4448t.f(clusterItemCreator, "clusterItemCreator");
        C4448t.f(locationStoreWrapper, "locationStoreWrapper");
        return new C5618y(facilityLogic, reservationLogic, clusterItemCreator, locationStoreWrapper);
    }

    public final DetailMapScreenStore b(DetailMapActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(activity, "activity");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (DetailMapScreenStore) new androidx.p013lifecycle.K(activity, viewModelFactory).a(DetailMapScreenStore.class);
    }

    public final androidx.p013lifecycle.I c(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new DetailMapScreenStore(dispatcher);
    }
}
