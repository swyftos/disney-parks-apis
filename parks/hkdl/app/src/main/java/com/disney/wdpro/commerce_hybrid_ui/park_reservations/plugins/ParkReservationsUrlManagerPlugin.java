package com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins;

import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.NavigationActionDecidable;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0002\u0014\u0015B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/plugins/ParkReservationsUrlManagerPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/NavigationActionDecidable;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "config", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "", "getId", "()Ljava/lang/String;", "url", "", "decidePolicy", "(Ljava/lang/String;)I", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/plugins/ParkReservationsUrlManagerPlugin$b;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/plugins/ParkReservationsUrlManagerPlugin$b;", "startUrl", "Ljava/lang/String;", "Companion", "b", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkReservationsUrlManagerPlugin extends Plugin implements NavigationActionDecidable {
    private b listener;
    private String startUrl;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/plugins/ParkReservationsUrlManagerPlugin$b;", "", "", "url", "", "k", "(Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void k(String url);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParkReservationsUrlManagerPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        Intrinsics.checkNotNullParameter(pluginConfig, "config");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    public int decidePolicy(String url) {
        boolean z;
        Intrinsics.checkNotNullParameter(url, "url");
        String strB = mn.b.b(url, "/");
        Intrinsics.checkNotNull(strB);
        boolean z2 = StringsKt.contains$default(strB, "/link/tickets-passes", false, 2, (Object) null) || StringsKt.contains$default(strB, "/links/tickets-passes", false, 2, (Object) null) || StringsKt.contains$default(strB, "/plan/claim/resort", false, 2, (Object) null);
        boolean zContains$default = StringsKt.contains$default(strB, "/my-hotel-reservation", false, 2, (Object) null);
        boolean z3 = !StringsKt.contains$default(strB, "/dining/plans", false, 2, (Object) null) && StringsKt.endsWith$default(strB, "/plan", false, 2, (Object) null);
        boolean zContains$default2 = StringsKt.contains$default(strB, "tel:", false, 2, (Object) null);
        if (StringsKt.contains$default(strB, "disney.go.com/login", false, 2, (Object) null) || StringsKt.contains$default(strB, "queue.disney", false, 2, (Object) null) || StringsKt.contains$default(strB, "queue-it.net", false, 2, (Object) null)) {
            z = false;
        } else {
            String strA = mn.b.a(strB);
            String str = this.startUrl;
            Intrinsics.checkNotNull(str);
            if (StringsKt.contains$default(strA, mn.b.a(str), false, 2, (Object) null)) {
                z = false;
            } else {
                z = true;
            }
        }
        if (!z2 && !zContains$default && !z3 && !z && !zContains$default2) {
            return 1;
        }
        b bVar = this.listener;
        if (bVar != null) {
            bVar.k(strB);
        }
        return 0;
    }

    public String getId() {
        return "ParkReservationsUrlManagerPlugin";
    }
}
