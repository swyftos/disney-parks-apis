package p282v7;

import Q7.f;
import V7.I;
import androidx.p013lifecycle.K;
import jp.tokyodisneyresort.portalapp.flux.stores.MainScreenStore;
import jp.tokyodisneyresort.portalapp.ui.main.MainActivity;
import p049d8.n;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p192o8.b;
import p205p8.C;
import p296w8.C5565o1;
import p296w8.Q1;

/* JADX INFO: compiled from: MainScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJW\u0010#\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lv7/d;", "", "<init>", "()V", "Lv8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lv8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "Ld8/n;", "onlineCheckInLogic", "Lp8/C;", "ticketLogic", "Lo8/b;", "spotlightLogic", "LQ7/f;", "facilityLogic", "LG7/d;", "applicationLogic", "LH7/b;", "appVersionLogic", "Lt8/f;", "userInformationLogic", "LV7/I;", "startupDataSyncLogic", "Lw8/o1;", "loadingScreenActionCreator", "Lw8/Q1;", "a", "(Ld8/n;Lp8/C;Lo8/b;LQ7/f;LG7/d;LH7/b;Lt8/f;LV7/I;Lw8/o1;)Lw8/Q1;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {
    public final Q1 a(n onlineCheckInLogic, C ticketLogic, b spotlightLogic, f facilityLogic, G7.d applicationLogic, H7.b appVersionLogic, p257t8.f userInformationLogic, I startupDataSyncLogic, C5565o1 loadingScreenActionCreator) {
        C4448t.f(onlineCheckInLogic, "onlineCheckInLogic");
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(spotlightLogic, "spotlightLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(applicationLogic, "applicationLogic");
        C4448t.f(appVersionLogic, "appVersionLogic");
        C4448t.f(userInformationLogic, "userInformationLogic");
        C4448t.f(startupDataSyncLogic, "startupDataSyncLogic");
        C4448t.f(loadingScreenActionCreator, "loadingScreenActionCreator");
        return new Q1(onlineCheckInLogic, ticketLogic, spotlightLogic, facilityLogic, applicationLogic, appVersionLogic, userInformationLogic, startupDataSyncLogic, loadingScreenActionCreator);
    }

    public final MainScreenStore b(MainActivity activity, K.b viewModelFactory) {
        C4448t.f(activity, "activity");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (MainScreenStore) new K(activity, viewModelFactory).a(MainScreenStore.class);
    }

    public final androidx.p013lifecycle.I c(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new MainScreenStore(dispatcher);
    }
}
