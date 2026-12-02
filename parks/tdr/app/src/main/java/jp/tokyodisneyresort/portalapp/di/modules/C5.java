package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: PriorityPassScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJO\u0010!\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\rH\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020 H\u0007¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010#\u001a\u00020\rH\u0007¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010#\u001a\u00020\rH\u0007¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/C5;", "", "<init>", "()V", "Lw8/d;", "dispatcher", "Landroidx/lifecycle/I;", "e", "(Lw8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "d", "(Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "LU7/l;", "fastPassLogic", "Lp8/q;", "ticketLogic", "Lh8/k;", "premierAccessLogic", "LT7/f;", "facilityLogic", "Lq8/a;", "ticketAndHistoryLogic", "Li8/h;", "priorityPassLogic", "Lb8/f;", "mobileOrderLogic", "Lc8/e;", "myPlanLogic", "Lx8/q3;", "c", "(LU7/l;Lp8/q;Lh8/k;LT7/f;Lq8/a;Li8/h;Lb8/f;Lc8/e;)Lx8/q3;", "activityStore", "Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "g", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "activityCreator", "Ly8/b;", "f", "(Lx8/q3;)Ly8/b;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "a", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5 {
    public final FacilityDetailScreenStore a(PriorityPassScreenStore activityStore) {
        kotlin.jvm.internal.t.f(activityStore, "activityStore");
        return activityStore;
    }

    public final FacilitySelectScreenStore b(PriorityPassScreenStore activityStore) {
        kotlin.jvm.internal.t.f(activityStore, "activityStore");
        return activityStore;
    }

    public final x8.q3 c(U7.l fastPassLogic, p8.q ticketLogic, h8.k premierAccessLogic, T7.f facilityLogic, q8.a ticketAndHistoryLogic, i8.h priorityPassLogic, b8.f mobileOrderLogic, c8.e myPlanLogic) {
        kotlin.jvm.internal.t.f(fastPassLogic, "fastPassLogic");
        kotlin.jvm.internal.t.f(ticketLogic, "ticketLogic");
        kotlin.jvm.internal.t.f(premierAccessLogic, "premierAccessLogic");
        kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
        kotlin.jvm.internal.t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        kotlin.jvm.internal.t.f(priorityPassLogic, "priorityPassLogic");
        kotlin.jvm.internal.t.f(mobileOrderLogic, "mobileOrderLogic");
        kotlin.jvm.internal.t.f(myPlanLogic, "myPlanLogic");
        return new x8.q3(fastPassLogic, premierAccessLogic, ticketLogic, facilityLogic, ticketAndHistoryLogic, priorityPassLogic, mobileOrderLogic, myPlanLogic);
    }

    public final PriorityPassScreenStore d(PriorityPassActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        kotlin.jvm.internal.t.f(activity, "activity");
        kotlin.jvm.internal.t.f(viewModelFactory, "viewModelFactory");
        return new androidx.lifecycle.K(activity, viewModelFactory).a(PriorityPassScreenStore.class);
    }

    public final androidx.lifecycle.I e(w8.d dispatcher) {
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new PriorityPassScreenStore(dispatcher);
    }

    public final y8.b f(x8.q3 activityCreator) {
        kotlin.jvm.internal.t.f(activityCreator, "activityCreator");
        return activityCreator;
    }

    public final TicketSelectScreenStore g(PriorityPassScreenStore activityStore) {
        kotlin.jvm.internal.t.f(activityStore, "activityStore");
        return activityStore;
    }
}
