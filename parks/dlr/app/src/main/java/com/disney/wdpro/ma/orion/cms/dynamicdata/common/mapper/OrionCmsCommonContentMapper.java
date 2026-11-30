package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCmsTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCheckBoxContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBanner;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionYourPartySection;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.CrashHelperExtensionsKt;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.OrionMissingMappingException;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionCmsCommonContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "assetTypeMapper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "assetCache", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "input", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "mapYourPartySection", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$OtherPlansSection;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "mapOtherPlansSection", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$OtherPlansSection;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionCmsCommonContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCmsCommonContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionCmsCommonContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 CrashHelperExtensions.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/crash/CrashHelperExtensionsKt\n*L\n1#1,132:1\n1#2:133\n126#3:134\n153#3,3:135\n11#4,2:138\n*S KotlinDebug\n*F\n+ 1 OrionCmsCommonContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionCmsCommonContentMapper\n*L\n119#1:134\n119#1:135,3\n128#1:138,2\n*E\n"})
public final class OrionCmsCommonContentMapper implements ModelMapper<CommonContent, OrionCommonContent> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @NotNull
    private final ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> assetTypeMapper;

    @NotNull
    private final o crashHelper;

    @Inject
    public OrionCmsCommonContentMapper(@NotNull o oVar, @NotNull ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> modelMapper, @NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(modelMapper, "assetTypeMapper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.crashHelper = oVar;
        this.assetTypeMapper = modelMapper;
        this.assetCache = mAAssetCache;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
    private final OrionCommonContent.OrionOtherPlansSection mapOtherPlansSection(CommonContent.OtherPlansSection input) {
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        Map mapEmptyMap;
        Map<String, CommonContent.OtherPlansSection.OtherPlanSectionState> state;
        MAAssetType violetInformationIcon;
        if (input == null || (strRecordMissingFieldAndReturnString = input.getSectionTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "sectionTitle");
        }
        if (input == null || (strRecordMissingFieldAndReturnString2 = input.getLoaderAccessibility()) == null) {
            strRecordMissingFieldAndReturnString2 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "loaderAccessibility");
        }
        if (input == null || (state = input.getState()) == null) {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("otherPlansSection"));
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            ArrayList arrayList = new ArrayList(state.size());
            for (Map.Entry<String, CommonContent.OtherPlansSection.OtherPlanSectionState> entry : state.entrySet()) {
                String assetId = entry.getValue().getAssetId();
                if (assetId == null || (violetInformationIcon = this.assetCache.get(assetId)) == null) {
                    violetInformationIcon = OrionDefaultPeptasiaAssetTypes.INSTANCE.getVioletInformationIcon();
                }
                String sectionTitleAccessibility = entry.getValue().getSectionTitleAccessibility();
                if (sectionTitleAccessibility == null) {
                    sectionTitleAccessibility = "";
                }
                TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                arrayList.add(TuplesKt.to(entry.getKey(), new OrionCommonContent.OrionOtherPlansSection.OtherPlanState(sectionTitleAccessibility, companion.toAccessibilityText(entry.getValue().getDescription(), entry.getValue().getDescriptionAccessibility()), violetInformationIcon, companion.toAccessibilityText(entry.getValue().getLink(), entry.getValue().getLinkAccessibility()))));
            }
            mapEmptyMap = MapsKt.toMap(arrayList);
            if (mapEmptyMap == null) {
                this.crashHelper.recordHandledException(new OrionMissingMappingException("otherPlansSection"));
                mapEmptyMap = MapsKt.emptyMap();
            }
        }
        return new OrionCommonContent.OrionOtherPlansSection(strRecordMissingFieldAndReturnString, strRecordMissingFieldAndReturnString2, mapEmptyMap);
    }

    private final OrionYourPartySection mapYourPartySection(CommonContent input) {
        OrionTextWithIcon orionTextWithIcon;
        OrionTextWithIcon orionTextWithIcon2;
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        String strRecordMissingFieldAndReturnString3;
        String strRecordMissingFieldAndReturnString4;
        OrionCmsTextWithIcon ineligibleToPurchaseMessage;
        OrionCmsTextWithIcon emptyEligibleParty;
        CommonContent.YourPartySection yourPartySection = input.getYourPartySection();
        if (yourPartySection == null || (emptyEligibleParty = yourPartySection.getEmptyEligibleParty()) == null || (orionTextWithIcon = (OrionTextWithIcon) this.assetTypeMapper.map(emptyEligibleParty)) == null) {
            orionTextWithIcon = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        if (yourPartySection == null || (ineligibleToPurchaseMessage = yourPartySection.getIneligibleToPurchaseMessage()) == null || (orionTextWithIcon2 = (OrionTextWithIcon) this.assetTypeMapper.map(ineligibleToPurchaseMessage)) == null) {
            orionTextWithIcon2 = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        if (yourPartySection == null || (strRecordMissingFieldAndReturnString = yourPartySection.getEligiblePartySectionTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "eligiblePartySectionTitle");
        }
        if (yourPartySection == null || (strRecordMissingFieldAndReturnString2 = yourPartySection.getEligiblePartySectionTitleAccessibility()) == null) {
            strRecordMissingFieldAndReturnString2 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "eligiblePartySectionTitleAccessibility");
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(strRecordMissingFieldAndReturnString, strRecordMissingFieldAndReturnString2);
        if (yourPartySection == null || (strRecordMissingFieldAndReturnString3 = yourPartySection.getIneligiblePartySectionTitle()) == null) {
            strRecordMissingFieldAndReturnString3 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "ineligiblePartySectionTitle");
        }
        if (yourPartySection == null || (strRecordMissingFieldAndReturnString4 = yourPartySection.getIneligiblePartySectionTitleAccessibility()) == null) {
            strRecordMissingFieldAndReturnString4 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "ineligiblePartySectionTitleAccessibility");
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(strRecordMissingFieldAndReturnString3, strRecordMissingFieldAndReturnString4);
        String changePartyButtonCTA = input.getChangePartyButtonCTA();
        if (changePartyButtonCTA == null) {
            changePartyButtonCTA = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "changePartyButtonCTA");
        }
        return new OrionYourPartySection(textWithAccessibility, textWithAccessibility2, new TextWithAccessibility(changePartyButtonCTA, (String) null, 2, (DefaultConstructorMarker) null), MapsKt.mapOf(new Pair[]{TuplesKt.to(OrionYourPartySection.EMPTY_ELIGIBLE_PARTY_KEY, orionTextWithIcon), TuplesKt.to(OrionYourPartySection.INELIGIBLE_TO_PURCHASE_DESCRIPTION_KEY, orionTextWithIcon2)}));
    }

    @NotNull
    public OrionCommonContent map(@NotNull CommonContent input) {
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        String strRecordMissingFieldAndReturnString3;
        String strRecordMissingFieldAndReturnString4;
        String strRecordMissingFieldAndReturnString5;
        OrionTextWithIcon orionTextWithIcon;
        Intrinsics.checkNotNullParameter(input, "input");
        String changePartyButtonCTA = input.getChangePartyButtonCTA();
        if (changePartyButtonCTA == null) {
            changePartyButtonCTA = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "changePartyButtonCTA");
        }
        String str = changePartyButtonCTA;
        CommonContent.Checkbox checkbox = input.getCheckbox();
        if (checkbox == null || (strRecordMissingFieldAndReturnString = checkbox.getChecked()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "checked");
        }
        CommonContent.Checkbox checkbox2 = input.getCheckbox();
        if (checkbox2 == null || (strRecordMissingFieldAndReturnString2 = checkbox2.getUnchecked()) == null) {
            strRecordMissingFieldAndReturnString2 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "unchecked");
        }
        OrionCheckBoxContent orionCheckBoxContent = new OrionCheckBoxContent(strRecordMissingFieldAndReturnString, strRecordMissingFieldAndReturnString2);
        CommonContent.CommonErrorBanners errorBanners = input.getErrorBanners();
        if (errorBanners == null || (strRecordMissingFieldAndReturnString3 = errorBanners.getLoadingScreenErrorTitle()) == null) {
            strRecordMissingFieldAndReturnString3 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "loadingScreenErrorTitle");
        }
        CommonContent.CommonErrorBanners errorBanners2 = input.getErrorBanners();
        if (errorBanners2 == null || (strRecordMissingFieldAndReturnString4 = errorBanners2.getLoadingScreenErrorMessage()) == null) {
            strRecordMissingFieldAndReturnString4 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "loadingScreenErrorMessage");
        }
        OrionErrorBanner orionErrorBanner = new OrionErrorBanner(strRecordMissingFieldAndReturnString3, strRecordMissingFieldAndReturnString4);
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        CommonContent.ExpeditedAccessCmsContent expeditedAccess = input.getExpeditedAccess();
        String includedWithGeniePlusText = expeditedAccess != null ? expeditedAccess.getIncludedWithGeniePlusText() : null;
        CommonContent.ExpeditedAccessCmsContent expeditedAccess2 = input.getExpeditedAccess();
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(includedWithGeniePlusText, expeditedAccess2 != null ? expeditedAccess2.getIncludedWithGeniePlusAccessibility() : null);
        CommonContent.ExpeditedAccessCmsContent expeditedAccess3 = input.getExpeditedAccess();
        if (expeditedAccess3 == null || (strRecordMissingFieldAndReturnString5 = expeditedAccess3.getProductGroupText()) == null) {
            strRecordMissingFieldAndReturnString5 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "productGroupText");
        }
        OrionCommonContent.OrionExpeditedAccessContent orionExpeditedAccessContent = new OrionCommonContent.OrionExpeditedAccessContent(accessibilityText, new TextWithAccessibility(strRecordMissingFieldAndReturnString5, (String) null, 2, (DefaultConstructorMarker) null));
        OrionCmsTextWithIcon failedToLoadAnythingError = input.getFailedToLoadAnythingError();
        if (failedToLoadAnythingError == null || (orionTextWithIcon = (OrionTextWithIcon) this.assetTypeMapper.map(failedToLoadAnythingError)) == null) {
            orionTextWithIcon = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), companion.empty());
        }
        String operationalDateToday = input.getOperationalDateToday();
        if (operationalDateToday == null) {
            operationalDateToday = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "operationalDateToday");
        }
        String str2 = operationalDateToday;
        OrionCommonContent.OrionOtherPlansSection orionOtherPlansSectionMapOtherPlansSection = mapOtherPlansSection(input.getOtherPlansSection());
        String selectedPartyTitle = input.getSelectedPartyTitle();
        if (selectedPartyTitle == null) {
            selectedPartyTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "selectedPartyTitle");
        }
        String str3 = selectedPartyTitle;
        String validDateLabel = input.getValidDateLabel();
        if (validDateLabel == null) {
            validDateLabel = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "validDateLabel");
        }
        String str4 = validDateLabel;
        String experienceTimeLabel = input.getExperienceTimeLabel();
        if (experienceTimeLabel == null) {
            experienceTimeLabel = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "experienceTimeLabel");
        }
        String experienceTimeLabelAccessibility = input.getExperienceTimeLabelAccessibility();
        if (experienceTimeLabelAccessibility == null) {
            experienceTimeLabelAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "experienceTimeLabelAccessibility");
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(experienceTimeLabel, experienceTimeLabelAccessibility);
        OrionYourPartySection orionYourPartySectionMapYourPartySection = mapYourPartySection(input);
        String currentUserSuffix = input.getCurrentUserSuffix();
        if (currentUserSuffix == null) {
            currentUserSuffix = "(Me)";
        }
        String str5 = currentUserSuffix;
        String guestPass = input.getGuestPass();
        if (guestPass == null) {
            guestPass = "Guest Pass";
        }
        String str6 = guestPass;
        String idEnding = input.getIdEnding();
        if (idEnding == null) {
            idEnding = "ID Ending";
        }
        return new OrionCommonContent(str, orionCheckBoxContent, orionErrorBanner, orionExpeditedAccessContent, orionTextWithIcon, str2, orionOtherPlansSectionMapOtherPlansSection, str3, str4, textWithAccessibility, orionYourPartySectionMapYourPartySection, str5, str6, idEnding);
    }
}
