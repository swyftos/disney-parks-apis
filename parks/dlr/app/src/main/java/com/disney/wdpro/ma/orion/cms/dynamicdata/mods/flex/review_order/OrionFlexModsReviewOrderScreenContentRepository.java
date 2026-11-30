package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.review_order;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ImportantDetails;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCmsTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyFlexRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionPartyIneligibleReason;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionYourPartySection;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.CrashHelperExtensionsKt;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.OrionMissingMappingException;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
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
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BW\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b0\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b%\u0010&J1\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020*0'2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(\u0018\u00010'H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010\u0014\u001a\u00020\u0018H\u0002¢\u0006\u0004\b.\u0010/J\u0019\u00102\u001a\u0002012\b\u0010\u0014\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00107\u001a\u0002062\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\u000209j\b\u0012\u0004\u0012\u00020\u0002`:H\u0016¢\u0006\u0004\b;\u0010<R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010=R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010>R\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010>R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010?R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010@¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent;", "commonContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "assetTypeMapper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "assetCache", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewOtherPlansSection;", "input", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "mapOtherPlansSection", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewOtherPlansSection;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent;", "", "", "partyStates", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "mapYourPartySection", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent;Ljava/util/Map;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsReviewOriginalExperienceSection;", "mapOriginalExperienceSection", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsReviewOriginalExperienceSection;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsNewEntitlementSectionRawContent;", "newEntitlementSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsNewEntitlementSection;", "mapEntitlementSection", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsNewEntitlementSectionRawContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsNewEntitlementSection;", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewIneligibleReason;", "ineligibleReasons", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionPartyIneligibleReason;", "mapIneligibleReasons", "(Ljava/util/Map;)Ljava/util/Map;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferTime;", "mapOfferTime", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferTime;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$ModsOfferNotAvailableError;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferNotAvailableDialog;", "mapOfferNotAvailableDialog", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$ModsOfferNotAvailableError;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferNotAvailableDialog;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewSoldOutState;", "error", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsExperienceSoldOutError;", "mapFailedToLoadScreenError", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewSoldOutState;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsExperienceSoldOutError;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getScreenContent", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/analytics/o;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsReviewOrderScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsReviewOrderScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContentRepository\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 CrashHelperExtensions.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/crash/CrashHelperExtensionsKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,241:1\n138#2,4:242\n126#3:246\n153#3,2:247\n155#3:250\n136#3,9:259\n216#3:268\n217#3:270\n145#3:271\n1#4:249\n1#4:269\n11#5,2:251\n11#5,2:272\n463#6:253\n413#6:254\n1252#7,4:255\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsReviewOrderScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContentRepository\n*L\n52#1:242,4\n105#1:246\n105#1:247,2\n105#1:250\n209#1:259,9\n209#1:268\n209#1:270\n209#1:271\n209#1:269\n114#1:251,2\n212#1:272,2\n198#1:253\n198#1:254\n198#1:255,4\n*E\n"})
public final class OrionFlexModsReviewOrderScreenContentRepository implements OrionScreenContentRepository<OrionFlexModsReviewOrderScreenContent> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @NotNull
    private final ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> assetTypeMapper;

    @NotNull
    private final ModelMapper<CommonContent, OrionCommonContent> commonContentMapper;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDao;

    @Inject
    public OrionFlexModsReviewOrderScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull ModelMapper<CommonContent, OrionCommonContent> modelMapper, @NotNull ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> modelMapper2, @NotNull MAAssetCache<OrionCMSDocument> mAAssetCache, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(modelMapper, "commonContentMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "assetTypeMapper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.commonContentMapper = modelMapper;
        this.assetTypeMapper = modelMapper2;
        this.assetCache = mAAssetCache;
        this.crashHelper = oVar;
    }

    private final OrionFlexModsReviewOrderScreenContent.OrionFlexModsNewEntitlementSection mapEntitlementSection(OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent.OrionFlexModsNewEntitlementSectionRawContent newEntitlementSection) {
        String link;
        String str = "";
        if (newEntitlementSection == null) {
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            return new OrionFlexModsReviewOrderScreenContent.OrionFlexModsNewEntitlementSection(companion.empty(), companion.empty(), companion.empty(), new OrionFlexModsReviewOrderScreenContent.OrionFlexModsImportantDetailsLink(companion.empty(), ""));
        }
        TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion2.toAccessibilityText(newEntitlementSection.getHeader(), newEntitlementSection.getHeaderAccessibility());
        TextWithAccessibility accessibilityText2 = companion2.toAccessibilityText(newEntitlementSection.getDescription(), newEntitlementSection.getDescriptionAccessibility());
        TextWithAccessibility accessibilityText3 = companion2.toAccessibilityText(newEntitlementSection.getValidDateLabel(), newEntitlementSection.getValidDateLabelAccessibility());
        ImportantDetails importantDetails = newEntitlementSection.getImportantDetails();
        String text = importantDetails != null ? importantDetails.getText() : null;
        ImportantDetails importantDetails2 = newEntitlementSection.getImportantDetails();
        TextWithAccessibility accessibilityText4 = companion2.toAccessibilityText(text, importantDetails2 != null ? importantDetails2.getAccessibilityText() : null);
        ImportantDetails importantDetails3 = newEntitlementSection.getImportantDetails();
        if (importantDetails3 != null && (link = importantDetails3.getLink()) != null) {
            str = link;
        }
        return new OrionFlexModsReviewOrderScreenContent.OrionFlexModsNewEntitlementSection(accessibilityText, accessibilityText2, accessibilityText3, new OrionFlexModsReviewOrderScreenContent.OrionFlexModsImportantDetailsLink(accessibilityText4, str));
    }

    private final OrionFlexModsReviewOrderScreenContent.OrionModsExperienceSoldOutError mapFailedToLoadScreenError(OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent.OrionFlexModsReviewSoldOutState error) {
        MAAssetType orangeWarningIcon;
        if (error == null) {
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            return new OrionFlexModsReviewOrderScreenContent.OrionModsExperienceSoldOutError(companion.empty(), new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getOrangeWarningIcon(), companion.empty()));
        }
        TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion2.toAccessibilityText(error.getScreenTitle(), error.getScreenTitleAccessibility());
        String assetId = error.getAssetId();
        if (assetId == null || (orangeWarningIcon = this.assetCache.get(assetId)) == null) {
            orangeWarningIcon = OrionDefaultPeptasiaAssetTypes.INSTANCE.getOrangeWarningIcon();
        }
        return new OrionFlexModsReviewOrderScreenContent.OrionModsExperienceSoldOutError(accessibilityText, new OrionTextWithIcon(orangeWarningIcon, companion2.toAccessibilityText(error.getDescriptionText(), error.getDescriptionTextAccessibility())));
    }

    private final Map<String, OrionPartyIneligibleReason> mapIneligibleReasons(Map<String, OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent.OrionFlexModsReviewIneligibleReason> ineligibleReasons) {
        if (ineligibleReasons == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(ineligibleReasons.size()));
        Iterator<T> it = ineligibleReasons.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), new OrionPartyIneligibleReason(TextWithAccessibility.Companion.toAccessibilityText(((OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent.OrionFlexModsReviewIneligibleReason) entry.getValue()).getDescription(), ((OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent.OrionFlexModsReviewIneligibleReason) entry.getValue()).getDescriptionAccessibility())));
        }
        return linkedHashMap;
    }

    private final OrionFlexModsReviewOrderScreenContent.OrionModsOfferNotAvailableDialog mapOfferNotAvailableDialog(OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent.ModsOfferNotAvailableError input) {
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        String strRecordMissingFieldAndReturnString3;
        if (input == null || (strRecordMissingFieldAndReturnString = input.getTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "title");
        }
        if (input == null || (strRecordMissingFieldAndReturnString2 = input.getDescription()) == null) {
            strRecordMissingFieldAndReturnString2 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        }
        if (input == null || (strRecordMissingFieldAndReturnString3 = input.getCtaText()) == null) {
            strRecordMissingFieldAndReturnString3 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "ctaText");
        }
        return new OrionFlexModsReviewOrderScreenContent.OrionModsOfferNotAvailableDialog(strRecordMissingFieldAndReturnString, strRecordMissingFieldAndReturnString2, strRecordMissingFieldAndReturnString3);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    private final OrionFlexModsReviewOrderScreenContent.OrionModsOfferTime mapOfferTime(OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent input) {
        Map mapEmptyMap;
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(input.getRedeemWindow(), input.getRedeemWindowAccessibility());
        Map<String, OrionCmsTextWithIcon> offerTimeState = input.getOfferTimeState();
        if (offerTimeState != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, OrionCmsTextWithIcon> entry : offerTimeState.entrySet()) {
                OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) this.assetTypeMapper.map(entry.getValue());
                Pair pair = orionTextWithIcon == null ? null : TuplesKt.to(entry.getKey(), orionTextWithIcon);
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            mapEmptyMap = MapsKt.toMap(arrayList);
            if (mapEmptyMap == null) {
                this.crashHelper.recordHandledException(new OrionMissingMappingException("offerTimeState"));
                mapEmptyMap = MapsKt.emptyMap();
            }
        } else {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("offerTimeState"));
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new OrionFlexModsReviewOrderScreenContent.OrionModsOfferTime(accessibilityText, mapEmptyMap);
    }

    private final OrionFlexModsReviewOrderScreenContent.OrionFlexModsReviewOriginalExperienceSection mapOriginalExperienceSection(OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent input) {
        OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent.OrionFlexModsReviewOriginalExperienceSection originalExperienceSection = input.getOriginalExperienceSection();
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        return new OrionFlexModsReviewOrderScreenContent.OrionFlexModsReviewOriginalExperienceSection(companion.toAccessibilityText(originalExperienceSection != null ? originalExperienceSection.getDescription() : null, originalExperienceSection != null ? originalExperienceSection.getDescriptionAccessibility() : null), companion.toAccessibilityText(originalExperienceSection != null ? originalExperienceSection.getHeaderExperience() : null, originalExperienceSection != null ? originalExperienceSection.getHeaderExperienceAccessibility() : null), companion.toAccessibilityText(originalExperienceSection != null ? originalExperienceSection.getHeaderTime() : null, originalExperienceSection != null ? originalExperienceSection.getHeaderTimeAccessibility() : null), companion.toAccessibilityText(originalExperienceSection != null ? originalExperienceSection.getPartyCount() : null, originalExperienceSection != null ? originalExperienceSection.getPartyCountAccessibility() : null), companion.toAccessibilityText(input.getRedeemWindow(), input.getRedeemWindowAccessibility()));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
    private final OrionCommonContent.OrionOtherPlansSection mapOtherPlansSection(OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent.OrionFlexModsReviewOtherPlansSection input) {
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        Map mapEmptyMap;
        Map<String, OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent.OrionFlexModsReviewOtherPlansSection.OrionFlexModsReviewOtherPlansState> state;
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
            for (Map.Entry<String, OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent.OrionFlexModsReviewOtherPlansSection.OrionFlexModsReviewOtherPlansState> entry : state.entrySet()) {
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

    private final OrionYourPartySection mapYourPartySection(OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent input, Map<String, OrionTextWithIcon> partyStates) {
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        String strRecordMissingFieldAndReturnString3;
        String strRecordMissingFieldAndReturnString4;
        OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent.OrionFlexModsReviewPartySection partySection = input.getPartySection();
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        if (partySection == null || (strRecordMissingFieldAndReturnString = partySection.getPartySectionTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "partySectionTitle");
        }
        if (partySection == null || (strRecordMissingFieldAndReturnString2 = partySection.getPartySectionTitleAccessibility()) == null) {
            strRecordMissingFieldAndReturnString2 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "partySectionTitleAccessibility");
        }
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(strRecordMissingFieldAndReturnString, strRecordMissingFieldAndReturnString2);
        String ineligibleGuestSectionTitle = input.getIneligibleGuestSectionTitle();
        if (ineligibleGuestSectionTitle == null) {
            ineligibleGuestSectionTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "ineligibleGuestSectionTitle");
        }
        String ineligibleGuestSectionTitleAccessibility = input.getIneligibleGuestSectionTitleAccessibility();
        if (ineligibleGuestSectionTitleAccessibility == null) {
            ineligibleGuestSectionTitleAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "ineligibleGuestSectionTitleAccessibility");
        }
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(ineligibleGuestSectionTitle, ineligibleGuestSectionTitleAccessibility);
        if (partySection == null || (strRecordMissingFieldAndReturnString3 = partySection.getChangePartyButtonCTA()) == null) {
            strRecordMissingFieldAndReturnString3 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "changePartyButtonCTA");
        }
        if (partySection == null || (strRecordMissingFieldAndReturnString4 = partySection.getChangePartyButtonCTAAccessibility()) == null) {
            strRecordMissingFieldAndReturnString4 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "changePartyButtonCTAAccessibility");
        }
        return new OrionYourPartySection(accessibilityText, accessibilityText2, companion.toAccessibilityText(strRecordMissingFieldAndReturnString3, strRecordMissingFieldAndReturnString4), partyStates);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository
    @NotNull
    public Result<OrionFlexModsReviewOrderScreenContent> getScreenContent() throws MagicAccessDocumentFieldsNotFoundException {
        CommonContent common;
        OrionModifyRawContent mods;
        OrionModifyFlexRawContent flex;
        OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent reviewDetails;
        try {
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDao.getDocument();
            if (orionCMSDocument != null && (common = orionCMSDocument.getCommon()) != null) {
                OrionCommonContent orionCommonContent = (OrionCommonContent) this.commonContentMapper.map(common);
                Map<String, OrionTextWithIcon> mutableMap = MapsKt.toMutableMap(orionCommonContent.getYourParty().getState());
                OrionCMSDocument orionCMSDocument2 = (OrionCMSDocument) this.dynamicDataDao.getDocument();
                if (orionCMSDocument2 == null || (mods = orionCMSDocument2.getMods()) == null || (flex = mods.getFlex()) == null || (reviewDetails = flex.getReviewDetails()) == null) {
                    throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "reviewDetails", (String) null, 4, (DefaultConstructorMarker) null);
                }
                TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                String continueButtonCta = reviewDetails.getContinueButtonCta();
                if (continueButtonCta == null) {
                    continueButtonCta = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "continueButtonCta");
                }
                String continueButtonCtaAccessibility = reviewDetails.getContinueButtonCtaAccessibility();
                if (continueButtonCtaAccessibility == null) {
                    continueButtonCtaAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "continueButtonCtaAccessibility");
                }
                TextWithAccessibility accessibilityText = companion.toAccessibilityText(continueButtonCta, continueButtonCtaAccessibility);
                String heightRequirementAccessibility = reviewDetails.getHeightRequirementAccessibility();
                if (heightRequirementAccessibility == null) {
                    heightRequirementAccessibility = "Guest must be: {height}";
                }
                String str = heightRequirementAccessibility;
                String operationalDateToday = common.getOperationalDateToday();
                if (operationalDateToday == null) {
                    operationalDateToday = "Today";
                }
                String str2 = operationalDateToday;
                String ineligibleGuestSectionTitle = reviewDetails.getIneligibleGuestSectionTitle();
                if (ineligibleGuestSectionTitle == null) {
                    ineligibleGuestSectionTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "ineligibleGuestSectionTitle");
                }
                String ineligibleGuestSectionTitleAccessibility = reviewDetails.getIneligibleGuestSectionTitleAccessibility();
                if (ineligibleGuestSectionTitleAccessibility == null) {
                    ineligibleGuestSectionTitleAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "ineligibleGuestSectionTitleAccessibility");
                }
                TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(ineligibleGuestSectionTitle, ineligibleGuestSectionTitleAccessibility);
                Map<String, OrionPartyIneligibleReason> mapMapIneligibleReasons = mapIneligibleReasons(reviewDetails.getIneligibleReasons());
                OrionFlexModsReviewOrderScreenContent.OrionFlexModsNewEntitlementSection orionFlexModsNewEntitlementSectionMapEntitlementSection = mapEntitlementSection(reviewDetails.getNewEntitlementSection());
                OrionFlexModsReviewOrderScreenContent.OrionModsOfferNotAvailableDialog orionModsOfferNotAvailableDialogMapOfferNotAvailableDialog = mapOfferNotAvailableDialog(reviewDetails.getOfferNotAvailableError());
                OrionFlexModsReviewOrderScreenContent.OrionModsOfferTime orionModsOfferTimeMapOfferTime = mapOfferTime(reviewDetails);
                OrionFlexModsReviewOrderScreenContent.OrionFlexModsReviewOriginalExperienceSection orionFlexModsReviewOriginalExperienceSectionMapOriginalExperienceSection = mapOriginalExperienceSection(reviewDetails);
                OrionCommonContent.OrionOtherPlansSection orionOtherPlansSectionMapOtherPlansSection = mapOtherPlansSection(reviewDetails.getOtherPlansSection());
                OrionYourPartySection orionYourPartySectionMapYourPartySection = mapYourPartySection(reviewDetails, mutableMap);
                String screenTitle = reviewDetails.getScreenTitle();
                if (screenTitle == null) {
                    screenTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "screenTitle");
                }
                String screenTitleAccessibility = reviewDetails.getScreenTitleAccessibility();
                if (screenTitleAccessibility == null) {
                    screenTitleAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "screenTitleAccessibility");
                }
                return new Result.Success(new OrionFlexModsReviewOrderScreenContent(accessibilityText, str, accessibilityText2, orionFlexModsNewEntitlementSectionMapEntitlementSection, orionModsOfferNotAvailableDialogMapOfferNotAvailableDialog, orionModsOfferTimeMapOfferTime, str2, orionFlexModsReviewOriginalExperienceSectionMapOriginalExperienceSection, orionOtherPlansSectionMapOtherPlansSection, orionYourPartySectionMapYourPartySection, companion.toAccessibilityText(screenTitle, screenTitleAccessibility), mapFailedToLoadScreenError(reviewDetails.getSoldOutError()), orionCommonContent.getFailedToLoadAnythingError(), mapMapIneligibleReasons));
            }
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "common", (String) null, 4, (DefaultConstructorMarker) null));
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
