package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.party;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionIneligibleReasonRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.TextWithAccessibilityRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieSelectGuestV2RawContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u0015*\u0004\u0018\u00010\u0016H\u0002J\u001c\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001d0\u001c*\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cH\u0002J\u000e\u0010\u0014\u001a\u00020\u001f*\u0004\u0018\u00010 H\u0002J\u000e\u0010\u0014\u001a\u00020!*\u0004\u0018\u00010\"H\u0002J\u000e\u0010\u0014\u001a\u00020#*\u0004\u0018\u00010$H\u0002J(\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010&0\u001c*\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020'\u0018\u00010\u001cH\u0002R\u001c\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContentMapper;", "", "errorBannersMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "dialogErrorMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionContent;", "geniePlusProductMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonV2ProductOptionRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGenieCommonV2ProductOptionScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "rawToContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "common", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent;", "selectGuest", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent;", "toContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionPartyLoaderContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonLoaderRawContent;", "getTitleContent", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "accessibilityText", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestV2IneligibleReason;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionIneligibleReasonRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2ErrorBannerContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2ErrorBannerRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2EmptyPartySection;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2EmptyPartySectionRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionExpiredDialogContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2DialogsRawContent;", "toOrionV2AdmissionType", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionV2AdmissionType;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionAdmissionTypeRawContent;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusV2PartySelectionScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusV2PartySelectionScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContentMapper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n463#2:122\n413#2:123\n463#2:128\n413#2:129\n463#2:138\n413#2:139\n1252#3,4:124\n1252#3,4:130\n1563#3:134\n1634#3,3:135\n1252#3,2:140\n1255#3:143\n1#4:142\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusV2PartySelectionScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContentMapper\n*L\n57#1:122\n57#1:123\n82#1:128\n82#1:129\n111#1:138\n111#1:139\n57#1:124,4\n82#1:130,4\n98#1:134\n98#1:135,3\n111#1:140,2\n111#1:143\n*E\n"})
public final class OrionGeniePlusV2PartySelectionScreenContentMapper {

    @NotNull
    private final ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent> dialogErrorMapper;

    @NotNull
    private final ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent> errorBannersMapper;

    @NotNull
    private final ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> geniePlusProductMapper;

