package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionFlexModsModifyPartyRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PartySelection;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBanner;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0019B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J*\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0010H\u0002J*\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00160\u00102\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0010H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionFlexModsModifyPartyRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "map", "input", "mapErrorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$ErrorBanners;", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionFlexModsModifyPartyRawContent$ErrorBanners;", "mapAdmissionTypes", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$OrionAdmissionType;", "admissionTypes", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$AdmissionType;", "mapIneligibleReasons", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$OrionIneligibleReason;", "ineligibleReasons", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionFlexModsModifyPartyRawContent$IneligibleReason;", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsModifyPartyScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsModifyPartyScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContentMapper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n463#2:96\n413#2:97\n463#2:102\n413#2:103\n1252#3,4:98\n1252#3,4:104\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsModifyPartyScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContentMapper\n*L\n84#1:96\n84#1:97\n87#1:102\n87#1:103\n84#1:98,4\n87#1:104,4\n*E\n"})
public final class OrionFlexModsModifyPartyScreenContentMapper implements ModelMapper<OrionFlexModsModifyPartyRawContent, OrionFlexModsModifyPartyScreenContent> {

    @NotNull
    private static final String KEY_MODIFY_EXPERIENCE = "MODIFY_EXPERIENCE";

    @NotNull
    private static final String KEY_MODIFY_TIME = "MODIFY_TIME";

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @Inject
    public OrionFlexModsModifyPartyScreenContentMapper(@NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    private final Map<String, OrionFlexModsModifyPartyScreenContent.OrionAdmissionType> mapAdmissionTypes(Map<String, PartySelection.AdmissionType> admissionTypes) {
        if (admissionTypes == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(admissionTypes.size()));
        Iterator<T> it = admissionTypes.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String message = ((PartySelection.AdmissionType) entry.getValue()).getMessage();
            String str = "";
            if (message == null) {
                message = "";
            }
            String assetId = ((PartySelection.AdmissionType) entry.getValue()).getAssetId();
            if (assetId != null) {
                str = assetId;
            }
            linkedHashMap.put(key, new OrionFlexModsModifyPartyScreenContent.OrionAdmissionType(message, str));
        }
        return linkedHashMap;
    }

    private final OrionFlexModsModifyPartyScreenContent.ErrorBanners mapErrorBanners(OrionFlexModsModifyPartyRawContent.ErrorBanners errorBanners) {
        String maxPartySelectedMessage = errorBanners != null ? errorBanners.getMaxPartySelectedMessage() : null;
        if (maxPartySelectedMessage == null) {
            maxPartySelectedMessage = "";
        }
        OrionErrorBanner orionErrorBanner = new OrionErrorBanner("", maxPartySelectedMessage);
        String eligibilityFailureTitle = errorBanners != null ? errorBanners.getEligibilityFailureTitle() : null;
        if (eligibilityFailureTitle == null) {
            eligibilityFailureTitle = "";
        }
        String eligibilityFailureMessage = errorBanners != null ? errorBanners.getEligibilityFailureMessage() : null;
        if (eligibilityFailureMessage == null) {
            eligibilityFailureMessage = "";
        }
        OrionErrorBanner orionErrorBanner2 = new OrionErrorBanner(eligibilityFailureTitle, eligibilityFailureMessage);
        String unableToDisplayTitle = errorBanners != null ? errorBanners.getUnableToDisplayTitle() : null;
        if (unableToDisplayTitle == null) {
            unableToDisplayTitle = "";
        }
        String unableToDisplayMessage = errorBanners != null ? errorBanners.getUnableToDisplayMessage() : null;
        return new OrionFlexModsModifyPartyScreenContent.ErrorBanners(orionErrorBanner, orionErrorBanner2, new OrionErrorBanner(unableToDisplayTitle, unableToDisplayMessage != null ? unableToDisplayMessage : ""));
    }

