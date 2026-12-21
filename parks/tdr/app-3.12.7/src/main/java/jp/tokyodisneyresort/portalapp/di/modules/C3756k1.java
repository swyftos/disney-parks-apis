package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/k1;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestActivity;", "activity", "Lv8/d;", "dispatcher", "LD8/a;", "c", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestActivity;Lv8/d;)LD8/a;", "factory", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestActivity;LD8/a;)Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "LO7/e;", "entryRequestLogic", "Lp8/C;", "ticketLogic", "LQ7/f;", "facilityLogic", "Lb8/e;", "myPlanLogic", "Ln8/r;", "reservationTicketSyncLogic", "Lw8/P;", "a", "(LO7/e;Lp8/C;LQ7/f;Lb8/e;Ln8/r;)Lw8/P;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3756k1 {
    public final p296w8.P a(O7.e entryRequestLogic, p205p8.C ticketLogic, Q7.f facilityLogic, p023b8.e myPlanLogic, p179n8.r reservationTicketSyncLogic) {
        C4448t.f(entryRequestLogic, "entryRequestLogic");
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(myPlanLogic, "myPlanLogic");
        C4448t.f(reservationTicketSyncLogic, "reservationTicketSyncLogic");
        return new p296w8.P(entryRequestLogic, ticketLogic, facilityLogic, myPlanLogic, reservationTicketSyncLogic);
    }

    public final EntryRequestScreenStore b(EntryRequestActivity activity, D8.a factory) {
        C4448t.f(activity, "activity");
        C4448t.f(factory, "factory");
        return (EntryRequestScreenStore) new androidx.p013lifecycle.K(activity, factory).a(EntryRequestScreenStore.class);
    }

    public final D8.a c(EntryRequestActivity activity, p283v8.d dispatcher) {
        C4448t.f(activity, "activity");
        C4448t.f(dispatcher, "dispatcher");
        return new D8.a(activity, dispatcher);
    }
}
