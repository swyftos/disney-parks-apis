package com.disney.wdpro.sag.find_merchandise.hybrid;

import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"getFindMerchHybridPlugin", "Lcom/disney/wdpro/sag/find_merchandise/hybrid/FindMerchHybridPlugin;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class FindMerchHybridPluginKt {
    @Nullable
    public static final FindMerchHybridPlugin getFindMerchHybridPlugin(@NotNull HybridCoordinator hybridCoordinator) {
        Intrinsics.checkNotNullParameter(hybridCoordinator, "<this>");
        Plugin plugin = hybridCoordinator.getPlugin(FindMerchHybridPlugin.ID);
        if (plugin instanceof FindMerchHybridPlugin) {
            return (FindMerchHybridPlugin) plugin;
        }
        return null;
    }
}
