package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.TicketQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p296w8.C5526h4;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.z7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TicketQRScanScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/z7;", "", "<init>", "()V", "Lv8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lv8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/qr/TicketQRScanActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/TicketQRScanScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/qr/TicketQRScanActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/TicketQRScanScreenStore;", "Lp8/C;", "ticketLogic", "LR7/l;", "fastPassLogic", "Lg8/k;", "premierAccessLogic", "Lh8/h;", "priorityPassLogic", "Lw8/h4;", "a", "(Lp8/C;LR7/l;Lg8/k;Lh8/h;)Lw8/h4;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3896z7 {
    public final C5526h4 a(p205p8.C ticketLogic, R7.l fastPassLogic, p088g8.k premierAccessLogic, p101h8.h priorityPassLogic) {
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(premierAccessLogic, "premierAccessLogic");
        C4448t.f(priorityPassLogic, "priorityPassLogic");
        return new C5526h4(ticketLogic, fastPassLogic, premierAccessLogic, priorityPassLogic);
    }

    public final TicketQRScanScreenStore b(TicketQRScanActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        C4448t.f(activity, "activity");
        C4448t.f(viewModelFactory, "viewModelFactory");
        return (TicketQRScanScreenStore) new androidx.p013lifecycle.K(activity, viewModelFactory).a(TicketQRScanScreenStore.class);
    }

    public final androidx.p013lifecycle.I c(p283v8.d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        return new TicketQRScanScreenStore(dispatcher);
    }
}
