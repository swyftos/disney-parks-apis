package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestActivity;
import kotlin.Metadata;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/i1;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestActivity;", "activity", "Lw8/d;", "dispatcher", "LE8/a;", "c", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestActivity;Lw8/d;)LE8/a;", "factory", "Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestActivity;LE8/a;)Ljp/tokyodisneyresort/portalapp/flux/stores/EntryRequestScreenStore;", "LR7/e;", "entryRequestLogic", "Lp8/q;", "ticketLogic", "LT7/f;", "facilityLogic", "Lc8/e;", "myPlanLogic", "Lx8/P;", "a", "(LR7/e;Lp8/q;LT7/f;Lc8/e;)Lx8/P;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1714i1 {
    public final x8.P a(R7.e entryRequestLogic, p8.q ticketLogic, T7.f facilityLogic, c8.e myPlanLogic) {
        kotlin.jvm.internal.t.f(entryRequestLogic, "entryRequestLogic");
        kotlin.jvm.internal.t.f(ticketLogic, "ticketLogic");
        kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
        kotlin.jvm.internal.t.f(myPlanLogic, "myPlanLogic");
        return new x8.P(entryRequestLogic, ticketLogic, facilityLogic, myPlanLogic);
    }

    public final EntryRequestScreenStore b(EntryRequestActivity activity, E8.a factory) {
        kotlin.jvm.internal.t.f(activity, "activity");
        kotlin.jvm.internal.t.f(factory, "factory");
        return new androidx.lifecycle.K(activity, factory).a(EntryRequestScreenStore.class);
    }

    public final E8.a c(EntryRequestActivity activity, w8.d dispatcher) {
        kotlin.jvm.internal.t.f(activity, "activity");
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new E8.a(activity, dispatcher);
    }
}
