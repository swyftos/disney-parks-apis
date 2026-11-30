package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCmsTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyFlexRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionCmsTextWithIconMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.CrashHelperExtensionsKt;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.OrionMissingMappingException;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.raw.TipBoardContent;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningMessageIconKt;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailEmptyStateComposableDefaults;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailErrorStateComposableDefaults;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.newrelic.agent.android.util.Streams;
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
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001f\u001a\u00020\u001e2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010\"\u001a\u00020!2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J1\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0\u001b2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020-\u0018\u00010\u001bH\u0002¢\u0006\u0004\b.\u0010/J!\u00103\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010\u00122\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00108\u001a\u0002072\b\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010=\u001a\u00020<2\b\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010BR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010C¨\u0006D"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionCmsTextWithIconMapper;", "textWithIconMapper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "assetCache", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionCmsTextWithIconMapper;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ExistingEntitlementRawContent;", "input", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getExistingEntitlement", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ExistingEntitlementRawContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getLightningLaneSmallIcon", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ModsNextShowOffer;", "nextShowOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OrionModsNextShowOfferContent;", "createNextShowOfferContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ModsNextShowOffer;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OrionModsNextShowOfferContent;", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionOfferStatesRawContent$OrionModFlexOfferStateRawContent;", "states", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$StandByOfferStatesContent;", "mapStandByStates", "(Ljava/util/Map;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$StandByOfferStatesContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexOfferStatesContent;", "mapFlexStates", "(Ljava/util/Map;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexOfferStatesContent;", "content", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;", "toOfferStateContent", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionOfferStatesRawContent$OrionModFlexOfferStateRawContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;", "emptyOfferStateContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexEntitlementOfferGroupsContent;", "experienceEntitlementOfferContentFallback", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexEntitlementOfferGroupsContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "mapClosedExperiences", "(Ljava/util/Map;)Ljava/util/Map;", "assetId", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "defaultIcon", "getIcon", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ExperiencesLoadingFailedError;", "experienceLoadingFailedError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsExperiencesLoadingFailedError;", "toModsExperiencesLoadingFailedError", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ExperiencesLoadingFailedError;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsExperiencesLoadingFailedError;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionModsModifyExperienceNoExperiences;", "noExperiences", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsNoExperiences;", "toModsNoExperiences", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionModsModifyExperienceNoExperiences;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsNoExperiences;", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionCmsTextWithIconMapper;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CrashHelperExtensions.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/crash/CrashHelperExtensionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,273:1\n463#2:274\n413#2:275\n463#2:283\n413#2:284\n1252#3,4:276\n1252#3,4:285\n11#4,2:280\n11#4,2:289\n11#4,2:304\n1#5:282\n1#5:301\n136#6,9:291\n216#6:300\n217#6:302\n145#6:303\n*S KotlinDebug\n*F\n+ 1 ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper\n*L\n48#1:274\n48#1:275\n140#1:283\n140#1:284\n48#1:276,4\n140#1:285,4\n50#1:280,2\n150#1:289,2\n227#1:304,2\n223#1:301\n223#1:291,9\n223#1:300\n223#1:302\n223#1:303\n*E\n"})
public final class ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper implements ModelMapper<OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent, OrionFlexModsModifyExperienceScreenContent> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionCmsTextWithIconMapper textWithIconMapper;

    @Inject
    public ModifyExperienceRawContentToOrionModifyExperienceScreenContentMapper(@NotNull o oVar, @NotNull OrionCmsTextWithIconMapper orionCmsTextWithIconMapper, @NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionCmsTextWithIconMapper, "textWithIconMapper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.crashHelper = oVar;
        this.textWithIconMapper = orionCmsTextWithIconMapper;
        this.assetCache = mAAssetCache;
    }

    private final OrionFlexModsModifyExperienceScreenContent.OrionModsNextShowOfferContent createNextShowOfferContent(OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.ModsNextShowOffer nextShowOffer) {
        Map mapEmptyMap;
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        String strRecordMissingFieldAndReturnString3;
        Map<String, TipBoardContent.ButtonState> states;
        String productTypeAssetId;
        MAAssetType mAAssetType = (nextShowOffer == null || (productTypeAssetId = nextShowOffer.getProductTypeAssetId()) == null) ? null : this.assetCache.get(productTypeAssetId);
        if (nextShowOffer == null || (states = nextShowOffer.getStates()) == null) {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("states"));
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(states.size()));
            Iterator<T> it = states.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                String linkText = ((TipBoardContent.ButtonState) entry.getValue()).getLinkText();
                if (linkText == null) {
                    linkText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "linkText");
                }
                String stateText = ((TipBoardContent.ButtonState) entry.getValue()).getStateText();
                if (stateText == null) {
                    stateText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "stateText");
                }
                String accessibility = ((TipBoardContent.ButtonState) entry.getValue()).getAccessibility();
                if (accessibility == null) {
                    accessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "accessibility");
                }
                String enhancedStateText = ((TipBoardContent.ButtonState) entry.getValue()).getEnhancedStateText();
                if (enhancedStateText == null) {
                    enhancedStateText = "";
                }
                mapEmptyMap.put(key, new OrionFlexModsModifyExperienceScreenContent.ModsOfferButtonStateContent(linkText, stateText, accessibility, enhancedStateText));
            }
        }
        Map map = mapEmptyMap;
        if (nextShowOffer == null || (strRecordMissingFieldAndReturnString = nextShowOffer.getTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "title");
        }
        String str = strRecordMissingFieldAndReturnString;
        if (nextShowOffer == null || (strRecordMissingFieldAndReturnString2 = nextShowOffer.getSecondaryHeader()) == null) {
            strRecordMissingFieldAndReturnString2 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "secondaryHeader");
        }
        String str2 = strRecordMissingFieldAndReturnString2;
        if (nextShowOffer == null || (strRecordMissingFieldAndReturnString3 = nextShowOffer.getSecondaryHeaderNegative()) == null) {
            strRecordMissingFieldAndReturnString3 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "secondaryHeaderNegative");
        }
        return new OrionFlexModsModifyExperienceScreenContent.OrionModsNextShowOfferContent(str, str2, strRecordMissingFieldAndReturnString3, mAAssetType, map);
    }

    private final OrionFlexModsModifyExperienceScreenContent.OfferStateContent emptyOfferStateContent() {
        return new OrionFlexModsModifyExperienceScreenContent.OfferStateContent("", "", "");
    }

    private final OrionFlexModsModifyExperienceScreenContent.FlexEntitlementOfferGroupsContent experienceEntitlementOfferContentFallback() {
        return new OrionFlexModsModifyExperienceScreenContent.FlexEntitlementOfferGroupsContent(new OrionFlexModsModifyExperienceScreenContent.FlexEntitlementOfferGroupContent(new TextWithAccessibility("Other Experiences to Consider", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("My Top Picks", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Currently Unavailable", (String) null, 2, (DefaultConstructorMarker) null)));
    }

    private final OrionTextWithIcon getExistingEntitlement(OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.ExistingEntitlementRawContent input) {
        MAAssetType mAImageAsset;
        String assetId;
        String str = null;
        if (input == null || (assetId = input.getAssetId()) == null || (mAImageAsset = this.assetCache.get(assetId)) == null) {
            mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue241", 14.0f, new MAColorType.MAHexColor("#006C00")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String message = input != null ? input.getMessage() : null;
        String messageAccessibility = input != null ? input.getMessageAccessibility() : null;
        if (messageAccessibility != null && messageAccessibility.length() > 0) {
            str = messageAccessibility;
        }
        return new OrionTextWithIcon(mAImageAsset, companion.toAccessibilityText(message, str));
    }

    private final MAAssetType getIcon(String assetId, MAImageAssetType.MAPeptasiaIcon defaultIcon) {
        MAAssetType mAAssetType;
        return (assetId == null || (mAAssetType = this.assetCache.get(assetId)) == null) ? new MAAssetType.MAImageAsset(defaultIcon, (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null) : mAAssetType;
    }

    private final MAAssetType getLightningLaneSmallIcon(String input) {
        MAAssetType mAAssetType;
        return (input == null || (mAAssetType = this.assetCache.get(input)) == null) ? new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue566", 14.0f, new MAColorType.MAHexColor("#0079BC")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null) : mAAssetType;
    }

    private final Map<String, OrionTextWithIcon> mapClosedExperiences(Map<String, OrionCmsTextWithIcon> input) {
        if (input != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, OrionCmsTextWithIcon> entry : input.entrySet()) {
                OrionTextWithIcon map = this.textWithIconMapper.map(entry.getValue());
                Pair pair = map == null ? null : TuplesKt.to(entry.getKey(), map);
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            Map<String, OrionTextWithIcon> map2 = MapsKt.toMap(arrayList);
            if (map2 != null) {
                return map2;
            }
        }
        this.crashHelper.recordHandledException(new OrionMissingMappingException("closedExperienceStates"));
        return MapsKt.emptyMap();
    }

    private final OrionFlexModsModifyExperienceScreenContent.FlexOfferStatesContent mapFlexStates(Map<String, OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionOfferStatesRawContent.OrionModFlexOfferStateRawContent> states) {
        OrionFlexModsModifyExperienceScreenContent.OfferStateContent offerStateContentEmptyOfferStateContent;
        OrionFlexModsModifyExperienceScreenContent.OfferStateContent offerStateContentEmptyOfferStateContent2;
        OrionFlexModsModifyExperienceScreenContent.OfferStateContent offerStateContentEmptyOfferStateContent3;
        OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionOfferStatesRawContent.OrionModFlexOfferStateRawContent orionModFlexOfferStateRawContent;
        OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionOfferStatesRawContent.OrionModFlexOfferStateRawContent orionModFlexOfferStateRawContent2;
        OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionOfferStatesRawContent.OrionModFlexOfferStateRawContent orionModFlexOfferStateRawContent3;
        if (states == null || (orionModFlexOfferStateRawContent3 = states.get("AVAILABLE")) == null || (offerStateContentEmptyOfferStateContent = toOfferStateContent(orionModFlexOfferStateRawContent3)) == null) {
            offerStateContentEmptyOfferStateContent = emptyOfferStateContent();
        }
        if (states == null || (orionModFlexOfferStateRawContent2 = states.get("AVAILABLE_ROPE_DROPPED")) == null || (offerStateContentEmptyOfferStateContent2 = toOfferStateContent(orionModFlexOfferStateRawContent2)) == null) {
            offerStateContentEmptyOfferStateContent2 = emptyOfferStateContent();
        }
        if (states == null || (orionModFlexOfferStateRawContent = states.get("UNAVAILABLE")) == null || (offerStateContentEmptyOfferStateContent3 = toOfferStateContent(orionModFlexOfferStateRawContent)) == null) {
            offerStateContentEmptyOfferStateContent3 = emptyOfferStateContent();
        }
        return new OrionFlexModsModifyExperienceScreenContent.FlexOfferStatesContent(offerStateContentEmptyOfferStateContent, offerStateContentEmptyOfferStateContent2, offerStateContentEmptyOfferStateContent3);
    }

    private final OrionFlexModsModifyExperienceScreenContent.StandByOfferStatesContent mapStandByStates(Map<String, OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionOfferStatesRawContent.OrionModFlexOfferStateRawContent> states) {
        OrionFlexModsModifyExperienceScreenContent.OfferStateContent offerStateContentEmptyOfferStateContent;
        OrionFlexModsModifyExperienceScreenContent.OfferStateContent offerStateContentEmptyOfferStateContent2;
        OrionFlexModsModifyExperienceScreenContent.OfferStateContent offerStateContentEmptyOfferStateContent3;
        OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionOfferStatesRawContent.OrionModFlexOfferStateRawContent orionModFlexOfferStateRawContent;
        OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionOfferStatesRawContent.OrionModFlexOfferStateRawContent orionModFlexOfferStateRawContent2;
        OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionOfferStatesRawContent.OrionModFlexOfferStateRawContent orionModFlexOfferStateRawContent3;
        if (states == null || (orionModFlexOfferStateRawContent3 = states.get("AVAILABLE")) == null || (offerStateContentEmptyOfferStateContent = toOfferStateContent(orionModFlexOfferStateRawContent3)) == null) {
            offerStateContentEmptyOfferStateContent = emptyOfferStateContent();
        }
        if (states == null || (orionModFlexOfferStateRawContent2 = states.get("AVAILABLE_WAIT_TIME_SUPPRESSED")) == null || (offerStateContentEmptyOfferStateContent2 = toOfferStateContent(orionModFlexOfferStateRawContent2)) == null) {
            offerStateContentEmptyOfferStateContent2 = emptyOfferStateContent();
        }
        if (states == null || (orionModFlexOfferStateRawContent = states.get("UNAVAILABLE")) == null || (offerStateContentEmptyOfferStateContent3 = toOfferStateContent(orionModFlexOfferStateRawContent)) == null) {
            offerStateContentEmptyOfferStateContent3 = emptyOfferStateContent();
        }
        return new OrionFlexModsModifyExperienceScreenContent.StandByOfferStatesContent(offerStateContentEmptyOfferStateContent, offerStateContentEmptyOfferStateContent2, offerStateContentEmptyOfferStateContent3);
    }

    private final OrionFlexModsModifyExperienceScreenContent.ModsExperiencesLoadingFailedError toModsExperiencesLoadingFailedError(OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.ExperiencesLoadingFailedError experienceLoadingFailedError) {
        MAAssetType icon = getIcon(experienceLoadingFailedError != null ? experienceLoadingFailedError.getAssetId() : null, new MAImageAssetType.MAPeptasiaIcon(OrionWarningMessageIconKt.ORION_WARNING_ICON, 16.0f, new MAColorType.MAHexColor(ReviewDetailErrorStateComposableDefaults.ERROR_ITEM_REMOVAL_PEPTASIA_ASSET_HEX_COLOR_CODE)));
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        return new OrionFlexModsModifyExperienceScreenContent.ModsExperiencesLoadingFailedError(icon, companion.toAccessibilityText(experienceLoadingFailedError != null ? experienceLoadingFailedError.getTitle() : null, experienceLoadingFailedError != null ? experienceLoadingFailedError.getTitleAccessibility() : null), companion.toAccessibilityText(experienceLoadingFailedError != null ? experienceLoadingFailedError.getDescription() : null, experienceLoadingFailedError != null ? experienceLoadingFailedError.getDescriptionAccessibility() : null), companion.toAccessibilityText(experienceLoadingFailedError != null ? experienceLoadingFailedError.getRetryLinkText() : null, experienceLoadingFailedError != null ? experienceLoadingFailedError.getRetryLinkTextAccessibility() : null));
    }

    private final OrionFlexModsModifyExperienceScreenContent.ModsNoExperiences toModsNoExperiences(OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionModsModifyExperienceNoExperiences noExperiences) {
        return new OrionFlexModsModifyExperienceScreenContent.ModsNoExperiences(getIcon(noExperiences != null ? noExperiences.getAssetId() : null, new MAImageAssetType.MAPeptasiaIcon(OrionWarningMessageIconKt.ORION_WARNING_ICON, 0.0f, new MAColorType.MAHexColor(ReviewDetailEmptyStateComposableDefaults.EMPTY_STATE_PEPTASIA_ASSET_HEX_COLOR_CODE), 2, (DefaultConstructorMarker) null)), TextWithAccessibility.Companion.toAccessibilityText(noExperiences != null ? noExperiences.getMessage() : null, noExperiences != null ? noExperiences.getMessageAccessibility() : null));
    }

    private final OrionFlexModsModifyExperienceScreenContent.OfferStateContent toOfferStateContent(OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionOfferStatesRawContent.OrionModFlexOfferStateRawContent content) {
        String accessibility = content.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        String linkText = content.getLinkText();
        if (linkText == null) {
            linkText = "";
        }
        String stateText = content.getStateText();
        return new OrionFlexModsModifyExperienceScreenContent.OfferStateContent(accessibility, linkText, stateText != null ? stateText : "");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00c9  */
    @NotNull
    public OrionFlexModsModifyExperienceScreenContent map(@NotNull OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent input) {
        Map mapEmptyMap;
        OrionFlexModsModifyExperienceScreenContent.FlexEntitlementOfferGroupsContent flexEntitlementOfferGroupsContentExperienceEntitlementOfferContentFallback;
        String title;
        String title2;
        Intrinsics.checkNotNullParameter(input, "input");
        Map<String, TipBoardContent.AccessibleCopy> pullToRefreshStates = input.getPullToRefreshStates();
        if (pullToRefreshStates != null) {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(pullToRefreshStates.size()));
            Iterator<T> it = pullToRefreshStates.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                mapEmptyMap.put(entry.getKey(), TextWithAccessibility.Companion.toAccessibilityText(((TipBoardContent.AccessibleCopy) entry.getValue()).getText(), ((TipBoardContent.AccessibleCopy) entry.getValue()).getAccessibility()));
            }
        } else {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("pullToRefreshStates"));
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map map = mapEmptyMap;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getScreenTitle(), input.getScreenTitleAccessibility());
        Map<String, OrionTextWithIcon> mapMapClosedExperiences = mapClosedExperiences(input.getClosedExperienceStates());
        Map<String, OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionEntitlementGroupRawContent> entitlementOfferGroups = input.getEntitlementOfferGroups();
        if (entitlementOfferGroups == null) {
            flexEntitlementOfferGroupsContentExperienceEntitlementOfferContentFallback = experienceEntitlementOfferContentFallback();
        } else {
            OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionEntitlementGroupRawContent orionEntitlementGroupRawContent = entitlementOfferGroups.get("EXPERIENCES");
            OrionFlexModsModifyExperienceScreenContent.FlexEntitlementOfferGroupContent flexEntitlementOfferGroupContent = orionEntitlementGroupRawContent != null ? new OrionFlexModsModifyExperienceScreenContent.FlexEntitlementOfferGroupContent(companion.toAccessibilityText(orionEntitlementGroupRawContent.getMoreSectionHeader(), orionEntitlementGroupRawContent.getMoreSectionHeaderAccessibility()), companion.toAccessibilityText(orionEntitlementGroupRawContent.getPreferredSectionHeader(), orionEntitlementGroupRawContent.getPreferredSectionHeaderAccessibility()), companion.toAccessibilityText(orionEntitlementGroupRawContent.getUnavailableSectionHeader(), orionEntitlementGroupRawContent.getUnavailableSectionHeaderAccessibility())) : null;
            flexEntitlementOfferGroupsContentExperienceEntitlementOfferContentFallback = flexEntitlementOfferGroupContent != null ? new OrionFlexModsModifyExperienceScreenContent.FlexEntitlementOfferGroupsContent(flexEntitlementOfferGroupContent) : experienceEntitlementOfferContentFallback();
            if (flexEntitlementOfferGroupsContentExperienceEntitlementOfferContentFallback == null) {
                flexEntitlementOfferGroupsContentExperienceEntitlementOfferContentFallback = experienceEntitlementOfferContentFallback();
            }
        }
        OrionFlexModsModifyExperienceScreenContent.FlexEntitlementOfferGroupsContent flexEntitlementOfferGroupsContent = flexEntitlementOfferGroupsContentExperienceEntitlementOfferContentFallback;
        OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionOfferStatesRawContent flexOffer = input.getFlexOffer();
        if (flexOffer == null || (title = flexOffer.getTitle()) == null) {
            title = "";
        }
        OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionOfferStatesRawContent flexOffer2 = input.getFlexOffer();
        OrionFlexModsModifyExperienceScreenContent.FlexOfferStatesWithTitleContent flexOfferStatesWithTitleContent = new OrionFlexModsModifyExperienceScreenContent.FlexOfferStatesWithTitleContent(mapFlexStates(flexOffer2 != null ? flexOffer2.getStates() : null), title);
        OrionFlexModsModifyExperienceScreenContent.OrionModsNextShowOfferContent orionModsNextShowOfferContentCreateNextShowOfferContent = createNextShowOfferContent(input.getNextShowOffer());
        String itemAccessibility = input.getItemAccessibility();
        String str = itemAccessibility == null ? "" : itemAccessibility;
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getLegalDisclaimer(), input.getLegalDisclaimerAccessibility());
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(input.getLoadingMessage(), input.getLoadingMessageAccessibility());
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(input.getModifyExperienceSectionHeader(), input.getModifyExperienceSectionHeaderAccessibility());
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(input.getModifyTimeSectionHeader(), input.getModifyTimeSectionHeaderAccessibility());
        OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionOfferStatesRawContent standByOffer = input.getStandByOffer();
        if (standByOffer == null || (title2 = standByOffer.getTitle()) == null) {
            title2 = "";
        }
        OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent.OrionOfferStatesRawContent standByOffer2 = input.getStandByOffer();
        return new OrionFlexModsModifyExperienceScreenContent(accessibilityText, map, mapMapClosedExperiences, flexEntitlementOfferGroupsContent, flexOfferStatesWithTitleContent, getExistingEntitlement(input.getExistingEntitlementWindow()), orionModsNextShowOfferContentCreateNextShowOfferContent, str, accessibilityText2, accessibilityText3, accessibilityText4, accessibilityText5, new OrionFlexModsModifyExperienceScreenContent.StandByOfferStatesWithTitleContent(mapStandByStates(standByOffer2 != null ? standByOffer2.getStates() : null), title2), toModsExperiencesLoadingFailedError(input.getExperienceLoadingFailedError()), toModsNoExperiences(input.getNoExperiences()), getLightningLaneSmallIcon("lightningLaneSmallIcon"), null, Streams.DEFAULT_BUFFER_SIZE, null);
    }
}
