package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\fJ'\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000f\u0010\fJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\fJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutToggleUtils;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UnifiedCheckoutSecretConfig;", "ucSecretSecretConfig", "", "isUnifiedCheckoutTicketSalesEnabled", "(Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UnifiedCheckoutSecretConfig;)Z", "isUnifiedCheckoutTicketModsEnabled", "isUnifiedCheckoutTicketUpgradesEnabled", "isUnifiedCheckoutSpecialEventsEnabled", "isUnifiedCheckoutMemoryMakerEnabled", "isUCContentBundlingEnabled", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UniversalCheckoutToggleUtils {

    @NotNull
    public static final UniversalCheckoutToggleUtils INSTANCE = new UniversalCheckoutToggleUtils();

    private UniversalCheckoutToggleUtils() {
    }

    @JvmStatic
    public static final boolean isUCContentBundlingEnabled(@NotNull com.disney.wdpro.commons.utils.a appVersionUtils, @NotNull RemoteConfiguration remoteConfiguration, @NotNull UnifiedCheckoutSecretConfig ucSecretSecretConfig) {
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(ucSecretSecretConfig, "ucSecretSecretConfig");
        return appVersionUtils.b(RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionForUCContentBundlingAndroid"), false);
    }

    @JvmStatic
    public static final boolean isUnifiedCheckoutMemoryMakerEnabled(@NotNull com.disney.wdpro.commons.utils.a appVersionUtils, @NotNull RemoteConfiguration remoteConfiguration, @NotNull UnifiedCheckoutSecretConfig ucSecretSecretConfig) {
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(ucSecretSecretConfig, "ucSecretSecretConfig");
        if (ucSecretSecretConfig.getUnifiedCheckoutMemoryMakerState() == com.disney.wdpro.commons.settings.f.b.REMOTE_CONFIG) {
            return appVersionUtils.b(RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionForUnifiedCheckoutMemoryMakerAndroid"), false);
        }
        return ucSecretSecretConfig.getUnifiedCheckoutMemoryMakerState() == com.disney.wdpro.commons.settings.f.b.ENABLED;
    }

    @JvmStatic
    public static final boolean isUnifiedCheckoutSpecialEventsEnabled(@NotNull com.disney.wdpro.commons.utils.a appVersionUtils, @NotNull RemoteConfiguration remoteConfiguration, @NotNull UnifiedCheckoutSecretConfig ucSecretSecretConfig) {
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(ucSecretSecretConfig, "ucSecretSecretConfig");
        if (ucSecretSecretConfig.getUnifiedCheckoutSpecialEventsState() == com.disney.wdpro.commons.settings.f.b.REMOTE_CONFIG) {
            return appVersionUtils.b(RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionForUnifiedCheckoutSpecialEventsAndroid"), false);
        }
        return ucSecretSecretConfig.getUnifiedCheckoutSpecialEventsState() == com.disney.wdpro.commons.settings.f.b.ENABLED;
    }

    @JvmStatic
    public static final boolean isUnifiedCheckoutTicketModsEnabled(@NotNull com.disney.wdpro.commons.utils.a appVersionUtils, @NotNull RemoteConfiguration remoteConfiguration, @NotNull UnifiedCheckoutSecretConfig ucSecretSecretConfig) {
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(ucSecretSecretConfig, "ucSecretSecretConfig");
        if (ucSecretSecretConfig.getUnifiedCheckoutTicketModsState() == com.disney.wdpro.commons.settings.f.b.REMOTE_CONFIG) {
            return appVersionUtils.b(RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionForUnifiedCheckoutTicketModsAndroid"), false);
        }
        return ucSecretSecretConfig.getUnifiedCheckoutTicketModsState() == com.disney.wdpro.commons.settings.f.b.ENABLED;
    }

    @JvmStatic
    public static final boolean isUnifiedCheckoutTicketSalesEnabled(@NotNull com.disney.wdpro.commons.utils.a appVersionUtils, @NotNull RemoteConfiguration remoteConfiguration, @NotNull UnifiedCheckoutSecretConfig ucSecretSecretConfig) {
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(ucSecretSecretConfig, "ucSecretSecretConfig");
        if (ucSecretSecretConfig.getUnifiedCheckoutTicketSalesState() == com.disney.wdpro.commons.settings.f.b.REMOTE_CONFIG) {
            return appVersionUtils.b(RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionForUnifiedCheckoutTicketSalesAndroid"), false);
        }
        return ucSecretSecretConfig.getUnifiedCheckoutTicketSalesState() == com.disney.wdpro.commons.settings.f.b.ENABLED;
    }

    @JvmStatic
    public static final boolean isUnifiedCheckoutTicketUpgradesEnabled(@NotNull com.disney.wdpro.commons.utils.a appVersionUtils, @NotNull RemoteConfiguration remoteConfiguration, @NotNull UnifiedCheckoutSecretConfig ucSecretSecretConfig) {
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(ucSecretSecretConfig, "ucSecretSecretConfig");
        if (ucSecretSecretConfig.getUnifiedCheckoutTicketUpgradesState() == com.disney.wdpro.commons.settings.f.b.REMOTE_CONFIG) {
            return appVersionUtils.b(RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionForUnifiedCheckoutTicketUpgradesAndroid"), false);
        }
        return ucSecretSecretConfig.getUnifiedCheckoutTicketUpgradesState() == com.disney.wdpro.commons.settings.f.b.ENABLED;
    }
}
