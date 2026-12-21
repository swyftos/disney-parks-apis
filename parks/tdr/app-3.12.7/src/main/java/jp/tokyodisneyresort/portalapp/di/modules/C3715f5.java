package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.FacilitySelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.timeselect.ContentTimeSelectScreenShareStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.f5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\rH\u0007¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0007¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/f5;", "", "<init>", "()V", "Lv8/d;", "dispatcher", "Landroidx/lifecycle/I;", "g", "(Lv8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "f", "(Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "activityStore", "Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "i", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/ticketselect/TicketSelectScreenStore;", "Lw8/O3;", "activityCreator", "Lx8/b;", "h", "(Lw8/O3;)Lx8/b;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "e", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/FacilitySelectScreenStore;", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "d", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailScreenStore;", "Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenShareStore;", "b", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)Ljp/tokyodisneyresort/portalapp/flux/stores/timeselect/ContentTimeSelectScreenShareStore;", "Ly8/b;", "a", "(Lw8/O3;)Ly8/b;", "c", "()Lv8/d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3715f5 {
    public final p322y8.b a(p296w8.O3 activityCreator) {
        C4448t.f(activityCreator, "activityCreator");
        return activityCreator;
    }

    public final ContentTimeSelectScreenShareStore b(PremierAccessScreenStore activityStore) {
        C4448t.f(activityStore, "activityStore");
        return activityStore;
    }

    public final p283v8.d c() {
        return new p283v8.d();
    }

    public final FacilityDetailScreenStore d(PremierAccessScreenStore activityStore) {
        C4448t.f(activityStore, "activityStore");
        return activityStore;
    }

    public final FacilitySelectScreenStore e(PremierAccessScreenStore activityStore) {
        C4448t.f(activityStore, "activityStore");
        return activityStore;
    }

    public final PremierAccessScreenStore f(PremierAccessActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(activity, "activity");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (PremierAccessScreenStore) new androidx.p013lifecycle.K(activity, viewModelFactory).a(PremierAccessScreenStore.class);
    }

    public final androidx.p013lifecycle.I g(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new PremierAccessScreenStore(dispatcher);
    }

    public final p309x8.b h(p296w8.O3 activityCreator) {
        C4448t.f(activityCreator, "activityCreator");
        return activityCreator;
    }

    public final TicketSelectScreenStore i(PremierAccessScreenStore activityStore) {
        C4448t.f(activityStore, "activityStore");
        return activityStore;
    }
}
