package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.party;

import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieSelectGuestV2RawContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 n2\u00020\u0001:\u0007hijklmnBß\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u0007\u0012\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001f0\u000f\u0012\b\u0010 \u001a\u0004\u0018\u00010!\u0012\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010#0\u000f¢\u0006\u0004\b$\u0010%J\u000e\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u0019J\u000e\u0010H\u001a\u00020F2\u0006\u0010I\u001a\u00020\u0019J\u000e\u0010J\u001a\u00020F2\u0006\u0010K\u001a\u00020\u0019J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0007HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0007HÆ\u0003J\t\u0010T\u001a\u00020\u0007HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\u0015\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0013HÆ\u0003J\t\u0010Y\u001a\u00020\u0015HÆ\u0003J\t\u0010Z\u001a\u00020\u0017HÆ\u0003J\t\u0010[\u001a\u00020\u0019HÆ\u0003J\t\u0010\\\u001a\u00020\u001bHÆ\u0003J\t\u0010]\u001a\u00020\u0007HÆ\u0003J\t\u0010^\u001a\u00020\u0007HÆ\u0003J\u0015\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001f0\u000fHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010!HÆ\u0003J\u0017\u0010a\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010#0\u000fHÆ\u0003J\u008d\u0002\u0010b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00032\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00072\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001f0\u000f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010#0\u000fHÆ\u0001J\u0013\u0010c\u001a\u00020d2\b\u0010e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010f\u001a\u00020\u0019HÖ\u0001J\t\u0010g\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b/\u0010+R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b0\u0010+R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010'R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u001c\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b?\u0010+R\u0011\u0010\u001d\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b@\u0010+R\u001d\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001f0\u000f¢\u0006\b\n\u0000\u001a\u0004\bA\u00103R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u001f\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010#0\u000f¢\u0006\b\n\u0000\u001a\u0004\bD\u00103¨\u0006o"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "multipleParks", "selectAllMessage", "selectGuestAccessibility", "", "emptySelectablePartyTitle", "selectedPartyTitle", "notSelectedPartyTitle", "guestAddedAccessibilityAnnouncement", "guestRemovedAccessibilityAnnouncement", "ineligibleGuestSectionTitle", "ineligibleReasons", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestV2IneligibleReason;", "continueCTA", "loader", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionPartyLoaderContent;", "emptyPartySection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2EmptyPartySection;", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2ErrorBannerContent;", "basketLimit", "", "expired", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionExpiredDialogContent;", "today", "tomorrow", "geniePlusProductOptions", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGenieCommonV2ProductOptionScreenContent;", "linkTicketCTAText", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectLinkTicketCTA;", "admissionTypes", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionV2AdmissionType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionPartyLoaderContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2EmptyPartySection;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2ErrorBannerContent;ILcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionExpiredDialogContent;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectLinkTicketCTA;Ljava/util/Map;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMultipleParks", "getSelectAllMessage", "getSelectGuestAccessibility", "()Ljava/lang/String;", "getEmptySelectablePartyTitle", "getSelectedPartyTitle", "getNotSelectedPartyTitle", "getGuestAddedAccessibilityAnnouncement", "getGuestRemovedAccessibilityAnnouncement", "getIneligibleGuestSectionTitle", "getIneligibleReasons", "()Ljava/util/Map;", "getContinueCTA", "getLoader", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionPartyLoaderContent;", "getEmptyPartySection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2EmptyPartySection;", "getErrorBanners", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2ErrorBannerContent;", "getBasketLimit", "()I", "getExpired", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionExpiredDialogContent;", "getToday", "getTomorrow", "getGeniePlusProductOptions", "getLinkTicketCTAText", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectLinkTicketCTA;", "getAdmissionTypes", "getPurchaseTransactionLimitBannerContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "selectionLimit", "getBannerContentWithItemsInBasket", "itemsInBasket", "getPurchaseBasketLimitBannerContent", "maxCartLimit", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "equals", "", "other", "hashCode", "toString", "OrionSelectGuestsV2ErrorBannerContent", "OrionExpiredDialogContent", "OrionSelectGuestV2IneligibleReason", "OrionSelectGuestsV2EmptyPartySection", "OrionPartyLoaderContent", "OrionV2AdmissionType", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusV2PartySelectionScreenContent {

    @NotNull
    private static final String COUNT_PLACEHOLDER = "{count}";
    public static final int MAX_ITEMS_IN_BASKET = 20;

    @NotNull
    private static final String SELECTED_COUNT_PLACEHOLDER = "{selectedCount}";

    @NotNull
    private final Map<String, OrionV2AdmissionType> admissionTypes;
    private final int basketLimit;

    @NotNull
    private final TextWithAccessibility continueCTA;

    @NotNull
    private final OrionSelectGuestsV2EmptyPartySection emptyPartySection;

    @NotNull
    private final TextWithAccessibility emptySelectablePartyTitle;

    @NotNull
    private final OrionSelectGuestsV2ErrorBannerContent errorBanners;

    @NotNull
    private final OrionExpiredDialogContent expired;

    @NotNull
    private final Map<String, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> geniePlusProductOptions;

    @NotNull
    private final String guestAddedAccessibilityAnnouncement;

    @NotNull
    private final String guestRemovedAccessibilityAnnouncement;

    @NotNull
    private final TextWithAccessibility ineligibleGuestSectionTitle;

    @NotNull
    private final Map<String, OrionSelectGuestV2IneligibleReason> ineligibleReasons;

    @Nullable
    private final OrionGenieSelectGuestV2RawContent.OrionSelectLinkTicketCTA linkTicketCTAText;

    @NotNull
    private final OrionPartyLoaderContent loader;

    @NotNull
    private final TextWithAccessibility multipleParks;

    @NotNull
    private final TextWithAccessibility notSelectedPartyTitle;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final TextWithAccessibility selectAllMessage;

    @NotNull
    private final String selectGuestAccessibility;

    @NotNull
    private final TextWithAccessibility selectedPartyTitle;

    @NotNull
    private final String today;

    @NotNull
    private final String tomorrow;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionExpiredDialogContent;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "cta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMessage", "getCta", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionExpiredDialogContent {

        @NotNull
        private final TextWithAccessibility cta;

        @NotNull
        private final TextWithAccessibility message;

        @NotNull
        private final TextWithAccessibility title;

        public OrionExpiredDialogContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "message");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "cta");
            this.title = textWithAccessibility;
            this.message = textWithAccessibility2;
            this.cta = textWithAccessibility3;
        }

        public static /* synthetic */ OrionExpiredDialogContent copy$default(OrionExpiredDialogContent orionExpiredDialogContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionExpiredDialogContent.title;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionExpiredDialogContent.message;
            }
            if ((i & 4) != 0) {
                textWithAccessibility3 = orionExpiredDialogContent.cta;
            }
            return orionExpiredDialogContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getCta() {
            return this.cta;
        }

        @NotNull
        public final OrionExpiredDialogContent copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility message, @NotNull TextWithAccessibility cta) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(cta, "cta");
            return new OrionExpiredDialogContent(title, message, cta);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionExpiredDialogContent)) {
                return false;
            }
            OrionExpiredDialogContent orionExpiredDialogContent = (OrionExpiredDialogContent) other;
            return Intrinsics.areEqual(this.title, orionExpiredDialogContent.title) && Intrinsics.areEqual(this.message, orionExpiredDialogContent.message) && Intrinsics.areEqual(this.cta, orionExpiredDialogContent.cta);
        }

        @NotNull
        public final TextWithAccessibility getCta() {
            return this.cta;
        }

        @NotNull
        public final TextWithAccessibility getMessage() {
            return this.message;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.cta.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionExpiredDialogContent(title=" + this.title + ", message=" + this.message + ", cta=" + this.cta + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionPartyLoaderContent;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "elapsedLoadingMessage", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getElapsedLoadingMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionPartyLoaderContent {

        @NotNull
        private final TextWithAccessibility elapsedLoadingMessage;

        @NotNull
        private final TextWithAccessibility text;

        public OrionPartyLoaderContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "elapsedLoadingMessage");
            this.text = textWithAccessibility;
            this.elapsedLoadingMessage = textWithAccessibility2;
        }

        public static /* synthetic */ OrionPartyLoaderContent copy$default(OrionPartyLoaderContent orionPartyLoaderContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionPartyLoaderContent.text;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionPartyLoaderContent.elapsedLoadingMessage;
            }
            return orionPartyLoaderContent.copy(textWithAccessibility, textWithAccessibility2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getElapsedLoadingMessage() {
            return this.elapsedLoadingMessage;
        }

        @NotNull
        public final OrionPartyLoaderContent copy(@NotNull TextWithAccessibility text, @NotNull TextWithAccessibility elapsedLoadingMessage) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(elapsedLoadingMessage, "elapsedLoadingMessage");
            return new OrionPartyLoaderContent(text, elapsedLoadingMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionPartyLoaderContent)) {
                return false;
            }
            OrionPartyLoaderContent orionPartyLoaderContent = (OrionPartyLoaderContent) other;
            return Intrinsics.areEqual(this.text, orionPartyLoaderContent.text) && Intrinsics.areEqual(this.elapsedLoadingMessage, orionPartyLoaderContent.elapsedLoadingMessage);
        }

        @NotNull
        public final TextWithAccessibility getElapsedLoadingMessage() {
            return this.elapsedLoadingMessage;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.elapsedLoadingMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionPartyLoaderContent(text=" + this.text + ", elapsedLoadingMessage=" + this.elapsedLoadingMessage + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestV2IneligibleReason;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionSelectGuestV2IneligibleReason {

        @NotNull
        private final TextWithAccessibility description;

        public OrionSelectGuestV2IneligibleReason(@NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            this.description = textWithAccessibility;
        }

        public static /* synthetic */ OrionSelectGuestV2IneligibleReason copy$default(OrionSelectGuestV2IneligibleReason orionSelectGuestV2IneligibleReason, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionSelectGuestV2IneligibleReason.description;
            }
            return orionSelectGuestV2IneligibleReason.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final OrionSelectGuestV2IneligibleReason copy(@NotNull TextWithAccessibility description) {
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            return new OrionSelectGuestV2IneligibleReason(description);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrionSelectGuestV2IneligibleReason) && Intrinsics.areEqual(this.description, ((OrionSelectGuestV2IneligibleReason) other).description);
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        public int hashCode() {
            return this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionSelectGuestV2IneligibleReason(description=" + this.description + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2EmptyPartySection;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", MMEConstants.INAUTHENTICATE_MESSAGES, "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMessages", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionSelectGuestsV2EmptyPartySection {

        @NotNull
        private final List<TextWithAccessibility> messages;

        @NotNull
        private final TextWithAccessibility title;

        public OrionSelectGuestsV2EmptyPartySection(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<TextWithAccessibility> list) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(list, MMEConstants.INAUTHENTICATE_MESSAGES);
            this.title = textWithAccessibility;
            this.messages = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionSelectGuestsV2EmptyPartySection copy$default(OrionSelectGuestsV2EmptyPartySection orionSelectGuestsV2EmptyPartySection, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionSelectGuestsV2EmptyPartySection.title;
            }
            if ((i & 2) != 0) {
                list = orionSelectGuestsV2EmptyPartySection.messages;
            }
            return orionSelectGuestsV2EmptyPartySection.copy(textWithAccessibility, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final List<TextWithAccessibility> component2() {
            return this.messages;
        }

        @NotNull
        public final OrionSelectGuestsV2EmptyPartySection copy(@NotNull TextWithAccessibility title, @NotNull List<TextWithAccessibility> messages) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(messages, MMEConstants.INAUTHENTICATE_MESSAGES);
            return new OrionSelectGuestsV2EmptyPartySection(title, messages);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionSelectGuestsV2EmptyPartySection)) {
                return false;
            }
            OrionSelectGuestsV2EmptyPartySection orionSelectGuestsV2EmptyPartySection = (OrionSelectGuestsV2EmptyPartySection) other;
            return Intrinsics.areEqual(this.title, orionSelectGuestsV2EmptyPartySection.title) && Intrinsics.areEqual(this.messages, orionSelectGuestsV2EmptyPartySection.messages);
        }

        @NotNull
        public final List<TextWithAccessibility> getMessages() {
            return this.messages;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.messages.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionSelectGuestsV2EmptyPartySection(title=" + this.title + ", messages=" + this.messages + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2ErrorBannerContent;", "", "purchaseTransactionLimit", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "purchaseTransactionLimitWithItemsInBasket", "serviceError", "purchaseBasketLimit", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;)V", "getPurchaseTransactionLimit", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "getPurchaseTransactionLimitWithItemsInBasket", "getServiceError", "getPurchaseBasketLimit", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionSelectGuestsV2ErrorBannerContent {

        @NotNull
        private final OrionErrorBannerScreenContent purchaseBasketLimit;

        @NotNull
        private final OrionErrorBannerScreenContent purchaseTransactionLimit;

        @NotNull
        private final OrionErrorBannerScreenContent purchaseTransactionLimitWithItemsInBasket;

        @NotNull
        private final OrionErrorBannerScreenContent serviceError;

        public OrionSelectGuestsV2ErrorBannerContent(@NotNull OrionErrorBannerScreenContent orionErrorBannerScreenContent, @NotNull OrionErrorBannerScreenContent orionErrorBannerScreenContent2, @NotNull OrionErrorBannerScreenContent orionErrorBannerScreenContent3, @NotNull OrionErrorBannerScreenContent orionErrorBannerScreenContent4) {
            Intrinsics.checkNotNullParameter(orionErrorBannerScreenContent, "purchaseTransactionLimit");
            Intrinsics.checkNotNullParameter(orionErrorBannerScreenContent2, "purchaseTransactionLimitWithItemsInBasket");
            Intrinsics.checkNotNullParameter(orionErrorBannerScreenContent3, "serviceError");
            Intrinsics.checkNotNullParameter(orionErrorBannerScreenContent4, "purchaseBasketLimit");
            this.purchaseTransactionLimit = orionErrorBannerScreenContent;
            this.purchaseTransactionLimitWithItemsInBasket = orionErrorBannerScreenContent2;
            this.serviceError = orionErrorBannerScreenContent3;
            this.purchaseBasketLimit = orionErrorBannerScreenContent4;
        }

        public static /* synthetic */ OrionSelectGuestsV2ErrorBannerContent copy$default(OrionSelectGuestsV2ErrorBannerContent orionSelectGuestsV2ErrorBannerContent, OrionErrorBannerScreenContent orionErrorBannerScreenContent, OrionErrorBannerScreenContent orionErrorBannerScreenContent2, OrionErrorBannerScreenContent orionErrorBannerScreenContent3, OrionErrorBannerScreenContent orionErrorBannerScreenContent4, int i, Object obj) {
            if ((i & 1) != 0) {
                orionErrorBannerScreenContent = orionSelectGuestsV2ErrorBannerContent.purchaseTransactionLimit;
            }
            if ((i & 2) != 0) {
                orionErrorBannerScreenContent2 = orionSelectGuestsV2ErrorBannerContent.purchaseTransactionLimitWithItemsInBasket;
            }
            if ((i & 4) != 0) {
                orionErrorBannerScreenContent3 = orionSelectGuestsV2ErrorBannerContent.serviceError;
            }
            if ((i & 8) != 0) {
                orionErrorBannerScreenContent4 = orionSelectGuestsV2ErrorBannerContent.purchaseBasketLimit;
            }
            return orionSelectGuestsV2ErrorBannerContent.copy(orionErrorBannerScreenContent, orionErrorBannerScreenContent2, orionErrorBannerScreenContent3, orionErrorBannerScreenContent4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionErrorBannerScreenContent getPurchaseTransactionLimit() {
            return this.purchaseTransactionLimit;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionErrorBannerScreenContent getPurchaseTransactionLimitWithItemsInBasket() {
            return this.purchaseTransactionLimitWithItemsInBasket;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionErrorBannerScreenContent getServiceError() {
            return this.serviceError;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrionErrorBannerScreenContent getPurchaseBasketLimit() {
            return this.purchaseBasketLimit;
        }

        @NotNull
        public final OrionSelectGuestsV2ErrorBannerContent copy(@NotNull OrionErrorBannerScreenContent purchaseTransactionLimit, @NotNull OrionErrorBannerScreenContent purchaseTransactionLimitWithItemsInBasket, @NotNull OrionErrorBannerScreenContent serviceError, @NotNull OrionErrorBannerScreenContent purchaseBasketLimit) {
            Intrinsics.checkNotNullParameter(purchaseTransactionLimit, "purchaseTransactionLimit");
            Intrinsics.checkNotNullParameter(purchaseTransactionLimitWithItemsInBasket, "purchaseTransactionLimitWithItemsInBasket");
            Intrinsics.checkNotNullParameter(serviceError, "serviceError");
            Intrinsics.checkNotNullParameter(purchaseBasketLimit, "purchaseBasketLimit");
            return new OrionSelectGuestsV2ErrorBannerContent(purchaseTransactionLimit, purchaseTransactionLimitWithItemsInBasket, serviceError, purchaseBasketLimit);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionSelectGuestsV2ErrorBannerContent)) {
                return false;
            }
            OrionSelectGuestsV2ErrorBannerContent orionSelectGuestsV2ErrorBannerContent = (OrionSelectGuestsV2ErrorBannerContent) other;
            return Intrinsics.areEqual(this.purchaseTransactionLimit, orionSelectGuestsV2ErrorBannerContent.purchaseTransactionLimit) && Intrinsics.areEqual(this.purchaseTransactionLimitWithItemsInBasket, orionSelectGuestsV2ErrorBannerContent.purchaseTransactionLimitWithItemsInBasket) && Intrinsics.areEqual(this.serviceError, orionSelectGuestsV2ErrorBannerContent.serviceError) && Intrinsics.areEqual(this.purchaseBasketLimit, orionSelectGuestsV2ErrorBannerContent.purchaseBasketLimit);
        }

        @NotNull
        public final OrionErrorBannerScreenContent getPurchaseBasketLimit() {
            return this.purchaseBasketLimit;
        }

        @NotNull
        public final OrionErrorBannerScreenContent getPurchaseTransactionLimit() {
            return this.purchaseTransactionLimit;
        }

        @NotNull
        public final OrionErrorBannerScreenContent getPurchaseTransactionLimitWithItemsInBasket() {
            return this.purchaseTransactionLimitWithItemsInBasket;
        }

        @NotNull
        public final OrionErrorBannerScreenContent getServiceError() {
            return this.serviceError;
        }

        public int hashCode() {
            return (((((this.purchaseTransactionLimit.hashCode() * 31) + this.purchaseTransactionLimitWithItemsInBasket.hashCode()) * 31) + this.serviceError.hashCode()) * 31) + this.purchaseBasketLimit.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionSelectGuestsV2ErrorBannerContent(purchaseTransactionLimit=" + this.purchaseTransactionLimit + ", purchaseTransactionLimitWithItemsInBasket=" + this.purchaseTransactionLimitWithItemsInBasket + ", serviceError=" + this.serviceError + ", purchaseBasketLimit=" + this.purchaseBasketLimit + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent$OrionV2AdmissionType;", "", "message", "", "assetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getAssetId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionV2AdmissionType {

        @NotNull
        private final String assetId;

        @NotNull
        private final String message;

        public OrionV2AdmissionType(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "message");
            Intrinsics.checkNotNullParameter(str2, "assetId");
            this.message = str;
            this.assetId = str2;
        }

        public static /* synthetic */ OrionV2AdmissionType copy$default(OrionV2AdmissionType orionV2AdmissionType, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionV2AdmissionType.message;
            }
            if ((i & 2) != 0) {
                str2 = orionV2AdmissionType.assetId;
            }
            return orionV2AdmissionType.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @NotNull
        public final OrionV2AdmissionType copy(@NotNull String message, @NotNull String assetId) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(assetId, "assetId");
            return new OrionV2AdmissionType(message, assetId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionV2AdmissionType)) {
                return false;
            }
            OrionV2AdmissionType orionV2AdmissionType = (OrionV2AdmissionType) other;
            return Intrinsics.areEqual(this.message, orionV2AdmissionType.message) && Intrinsics.areEqual(this.assetId, orionV2AdmissionType.assetId);
        }

        @NotNull
        public final String getAssetId() {
            return this.assetId;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return (this.message.hashCode() * 31) + this.assetId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionV2AdmissionType(message=" + this.message + ", assetId=" + this.assetId + ")";
        }
    }

    public OrionGeniePlusV2PartySelectionScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull String str2, @NotNull String str3, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull Map<String, OrionSelectGuestV2IneligibleReason> map, @NotNull TextWithAccessibility textWithAccessibility8, @NotNull OrionPartyLoaderContent orionPartyLoaderContent, @NotNull OrionSelectGuestsV2EmptyPartySection orionSelectGuestsV2EmptyPartySection, @NotNull OrionSelectGuestsV2ErrorBannerContent orionSelectGuestsV2ErrorBannerContent, int i, @NotNull OrionExpiredDialogContent orionExpiredDialogContent, @NotNull String str4, @NotNull String str5, @NotNull Map<String, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> map2, @Nullable OrionGenieSelectGuestV2RawContent.OrionSelectLinkTicketCTA orionSelectLinkTicketCTA, @NotNull Map<String, OrionV2AdmissionType> map3) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "multipleParks");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "selectAllMessage");
        Intrinsics.checkNotNullParameter(str, "selectGuestAccessibility");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "emptySelectablePartyTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "selectedPartyTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "notSelectedPartyTitle");
        Intrinsics.checkNotNullParameter(str2, "guestAddedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(str3, "guestRemovedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "ineligibleGuestSectionTitle");
        Intrinsics.checkNotNullParameter(map, "ineligibleReasons");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "continueCTA");
        Intrinsics.checkNotNullParameter(orionPartyLoaderContent, "loader");
        Intrinsics.checkNotNullParameter(orionSelectGuestsV2EmptyPartySection, "emptyPartySection");
        Intrinsics.checkNotNullParameter(orionSelectGuestsV2ErrorBannerContent, "errorBanners");
        Intrinsics.checkNotNullParameter(orionExpiredDialogContent, "expired");
        Intrinsics.checkNotNullParameter(str4, "today");
        Intrinsics.checkNotNullParameter(str5, "tomorrow");
        Intrinsics.checkNotNullParameter(map2, "geniePlusProductOptions");
        Intrinsics.checkNotNullParameter(map3, "admissionTypes");
        this.screenTitle = textWithAccessibility;
        this.multipleParks = textWithAccessibility2;
        this.selectAllMessage = textWithAccessibility3;
        this.selectGuestAccessibility = str;
        this.emptySelectablePartyTitle = textWithAccessibility4;
        this.selectedPartyTitle = textWithAccessibility5;
        this.notSelectedPartyTitle = textWithAccessibility6;
        this.guestAddedAccessibilityAnnouncement = str2;
        this.guestRemovedAccessibilityAnnouncement = str3;
        this.ineligibleGuestSectionTitle = textWithAccessibility7;
        this.ineligibleReasons = map;
        this.continueCTA = textWithAccessibility8;
        this.loader = orionPartyLoaderContent;
        this.emptyPartySection = orionSelectGuestsV2EmptyPartySection;
        this.errorBanners = orionSelectGuestsV2ErrorBannerContent;
        this.basketLimit = i;
        this.expired = orionExpiredDialogContent;
        this.today = str4;
        this.tomorrow = str5;
        this.geniePlusProductOptions = map2;
        this.linkTicketCTAText = orionSelectLinkTicketCTA;
        this.admissionTypes = map3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGeniePlusV2PartySelectionScreenContent copy$default(OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, String str, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, String str2, String str3, TextWithAccessibility textWithAccessibility7, Map map, TextWithAccessibility textWithAccessibility8, OrionPartyLoaderContent orionPartyLoaderContent, OrionSelectGuestsV2EmptyPartySection orionSelectGuestsV2EmptyPartySection, OrionSelectGuestsV2ErrorBannerContent orionSelectGuestsV2ErrorBannerContent, int i, OrionExpiredDialogContent orionExpiredDialogContent, String str4, String str5, Map map2, OrionGenieSelectGuestV2RawContent.OrionSelectLinkTicketCTA orionSelectLinkTicketCTA, Map map3, int i2, Object obj) {
        Map map4;
        OrionGenieSelectGuestV2RawContent.OrionSelectLinkTicketCTA orionSelectLinkTicketCTA2;
        TextWithAccessibility textWithAccessibility9 = (i2 & 1) != 0 ? orionGeniePlusV2PartySelectionScreenContent.screenTitle : textWithAccessibility;
        TextWithAccessibility textWithAccessibility10 = (i2 & 2) != 0 ? orionGeniePlusV2PartySelectionScreenContent.multipleParks : textWithAccessibility2;
        TextWithAccessibility textWithAccessibility11 = (i2 & 4) != 0 ? orionGeniePlusV2PartySelectionScreenContent.selectAllMessage : textWithAccessibility3;
        String str6 = (i2 & 8) != 0 ? orionGeniePlusV2PartySelectionScreenContent.selectGuestAccessibility : str;
        TextWithAccessibility textWithAccessibility12 = (i2 & 16) != 0 ? orionGeniePlusV2PartySelectionScreenContent.emptySelectablePartyTitle : textWithAccessibility4;
        TextWithAccessibility textWithAccessibility13 = (i2 & 32) != 0 ? orionGeniePlusV2PartySelectionScreenContent.selectedPartyTitle : textWithAccessibility5;
        TextWithAccessibility textWithAccessibility14 = (i2 & 64) != 0 ? orionGeniePlusV2PartySelectionScreenContent.notSelectedPartyTitle : textWithAccessibility6;
        String str7 = (i2 & Gestures.TYPE_LONG_PRESS) != 0 ? orionGeniePlusV2PartySelectionScreenContent.guestAddedAccessibilityAnnouncement : str2;
        String str8 = (i2 & 256) != 0 ? orionGeniePlusV2PartySelectionScreenContent.guestRemovedAccessibilityAnnouncement : str3;
        TextWithAccessibility textWithAccessibility15 = (i2 & 512) != 0 ? orionGeniePlusV2PartySelectionScreenContent.ineligibleGuestSectionTitle : textWithAccessibility7;
        Map map5 = (i2 & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionGeniePlusV2PartySelectionScreenContent.ineligibleReasons : map;
        TextWithAccessibility textWithAccessibility16 = (i2 & 2048) != 0 ? orionGeniePlusV2PartySelectionScreenContent.continueCTA : textWithAccessibility8;
        OrionPartyLoaderContent orionPartyLoaderContent2 = (i2 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionGeniePlusV2PartySelectionScreenContent.loader : orionPartyLoaderContent;
        OrionSelectGuestsV2EmptyPartySection orionSelectGuestsV2EmptyPartySection2 = (i2 & 8192) != 0 ? orionGeniePlusV2PartySelectionScreenContent.emptyPartySection : orionSelectGuestsV2EmptyPartySection;
        TextWithAccessibility textWithAccessibility17 = textWithAccessibility9;
        OrionSelectGuestsV2ErrorBannerContent orionSelectGuestsV2ErrorBannerContent2 = (i2 & 16384) != 0 ? orionGeniePlusV2PartySelectionScreenContent.errorBanners : orionSelectGuestsV2ErrorBannerContent;
        int i3 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionGeniePlusV2PartySelectionScreenContent.basketLimit : i;
        OrionExpiredDialogContent orionExpiredDialogContent2 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? orionGeniePlusV2PartySelectionScreenContent.expired : orionExpiredDialogContent;
        String str9 = (i2 & 131072) != 0 ? orionGeniePlusV2PartySelectionScreenContent.today : str4;
        String str10 = (i2 & 262144) != 0 ? orionGeniePlusV2PartySelectionScreenContent.tomorrow : str5;
        Map map6 = (i2 & 524288) != 0 ? orionGeniePlusV2PartySelectionScreenContent.geniePlusProductOptions : map2;
        OrionGenieSelectGuestV2RawContent.OrionSelectLinkTicketCTA orionSelectLinkTicketCTA3 = (i2 & 1048576) != 0 ? orionGeniePlusV2PartySelectionScreenContent.linkTicketCTAText : orionSelectLinkTicketCTA;
        if ((i2 & 2097152) != 0) {
            orionSelectLinkTicketCTA2 = orionSelectLinkTicketCTA3;
            map4 = orionGeniePlusV2PartySelectionScreenContent.admissionTypes;
        } else {
            map4 = map3;
            orionSelectLinkTicketCTA2 = orionSelectLinkTicketCTA3;
        }
        return orionGeniePlusV2PartySelectionScreenContent.copy(textWithAccessibility17, textWithAccessibility10, textWithAccessibility11, str6, textWithAccessibility12, textWithAccessibility13, textWithAccessibility14, str7, str8, textWithAccessibility15, map5, textWithAccessibility16, orionPartyLoaderContent2, orionSelectGuestsV2EmptyPartySection2, orionSelectGuestsV2ErrorBannerContent2, i3, orionExpiredDialogContent2, str9, str10, map6, orionSelectLinkTicketCTA2, map4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @NotNull
    public final Map<String, OrionSelectGuestV2IneligibleReason> component11() {
        return this.ineligibleReasons;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TextWithAccessibility getContinueCTA() {
        return this.continueCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final OrionPartyLoaderContent getLoader() {
        return this.loader;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final OrionSelectGuestsV2EmptyPartySection getEmptyPartySection() {
        return this.emptyPartySection;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final OrionSelectGuestsV2ErrorBannerContent getErrorBanners() {
        return this.errorBanners;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getBasketLimit() {
        return this.basketLimit;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final OrionExpiredDialogContent getExpired() {
        return this.expired;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getToday() {
        return this.today;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getTomorrow() {
        return this.tomorrow;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getMultipleParks() {
        return this.multipleParks;
    }

    @NotNull
    public final Map<String, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> component20() {
        return this.geniePlusProductOptions;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final OrionGenieSelectGuestV2RawContent.OrionSelectLinkTicketCTA getLinkTicketCTAText() {
        return this.linkTicketCTAText;
    }

    @NotNull
    public final Map<String, OrionV2AdmissionType> component22() {
        return this.admissionTypes;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getEmptySelectablePartyTitle() {
        return this.emptySelectablePartyTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getNotSelectedPartyTitle() {
        return this.notSelectedPartyTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @NotNull
    public final OrionGeniePlusV2PartySelectionScreenContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility multipleParks, @NotNull TextWithAccessibility selectAllMessage, @NotNull String selectGuestAccessibility, @NotNull TextWithAccessibility emptySelectablePartyTitle, @NotNull TextWithAccessibility selectedPartyTitle, @NotNull TextWithAccessibility notSelectedPartyTitle, @NotNull String guestAddedAccessibilityAnnouncement, @NotNull String guestRemovedAccessibilityAnnouncement, @NotNull TextWithAccessibility ineligibleGuestSectionTitle, @NotNull Map<String, OrionSelectGuestV2IneligibleReason> ineligibleReasons, @NotNull TextWithAccessibility continueCTA, @NotNull OrionPartyLoaderContent loader, @NotNull OrionSelectGuestsV2EmptyPartySection emptyPartySection, @NotNull OrionSelectGuestsV2ErrorBannerContent errorBanners, int basketLimit, @NotNull OrionExpiredDialogContent expired, @NotNull String today, @NotNull String tomorrow, @NotNull Map<String, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> geniePlusProductOptions, @Nullable OrionGenieSelectGuestV2RawContent.OrionSelectLinkTicketCTA linkTicketCTAText, @NotNull Map<String, OrionV2AdmissionType> admissionTypes) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(multipleParks, "multipleParks");
        Intrinsics.checkNotNullParameter(selectAllMessage, "selectAllMessage");
        Intrinsics.checkNotNullParameter(selectGuestAccessibility, "selectGuestAccessibility");
        Intrinsics.checkNotNullParameter(emptySelectablePartyTitle, "emptySelectablePartyTitle");
        Intrinsics.checkNotNullParameter(selectedPartyTitle, "selectedPartyTitle");
        Intrinsics.checkNotNullParameter(notSelectedPartyTitle, "notSelectedPartyTitle");
        Intrinsics.checkNotNullParameter(guestAddedAccessibilityAnnouncement, "guestAddedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(guestRemovedAccessibilityAnnouncement, "guestRemovedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(ineligibleGuestSectionTitle, "ineligibleGuestSectionTitle");
        Intrinsics.checkNotNullParameter(ineligibleReasons, "ineligibleReasons");
        Intrinsics.checkNotNullParameter(continueCTA, "continueCTA");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(emptyPartySection, "emptyPartySection");
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        Intrinsics.checkNotNullParameter(expired, "expired");
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(tomorrow, "tomorrow");
        Intrinsics.checkNotNullParameter(geniePlusProductOptions, "geniePlusProductOptions");
        Intrinsics.checkNotNullParameter(admissionTypes, "admissionTypes");
        return new OrionGeniePlusV2PartySelectionScreenContent(screenTitle, multipleParks, selectAllMessage, selectGuestAccessibility, emptySelectablePartyTitle, selectedPartyTitle, notSelectedPartyTitle, guestAddedAccessibilityAnnouncement, guestRemovedAccessibilityAnnouncement, ineligibleGuestSectionTitle, ineligibleReasons, continueCTA, loader, emptyPartySection, errorBanners, basketLimit, expired, today, tomorrow, geniePlusProductOptions, linkTicketCTAText, admissionTypes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusV2PartySelectionScreenContent)) {
            return false;
        }
        OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent = (OrionGeniePlusV2PartySelectionScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionGeniePlusV2PartySelectionScreenContent.screenTitle) && Intrinsics.areEqual(this.multipleParks, orionGeniePlusV2PartySelectionScreenContent.multipleParks) && Intrinsics.areEqual(this.selectAllMessage, orionGeniePlusV2PartySelectionScreenContent.selectAllMessage) && Intrinsics.areEqual(this.selectGuestAccessibility, orionGeniePlusV2PartySelectionScreenContent.selectGuestAccessibility) && Intrinsics.areEqual(this.emptySelectablePartyTitle, orionGeniePlusV2PartySelectionScreenContent.emptySelectablePartyTitle) && Intrinsics.areEqual(this.selectedPartyTitle, orionGeniePlusV2PartySelectionScreenContent.selectedPartyTitle) && Intrinsics.areEqual(this.notSelectedPartyTitle, orionGeniePlusV2PartySelectionScreenContent.notSelectedPartyTitle) && Intrinsics.areEqual(this.guestAddedAccessibilityAnnouncement, orionGeniePlusV2PartySelectionScreenContent.guestAddedAccessibilityAnnouncement) && Intrinsics.areEqual(this.guestRemovedAccessibilityAnnouncement, orionGeniePlusV2PartySelectionScreenContent.guestRemovedAccessibilityAnnouncement) && Intrinsics.areEqual(this.ineligibleGuestSectionTitle, orionGeniePlusV2PartySelectionScreenContent.ineligibleGuestSectionTitle) && Intrinsics.areEqual(this.ineligibleReasons, orionGeniePlusV2PartySelectionScreenContent.ineligibleReasons) && Intrinsics.areEqual(this.continueCTA, orionGeniePlusV2PartySelectionScreenContent.continueCTA) && Intrinsics.areEqual(this.loader, orionGeniePlusV2PartySelectionScreenContent.loader) && Intrinsics.areEqual(this.emptyPartySection, orionGeniePlusV2PartySelectionScreenContent.emptyPartySection) && Intrinsics.areEqual(this.errorBanners, orionGeniePlusV2PartySelectionScreenContent.errorBanners) && this.basketLimit == orionGeniePlusV2PartySelectionScreenContent.basketLimit && Intrinsics.areEqual(this.expired, orionGeniePlusV2PartySelectionScreenContent.expired) && Intrinsics.areEqual(this.today, orionGeniePlusV2PartySelectionScreenContent.today) && Intrinsics.areEqual(this.tomorrow, orionGeniePlusV2PartySelectionScreenContent.tomorrow) && Intrinsics.areEqual(this.geniePlusProductOptions, orionGeniePlusV2PartySelectionScreenContent.geniePlusProductOptions) && Intrinsics.areEqual(this.linkTicketCTAText, orionGeniePlusV2PartySelectionScreenContent.linkTicketCTAText) && Intrinsics.areEqual(this.admissionTypes, orionGeniePlusV2PartySelectionScreenContent.admissionTypes);
    }

    @NotNull
    public final Map<String, OrionV2AdmissionType> getAdmissionTypes() {
        return this.admissionTypes;
    }

    @NotNull
    public final OrionErrorBannerScreenContent getBannerContentWithItemsInBasket(int itemsInBasket) {
        OrionErrorBannerScreenContent purchaseTransactionLimitWithItemsInBasket = this.errorBanners.getPurchaseTransactionLimitWithItemsInBasket();
        return OrionErrorBannerScreenContent.copy$default(purchaseTransactionLimitWithItemsInBasket, null, TextWithAccessibility.Companion.toAccessibilityText(StringsKt.replace$default(StringsKt.replace$default(purchaseTransactionLimitWithItemsInBasket.getMessage().getText(), SELECTED_COUNT_PLACEHOLDER, String.valueOf(itemsInBasket), false, 4, (Object) null), COUNT_PLACEHOLDER, String.valueOf(this.basketLimit), false, 4, (Object) null), StringsKt.replace$default(StringsKt.replace$default(purchaseTransactionLimitWithItemsInBasket.getMessage().getAccessibilityText(), SELECTED_COUNT_PLACEHOLDER, String.valueOf(itemsInBasket), false, 4, (Object) null), COUNT_PLACEHOLDER, String.valueOf(this.basketLimit), false, 4, (Object) null)), 1, null);
    }

    public final int getBasketLimit() {
        return this.basketLimit;
    }

    @NotNull
    public final TextWithAccessibility getContinueCTA() {
        return this.continueCTA;
    }

    @NotNull
    public final OrionSelectGuestsV2EmptyPartySection getEmptyPartySection() {
        return this.emptyPartySection;
    }

    @NotNull
    public final TextWithAccessibility getEmptySelectablePartyTitle() {
        return this.emptySelectablePartyTitle;
    }

    @NotNull
    public final OrionSelectGuestsV2ErrorBannerContent getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    public final OrionExpiredDialogContent getExpired() {
        return this.expired;
    }

    @NotNull
    public final Map<String, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> getGeniePlusProductOptions() {
        return this.geniePlusProductOptions;
    }

    @NotNull
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @NotNull
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @NotNull
    public final TextWithAccessibility getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @NotNull
    public final Map<String, OrionSelectGuestV2IneligibleReason> getIneligibleReasons() {
        return this.ineligibleReasons;
    }

    @Nullable
    public final OrionGenieSelectGuestV2RawContent.OrionSelectLinkTicketCTA getLinkTicketCTAText() {
        return this.linkTicketCTAText;
    }

    @NotNull
    public final OrionPartyLoaderContent getLoader() {
        return this.loader;
    }

    @NotNull
    public final TextWithAccessibility getMultipleParks() {
        return this.multipleParks;
    }

    @NotNull
    public final TextWithAccessibility getNotSelectedPartyTitle() {
        return this.notSelectedPartyTitle;
    }

    @NotNull
    public final OrionErrorBannerScreenContent getPurchaseBasketLimitBannerContent(int maxCartLimit) {
        OrionErrorBannerScreenContent purchaseBasketLimit = this.errorBanners.getPurchaseBasketLimit();
        return OrionErrorBannerScreenContent.copy$default(purchaseBasketLimit, null, TextWithAccessibility.Companion.toAccessibilityText(StringsKt.replace$default(StringsKt.replace$default(purchaseBasketLimit.getMessage().getText(), COUNT_PLACEHOLDER, String.valueOf(maxCartLimit), false, 4, (Object) null), SELECTED_COUNT_PLACEHOLDER, String.valueOf(maxCartLimit), false, 4, (Object) null), StringsKt.replace$default(StringsKt.replace$default(purchaseBasketLimit.getMessage().getAccessibilityText(), COUNT_PLACEHOLDER, String.valueOf(maxCartLimit), false, 4, (Object) null), SELECTED_COUNT_PLACEHOLDER, String.valueOf(maxCartLimit), false, 4, (Object) null)), 1, null);
    }

    @NotNull
    public final OrionErrorBannerScreenContent getPurchaseTransactionLimitBannerContent(int selectionLimit) {
        OrionErrorBannerScreenContent purchaseTransactionLimit = this.errorBanners.getPurchaseTransactionLimit();
        return OrionErrorBannerScreenContent.copy$default(purchaseTransactionLimit, null, TextWithAccessibility.Companion.toAccessibilityText(StringsKt.replace$default(purchaseTransactionLimit.getMessage().getText(), COUNT_PLACEHOLDER, String.valueOf(selectionLimit), false, 4, (Object) null), StringsKt.replace$default(purchaseTransactionLimit.getMessage().getAccessibilityText(), COUNT_PLACEHOLDER, String.valueOf(selectionLimit), false, 4, (Object) null)), 1, null);
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final TextWithAccessibility getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @NotNull
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @NotNull
    public final TextWithAccessibility getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @NotNull
    public final String getToday() {
        return this.today;
    }

    @NotNull
    public final String getTomorrow() {
        return this.tomorrow;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((this.screenTitle.hashCode() * 31) + this.multipleParks.hashCode()) * 31) + this.selectAllMessage.hashCode()) * 31) + this.selectGuestAccessibility.hashCode()) * 31) + this.emptySelectablePartyTitle.hashCode()) * 31) + this.selectedPartyTitle.hashCode()) * 31) + this.notSelectedPartyTitle.hashCode()) * 31) + this.guestAddedAccessibilityAnnouncement.hashCode()) * 31) + this.guestRemovedAccessibilityAnnouncement.hashCode()) * 31) + this.ineligibleGuestSectionTitle.hashCode()) * 31) + this.ineligibleReasons.hashCode()) * 31) + this.continueCTA.hashCode()) * 31) + this.loader.hashCode()) * 31) + this.emptyPartySection.hashCode()) * 31) + this.errorBanners.hashCode()) * 31) + Integer.hashCode(this.basketLimit)) * 31) + this.expired.hashCode()) * 31) + this.today.hashCode()) * 31) + this.tomorrow.hashCode()) * 31) + this.geniePlusProductOptions.hashCode()) * 31;
        OrionGenieSelectGuestV2RawContent.OrionSelectLinkTicketCTA orionSelectLinkTicketCTA = this.linkTicketCTAText;
        return ((iHashCode + (orionSelectLinkTicketCTA == null ? 0 : orionSelectLinkTicketCTA.hashCode())) * 31) + this.admissionTypes.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusV2PartySelectionScreenContent(screenTitle=" + this.screenTitle + ", multipleParks=" + this.multipleParks + ", selectAllMessage=" + this.selectAllMessage + ", selectGuestAccessibility=" + this.selectGuestAccessibility + ", emptySelectablePartyTitle=" + this.emptySelectablePartyTitle + ", selectedPartyTitle=" + this.selectedPartyTitle + ", notSelectedPartyTitle=" + this.notSelectedPartyTitle + ", guestAddedAccessibilityAnnouncement=" + this.guestAddedAccessibilityAnnouncement + ", guestRemovedAccessibilityAnnouncement=" + this.guestRemovedAccessibilityAnnouncement + ", ineligibleGuestSectionTitle=" + this.ineligibleGuestSectionTitle + ", ineligibleReasons=" + this.ineligibleReasons + ", continueCTA=" + this.continueCTA + ", loader=" + this.loader + ", emptyPartySection=" + this.emptyPartySection + ", errorBanners=" + this.errorBanners + ", basketLimit=" + this.basketLimit + ", expired=" + this.expired + ", today=" + this.today + ", tomorrow=" + this.tomorrow + ", geniePlusProductOptions=" + this.geniePlusProductOptions + ", linkTicketCTAText=" + this.linkTicketCTAText + ", admissionTypes=" + this.admissionTypes + ")";
    }
}
