package p081z7;

import C8.j;
import D8.s;
import J7.c;
import K7.b;
import R7.e;
import T7.f;
import U7.l;
import android.content.Context;
import e8.n;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.flux.stores.LoadingScreenStoreWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p069w7.U;
import s8.d;
import w8.k;
import w8.q;
import x8.l1;

/* JADX INFO: compiled from: LoadingScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ¯\u0001\u00105\u001a\u0002042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b5\u00106¨\u00067"}, d2 = {"Lz7/a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;", "wrapper", "Lw8/q;", "LD8/s;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LoadingScreenStoreWrapper;)Lw8/q;", "Landroid/content/Context;", "context", "LJ7/c;", "applicationLogic", "LK7/b;", "appVersionLogic", "LR7/e;", "entryRequestLogic", "LT7/f;", "facilityLogic", "Lp8/q;", "ticketLogic", "Lg8/f;", "parkLogic", "Ls8/d;", "urlLogic", "Ln8/e;", "reservationLogic", "LV7/a;", "deviceTokenLogic", "LU7/l;", "fastPassLogic", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "photoLogic", "Lu8/b;", "videoDownloadLogic", "Le8/n;", "onlineCheckInLogic", "Lq8/a;", "ticketAndHistoryLogic", "LS7/b;", "experienceShareLogic", "Lo8/b;", "spotlightLogic", "Lb8/f;", "mobileOrderLogic", "Lt8/f;", "userInformationLogic", "Lw7/U;", "gaTracker", "Lx8/l1;", "b", "(Landroid/content/Context;LJ7/c;LK7/b;LR7/e;LT7/f;Lp8/q;Lg8/f;Ls8/d;Ln8/e;LV7/a;LU7/l;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Lu8/b;Le8/n;Lq8/a;LS7/b;Lo8/b;Lb8/f;Lt8/f;Lw7/U;)Lx8/l1;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    public final q<s> a(LoadingScreenStoreWrapper wrapper) {
        t.f(wrapper, "wrapper");
        return new q<>(new j(), wrapper.a(), new p048q7.a[]{new k()});
    }

    public final l1 b(Context context, c applicationLogic, b appVersionLogic, e entryRequestLogic, f facilityLogic, p8.q ticketLogic, g8.f parkLogic, d urlLogic, n8.e reservationLogic, V7.a deviceTokenLogic, l fastPassLogic, OnlinePhotoLogic photoLogic, u8.b videoDownloadLogic, n onlineCheckInLogic, q8.a ticketAndHistoryLogic, S7.b experienceShareLogic, o8.b spotlightLogic, b8.f mobileOrderLogic, t8.f userInformationLogic, U gaTracker) {
        t.f(context, "context");
        t.f(applicationLogic, "applicationLogic");
        t.f(appVersionLogic, "appVersionLogic");
        t.f(entryRequestLogic, "entryRequestLogic");
        t.f(facilityLogic, "facilityLogic");
        t.f(ticketLogic, "ticketLogic");
        t.f(parkLogic, "parkLogic");
        t.f(urlLogic, "urlLogic");
        t.f(reservationLogic, "reservationLogic");
        t.f(deviceTokenLogic, "deviceTokenLogic");
        t.f(fastPassLogic, "fastPassLogic");
        t.f(photoLogic, "photoLogic");
        t.f(videoDownloadLogic, "videoDownloadLogic");
        t.f(onlineCheckInLogic, "onlineCheckInLogic");
        t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        t.f(experienceShareLogic, "experienceShareLogic");
        t.f(spotlightLogic, "spotlightLogic");
        t.f(mobileOrderLogic, "mobileOrderLogic");
        t.f(userInformationLogic, "userInformationLogic");
        t.f(gaTracker, "gaTracker");
        return new l1(context, applicationLogic, appVersionLogic, entryRequestLogic, facilityLogic, ticketLogic, parkLogic, urlLogic, reservationLogic, deviceTokenLogic, fastPassLogic, photoLogic, videoDownloadLogic, onlineCheckInLogic, ticketAndHistoryLogic, experienceShareLogic, spotlightLogic, mobileOrderLogic, userInformationLogic, gaTracker);
    }

    public final LoadingScreenStoreWrapper c() {
        return new LoadingScreenStoreWrapper((D8.t) null, 1, (kotlin.jvm.internal.k) null);
    }
}
