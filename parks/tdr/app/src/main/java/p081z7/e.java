package p081z7;

import J7.c;
import T7.f;
import U7.l;
import androidx.lifecycle.I;
import androidx.lifecycle.K;
import e8.n;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.flux.stores.MainScreenStore;
import jp.tokyodisneyresort.portalapp.ui.main.MainActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import o8.b;
import p069w7.U;
import p8.q;
import s8.d;
import x8.G1;

/* JADX INFO: compiled from: MainScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJw\u0010+\u001a\u00020*2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lz7/e;", "", "<init>", "()V", "Lw8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lw8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/main/MainActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/MainScreenStore;", "Ls8/d;", "urlLogic", "Ln8/e;", "reservationLogic", "Le8/n;", "onlineCheckInLogic", "Lp8/q;", "ticketLogic", "Lw7/U;", "gaTracker", "LU7/l;", "fastPassLogic", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "photoLogic", "Lo8/b;", "spotlightLogic", "LT7/f;", "facilityLogic", "Lb8/f;", "mobileOrderLogic", "LJ7/c;", "applicationLogic", "LK7/b;", "appVersionLogic", "Lt8/f;", "userInformationLogic", "Lx8/G1;", "a", "(Ls8/d;Ln8/e;Le8/n;Lp8/q;Lw7/U;LU7/l;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Lo8/b;LT7/f;Lb8/f;LJ7/c;LK7/b;Lt8/f;)Lx8/G1;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {
    public final G1 a(d urlLogic, n8.e reservationLogic, n onlineCheckInLogic, q ticketLogic, U gaTracker, l fastPassLogic, OnlinePhotoLogic photoLogic, b spotlightLogic, f facilityLogic, b8.f mobileOrderLogic, c applicationLogic, K7.b appVersionLogic, t8.f userInformationLogic) {
        t.f(urlLogic, "urlLogic");
        t.f(reservationLogic, "reservationLogic");
        t.f(onlineCheckInLogic, "onlineCheckInLogic");
        t.f(ticketLogic, "ticketLogic");
        t.f(gaTracker, "gaTracker");
        t.f(fastPassLogic, "fastPassLogic");
        t.f(photoLogic, "photoLogic");
        t.f(spotlightLogic, "spotlightLogic");
        t.f(facilityLogic, "facilityLogic");
        t.f(mobileOrderLogic, "mobileOrderLogic");
        t.f(applicationLogic, "applicationLogic");
        t.f(appVersionLogic, "appVersionLogic");
        t.f(userInformationLogic, "userInformationLogic");
        return new G1(urlLogic, reservationLogic, onlineCheckInLogic, ticketLogic, gaTracker, fastPassLogic, photoLogic, spotlightLogic, facilityLogic, mobileOrderLogic, applicationLogic, appVersionLogic, userInformationLogic);
    }

    public final MainScreenStore b(MainActivity activity, K.b viewModelFactory) {
        t.f(activity, "activity");
        t.f(viewModelFactory, "viewModelFactory");
        return new K(activity, viewModelFactory).a(MainScreenStore.class);
    }

    public final I c(w8.d dispatcher) {
        t.f(dispatcher, "dispatcher");
        return new MainScreenStore(dispatcher);
    }
}