    @Inject
    public OrionGeniePlusV2PartySelectionScreenContentMapper(@NotNull ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent> modelMapper, @NotNull ModelMapper<OrionDialogWithSingleOptionRawContent, OrionDialogWithSingleOptionContent> modelMapper2, @NotNull ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> modelMapper3) {
        Intrinsics.checkNotNullParameter(modelMapper, "errorBannersMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "dialogErrorMapper");
        Intrinsics.checkNotNullParameter(modelMapper3, "geniePlusProductMapper");
        this.errorBannersMapper = modelMapper;
        this.dialogErrorMapper = modelMapper2;
        this.geniePlusProductMapper = modelMapper3;
    }

    private final TextWithAccessibility getTitleContent(String text, String accessibilityText) {
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        if (accessibilityText == null || accessibilityText.length() == 0) {
            accessibilityText = text;
        }
        return companion.toAccessibilityText(text, accessibilityText);
    }

    private final OrionGeniePlusV2PartySelectionScreenContent.OrionPartyLoaderContent toContent(OrionGenieCommonV2RawContent.OrionGenieCommonLoaderRawContent orionGenieCommonLoaderRawContent) {
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        return new OrionGeniePlusV2PartySelectionScreenContent.OrionPartyLoaderContent(companion.toAccessibilityText(orionGenieCommonLoaderRawContent != null ? orionGenieCommonLoaderRawContent.getText() : null, orionGenieCommonLoaderRawContent != null ? orionGenieCommonLoaderRawContent.getTextAccessibility() : null), companion.toAccessibilityText(orionGenieCommonLoaderRawContent != null ? orionGenieCommonLoaderRawContent.getElapsedLoadingMessage() : null, orionGenieCommonLoaderRawContent != null ? orionGenieCommonLoaderRawContent.getElapsedLoadingMessageAccessibility() : null));
    }

    private final Map<String, OrionGeniePlusV2PartySelectionScreenContent.OrionV2AdmissionType> toOrionV2AdmissionType(Map<String, OrionGenieSelectGuestV2RawContent.OrionAdmissionTypeRawContent> map) {
        if (map == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String message = ((OrionGenieSelectGuestV2RawContent.OrionAdmissionTypeRawContent) entry.getValue()).getMessage();
            OrionGeniePlusV2PartySelectionScreenContent.OrionV2AdmissionType orionV2AdmissionType = null;
            if (message == null || !(!StringsKt.isBlank(message))) {
                message = null;
            }
            String assetId = ((OrionGenieSelectGuestV2RawContent.OrionAdmissionTypeRawContent) entry.getValue()).getAssetId();
            if (message != null && assetId != null) {
                orionV2AdmissionType = new OrionGeniePlusV2PartySelectionScreenContent.OrionV2AdmissionType(message, assetId);
            }
            linkedHashMap.put(key, orionV2AdmissionType);
        }
        return linkedHashMap;
    }

    @NotNull
    public final OrionGeniePlusV2PartySelectionScreenContent rawToContent(@NotNull OrionGenieCommonV2RawContent common, @NotNull OrionGenieSelectGuestV2RawContent selectGuest) {
        Intrinsics.checkNotNullParameter(common, "common");
        Intrinsics.checkNotNullParameter(selectGuest, "selectGuest");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(selectGuest.getScreenTitle(), selectGuest.getScreenTitleAccessibility());
        TextWithAccessibilityRawContent multipleParks = selectGuest.getMultipleParks();
        String text = multipleParks != null ? multipleParks.getText() : null;
        TextWithAccessibilityRawContent multipleParks2 = selectGuest.getMultipleParks();
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(text, multipleParks2 != null ? multipleParks2.getTextAccessibility() : null);
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(selectGuest.getSelectAllMessage(), selectGuest.getSelectAllMessageAccessibility());
        String selectGuestAccessibility = selectGuest.getSelectGuestAccessibility();
        String str = selectGuestAccessibility == null ? "" : selectGuestAccessibility;
        TextWithAccessibility titleContent = getTitleContent(selectGuest.getEmptySelectedPartyTitle(), selectGuest.getEmptySelectedPartyTitleAccessibility());
        TextWithAccessibility titleContent2 = getTitleContent(selectGuest.getSelectedPartyTitle(), selectGuest.getSelectedPartyTitleAccessibility());
        TextWithAccessibility titleContent3 = getTitleContent(selectGuest.getNonSelectedPartyTitle(), selectGuest.getNonSelectedPartyTitleAccessibility());
        String guestAddedAccessibilityAnnouncement = selectGuest.getGuestAddedAccessibilityAnnouncement();
        String str2 = guestAddedAccessibilityAnnouncement == null ? "" : guestAddedAccessibilityAnnouncement;
        String guestRemovedAccessibilityAnnouncement = selectGuest.getGuestRemovedAccessibilityAnnouncement();
        String str3 = guestRemovedAccessibilityAnnouncement == null ? "" : guestRemovedAccessibilityAnnouncement;
        TextWithAccessibility titleContent4 = getTitleContent(selectGuest.getIneligibleGuestSectionTitle(), selectGuest.getIneligibleGuestSectionTitleAccessibility());
        Map<String, OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestV2IneligibleReason> content = toContent(selectGuest.getIneligibleReasons());
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(selectGuest.getContinueCTA(), selectGuest.getContinueCTAAccessibility());
        OrionGeniePlusV2PartySelectionScreenContent.OrionPartyLoaderContent content2 = toContent(common.getLoader());
        OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestsV2EmptyPartySection content3 = toContent(selectGuest.getEmptyPartySection());
        OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestsV2ErrorBannerContent content4 = toContent(selectGuest.getErrorBanners());
        OrionGeniePlusV2PartySelectionScreenContent.OrionExpiredDialogContent content5 = toContent(selectGuest.getDialogs());
        Map<String, OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent> geniePlusProductOptions = common.getGeniePlusProductOptions();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(geniePlusProductOptions.size()));
        for (Iterator it = geniePlusProductOptions.entrySet().iterator(); it.hasNext(); it = it) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), (OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent) this.geniePlusProductMapper.map(entry.getValue()));
        }
        String today = common.getToday();
        if (today == null) {
            today = "Today";
        }
        String str4 = today;
        String tomorrow = common.getTomorrow();
        if (tomorrow == null) {
            tomorrow = "Tomorrow";
        }
        return new OrionGeniePlusV2PartySelectionScreenContent(accessibilityText, accessibilityText2, accessibilityText3, str, titleContent, titleContent2, titleContent3, str2, str3, titleContent4, content, accessibilityText4, content2, content3, content4, 20, content5, str4, tomorrow, linkedHashMap, selectGuest.getLinkTicketCTA(), toOrionV2AdmissionType(selectGuest.getAdmissionTypes()));
    }

    private final OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestsV2ErrorBannerContent toContent(OrionGenieSelectGuestV2RawContent.OrionSelectGuestsV2ErrorBannerRawContent orionSelectGuestsV2ErrorBannerRawContent) {
        return new OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestsV2ErrorBannerContent((OrionErrorBannerScreenContent) this.errorBannersMapper.map(orionSelectGuestsV2ErrorBannerRawContent != null ? orionSelectGuestsV2ErrorBannerRawContent.getPurchaseTransactionLimit() : null), (OrionErrorBannerScreenContent) this.errorBannersMapper.map(orionSelectGuestsV2ErrorBannerRawContent != null ? orionSelectGuestsV2ErrorBannerRawContent.getPurchaseTransactionLimitWithGuestsAlreadySelected() : null), (OrionErrorBannerScreenContent) this.errorBannersMapper.map(orionSelectGuestsV2ErrorBannerRawContent != null ? orionSelectGuestsV2ErrorBannerRawContent.getServiceError() : null), (OrionErrorBannerScreenContent) this.errorBannersMapper.map(orionSelectGuestsV2ErrorBannerRawContent != null ? orionSelectGuestsV2ErrorBannerRawContent.getPurchaseBasketLimit() : null));
    }

    private final OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestsV2EmptyPartySection toContent(OrionGenieSelectGuestV2RawContent.OrionSelectGuestsV2EmptyPartySectionRawContent orionSelectGuestsV2EmptyPartySectionRawContent) {
        List listEmptyList;
        List<OrionGenieSelectGuestV2RawContent.EmptyPartyMessage> body;
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(orionSelectGuestsV2EmptyPartySectionRawContent != null ? orionSelectGuestsV2EmptyPartySectionRawContent.getTitle() : null, orionSelectGuestsV2EmptyPartySectionRawContent != null ? orionSelectGuestsV2EmptyPartySectionRawContent.getTitleAccessibility() : null);
        if (orionSelectGuestsV2EmptyPartySectionRawContent != null && (body = orionSelectGuestsV2EmptyPartySectionRawContent.getBody()) != null) {
            List<OrionGenieSelectGuestV2RawContent.EmptyPartyMessage> list = body;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (OrionGenieSelectGuestV2RawContent.EmptyPartyMessage emptyPartyMessage : list) {
                listEmptyList.add(TextWithAccessibility.Companion.toAccessibilityText(emptyPartyMessage.getText(), emptyPartyMessage.getTextAccessibility()));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestsV2EmptyPartySection(accessibilityText, listEmptyList);
    }

    private final OrionGeniePlusV2PartySelectionScreenContent.OrionExpiredDialogContent toContent(OrionGenieSelectGuestV2RawContent.OrionSelectGuestsV2DialogsRawContent orionSelectGuestsV2DialogsRawContent) {
        return new OrionGeniePlusV2PartySelectionScreenContent.OrionExpiredDialogContent(((OrionDialogWithSingleOptionContent) this.dialogErrorMapper.map(orionSelectGuestsV2DialogsRawContent != null ? orionSelectGuestsV2DialogsRawContent.getExpired() : null)).getTitle(), ((OrionDialogWithSingleOptionContent) this.dialogErrorMapper.map(orionSelectGuestsV2DialogsRawContent != null ? orionSelectGuestsV2DialogsRawContent.getExpired() : null)).getDescription(), ((OrionDialogWithSingleOptionContent) this.dialogErrorMapper.map(orionSelectGuestsV2DialogsRawContent != null ? orionSelectGuestsV2DialogsRawContent.getExpired() : null)).getCta());
    }

    private final Map<String, OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestV2IneligibleReason> toContent(Map<String, OrionIneligibleReasonRawContent> map) {
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), new OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestV2IneligibleReason(TextWithAccessibility.Companion.toAccessibilityText(((OrionIneligibleReasonRawContent) entry.getValue()).getDescription(), ((OrionIneligibleReasonRawContent) entry.getValue()).getDescriptionAccessibility())));
            }
            return linkedHashMap;
        }
        return MapsKt.emptyMap();
    }
}
