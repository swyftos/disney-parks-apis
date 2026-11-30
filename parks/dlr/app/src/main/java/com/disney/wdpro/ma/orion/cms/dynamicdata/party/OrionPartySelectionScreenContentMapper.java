package com.disney.wdpro.ma.orion.cms.dynamicdata.party;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PartySelection;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBanner;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J*\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0014H\u0002J*\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001a0\u00142\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0014H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "map", "input", "mapErrorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$ErrorBanners;", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$ErrorBanners;", "mapEmptyPartySection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$OrionEmptyPartySection;", "emptyPartySection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$EmptyPartySection;", "mapAdmissionTypes", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$OrionAdmissionType;", "admissionTypes", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$AdmissionType;", "mapIneligibleReasons", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$OrionIneligibleReason;", "ineligibleReasons", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection$IneligibleReason;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPartySelectionScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPartySelectionScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,120:1\n1#2:121\n1#2:132\n1617#3,9:122\n1869#3:131\n1870#3:133\n1626#3:134\n1252#3,4:137\n1252#3,4:143\n463#4:135\n413#4:136\n463#4:141\n413#4:142\n*S KotlinDebug\n*F\n+ 1 OrionPartySelectionScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContentMapper\n*L\n112#1:132\n112#1:122,9\n112#1:131\n112#1:133\n112#1:134\n115#1:137,4\n118#1:143,4\n115#1:135\n115#1:136\n118#1:141\n118#1:142\n*E\n"})
public final class OrionPartySelectionScreenContentMapper implements ModelMapper<PartySelection, OrionPartySelectionScreenContent> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @Inject
    public OrionPartySelectionScreenContentMapper(@NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    private final Map<String, OrionPartySelectionScreenContent.OrionAdmissionType> mapAdmissionTypes(Map<String, PartySelection.AdmissionType> admissionTypes) {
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
            linkedHashMap.put(key, new OrionPartySelectionScreenContent.OrionAdmissionType(message, str));
        }
        return linkedHashMap;
    }

    private final OrionPartySelectionScreenContent.OrionEmptyPartySection mapEmptyPartySection(PartySelection.EmptyPartySection emptyPartySection) {
        List listEmptyList;
        String title;
        List<String> body;
        if (emptyPartySection == null || (body = emptyPartySection.getBody()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = new ArrayList();
            for (String str : body) {
                if (str != null) {
                    listEmptyList.add(str);
                }
            }
        }
        if (emptyPartySection == null || (title = emptyPartySection.getTitle()) == null) {
            title = "";
        }
        return new OrionPartySelectionScreenContent.OrionEmptyPartySection(listEmptyList, title);
    }

    private final OrionPartySelectionScreenContent.ErrorBanners mapErrorBanners(PartySelection.ErrorBanners errorBanners) {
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
        return new OrionPartySelectionScreenContent.ErrorBanners(orionErrorBanner, orionErrorBanner2, new OrionErrorBanner(unableToDisplayTitle, unableToDisplayMessage != null ? unableToDisplayMessage : ""));
    }

    private final Map<String, OrionPartySelectionScreenContent.OrionIneligibleReason> mapIneligibleReasons(Map<String, PartySelection.IneligibleReason> ineligibleReasons) {
        if (ineligibleReasons == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(ineligibleReasons.size()));
        Iterator<T> it = ineligibleReasons.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), new OrionPartySelectionScreenContent.OrionIneligibleReason(TextWithAccessibility.Companion.toAccessibilityText(((PartySelection.IneligibleReason) entry.getValue()).getDescription(), ((PartySelection.IneligibleReason) entry.getValue()).getDescriptionAccessibility())));
        }
        return linkedHashMap;
    }

    @NotNull
    public OrionPartySelectionScreenContent map(@NotNull PartySelection input) {
        MAAssetType greyWarning;
        String assetId;
        Intrinsics.checkNotNullParameter(input, "input");
        PartySelection.UnableToDisplayAsset unableToDisplayImg = input.getUnableToDisplayImg();
        if (unableToDisplayImg == null || (assetId = unableToDisplayImg.getAssetId()) == null || (greyWarning = this.assetCache.get(assetId)) == null) {
            greyWarning = OrionDefaultPeptasiaAssetTypes.INSTANCE.getGreyWarning();
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        OrionTextWithIcon orionTextWithIcon = new OrionTextWithIcon(greyWarning, companion.toAccessibilityText(input.getUnableToDisplayMessage(), input.getUnableToDisplayMessageAccessibility()));
        OrionPartySelectionScreenContent.PartySelectionGate partySelectionGate = new OrionPartySelectionScreenContent.PartySelectionGate(companion.toAccessibilityText(input.getUserIsUnderAgeTitle(), input.getUserIsUnderAgeTitleAccessibility()), new OrionTextWithIcon(greyWarning, companion.toAccessibilityText(input.getUserIsUnderAgeMessage(), input.getUserIsUnderAgeMessageAccessibility())));
        OrionPartySelectionScreenContent.PartySelectionGate partySelectionGate2 = new OrionPartySelectionScreenContent.PartySelectionGate(companion.toAccessibilityText(input.getUserIsWrongCountryTitle(), input.getUserIsWrongCountryTitleAccessibility()), new OrionTextWithIcon(greyWarning, companion.toAccessibilityText(input.getUserIsWrongCountryMessage(), input.getUserIsWrongCountryMessageAccessibility())));
        OrionPartySelectionScreenContent.PartySelectionGate partySelectionGate3 = new OrionPartySelectionScreenContent.PartySelectionGate(companion.toAccessibilityText(input.getPageTitle(), input.getPageTitleAccessibility()), orionTextWithIcon);
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getPageTitle(), input.getPageTitleAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getLoaderText(), input.getLoaderTextAccessibility());
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(input.getSelectAllMessage(), input.getSelectAllAccessibility());
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(input.getProductDescription(), input.getProductDescriptionAccessibility());
        String selectedPartyTitle = input.getSelectedPartyTitle();
        String selectedPartyTitleAccessibility = input.getSelectedPartyTitleAccessibility();
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(selectedPartyTitle, (selectedPartyTitleAccessibility == null || selectedPartyTitleAccessibility.length() == 0) ? input.getSelectedPartyTitle() : input.getSelectedPartyTitleAccessibility());
        String nonSelectedPartyTitle = input.getNonSelectedPartyTitle();
        String nonSelectedPartyTitleAccessibility = input.getNonSelectedPartyTitleAccessibility();
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(nonSelectedPartyTitle, (nonSelectedPartyTitleAccessibility == null || nonSelectedPartyTitleAccessibility.length() == 0) ? input.getNonSelectedPartyTitle() : input.getNonSelectedPartyTitleAccessibility());
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(input.getEmptySelectedPartyTitle(), input.getEmptySelectedPartyTitleAccessibility());
        TextWithAccessibility accessibilityText8 = companion.toAccessibilityText(input.getContinueCTA(), input.getContinueCTAAccessibility());
        String selectGuestAccessibility = input.getSelectGuestAccessibility();
        if (selectGuestAccessibility == null) {
            selectGuestAccessibility = "";
        }
        OrionPartySelectionScreenContent.ErrorBanners errorBannersMapErrorBanners = mapErrorBanners(input.getErrorBanners());
        String guestAddedAccessibilityAnnouncement = input.getGuestAddedAccessibilityAnnouncement();
        if (guestAddedAccessibilityAnnouncement == null) {
            guestAddedAccessibilityAnnouncement = "";
        }
        String guestRemovedAccessibilityAnnouncement = input.getGuestRemovedAccessibilityAnnouncement();
        if (guestRemovedAccessibilityAnnouncement == null) {
            guestRemovedAccessibilityAnnouncement = "";
        }
        TextWithAccessibility accessibilityText9 = companion.toAccessibilityText(input.getAddGuestCTA(), input.getAddGuestCTAAccessibility());
        OrionPartySelectionScreenContent.OrionEmptyPartySection orionEmptyPartySectionMapEmptyPartySection = mapEmptyPartySection(input.getEmptyPartySection());
        Map<String, OrionPartySelectionScreenContent.OrionAdmissionType> mapMapAdmissionTypes = mapAdmissionTypes(input.getAdmissionTypes());
        TextWithAccessibility accessibilityText10 = companion.toAccessibilityText(input.getIneligibleGuestSectionTitle(), input.getIneligibleGuestSectionTitleAccessibility());
        TextWithAccessibility accessibilityText11 = companion.toAccessibilityText(input.getIneligibleGuestSectionDescription(), input.getIneligibleGuestSectionDescriptionAccessibility());
        Map<String, OrionPartySelectionScreenContent.OrionIneligibleReason> mapMapIneligibleReasons = mapIneligibleReasons(input.getIneligibleReasons());
        String heightRequirementAccessibility = input.getHeightRequirementAccessibility();
        return new OrionPartySelectionScreenContent(accessibilityText, accessibilityText2, accessibilityText3, accessibilityText4, accessibilityText5, accessibilityText6, accessibilityText7, accessibilityText8, orionTextWithIcon, partySelectionGate, partySelectionGate2, partySelectionGate3, selectGuestAccessibility, errorBannersMapErrorBanners, guestAddedAccessibilityAnnouncement, guestRemovedAccessibilityAnnouncement, accessibilityText9, orionEmptyPartySectionMapEmptyPartySection, mapMapAdmissionTypes, accessibilityText10, accessibilityText11, mapMapIneligibleReasons, heightRequirementAccessibility != null ? heightRequirementAccessibility : "", companion.toAccessibilityText(input.getGenieProductText(), input.getGenieProductTextAccessibility()), companion.toAccessibilityText(input.getPurchaseGenieCtaTitle(), input.getGenieProductTextAccessibility()), companion.toAccessibilityText(input.getNeedsGeniePlusDescription(), input.getNeedsGeniePlusDescriptionAccessibility()), companion.toAccessibilityText(input.getNeedsGeniePlusSectionTitle(), input.getNeedsGeniePlusSectionTitleAccessibility()));
    }
}
