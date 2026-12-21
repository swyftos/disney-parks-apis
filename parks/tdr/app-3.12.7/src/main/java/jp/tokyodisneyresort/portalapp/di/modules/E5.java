package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PriorityPassScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJO\u0010!\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\rH\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020 H\u0007¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010#\u001a\u00020\rH\u0007¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010#\u001a\u00020\rH\u0007¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/E5;", "", "<init>", "()V", "Lv8/d;", "dispatcher", "Landroidx/lifecycle/I;", "e", "(Lv8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "d", "(Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "LR7/l;", "fastPassLogic", "Lp8/C;", "ticketLogic", "Lg8/k;", "premierAccessLogic", "LQ7/f;", "facilityLogic", "Lq8/a;", "ticketAndHistoryLogic", "Lh8/h;", "priorityPassLogic", "La8/f;", "mobileOrderLogic", "Lb8/e;", "myPlanLogic", "Lw8/Q3;", "c", "(LR7/l;Lp8/C;Lg8/k;LQ7/f;Lq8/a;Lh8/h;La8/f;Lb8/e;)Lw8/Q3;", "activityStore", "Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "g", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "activityCreator", "Lx8/b;", "f", "(Lw8/Q3;)Lx8/b;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class E5 {
    public final FacilityDetailScreenStore a(PriorityPassScreenStore activityStore) {
        C4448t.f(activityStore, "activityStore");
        return activityStore;
    }

    public final FacilitySelectScreenStore b(PriorityPassScreenStore activityStore) {
        C4448t.f(activityStore, "activityStore");
        return activityStore;
    }

    public final p296w8.Q3 c(R7.l fastPassLogic, p205p8.C ticketLogic, p088g8.k premierAccessLogic, Q7.f facilityLogic, p218q8.a ticketAndHistoryLogic, p101h8.h priorityPassLogic, p009a8.f mobileOrderLogic, p023b8.e myPlanLogic) {
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(premierAccessLogic, "premierAccessLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C4448t.f(priorityPassLogic, "priorityPassLogic");
        C4448t.f(mobileOrderLogic, "mobileOrderLogic");
        C4448t.f(myPlanLogic, "myPlanLogic");
        return new p296w8.Q3(fastPassLogic, premierAccessLogic, ticketLogic, facilityLogic, ticketAndHistoryLogic, priorityPassLogic, mobileOrderLogic, myPlanLogic);
    }

    public final PriorityPassScreenStore d(PriorityPassActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(activity, "activity");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (PriorityPassScreenStore) new androidx.p013lifecycle.K(activity, viewModelFactory).a(PriorityPassScreenStore.class);
    }

    public final androidx.p013lifecycle.I e(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new PriorityPassScreenStore(dispatcher);
    }

    public final p309x8.b f(p296w8.Q3 activityCreator) {
        C4448t.f(activityCreator, "activityCreator");
        return activityCreator;
    }

    public final TicketSelectScreenStore g(PriorityPassScreenStore activityStore) {
        C4448t.f(activityStore, "activityStore");
        return activityStore;
    }
}
