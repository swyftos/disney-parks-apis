package jp.tokyodisneyresort.portalapp.di.modules;

import C8.MyTabContent;
import jp.tokyodisneyresort.portalapp.domain.onlinephoto.OnlinePhotoLogic;
import jp.tokyodisneyresort.portalapp.flux.stores.MyTabContentStoreWrapper;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p296w8.C5561n3;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyTabContentModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ§\u0001\u00102\u001a\u0002012\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0007¢\u0006\u0004\b2\u00103¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/q3;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/flux/stores/MyTabContentStoreWrapper;", "c", "()Ljp/tokyodisneyresort/portalapp/flux/stores/MyTabContentStoreWrapper;", "wrapper", "Lv8/r;", "LC8/A;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MyTabContentStoreWrapper;)Lv8/r;", "Lp8/C;", "ticketLogic", "Lm8/e;", "reservationLogic", "Ln8/r;", "reservationTicketSyncLogic", "LR7/l;", "fastPassLogic", "Lg8/k;", "premierAccessLogic", "LQ7/f;", "facilityLogic", "Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;", "onlinePhotoLogic", "Ld8/n;", "onlineCheckInLogic", "Lb8/e;", "myPlanLogic", "Lq8/a;", "ticketAndHistoryLogic", "LP7/b;", "experienceShareLogic", "Lo8/b;", "spotlightLogic", "Lt8/f;", "userInformationLogic", "photoLogic", "Le8/j;", "photoBillingLogic", "La8/f;", "mobileOrderLogic", "Li8/c;", "radioNodeLogic", "LJ7/b;", "clientGeneralLogLogic", "Ls7/U;", "gaTracker", "Lw8/n3;", "b", "(Lp8/C;Lm8/e;Ln8/r;LR7/l;Lg8/k;LQ7/f;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Ld8/n;Lb8/e;Lq8/a;LP7/b;Lo8/b;Lt8/f;Ljp/tokyodisneyresort/portalapp/domain/onlinephoto/OnlinePhotoLogic;Le8/j;La8/f;Li8/c;LJ7/b;Ls7/U;)Lw8/n3;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3812q3 {
    public final p283v8.r<MyTabContent> a(MyTabContentStoreWrapper wrapper) {
        C4448t.f(wrapper, "wrapper");
        return new p283v8.r<>(new B8.m(), wrapper.getStore(), new p283v8.l());
    }

    public final C5561n3 b(p205p8.C ticketLogic, p167m8.e reservationLogic, p179n8.r reservationTicketSyncLogic, R7.l fastPassLogic, p088g8.k premierAccessLogic, Q7.f facilityLogic, OnlinePhotoLogic onlinePhotoLogic, p049d8.n onlineCheckInLogic, p023b8.e myPlanLogic, p218q8.a ticketAndHistoryLogic, P7.b experienceShareLogic, p192o8.b spotlightLogic, p257t8.f userInformationLogic, OnlinePhotoLogic photoLogic, p062e8.j photoBillingLogic, p009a8.f mobileOrderLogic, p114i8.c radioNodeLogic, J7.b clientGeneralLogLogic, p243s7.U gaTracker) {
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(reservationLogic, "reservationLogic");
        C4448t.f(reservationTicketSyncLogic, "reservationTicketSyncLogic");
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(premierAccessLogic, "premierAccessLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(onlinePhotoLogic, "onlinePhotoLogic");
        C4448t.f(onlineCheckInLogic, "onlineCheckInLogic");
        C4448t.f(myPlanLogic, "myPlanLogic");
        C4448t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C4448t.f(experienceShareLogic, "experienceShareLogic");
        C4448t.f(spotlightLogic, "spotlightLogic");
        C4448t.f(userInformationLogic, "userInformationLogic");
        C4448t.f(photoLogic, "photoLogic");
        C4448t.f(photoBillingLogic, "photoBillingLogic");
        C4448t.f(mobileOrderLogic, "mobileOrderLogic");
        C4448t.f(radioNodeLogic, "radioNodeLogic");
        C4448t.f(clientGeneralLogLogic, "clientGeneralLogLogic");
        C4448t.f(gaTracker, "gaTracker");
        return new C5561n3(ticketLogic, reservationLogic, reservationTicketSyncLogic, fastPassLogic, premierAccessLogic, facilityLogic, onlinePhotoLogic, onlineCheckInLogic, myPlanLogic, ticketAndHistoryLogic, experienceShareLogic, spotlightLogic, userInformationLogic, photoLogic, photoBillingLogic, mobileOrderLogic, radioNodeLogic, clientGeneralLogLogic, gaTracker);
    }

    public final MyTabContentStoreWrapper c() {
        return new MyTabContentStoreWrapper(null, 1, null);
    }
}
