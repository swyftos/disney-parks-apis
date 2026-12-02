package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.TicketQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import kotlin.Metadata;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.x7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TicketQRScanScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/x7;", "", "<init>", "()V", "Lw8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lw8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/qr/TicketQRScanActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/TicketQRScanScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/qr/TicketQRScanActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/TicketQRScanScreenStore;", "Lp8/q;", "ticketLogic", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "Li8/h;", "priorityPassLogic", "Lx8/G3;", "a", "(Lp8/q;LU7/l;Lh8/k;Li8/h;)Lx8/G3;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1854x7 {
    public final x8.G3 a(p8.q ticketLogic, U7.l fastPassLogic, h8.k premierAccessLogic, i8.h priorityPassLogic) {
        kotlin.jvm.internal.t.f(ticketLogic, "ticketLogic");
        kotlin.jvm.internal.t.f(fastPassLogic, "fastPassLogic");
        kotlin.jvm.internal.t.f(premierAccessLogic, "premierAccessLogic");
        kotlin.jvm.internal.t.f(priorityPassLogic, "priorityPassLogic");
        return new x8.G3(ticketLogic, fastPassLogic, premierAccessLogic, priorityPassLogic);
    }

    public final TicketQRScanScreenStore b(TicketQRScanActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        kotlin.jvm.internal.t.f(activity, "activity");
        kotlin.jvm.internal.t.f(viewModelFactory, "viewModelFactory");
        return new androidx.lifecycle.K(activity, viewModelFactory).a(TicketQRScanScreenStore.class);
    }

    public final androidx.lifecycle.I c(w8.d dispatcher) {
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new TicketQRScanScreenStore(dispatcher);
    }
}
