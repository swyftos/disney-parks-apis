package com.disney.wdpro.apcommerce.ui.managers;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.couchbase.CommercePasses;
import com.disney.wdpro.apcommerce.couchbase.CommercePassesRepository;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/apcommerce/ui/managers/PassesResourceManagerImpl;", "Lcom/disney/wdpro/apcommerce/ui/managers/PassesResourceManager;", "commercePassesRepository", "Lcom/disney/wdpro/apcommerce/couchbase/CommercePassesRepository;", "<init>", "(Lcom/disney/wdpro/apcommerce/couchbase/CommercePassesRepository;)V", "getCalendarPath", "", "key", "getAffiliation", "affiliation", "getRenewalsLanding", "getRenewalsPassDetails", "getSalesLanding", "getSalesPassDetails", "getUpgradesLanding", "getUpgradesPassDetails", "getRenewalHeaderHeroImageUrl", "getSaleHeaderHeroImageUrl", "getUpgradeHeaderHeroImageUrl", "getBrick", "getSalesAddOptions", "getSalesAssignGuests", "getUpdateAge", "getUpgradesAddOptions", "getRenewalsAddOptions", "getUpgradesPassesToUpgrade", "getAddGuests", "getCommon", "Companion", "ap-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PassesResourceManagerImpl implements PassesResourceManager {

    @NotNull
    private static final String DEFAULT_STRING = "";

    @NotNull
    private static final String SRC = "src";

    @NotNull
    private final CommercePassesRepository commercePassesRepository;

    public PassesResourceManagerImpl(@NotNull CommercePassesRepository commercePassesRepository) {
        Intrinsics.checkNotNullParameter(commercePassesRepository, "commercePassesRepository");
        this.commercePassesRepository = commercePassesRepository;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getAddGuests(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> addGuest;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        String orDefault = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (addGuest = strings.getAddGuest()) == null) ? null : addGuest.getOrDefault(key, "");
        return orDefault != null ? orDefault : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getAffiliation(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, Object> affiliation;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        if (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (affiliation = strings.getAffiliation()) == null) {
            return "";
        }
        Object obj = affiliation.get(key);
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getBrick(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> brick;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        String orDefault = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (brick = strings.getBrick()) == null) ? null : brick.getOrDefault(key, "");
        return orDefault != null ? orDefault : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getCalendarPath(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> admissionCalendarPaths;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        return (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (admissionCalendarPaths = strings.getAdmissionCalendarPaths()) == null || (orDefault = admissionCalendarPaths.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getCommon(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> common;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        String orDefault = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (common = strings.getCommon()) == null) ? null : common.getOrDefault(key, "");
        return orDefault != null ? orDefault : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getRenewalHeaderHeroImageUrl(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, Object> renewalsLanding;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        Object obj = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (renewalsLanding = strings.getRenewalsLanding()) == null) ? null : renewalsLanding.get(key);
        Map map = obj instanceof Map ? (Map) obj : null;
        Object orDefault = map != null ? map.getOrDefault("src", "") : null;
        String str = orDefault instanceof String ? (String) orDefault : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getRenewalsAddOptions(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> renewalsAddOptions;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        String orDefault = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (renewalsAddOptions = strings.getRenewalsAddOptions()) == null) ? null : renewalsAddOptions.getOrDefault(key, "");
        return orDefault != null ? orDefault : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getRenewalsLanding(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, Object> renewalsLanding;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        Object orDefault = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (renewalsLanding = strings.getRenewalsLanding()) == null) ? null : renewalsLanding.getOrDefault(key, "");
        return orDefault instanceof String ? (String) orDefault : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getRenewalsPassDetails(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> renewalsPassDetails;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        return (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (renewalsPassDetails = strings.getRenewalsPassDetails()) == null || (orDefault = renewalsPassDetails.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getSaleHeaderHeroImageUrl(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, Object> salesLanding;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        Object obj = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (salesLanding = strings.getSalesLanding()) == null) ? null : salesLanding.get(key);
        Map map = obj instanceof Map ? (Map) obj : null;
        Object orDefault = map != null ? map.getOrDefault("src", "") : null;
        String str = orDefault instanceof String ? (String) orDefault : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getSalesAddOptions(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> salesAddOptions;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        String orDefault = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (salesAddOptions = strings.getSalesAddOptions()) == null) ? null : salesAddOptions.getOrDefault(key, "");
        return orDefault != null ? orDefault : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getSalesAssignGuests(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> salesAssignGuests;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        String orDefault = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (salesAssignGuests = strings.getSalesAssignGuests()) == null) ? null : salesAssignGuests.getOrDefault(key, "");
        return orDefault != null ? orDefault : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getSalesLanding(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, Object> salesLanding;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        Object orDefault = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (salesLanding = strings.getSalesLanding()) == null) ? null : salesLanding.getOrDefault(key, "");
        return orDefault instanceof String ? (String) orDefault : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getSalesPassDetails(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> salesPassDetails;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        return (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (salesPassDetails = strings.getSalesPassDetails()) == null || (orDefault = salesPassDetails.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getUpdateAge(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> updateAge;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        String orDefault = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (updateAge = strings.getUpdateAge()) == null) ? null : updateAge.getOrDefault(key, "");
        return orDefault != null ? orDefault : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getUpgradeHeaderHeroImageUrl(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, Object> upgradesLanding;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        Object obj = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (upgradesLanding = strings.getUpgradesLanding()) == null) ? null : upgradesLanding.get(key);
        Map map = obj instanceof Map ? (Map) obj : null;
        Object orDefault = map != null ? map.getOrDefault("src", "") : null;
        String str = orDefault instanceof String ? (String) orDefault : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getUpgradesAddOptions(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> upgradesAddOptions;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        String orDefault = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (upgradesAddOptions = strings.getUpgradesAddOptions()) == null) ? null : upgradesAddOptions.getOrDefault(key, "");
        return orDefault != null ? orDefault : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getUpgradesLanding(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, Object> upgradesLanding;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        Object orDefault = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (upgradesLanding = strings.getUpgradesLanding()) == null) ? null : upgradesLanding.getOrDefault(key, "");
        return orDefault instanceof String ? (String) orDefault : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getUpgradesPassDetails(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> upgradesPassDetails;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        return (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (upgradesPassDetails = strings.getUpgradesPassDetails()) == null || (orDefault = upgradesPassDetails.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getUpgradesPassesToUpgrade(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> upgradesPassesToUpgrade;
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        String orDefault = (commercePasses2 == null || (strings = commercePasses2.getStrings()) == null || (upgradesPassesToUpgrade = strings.getUpgradesPassesToUpgrade()) == null) ? null : upgradesPassesToUpgrade.getOrDefault(key, "");
        return orDefault != null ? orDefault : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager
    @NotNull
    public String getAffiliation(@NotNull String affiliation, @NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, Object> affiliation2;
        Intrinsics.checkNotNullParameter(affiliation, "affiliation");
        Intrinsics.checkNotNullParameter(key, "key");
        com.disney.wdpro.dash.g<CommercePasses> commercePasses = this.commercePassesRepository.getCommercePasses();
        Intrinsics.checkNotNullExpressionValue(commercePasses, "getCommercePasses(...)");
        CommercePasses commercePasses2 = (CommercePasses) CollectionsKt.firstOrNull(commercePasses);
        if (commercePasses2 != null && (strings = commercePasses2.getStrings()) != null && (affiliation2 = strings.getAffiliation()) != null) {
            Object obj = affiliation2.get(PassesResourceConstants.AffiliationConstants.AFFILIATION_MAP);
            Map map = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map != null ? map.get(affiliation) : null;
            Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
            Object obj3 = map2 != null ? map2.get(key) : null;
            if (obj3 instanceof String) {
                return (String) obj3;
            }
            if (obj3 instanceof Number) {
                return ((Number) obj3).toString();
            }
        }
        return "";
    }
}