    private final Map<String, OrionFlexModsModifyPartyScreenContent.OrionIneligibleReason> mapIneligibleReasons(Map<String, OrionFlexModsModifyPartyRawContent.IneligibleReason> ineligibleReasons) {
        if (ineligibleReasons == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(ineligibleReasons.size()));
        Iterator<T> it = ineligibleReasons.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), new OrionFlexModsModifyPartyScreenContent.OrionIneligibleReason(TextWithAccessibility.Companion.toAccessibilityText(((OrionFlexModsModifyPartyRawContent.IneligibleReason) entry.getValue()).getDescription(), ((OrionFlexModsModifyPartyRawContent.IneligibleReason) entry.getValue()).getDescriptionAccessibility())));
        }
        return linkedHashMap;
    }

    @NotNull
    public OrionFlexModsModifyPartyScreenContent map(@NotNull OrionFlexModsModifyPartyRawContent input) {
        Intrinsics.checkNotNullParameter(input, "input");
        MAAssetType.MAImageAsset greyWarning = OrionDefaultPeptasiaAssetTypes.INSTANCE.getGreyWarning();
        OrionFlexModsModifyPartyRawContent.ErrorBanners errorBanners = input.getErrorBanners();
        String eligibilityFailureMessage = errorBanners != null ? errorBanners.getEligibilityFailureMessage() : null;
        if (eligibilityFailureMessage == null) {
            eligibilityFailureMessage = "";
        }
        OrionTextWithIcon orionTextWithIcon = new OrionTextWithIcon(greyWarning, new TextWithAccessibility(eligibilityFailureMessage, (String) null, 2, (DefaultConstructorMarker) null));
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        OrionFlexModsModifyPartyScreenContent.PartySelectionGate partySelectionGate = new OrionFlexModsModifyPartyScreenContent.PartySelectionGate(companion.toAccessibilityText(input.getPageTitle(), input.getPageTitleAccessibility()), orionTextWithIcon);
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getPageTitle(), input.getPageTitleAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getLoaderText(), input.getLoaderTextAccessibility());
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(input.getSelectAllMessage(), input.getSelectAllMessageAccessibility());
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(input.getModificationMessage(), input.getModificationMessageAccessibility());
        String selectedPartyTitle = input.getSelectedPartyTitle();
        String selectedPartyTitleAccessibility = input.getSelectedPartyTitleAccessibility();
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(selectedPartyTitle, (selectedPartyTitleAccessibility == null || selectedPartyTitleAccessibility.length() == 0) ? input.getSelectedPartyTitle() : input.getSelectedPartyTitleAccessibility());
        String nonSelectedPartyTitle = input.getNonSelectedPartyTitle();
        String nonSelectedPartyTitleAccessibility = input.getNonSelectedPartyTitleAccessibility();
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(nonSelectedPartyTitle, (nonSelectedPartyTitleAccessibility == null || nonSelectedPartyTitleAccessibility.length() == 0) ? input.getNonSelectedPartyTitle() : input.getNonSelectedPartyTitleAccessibility());
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(input.getContinueCTA(), input.getContinueCTAAccessibility());
        String selectGuestAccessibility = input.getSelectGuestAccessibility();
        if (selectGuestAccessibility == null) {
            selectGuestAccessibility = "";
        }
        OrionFlexModsModifyPartyScreenContent.ErrorBanners errorBannersMapErrorBanners = mapErrorBanners(input.getErrorBanners());
        Map<String, OrionFlexModsModifyPartyScreenContent.OrionAdmissionType> mapMapAdmissionTypes = mapAdmissionTypes(null);
        TextWithAccessibility accessibilityText8 = companion.toAccessibilityText(input.getIneligibleGuestSectionTitle(), input.getIneligibleGuestSectionTitleAccessibility());
        TextWithAccessibility accessibilityText9 = companion.toAccessibilityText(input.getIneligibleGuestSectionDescription(), input.getIneligibleGuestSectionDescriptionAccessibility());
        Map<String, OrionFlexModsModifyPartyScreenContent.OrionIneligibleReason> mapMapIneligibleReasons = mapIneligibleReasons(input.getIneligibleReasons());
        String heightRequirementAccessibility = input.getHeightRequirementAccessibility();
        return new OrionFlexModsModifyPartyScreenContent(accessibilityText, accessibilityText2, accessibilityText3, accessibilityText4, accessibilityText5, accessibilityText6, accessibilityText7, orionTextWithIcon, partySelectionGate, selectGuestAccessibility, errorBannersMapErrorBanners, "", "", mapMapAdmissionTypes, accessibilityText8, accessibilityText9, mapMapIneligibleReasons, heightRequirementAccessibility == null ? "" : heightRequirementAccessibility);
    }
}
