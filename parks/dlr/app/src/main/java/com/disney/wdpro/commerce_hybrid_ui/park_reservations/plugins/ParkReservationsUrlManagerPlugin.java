package com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins;

import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.StringUtils;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.NavigationActionDecidable;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/plugins/ParkReservationsUrlManagerPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/NavigationActionDecidable;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/plugins/ParkReservationsUrlManagerPlugin$ParkReservationsUrlManagerPluginListener;", "startUrl", "", "getId", "decidePolicy", "", "url", "init", "", "ParkReservationsUrlManagerPluginListener", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkReservationsUrlManagerPlugin extends Plugin implements NavigationActionDecidable {

    @NotNull
    public static final String ID = "ParkReservationsUrlManagerPlugin";

    @Nullable
    private ParkReservationsUrlManagerPluginListener listener;

    @Nullable
    private String startUrl;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/plugins/ParkReservationsUrlManagerPlugin$ParkReservationsUrlManagerPluginListener;", "", "onInterceptUrl", "", "url", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ParkReservationsUrlManagerPluginListener {
        void onInterceptUrl(@NotNull String url);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParkReservationsUrlManagerPlugin(@NotNull PluginConfig pluginConfig) {
        super(pluginConfig);
        Intrinsics.checkNotNullParameter(pluginConfig, EnchantingExtrasConstants.CONFIG_DETAIL_FLOW);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    public int decidePolicy(@NotNull String url) {
        boolean z;
        Intrinsics.checkNotNullParameter(url, "url");
        String stringWithoutLastCharacter = StringUtils.getStringWithoutLastCharacter(url, CommerceHybridConstants.TRAILING_SLASH);
        Intrinsics.checkNotNull(stringWithoutLastCharacter);
        boolean z2 = StringsKt.contains$default(stringWithoutLastCharacter, CommerceHybridConstants.WDW_LINK_TNP_URL, false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter, CommerceHybridConstants.DLR_LINK_TNP_URL, false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter, CommerceHybridConstants.RESORT_CLAIM_URL, false, 2, (Object) null);
        boolean zContains$default = StringsKt.contains$default(stringWithoutLastCharacter, "/my-hotel-reservation", false, 2, (Object) null);
        boolean z3 = !StringsKt.contains$default(stringWithoutLastCharacter, UniversalCheckoutConstants.DINING_PLANS_LINK, false, 2, (Object) null) && StringsKt.endsWith$default(stringWithoutLastCharacter, UniversalCheckoutConstants.MY_PLANS_LINK, false, 2, (Object) null);
        boolean zContains$default2 = StringsKt.contains$default(stringWithoutLastCharacter, CommerceHybridConstants.TEL_CONSTANT, false, 2, (Object) null);
        if (StringsKt.contains$default(stringWithoutLastCharacter, CommerceHybridConstants.DISNEY_LOGIN, false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter, CommerceHybridConstants.QUEUE_IT_WAITING_ROOM_URL, false, 2, (Object) null) || StringsKt.contains$default(stringWithoutLastCharacter, CommerceHybridConstants.QUEUE_IT_NET_WAITING_ROOM_URL, false, 2, (Object) null)) {
            z = false;
        } else {
            String hostAndBasePath = StringUtils.getHostAndBasePath(stringWithoutLastCharacter);
            String str = this.startUrl;
            Intrinsics.checkNotNull(str);
            if (StringsKt.contains$default(hostAndBasePath, StringUtils.getHostAndBasePath(str), false, 2, (Object) null)) {
                z = false;
            } else {
                z = true;
            }
        }
        if (!z2 && !zContains$default && !z3 && !z && !zContains$default2) {
            return 1;
        }
        ParkReservationsUrlManagerPluginListener parkReservationsUrlManagerPluginListener = this.listener;
        if (parkReservationsUrlManagerPluginListener != null) {
            parkReservationsUrlManagerPluginListener.onInterceptUrl(stringWithoutLastCharacter);
        }
        return 0;
    }

    @NotNull
    public String getId() {
        return ID;
    }

    public final void init(@Nullable String startUrl, @NotNull ParkReservationsUrlManagerPluginListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.startUrl = startUrl;
        this.listener = listener;
    }
}
