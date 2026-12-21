package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderTicketSelectActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p296w8.C5488b2;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderTicketSelectScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/k3;", "", "<init>", "()V", "Lv8/d;", "dispatcher", "Landroidx/lifecycle/I;", "b", "(Lv8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderTicketSelectActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderTicketSelectScreenStore;", "a", "(Ljp/tokyodisneyresort/portalapp/ui/mobileorder/MobileOrderTicketSelectActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderTicketSelectScreenStore;", "activityStore", "Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "d", "(Ljp/tokyodisneyresort/portalapp/flux/stores/MobileOrderTicketSelectScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "Lw8/b2;", "activityCreator", "Lx8/b;", "c", "(Lw8/b2;)Lx8/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3758k3 {
    public final MobileOrderTicketSelectScreenStore a(MobileOrderTicketSelectActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(activity, "activity");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (MobileOrderTicketSelectScreenStore) new androidx.p013lifecycle.K(activity, viewModelFactory).a(MobileOrderTicketSelectScreenStore.class);
    }

    public final androidx.p013lifecycle.I b(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new MobileOrderTicketSelectScreenStore(dispatcher);
    }

    public final p309x8.b c(C5488b2 activityCreator) {
        C4448t.f(activityCreator, "activityCreator");
        return activityCreator;
    }

    public final TicketSelectScreenStore d(MobileOrderTicketSelectScreenStore activityStore) {
        C4448t.f(activityStore, "activityStore");
        return activityStore;
    }
}
