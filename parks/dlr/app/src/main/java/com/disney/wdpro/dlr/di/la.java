package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010 \u001a\u00020\u001f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0016¢\u0006\u0004\b$\u0010\u0011J\u0013\u0010&\u001a\u0006\u0012\u0002\b\u00030%H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010+R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/dlr/di/la;", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "Lcom/disney/wdpro/secommerce/SpecialEventCommerceConfiguration;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ticketsandpasses/TicketsAndPassesConfiguration;", "ticketsAndPassesConfiguration", "Lcom/disney/wdpro/dlr/l;", "dlrNavigationEntriesProvider", "Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;", "dlrSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ticketsandpasses/TicketsAndPassesConfiguration;Lcom/disney/wdpro/dlr/l;Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "", "useEnv2", "()Z", "useMockServices", "isScreenRecordingEnabled", "", "getTicketCommerceHelpDeskPhoneNumber", "()Ljava/lang/String;", "Ljava/util/Calendar;", "getTicketSalesSellableDate", "()Ljava/util/Calendar;", "Lcom/disney/wdpro/ticketsandpasses/service/DisneyThemePark;", "getThemePark", "()Lcom/disney/wdpro/ticketsandpasses/service/DisneyThemePark;", "productId", "affiliation", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getTicketSalesNavigationEntry", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getAPSalesNavigationEntry", "()Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "isNewRelicAnalyticsTrackerEnabled", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getTicketAndPassesNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "Landroid/content/Context;", "Lcom/disney/wdpro/ticketsandpasses/TicketsAndPassesConfiguration;", "Lcom/disney/wdpro/dlr/l;", "Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class la implements AdmissionOverviewConfiguration, SpecialEventCommerceConfiguration {

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.dlr.l dlrNavigationEntriesProvider;

    @NotNull
    private final DLRSecretConfig dlrSecretConfig;

    @NotNull
    private final GlobalResourceManager globalResourceManager;

    @NotNull
    private final TicketsAndPassesConfiguration ticketsAndPassesConfiguration;

    public la(@NotNull Context context, @NotNull TicketsAndPassesConfiguration ticketsAndPassesConfiguration, @NotNull com.disney.wdpro.dlr.l lVar, @NotNull DLRSecretConfig dLRSecretConfig, @NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ticketsAndPassesConfiguration, "ticketsAndPassesConfiguration");
        Intrinsics.checkNotNullParameter(lVar, "dlrNavigationEntriesProvider");
        Intrinsics.checkNotNullParameter(dLRSecretConfig, "dlrSecretConfig");
        Intrinsics.checkNotNullParameter(globalResourceManager, "globalResourceManager");
        this.context = context;
        this.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
        this.dlrNavigationEntriesProvider = lVar;
        this.dlrSecretConfig = dLRSecretConfig;
        this.globalResourceManager = globalResourceManager;
    }

    @NotNull
    public IntentNavigationEntry getAPSalesNavigationEntry() {
        IntentNavigationEntry aPSalesNavigationEntry = this.ticketsAndPassesConfiguration.getAPSalesNavigationEntry();
        Intrinsics.checkNotNullExpressionValue(aPSalesNavigationEntry, "getAPSalesNavigationEntry(...)");
        return aPSalesNavigationEntry;
    }

    @NotNull
    public DisneyThemePark getThemePark() {
        DisneyThemePark themePark = this.ticketsAndPassesConfiguration.getThemePark();
        Intrinsics.checkNotNullExpressionValue(themePark, "getThemePark(...)");
        return themePark;
    }

    @NotNull
    public NavigationEntry<?> getTicketAndPassesNavigationEntry() {
        IntentNavigationEntry ticketsAndPassesNavigationEntry = this.dlrNavigationEntriesProvider.getTicketsAndPassesNavigationEntry();
        Intrinsics.checkNotNullExpressionValue(ticketsAndPassesNavigationEntry, "getTicketsAndPassesNavigationEntry(...)");
        return ticketsAndPassesNavigationEntry;
    }

    @NotNull
    public String getTicketCommerceHelpDeskPhoneNumber() {
        return this.globalResourceManager.getHelpDeskNumber("tickets");
    }

    @NotNull
    public IntentNavigationEntry getTicketSalesNavigationEntry(@Nullable String productId, @Nullable String affiliation) {
        IntentNavigationEntry ticketSalesNavigationEntry = this.ticketsAndPassesConfiguration.getTicketSalesNavigationEntry(productId, affiliation);
        Intrinsics.checkNotNullExpressionValue(ticketSalesNavigationEntry, "getTicketSalesNavigationEntry(...)");
        return ticketSalesNavigationEntry;
    }

    @Nullable
    public Calendar getTicketSalesSellableDate() {
        return this.dlrSecretConfig.getTicketSalesSellableOnDate();
    }

    public boolean isNewRelicAnalyticsTrackerEnabled() {
        return this.dlrSecretConfig.getNewRelicAnalyticsTrackerEnabled();
    }

    public boolean isScreenRecordingEnabled() {
        return false;
    }

    public boolean useEnv2() {
        return this.ticketsAndPassesConfiguration.useEnv2();
    }

    public boolean useMockServices() {
        return this.ticketsAndPassesConfiguration.useMockServices();
    }
}
