package com.disney.wdpro.ticketcommerce.ui.managers;

import com.disney.wdpro.dash.g;
import com.disney.wdpro.ticketcommerce.couchbase.CommercePricingModal;
import com.disney.wdpro.ticketcommerce.couchbase.CommercePricingModalRepository;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketMods;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketModsRepository;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketSales;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketSalesRepository;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketUpgrades;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceTicketUpgradesRepository;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b#\u0018\u0000 >2\u00020\u0001:\u0001>B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u001a\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001e\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010 \u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\"\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010#\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010$\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010%\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010&\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010'\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010(\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010)\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010*\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010+\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010,\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010-\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010.\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010/\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u00100\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u00101\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u00102\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u00103\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u00104\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u00105\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u00106\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u00107\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u00108\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u00109\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010:\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010;\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010<\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010=\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManagerImpl;", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "commerceTicketSalesRepository", "Lcom/disney/wdpro/ticketcommerce/couchbase/CommerceTicketSalesRepository;", "commerceTicketModsRepository", "Lcom/disney/wdpro/ticketcommerce/couchbase/CommerceTicketModsRepository;", "commerceTicketUpgradesRepository", "Lcom/disney/wdpro/ticketcommerce/couchbase/CommerceTicketUpgradesRepository;", "commercePricingModalRepository", "Lcom/disney/wdpro/ticketcommerce/couchbase/CommercePricingModalRepository;", "<init>", "(Lcom/disney/wdpro/ticketcommerce/couchbase/CommerceTicketSalesRepository;Lcom/disney/wdpro/ticketcommerce/couchbase/CommerceTicketModsRepository;Lcom/disney/wdpro/ticketcommerce/couchbase/CommerceTicketUpgradesRepository;Lcom/disney/wdpro/ticketcommerce/couchbase/CommercePricingModalRepository;)V", "getImportantInfoAlert", "", "key", "getPriceSummaryString", "getSelectDateString", "getSelectNumberOfDaysString", "getSelectPartyString", "getSelectTicketTypeString", "getServiceErrorsString", "getTicketDetailsString", "getTicketTypeDetailsMapString", "getTicketTypeTitleMapString", "getUrlsString", "getLowestRateString", "getPartySelectString", "isTicketUpgrade", "", "getHubString", "getChangeDateString", "getChangeNumOfDaysString", "getChangeTicketTypeString", "getChangeTicketTypeViewDetailsModelString", "getChangeGeniePlusString", "getChangeGeniePlusViewDetailsModelString", "getChangeThemeParkString", "getConfirmPurchaseString", "getConfirmationString", "getValidityDatesString", "getBlockoutConfigurationString", "getWillCallString", "getDaysRemainingString", "getStopSaleMessageString", "getUnavailableString", "getIconString", "getNewPriceString", "getNewPriceTemplateString", "getOldPriceString", "getOldPriceTemplateString", "getValidOnSingleDayTemplateString", "getValidOnMultipleDayTemplateString", "getMainTitleString", "getMainDescriptionString", "getSecondaryDescriptionString", "getValidOnSingleDayString", "getValidOnMultiDayString", "getDownPaymentTemplateString", "getMonthlyPaymentTemplateString", "getDeclinePriceChangesString", "getAcceptPriceChangesString", "getBackButtonMessage", "Companion", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CouchbaseResourceManagerImpl implements CouchbaseResourceManager {

    @NotNull
    private static final String DEFAULT_STRING = "";

    @NotNull
    private final CommercePricingModalRepository commercePricingModalRepository;

    @NotNull
    private final CommerceTicketModsRepository commerceTicketModsRepository;

    @NotNull
    private final CommerceTicketSalesRepository commerceTicketSalesRepository;

    @NotNull
    private final CommerceTicketUpgradesRepository commerceTicketUpgradesRepository;

    public CouchbaseResourceManagerImpl(@NotNull CommerceTicketSalesRepository commerceTicketSalesRepository, @NotNull CommerceTicketModsRepository commerceTicketModsRepository, @NotNull CommerceTicketUpgradesRepository commerceTicketUpgradesRepository, @NotNull CommercePricingModalRepository commercePricingModalRepository) {
        Intrinsics.checkNotNullParameter(commerceTicketSalesRepository, "commerceTicketSalesRepository");
        Intrinsics.checkNotNullParameter(commerceTicketModsRepository, "commerceTicketModsRepository");
        Intrinsics.checkNotNullParameter(commerceTicketUpgradesRepository, "commerceTicketUpgradesRepository");
        Intrinsics.checkNotNullParameter(commercePricingModalRepository, "commercePricingModalRepository");
        this.commerceTicketSalesRepository = commerceTicketSalesRepository;
        this.commerceTicketModsRepository = commerceTicketModsRepository;
        this.commerceTicketUpgradesRepository = commerceTicketUpgradesRepository;
        this.commercePricingModalRepository = commercePricingModalRepository;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getAcceptPriceChangesString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeModalBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeModalBody = strings.getModsNativeModalBody()) == null || (orDefault = modsNativeModalBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getBackButtonMessage(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeModalBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeModalBody = strings.getModsNativeModalBody()) == null || (orDefault = modsNativeModalBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getBlockoutConfigurationString(@NotNull String key, boolean isTicketUpgrade) {
        CommerceTicketMods.Strings strings;
        Map<String, String> blockoutConfiguration;
        String orDefault;
        CommerceTicketUpgrades.Strings strings2;
        Map<String, String> blockoutConfiguration2;
        String orDefault2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isTicketUpgrade) {
            g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
            Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
            CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
            return (commerceTicketUpgrades2 == null || (strings2 = commerceTicketUpgrades2.getStrings()) == null || (blockoutConfiguration2 = strings2.getBlockoutConfiguration()) == null || (orDefault2 = blockoutConfiguration2.getOrDefault(key, "")) == null) ? "" : orDefault2;
        }
        g<CommerceTicketMods> commerceTicketMods = this.commerceTicketModsRepository.getCommerceTicketMods();
        Intrinsics.checkNotNullExpressionValue(commerceTicketMods, "getCommerceTicketMods(...)");
        CommerceTicketMods commerceTicketMods2 = (CommerceTicketMods) CollectionsKt.firstOrNull(commerceTicketMods);
        return (commerceTicketMods2 == null || (strings = commerceTicketMods2.getStrings()) == null || (blockoutConfiguration = strings.getBlockoutConfiguration()) == null || (orDefault = blockoutConfiguration.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getChangeDateString(@NotNull String key, boolean isTicketUpgrade) {
        CommerceTicketMods.Strings strings;
        Map<String, String> changeDate;
        String orDefault;
        CommerceTicketUpgrades.Strings strings2;
        Map<String, String> changeDate2;
        String orDefault2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isTicketUpgrade) {
            g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
            Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
            CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
            return (commerceTicketUpgrades2 == null || (strings2 = commerceTicketUpgrades2.getStrings()) == null || (changeDate2 = strings2.getChangeDate()) == null || (orDefault2 = changeDate2.getOrDefault(key, "")) == null) ? "" : orDefault2;
        }
        g<CommerceTicketMods> commerceTicketMods = this.commerceTicketModsRepository.getCommerceTicketMods();
        Intrinsics.checkNotNullExpressionValue(commerceTicketMods, "getCommerceTicketMods(...)");
        CommerceTicketMods commerceTicketMods2 = (CommerceTicketMods) CollectionsKt.firstOrNull(commerceTicketMods);
        return (commerceTicketMods2 == null || (strings = commerceTicketMods2.getStrings()) == null || (changeDate = strings.getChangeDate()) == null || (orDefault = changeDate.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getChangeGeniePlusString(@NotNull String key, boolean isTicketUpgrade) {
        String str;
        CommerceTicketMods.Strings strings;
        Map<String, Object> changeGeniePlus;
        CommerceTicketUpgrades.Strings strings2;
        Map<String, Object> changeGeniePlus2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isTicketUpgrade) {
            g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
            Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
            CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
            Object obj = (commerceTicketUpgrades2 == null || (strings2 = commerceTicketUpgrades2.getStrings()) == null || (changeGeniePlus2 = strings2.getChangeGeniePlus()) == null) ? null : changeGeniePlus2.get(key);
            str = obj instanceof String ? (String) obj : null;
            return str == null ? "" : str;
        }
        g<CommerceTicketMods> commerceTicketMods = this.commerceTicketModsRepository.getCommerceTicketMods();
        Intrinsics.checkNotNullExpressionValue(commerceTicketMods, "getCommerceTicketMods(...)");
        CommerceTicketMods commerceTicketMods2 = (CommerceTicketMods) CollectionsKt.firstOrNull(commerceTicketMods);
        Object obj2 = (commerceTicketMods2 == null || (strings = commerceTicketMods2.getStrings()) == null || (changeGeniePlus = strings.getChangeGeniePlus()) == null) ? null : changeGeniePlus.get(key);
        str = obj2 instanceof String ? (String) obj2 : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getChangeGeniePlusViewDetailsModelString(@NotNull String key, boolean isTicketUpgrade) {
        Object obj;
        String str;
        CommerceTicketMods.Strings strings;
        Map<String, Object> changeGeniePlus;
        Object obj2;
        CommerceTicketUpgrades.Strings strings2;
        Map<String, Object> changeGeniePlus2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isTicketUpgrade) {
            g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
            Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
            CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
            Object obj3 = (commerceTicketUpgrades2 == null || (strings2 = commerceTicketUpgrades2.getStrings()) == null || (changeGeniePlus2 = strings2.getChangeGeniePlus()) == null) ? null : changeGeniePlus2.get(CouchbaseResourceConstants.VIEW_DETAILS_MODEL);
            Map map = obj3 instanceof Map ? (Map) obj3 : null;
            if (map == null || (obj2 = map.get(key)) == null) {
                obj2 = "";
            }
            str = obj2 instanceof String ? (String) obj2 : null;
            return str == null ? "" : str;
        }
        g<CommerceTicketMods> commerceTicketMods = this.commerceTicketModsRepository.getCommerceTicketMods();
        Intrinsics.checkNotNullExpressionValue(commerceTicketMods, "getCommerceTicketMods(...)");
        CommerceTicketMods commerceTicketMods2 = (CommerceTicketMods) CollectionsKt.firstOrNull(commerceTicketMods);
        Object obj4 = (commerceTicketMods2 == null || (strings = commerceTicketMods2.getStrings()) == null || (changeGeniePlus = strings.getChangeGeniePlus()) == null) ? null : changeGeniePlus.get(CouchbaseResourceConstants.VIEW_DETAILS_MODEL);
        Map map2 = obj4 instanceof Map ? (Map) obj4 : null;
        if (map2 == null || (obj = map2.get(key)) == null) {
            obj = "";
        }
        str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getChangeNumOfDaysString(@NotNull String key, boolean isTicketUpgrade) {
        CommerceTicketMods.Strings strings;
        Map<String, String> changeNumOfDays;
        String orDefault;
        CommerceTicketUpgrades.Strings strings2;
        Map<String, String> changeNumOfDays2;
        String orDefault2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isTicketUpgrade) {
            g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
            Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
            CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
            return (commerceTicketUpgrades2 == null || (strings2 = commerceTicketUpgrades2.getStrings()) == null || (changeNumOfDays2 = strings2.getChangeNumOfDays()) == null || (orDefault2 = changeNumOfDays2.getOrDefault(key, "")) == null) ? "" : orDefault2;
        }
        g<CommerceTicketMods> commerceTicketMods = this.commerceTicketModsRepository.getCommerceTicketMods();
        Intrinsics.checkNotNullExpressionValue(commerceTicketMods, "getCommerceTicketMods(...)");
        CommerceTicketMods commerceTicketMods2 = (CommerceTicketMods) CollectionsKt.firstOrNull(commerceTicketMods);
        return (commerceTicketMods2 == null || (strings = commerceTicketMods2.getStrings()) == null || (changeNumOfDays = strings.getChangeNumOfDays()) == null || (orDefault = changeNumOfDays.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getChangeThemeParkString(@NotNull String key, boolean isTicketUpgrade) {
        CommerceTicketMods.Strings strings;
        Map<String, String> changeThemePark;
        String orDefault;
        CommerceTicketUpgrades.Strings strings2;
        Map<String, String> changeThemePark2;
        String orDefault2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isTicketUpgrade) {
            g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
            Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
            CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
            return (commerceTicketUpgrades2 == null || (strings2 = commerceTicketUpgrades2.getStrings()) == null || (changeThemePark2 = strings2.getChangeThemePark()) == null || (orDefault2 = changeThemePark2.getOrDefault(key, "")) == null) ? "" : orDefault2;
        }
        g<CommerceTicketMods> commerceTicketMods = this.commerceTicketModsRepository.getCommerceTicketMods();
        Intrinsics.checkNotNullExpressionValue(commerceTicketMods, "getCommerceTicketMods(...)");
        CommerceTicketMods commerceTicketMods2 = (CommerceTicketMods) CollectionsKt.firstOrNull(commerceTicketMods);
        return (commerceTicketMods2 == null || (strings = commerceTicketMods2.getStrings()) == null || (changeThemePark = strings.getChangeThemePark()) == null || (orDefault = changeThemePark.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getChangeTicketTypeString(@NotNull String key, boolean isTicketUpgrade) {
        String str;
        CommerceTicketMods.Strings strings;
        Map<String, Object> changeTicketType;
        CommerceTicketUpgrades.Strings strings2;
        Map<String, Object> changeTicketType2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isTicketUpgrade) {
            g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
            Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
            CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
            Object obj = (commerceTicketUpgrades2 == null || (strings2 = commerceTicketUpgrades2.getStrings()) == null || (changeTicketType2 = strings2.getChangeTicketType()) == null) ? null : changeTicketType2.get(key);
            str = obj instanceof String ? (String) obj : null;
            return str == null ? "" : str;
        }
        g<CommerceTicketMods> commerceTicketMods = this.commerceTicketModsRepository.getCommerceTicketMods();
        Intrinsics.checkNotNullExpressionValue(commerceTicketMods, "getCommerceTicketMods(...)");
        CommerceTicketMods commerceTicketMods2 = (CommerceTicketMods) CollectionsKt.firstOrNull(commerceTicketMods);
        Object obj2 = (commerceTicketMods2 == null || (strings = commerceTicketMods2.getStrings()) == null || (changeTicketType = strings.getChangeTicketType()) == null) ? null : changeTicketType.get(key);
        str = obj2 instanceof String ? (String) obj2 : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getChangeTicketTypeViewDetailsModelString(@NotNull String key, boolean isTicketUpgrade) {
        Object obj;
        String str;
        CommerceTicketMods.Strings strings;
        Map<String, Object> changeTicketType;
        Object obj2;
        CommerceTicketUpgrades.Strings strings2;
        Map<String, Object> changeTicketType2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isTicketUpgrade) {
            g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
            Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
            CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
            Object obj3 = (commerceTicketUpgrades2 == null || (strings2 = commerceTicketUpgrades2.getStrings()) == null || (changeTicketType2 = strings2.getChangeTicketType()) == null) ? null : changeTicketType2.get(CouchbaseResourceConstants.VIEW_DETAILS_MODEL);
            Map map = obj3 instanceof Map ? (Map) obj3 : null;
            if (map == null || (obj2 = map.get(key)) == null) {
                obj2 = "";
            }
            str = obj2 instanceof String ? (String) obj2 : null;
            return str == null ? "" : str;
        }
        g<CommerceTicketMods> commerceTicketMods = this.commerceTicketModsRepository.getCommerceTicketMods();
        Intrinsics.checkNotNullExpressionValue(commerceTicketMods, "getCommerceTicketMods(...)");
        CommerceTicketMods commerceTicketMods2 = (CommerceTicketMods) CollectionsKt.firstOrNull(commerceTicketMods);
        Object obj4 = (commerceTicketMods2 == null || (strings = commerceTicketMods2.getStrings()) == null || (changeTicketType = strings.getChangeTicketType()) == null) ? null : changeTicketType.get(CouchbaseResourceConstants.VIEW_DETAILS_MODEL);
        Map map2 = obj4 instanceof Map ? (Map) obj4 : null;
        if (map2 == null || (obj = map2.get(key)) == null) {
            obj = "";
        }
        str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getConfirmPurchaseString(@NotNull String key, boolean isTicketUpgrade) {
        CommerceTicketMods.Strings strings;
        Map<String, String> confirmPurchase;
        String orDefault;
        CommerceTicketUpgrades.Strings strings2;
        Map<String, String> confirmPurchase2;
        String orDefault2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isTicketUpgrade) {
            g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
            Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
            CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
            return (commerceTicketUpgrades2 == null || (strings2 = commerceTicketUpgrades2.getStrings()) == null || (confirmPurchase2 = strings2.getConfirmPurchase()) == null || (orDefault2 = confirmPurchase2.getOrDefault(key, "")) == null) ? "" : orDefault2;
        }
        g<CommerceTicketMods> commerceTicketMods = this.commerceTicketModsRepository.getCommerceTicketMods();
        Intrinsics.checkNotNullExpressionValue(commerceTicketMods, "getCommerceTicketMods(...)");
        CommerceTicketMods commerceTicketMods2 = (CommerceTicketMods) CollectionsKt.firstOrNull(commerceTicketMods);
        return (commerceTicketMods2 == null || (strings = commerceTicketMods2.getStrings()) == null || (confirmPurchase = strings.getConfirmPurchase()) == null || (orDefault = confirmPurchase.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getConfirmationString(@NotNull String key, boolean isTicketUpgrade) {
        CommerceTicketMods.Strings strings;
        Map<String, String> confirmation;
        String orDefault;
        CommerceTicketUpgrades.Strings strings2;
        Map<String, String> confirmation2;
        String orDefault2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isTicketUpgrade) {
            g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
            Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
            CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
            return (commerceTicketUpgrades2 == null || (strings2 = commerceTicketUpgrades2.getStrings()) == null || (confirmation2 = strings2.getConfirmation()) == null || (orDefault2 = confirmation2.getOrDefault(key, "")) == null) ? "" : orDefault2;
        }
        g<CommerceTicketMods> commerceTicketMods = this.commerceTicketModsRepository.getCommerceTicketMods();
        Intrinsics.checkNotNullExpressionValue(commerceTicketMods, "getCommerceTicketMods(...)");
        CommerceTicketMods commerceTicketMods2 = (CommerceTicketMods) CollectionsKt.firstOrNull(commerceTicketMods);
        return (commerceTicketMods2 == null || (strings = commerceTicketMods2.getStrings()) == null || (confirmation = strings.getConfirmation()) == null || (orDefault = confirmation.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getDaysRemainingString(@NotNull String key) {
        CommerceTicketUpgrades.Strings strings;
        Map<String, String> daysRemaining;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
        Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
        CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
        return (commerceTicketUpgrades2 == null || (strings = commerceTicketUpgrades2.getStrings()) == null || (daysRemaining = strings.getDaysRemaining()) == null || (orDefault = daysRemaining.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getDeclinePriceChangesString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeModalBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeModalBody = strings.getModsNativeModalBody()) == null || (orDefault = modsNativeModalBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getDownPaymentTemplateString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeModalBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeModalBody = strings.getModsNativeModalBody()) == null || (orDefault = modsNativeModalBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getHubString(@NotNull String key, boolean isTicketUpgrade) {
        CommerceTicketMods.Strings strings;
        Map<String, String> hub;
        String orDefault;
        CommerceTicketUpgrades.Strings strings2;
        Map<String, String> hub2;
        String orDefault2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isTicketUpgrade) {
            g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
            Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
            CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
            return (commerceTicketUpgrades2 == null || (strings2 = commerceTicketUpgrades2.getStrings()) == null || (hub2 = strings2.getHub()) == null || (orDefault2 = hub2.getOrDefault(key, "")) == null) ? "" : orDefault2;
        }
        g<CommerceTicketMods> commerceTicketMods = this.commerceTicketModsRepository.getCommerceTicketMods();
        Intrinsics.checkNotNullExpressionValue(commerceTicketMods, "getCommerceTicketMods(...)");
        CommerceTicketMods commerceTicketMods2 = (CommerceTicketMods) CollectionsKt.firstOrNull(commerceTicketMods);
        return (commerceTicketMods2 == null || (strings = commerceTicketMods2.getStrings()) == null || (hub = strings.getHub()) == null || (orDefault = hub.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getIconString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeDefaultItemBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeDefaultItemBody = strings.getModsNativeDefaultItemBody()) == null || (orDefault = modsNativeDefaultItemBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getImportantInfoAlert(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, String> importantInfoAlert;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        return (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (importantInfoAlert = strings.getImportantInfoAlert()) == null || (orDefault = importantInfoAlert.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getLowestRateString(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, String> lowestRate;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        return (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (lowestRate = strings.getLowestRate()) == null || (orDefault = lowestRate.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getMainDescriptionString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeModalBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeModalBody = strings.getModsNativeModalBody()) == null || (orDefault = modsNativeModalBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getMainTitleString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeModalBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeModalBody = strings.getModsNativeModalBody()) == null || (orDefault = modsNativeModalBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getMonthlyPaymentTemplateString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeModalBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeModalBody = strings.getModsNativeModalBody()) == null || (orDefault = modsNativeModalBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getNewPriceString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeDefaultItemBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeDefaultItemBody = strings.getModsNativeDefaultItemBody()) == null || (orDefault = modsNativeDefaultItemBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getNewPriceTemplateString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeDefaultItemBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeDefaultItemBody = strings.getModsNativeDefaultItemBody()) == null || (orDefault = modsNativeDefaultItemBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getOldPriceString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeDefaultItemBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeDefaultItemBody = strings.getModsNativeDefaultItemBody()) == null || (orDefault = modsNativeDefaultItemBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getOldPriceTemplateString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeDefaultItemBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeDefaultItemBody = strings.getModsNativeDefaultItemBody()) == null || (orDefault = modsNativeDefaultItemBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getPartySelectString(@NotNull String key, boolean isTicketUpgrade) {
        CommerceTicketMods.Strings strings;
        Map<String, String> partySelect;
        String orDefault;
        CommerceTicketUpgrades.Strings strings2;
        Map<String, String> partySelect2;
        String orDefault2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isTicketUpgrade) {
            g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
            Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
            CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
            return (commerceTicketUpgrades2 == null || (strings2 = commerceTicketUpgrades2.getStrings()) == null || (partySelect2 = strings2.getPartySelect()) == null || (orDefault2 = partySelect2.getOrDefault(key, "")) == null) ? "" : orDefault2;
        }
        g<CommerceTicketMods> commerceTicketMods = this.commerceTicketModsRepository.getCommerceTicketMods();
        Intrinsics.checkNotNullExpressionValue(commerceTicketMods, "getCommerceTicketMods(...)");
        CommerceTicketMods commerceTicketMods2 = (CommerceTicketMods) CollectionsKt.firstOrNull(commerceTicketMods);
        return (commerceTicketMods2 == null || (strings = commerceTicketMods2.getStrings()) == null || (partySelect = strings.getPartySelect()) == null || (orDefault = partySelect.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getPriceSummaryString(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, String> priceSummary;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        return (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (priceSummary = strings.getPriceSummary()) == null || (orDefault = priceSummary.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getSecondaryDescriptionString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeModalBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeModalBody = strings.getModsNativeModalBody()) == null || (orDefault = modsNativeModalBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getSelectDateString(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, String> selectDate;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        return (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (selectDate = strings.getSelectDate()) == null || (orDefault = selectDate.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getSelectNumberOfDaysString(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, String> selectNumberOfDays;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        return (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (selectNumberOfDays = strings.getSelectNumberOfDays()) == null || (orDefault = selectNumberOfDays.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getSelectPartyString(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, String> selectParty;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        return (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (selectParty = strings.getSelectParty()) == null || (orDefault = selectParty.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getSelectTicketTypeString(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, String> selectTicketType;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        return (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (selectTicketType = strings.getSelectTicketType()) == null || (orDefault = selectTicketType.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getServiceErrorsString(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, String> serviceErrors;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        return (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (serviceErrors = strings.getServiceErrors()) == null || (orDefault = serviceErrors.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getStopSaleMessageString(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, String> selectTicketType;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        return (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (selectTicketType = strings.getSelectTicketType()) == null || (orDefault = selectTicketType.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getTicketDetailsString(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, String> ticketDetails;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        return (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (ticketDetails = strings.getTicketDetails()) == null || (orDefault = ticketDetails.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getTicketTypeDetailsMapString(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, String> ticketTypeDetailsMap;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        return (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (ticketTypeDetailsMap = strings.getTicketTypeDetailsMap()) == null || (orDefault = ticketTypeDetailsMap.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getTicketTypeTitleMapString(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, String> ticketTypeTitleMap;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        return (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (ticketTypeTitleMap = strings.getTicketTypeTitleMap()) == null || (orDefault = ticketTypeTitleMap.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getUnavailableString(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, String> selectTicketType;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        return (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (selectTicketType = strings.getSelectTicketType()) == null || (orDefault = selectTicketType.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getUrlsString(@NotNull String key) {
        CommerceTicketSales.Strings strings;
        Map<String, Object> urls;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketSales> commerceTicketSales = this.commerceTicketSalesRepository.getCommerceTicketSales();
        Intrinsics.checkNotNullExpressionValue(commerceTicketSales, "getCommerceTicketSales(...)");
        CommerceTicketSales commerceTicketSales2 = (CommerceTicketSales) CollectionsKt.firstOrNull(commerceTicketSales);
        Object orDefault = (commerceTicketSales2 == null || (strings = commerceTicketSales2.getStrings()) == null || (urls = strings.getUrls()) == null) ? null : urls.getOrDefault(key, "");
        if (!(orDefault instanceof Map)) {
            return "";
        }
        Object obj = ((Map) orDefault).get(key);
        if (obj == null) {
            obj = "";
        }
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getValidOnMultiDayString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeModalBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeModalBody = strings.getModsNativeModalBody()) == null || (orDefault = modsNativeModalBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getValidOnMultipleDayTemplateString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeDefaultItemBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeDefaultItemBody = strings.getModsNativeDefaultItemBody()) == null || (orDefault = modsNativeDefaultItemBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getValidOnSingleDayString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeModalBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeModalBody = strings.getModsNativeModalBody()) == null || (orDefault = modsNativeModalBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getValidOnSingleDayTemplateString(@NotNull String key) {
        CommercePricingModal.Strings strings;
        Map<String, String> modsNativeDefaultItemBody;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommercePricingModal> commercePricingModal = this.commercePricingModalRepository.getCommercePricingModal();
        Intrinsics.checkNotNullExpressionValue(commercePricingModal, "getCommercePricingModal(...)");
        CommercePricingModal commercePricingModal2 = (CommercePricingModal) CollectionsKt.firstOrNull(commercePricingModal);
        return (commercePricingModal2 == null || (strings = commercePricingModal2.getStrings()) == null || (modsNativeDefaultItemBody = strings.getModsNativeDefaultItemBody()) == null || (orDefault = modsNativeDefaultItemBody.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getValidityDatesString(@NotNull String key, boolean isTicketUpgrade) {
        CommerceTicketMods.Strings strings;
        Map<String, String> validityDates;
        String orDefault;
        CommerceTicketUpgrades.Strings strings2;
        Map<String, String> validityDates2;
        String orDefault2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isTicketUpgrade) {
            g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
            Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
            CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
            return (commerceTicketUpgrades2 == null || (strings2 = commerceTicketUpgrades2.getStrings()) == null || (validityDates2 = strings2.getValidityDates()) == null || (orDefault2 = validityDates2.getOrDefault(key, "")) == null) ? "" : orDefault2;
        }
        g<CommerceTicketMods> commerceTicketMods = this.commerceTicketModsRepository.getCommerceTicketMods();
        Intrinsics.checkNotNullExpressionValue(commerceTicketMods, "getCommerceTicketMods(...)");
        CommerceTicketMods commerceTicketMods2 = (CommerceTicketMods) CollectionsKt.firstOrNull(commerceTicketMods);
        return (commerceTicketMods2 == null || (strings = commerceTicketMods2.getStrings()) == null || (validityDates = strings.getValidityDates()) == null || (orDefault = validityDates.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager
    @NotNull
    public String getWillCallString(@NotNull String key) {
        CommerceTicketUpgrades.Strings strings;
        Map<String, String> willCall;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceTicketUpgrades> commerceTicketUpgrades = this.commerceTicketUpgradesRepository.getCommerceTicketUpgrades();
        Intrinsics.checkNotNullExpressionValue(commerceTicketUpgrades, "getCommerceTicketUpgrades(...)");
        CommerceTicketUpgrades commerceTicketUpgrades2 = (CommerceTicketUpgrades) CollectionsKt.firstOrNull(commerceTicketUpgrades);
        return (commerceTicketUpgrades2 == null || (strings = commerceTicketUpgrades2.getStrings()) == null || (willCall = strings.getWillCall()) == null || (orDefault = willCall.getOrDefault(key, "")) == null) ? "" : orDefault;
    }
}
