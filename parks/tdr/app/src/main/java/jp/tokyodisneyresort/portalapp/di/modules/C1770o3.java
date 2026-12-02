package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.flux.stores.MyTabContentStoreWrapper;
import kotlin.Metadata;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyTabContentModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u009f\u0001\u00100\u001a\u00020/2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b0\u00101¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/o3;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/MyTabContentStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MyTabContentStoreWrapper;", "wrapper", "Lw8/q;", "LD8/A;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MyTabContentStoreWrapper;)Lw8/q;", "Lp8/q;", "ticketLogic", "Ln8/e;", "reservationLogic", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "LT7/f;", "facilityLogic", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "onlinePhotoLogic", "Le8/n;", "onlineCheckInLogic", "Lc8/e;", "myPlanLogic", "Lq8/a;", "ticketAndHistoryLogic", "LS7/b;", "experienceShareLogic", "Lo8/b;", "spotlightLogic", "Lt8/f;", "userInformationLogic", "photoLogic", "Lf8/j;", "photoBillingLogic", "Lb8/f;", "mobileOrderLogic", "Lj8/c;", "radioNodeLogic", "LM7/b;", "clientGeneralLogLogic", "Lw7/U;", "gaTracker", "Lx8/N2;", "b", "(Lp8/q;Ln8/e;LU7/l;Lh8/k;LT7/f;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Le8/n;Lc8/e;Lq8/a;LS7/b;Lo8/b;Lt8/f;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Lf8/j;Lb8/f;Lj8/c;LM7/b;Lw7/U;)Lx8/N2;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1770o3 {
    public final w8.q<D8.A> a(MyTabContentStoreWrapper wrapper) {
        kotlin.jvm.internal.t.f(wrapper, "wrapper");
        return new w8.q<>(new C8.m(), wrapper.a(), new p048q7.a[]{new w8.k()});
    }

    public final x8.N2 b(p8.q ticketLogic, n8.e reservationLogic, U7.l fastPassLogic, h8.k premierAccessLogic, T7.f facilityLogic, OnlinePhotoLogic onlinePhotoLogic, e8.n onlineCheckInLogic, c8.e myPlanLogic, q8.a ticketAndHistoryLogic, S7.b experienceShareLogic, o8.b spotlightLogic, t8.f userInformationLogic, OnlinePhotoLogic photoLogic, f8.j photoBillingLogic, b8.f mobileOrderLogic, j8.c radioNodeLogic, M7.b clientGeneralLogLogic, p069w7.U gaTracker) {
        kotlin.jvm.internal.t.f(ticketLogic, "ticketLogic");
        kotlin.jvm.internal.t.f(reservationLogic, "reservationLogic");
        kotlin.jvm.internal.t.f(fastPassLogic, "fastPassLogic");
        kotlin.jvm.internal.t.f(premierAccessLogic, "premierAccessLogic");
        kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
        kotlin.jvm.internal.t.f(onlinePhotoLogic, "onlinePhotoLogic");
        kotlin.jvm.internal.t.f(onlineCheckInLogic, "onlineCheckInLogic");
        kotlin.jvm.internal.t.f(myPlanLogic, "myPlanLogic");
        kotlin.jvm.internal.t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        kotlin.jvm.internal.t.f(experienceShareLogic, "experienceShareLogic");
        kotlin.jvm.internal.t.f(spotlightLogic, "spotlightLogic");
        kotlin.jvm.internal.t.f(userInformationLogic, "userInformationLogic");
        kotlin.jvm.internal.t.f(photoLogic, "photoLogic");
        kotlin.jvm.internal.t.f(photoBillingLogic, "photoBillingLogic");
        kotlin.jvm.internal.t.f(mobileOrderLogic, "mobileOrderLogic");
        kotlin.jvm.internal.t.f(radioNodeLogic, "radioNodeLogic");
        kotlin.jvm.internal.t.f(clientGeneralLogLogic, "clientGeneralLogLogic");
        kotlin.jvm.internal.t.f(gaTracker, "gaTracker");
        return new x8.N2(ticketLogic, reservationLogic, fastPassLogic, premierAccessLogic, facilityLogic, onlinePhotoLogic, onlineCheckInLogic, myPlanLogic, ticketAndHistoryLogic, experienceShareLogic, spotlightLogic, userInformationLogic, photoLogic, photoBillingLogic, mobileOrderLogic, radioNodeLogic, clientGeneralLogLogic, gaTracker);
    }

    public final MyTabContentStoreWrapper c() {
        return new MyTabContentStoreWrapper((D8.B) null, 1, (kotlin.jvm.internal.k) null);
    }
}
