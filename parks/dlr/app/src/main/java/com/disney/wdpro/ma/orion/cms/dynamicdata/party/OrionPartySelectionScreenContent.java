package com.disney.wdpro.ma.orion.cms.dynamicdata.party;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBanner;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bK\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0005rstuvB÷\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020 0\u001b\u0012\u0006\u0010!\u001a\u00020\u0012\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003¢\u0006\u0004\b&\u0010'J\b\u0010J\u001a\u00020\u0012H\u0016J\b\u0010K\u001a\u00020\u0012H\u0016J\b\u0010L\u001a\u00020\u0003H\u0016J\b\u0010M\u001a\u00020\u0003H\u0016J\b\u0010N\u001a\u00020\u0003H\u0016J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\fHÆ\u0003J\t\u0010X\u001a\u00020\u000eHÆ\u0003J\t\u0010Y\u001a\u00020\u000eHÆ\u0003J\t\u0010Z\u001a\u00020\u000eHÆ\u0003J\t\u0010[\u001a\u00020\u0012HÆ\u0003J\t\u0010\\\u001a\u00020\u0014HÆ\u0003J\t\u0010]\u001a\u00020\u0012HÆ\u0003J\t\u0010^\u001a\u00020\u0012HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0019HÆ\u0003J\u0015\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001c0\u001bHÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\u0015\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020 0\u001bHÆ\u0003J\t\u0010e\u001a\u00020\u0012HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J¯\u0002\u0010j\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001c0\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020 0\u001b2\b\b\u0002\u0010!\u001a\u00020\u00122\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u0003HÆ\u0001J\u0013\u0010k\u001a\u00020l2\b\u0010m\u001a\u0004\u0018\u00010nHÖ\u0003J\t\u0010o\u001a\u00020pHÖ\u0001J\t\u0010q\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\u0015\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b;\u00108R\u0011\u0010\u0016\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b<\u00108R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010)R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010)R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010)R\u001d\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020 0\u001b¢\u0006\b\n\u0000\u001a\u0004\bD\u0010AR\u0011\u0010!\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\bE\u00108R\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010)R\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010)R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010)R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010)¨\u0006w"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartyAccessibilityScreenContent;", "pageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loader", "selectAllCta", "selectedProductCallout", "selectedPartySectionTitle", "unselectedPartySectionTitle", "emptySelectedPartyTitle", "continueCta", "unableToDisplayMessage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "userUnderAgeMessage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$PartySelectionGate;", "wrongCountryMessage", "unableToRetrieveGuestsMessage", "selectGuestActionAccessibility", "", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$ErrorBanners;", "guestAddedAccessibilityAnnouncement", "guestRemovedAccessibilityAnnouncement", "addGuestCTA", "emptyPartySection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$OrionEmptyPartySection;", "admissionTypes", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$OrionAdmissionType;", "ineligibleGuestSectionTitle", "ineligibleGuestSectionDescription", "ineligibleReasons", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$OrionIneligibleReason;", "heightRequirementAccessibility", "genieProductText", "purchaseGenieCtaTitle", "needsGeniePlusDescription", "needsGeniePlusSectionTitle", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$PartySelectionGate;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$PartySelectionGate;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$PartySelectionGate;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$ErrorBanners;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$OrionEmptyPartySection;Ljava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getPageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoader", "getSelectAllCta", "getSelectedProductCallout", "getSelectedPartySectionTitle", "getUnselectedPartySectionTitle", "getEmptySelectedPartyTitle", "getContinueCta", "getUnableToDisplayMessage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getUserUnderAgeMessage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$PartySelectionGate;", "getWrongCountryMessage", "getUnableToRetrieveGuestsMessage", "getSelectGuestActionAccessibility", "()Ljava/lang/String;", "getErrorBanners", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$ErrorBanners;", "getGuestAddedAccessibilityAnnouncement", "getGuestRemovedAccessibilityAnnouncement", "getAddGuestCTA", "getEmptyPartySection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$OrionEmptyPartySection;", "getAdmissionTypes", "()Ljava/util/Map;", "getIneligibleGuestSectionTitle", "getIneligibleGuestSectionDescription", "getIneligibleReasons", "getHeightRequirementAccessibility", "getGenieProductText", "getPurchaseGenieCtaTitle", "getNeedsGeniePlusDescription", "getNeedsGeniePlusSectionTitle", "getGuestAddedAnnouncement", "getGuestRemovedAnnouncement", "getSelectPartyTitle", "getUnSelectedPartyTitle", "getNoGuestsSelectedTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "equals", "", "other", "", "hashCode", "", "toString", "PartySelectionGate", "ErrorBanners", "OrionEmptyPartySection", "OrionAdmissionType", "OrionIneligibleReason", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPartySelectionScreenContent implements OrionPartyAccessibilityScreenContent {

    @NotNull
    private final TextWithAccessibility addGuestCTA;

    @NotNull
    private final Map<String, OrionAdmissionType> admissionTypes;

    @NotNull
    private final TextWithAccessibility continueCta;

    @NotNull
    private final OrionEmptyPartySection emptyPartySection;

    @NotNull
    private final TextWithAccessibility emptySelectedPartyTitle;

    @NotNull
    private final ErrorBanners errorBanners;

    @NotNull
    private final TextWithAccessibility genieProductText;

    @NotNull
    private final String guestAddedAccessibilityAnnouncement;

    @NotNull
    private final String guestRemovedAccessibilityAnnouncement;

    @NotNull
    private final String heightRequirementAccessibility;

    @NotNull
    private final TextWithAccessibility ineligibleGuestSectionDescription;

    @NotNull
    private final TextWithAccessibility ineligibleGuestSectionTitle;

    @NotNull
    private final Map<String, OrionIneligibleReason> ineligibleReasons;

    @NotNull
    private final TextWithAccessibility loader;

    @NotNull
    private final TextWithAccessibility needsGeniePlusDescription;

    @NotNull
    private final TextWithAccessibility needsGeniePlusSectionTitle;

    @NotNull
    private final TextWithAccessibility pageTitle;

    @NotNull
    private final TextWithAccessibility purchaseGenieCtaTitle;

    @NotNull
    private final TextWithAccessibility selectAllCta;

    @NotNull
    private final String selectGuestActionAccessibility;

    @NotNull
    private final TextWithAccessibility selectedPartySectionTitle;

    @NotNull
    private final TextWithAccessibility selectedProductCallout;

    @NotNull
    private final OrionTextWithIcon unableToDisplayMessage;

    @NotNull
    private final PartySelectionGate unableToRetrieveGuestsMessage;

    @NotNull
    private final TextWithAccessibility unselectedPartySectionTitle;

    @NotNull
    private final PartySelectionGate userUnderAgeMessage;

    @NotNull
    private final PartySelectionGate wrongCountryMessage;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$ErrorBanners;", "", "maxPartySelectedMessage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;", "eligibilityFailure", "unableToDisplay", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;)V", "getMaxPartySelectedMessage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;", "getEligibilityFailure", "getUnableToDisplay", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorBanners {

        @NotNull
        private final OrionErrorBanner eligibilityFailure;

        @NotNull
        private final OrionErrorBanner maxPartySelectedMessage;

        @NotNull
        private final OrionErrorBanner unableToDisplay;

        public ErrorBanners(@NotNull OrionErrorBanner orionErrorBanner, @NotNull OrionErrorBanner orionErrorBanner2, @NotNull OrionErrorBanner orionErrorBanner3) {
            Intrinsics.checkNotNullParameter(orionErrorBanner, "maxPartySelectedMessage");
            Intrinsics.checkNotNullParameter(orionErrorBanner2, "eligibilityFailure");
            Intrinsics.checkNotNullParameter(orionErrorBanner3, "unableToDisplay");
            this.maxPartySelectedMessage = orionErrorBanner;
            this.eligibilityFailure = orionErrorBanner2;
            this.unableToDisplay = orionErrorBanner3;
        }

        public static /* synthetic */ ErrorBanners copy$default(ErrorBanners errorBanners, OrionErrorBanner orionErrorBanner, OrionErrorBanner orionErrorBanner2, OrionErrorBanner orionErrorBanner3, int i, Object obj) {
            if ((i & 1) != 0) {
                orionErrorBanner = errorBanners.maxPartySelectedMessage;
            }
            if ((i & 2) != 0) {
                orionErrorBanner2 = errorBanners.eligibilityFailure;
            }
            if ((i & 4) != 0) {
                orionErrorBanner3 = errorBanners.unableToDisplay;
            }
            return errorBanners.copy(orionErrorBanner, orionErrorBanner2, orionErrorBanner3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionErrorBanner getMaxPartySelectedMessage() {
            return this.maxPartySelectedMessage;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionErrorBanner getEligibilityFailure() {
            return this.eligibilityFailure;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionErrorBanner getUnableToDisplay() {
            return this.unableToDisplay;
        }

        @NotNull
        public final ErrorBanners copy(@NotNull OrionErrorBanner maxPartySelectedMessage, @NotNull OrionErrorBanner eligibilityFailure, @NotNull OrionErrorBanner unableToDisplay) {
            Intrinsics.checkNotNullParameter(maxPartySelectedMessage, "maxPartySelectedMessage");
            Intrinsics.checkNotNullParameter(eligibilityFailure, "eligibilityFailure");
            Intrinsics.checkNotNullParameter(unableToDisplay, "unableToDisplay");
            return new ErrorBanners(maxPartySelectedMessage, eligibilityFailure, unableToDisplay);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorBanners)) {
                return false;
            }
            ErrorBanners errorBanners = (ErrorBanners) other;
            return Intrinsics.areEqual(this.maxPartySelectedMessage, errorBanners.maxPartySelectedMessage) && Intrinsics.areEqual(this.eligibilityFailure, errorBanners.eligibilityFailure) && Intrinsics.areEqual(this.unableToDisplay, errorBanners.unableToDisplay);
        }

        @NotNull
        public final OrionErrorBanner getEligibilityFailure() {
            return this.eligibilityFailure;
        }

        @NotNull
        public final OrionErrorBanner getMaxPartySelectedMessage() {
            return this.maxPartySelectedMessage;
        }

        @NotNull
        public final OrionErrorBanner getUnableToDisplay() {
            return this.unableToDisplay;
        }

        public int hashCode() {
            return (((this.maxPartySelectedMessage.hashCode() * 31) + this.eligibilityFailure.hashCode()) * 31) + this.unableToDisplay.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorBanners(maxPartySelectedMessage=" + this.maxPartySelectedMessage + ", eligibilityFailure=" + this.eligibilityFailure + ", unableToDisplay=" + this.unableToDisplay + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$OrionAdmissionType;", "", "message", "", "assetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getAssetId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionAdmissionType {

        @NotNull
        private final String assetId;

        @NotNull
        private final String message;

        public OrionAdmissionType(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "message");
            Intrinsics.checkNotNullParameter(str2, "assetId");
            this.message = str;
            this.assetId = str2;
        }

        public static /* synthetic */ OrionAdmissionType copy$default(OrionAdmissionType orionAdmissionType, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionAdmissionType.message;
            }
            if ((i & 2) != 0) {
                str2 = orionAdmissionType.assetId;
            }
            return orionAdmissionType.copy(str, str2);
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
        public final OrionAdmissionType copy(@NotNull String message, @NotNull String assetId) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(assetId, "assetId");
            return new OrionAdmissionType(message, assetId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionAdmissionType)) {
                return false;
            }
            OrionAdmissionType orionAdmissionType = (OrionAdmissionType) other;
            return Intrinsics.areEqual(this.message, orionAdmissionType.message) && Intrinsics.areEqual(this.assetId, orionAdmissionType.assetId);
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
            return "OrionAdmissionType(message=" + this.message + ", assetId=" + this.assetId + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$OrionEmptyPartySection;", "", "body", "", "", "title", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getBody", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionEmptyPartySection {

        @NotNull
        private final List<String> body;

        @NotNull
        private final String title;

        public OrionEmptyPartySection(@NotNull List<String> list, @NotNull String str) {
            Intrinsics.checkNotNullParameter(list, "body");
            Intrinsics.checkNotNullParameter(str, "title");
            this.body = list;
            this.title = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionEmptyPartySection copy$default(OrionEmptyPartySection orionEmptyPartySection, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = orionEmptyPartySection.body;
            }
            if ((i & 2) != 0) {
                str = orionEmptyPartySection.title;
            }
            return orionEmptyPartySection.copy(list, str);
        }

        @NotNull
        public final List<String> component1() {
            return this.body;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final OrionEmptyPartySection copy(@NotNull List<String> body, @NotNull String title) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(title, "title");
            return new OrionEmptyPartySection(body, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionEmptyPartySection)) {
                return false;
            }
            OrionEmptyPartySection orionEmptyPartySection = (OrionEmptyPartySection) other;
            return Intrinsics.areEqual(this.body, orionEmptyPartySection.body) && Intrinsics.areEqual(this.title, orionEmptyPartySection.title);
        }

        @NotNull
        public final List<String> getBody() {
            return this.body;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.body.hashCode() * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionEmptyPartySection(body=" + this.body + ", title=" + this.title + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$OrionIneligibleReason;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionIneligibleReason {

        @NotNull
        private final TextWithAccessibility description;

        public OrionIneligibleReason(@NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            this.description = textWithAccessibility;
        }

        public static /* synthetic */ OrionIneligibleReason copy$default(OrionIneligibleReason orionIneligibleReason, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionIneligibleReason.description;
            }
            return orionIneligibleReason.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final OrionIneligibleReason copy(@NotNull TextWithAccessibility description) {
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            return new OrionIneligibleReason(description);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrionIneligibleReason) && Intrinsics.areEqual(this.description, ((OrionIneligibleReason) other).description);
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
            return "OrionIneligibleReason(description=" + this.description + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent$PartySelectionGate;", "", "pageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "informationMessage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;)V", "getPageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getInformationMessage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PartySelectionGate {

        @NotNull
        private final OrionTextWithIcon informationMessage;

        @NotNull
        private final TextWithAccessibility pageTitle;

        public PartySelectionGate(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionTextWithIcon orionTextWithIcon) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "pageTitle");
            Intrinsics.checkNotNullParameter(orionTextWithIcon, "informationMessage");
            this.pageTitle = textWithAccessibility;
            this.informationMessage = orionTextWithIcon;
        }

        public static /* synthetic */ PartySelectionGate copy$default(PartySelectionGate partySelectionGate, TextWithAccessibility textWithAccessibility, OrionTextWithIcon orionTextWithIcon, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = partySelectionGate.pageTitle;
            }
            if ((i & 2) != 0) {
                orionTextWithIcon = partySelectionGate.informationMessage;
            }
            return partySelectionGate.copy(textWithAccessibility, orionTextWithIcon);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getPageTitle() {
            return this.pageTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionTextWithIcon getInformationMessage() {
            return this.informationMessage;
        }

        @NotNull
        public final PartySelectionGate copy(@NotNull TextWithAccessibility pageTitle, @NotNull OrionTextWithIcon informationMessage) {
            Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
            Intrinsics.checkNotNullParameter(informationMessage, "informationMessage");
            return new PartySelectionGate(pageTitle, informationMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartySelectionGate)) {
                return false;
            }
            PartySelectionGate partySelectionGate = (PartySelectionGate) other;
            return Intrinsics.areEqual(this.pageTitle, partySelectionGate.pageTitle) && Intrinsics.areEqual(this.informationMessage, partySelectionGate.informationMessage);
        }

        @NotNull
        public final OrionTextWithIcon getInformationMessage() {
            return this.informationMessage;
        }

        @NotNull
        public final TextWithAccessibility getPageTitle() {
            return this.pageTitle;
        }

        public int hashCode() {
            return (this.pageTitle.hashCode() * 31) + this.informationMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "PartySelectionGate(pageTitle=" + this.pageTitle + ", informationMessage=" + this.informationMessage + ")";
        }
    }

    public OrionPartySelectionScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull TextWithAccessibility textWithAccessibility8, @NotNull OrionTextWithIcon orionTextWithIcon, @NotNull PartySelectionGate partySelectionGate, @NotNull PartySelectionGate partySelectionGate2, @NotNull PartySelectionGate partySelectionGate3, @NotNull String str, @NotNull ErrorBanners errorBanners, @NotNull String str2, @NotNull String str3, @NotNull TextWithAccessibility textWithAccessibility9, @NotNull OrionEmptyPartySection orionEmptyPartySection, @NotNull Map<String, OrionAdmissionType> map, @NotNull TextWithAccessibility textWithAccessibility10, @NotNull TextWithAccessibility textWithAccessibility11, @NotNull Map<String, OrionIneligibleReason> map2, @NotNull String str4, @NotNull TextWithAccessibility textWithAccessibility12, @NotNull TextWithAccessibility textWithAccessibility13, @NotNull TextWithAccessibility textWithAccessibility14, @NotNull TextWithAccessibility textWithAccessibility15) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "pageTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "loader");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "selectAllCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "selectedProductCallout");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "selectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "unselectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "emptySelectedPartyTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "continueCta");
        Intrinsics.checkNotNullParameter(orionTextWithIcon, "unableToDisplayMessage");
        Intrinsics.checkNotNullParameter(partySelectionGate, "userUnderAgeMessage");
        Intrinsics.checkNotNullParameter(partySelectionGate2, "wrongCountryMessage");
        Intrinsics.checkNotNullParameter(partySelectionGate3, "unableToRetrieveGuestsMessage");
        Intrinsics.checkNotNullParameter(str, "selectGuestActionAccessibility");
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        Intrinsics.checkNotNullParameter(str2, "guestAddedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(str3, "guestRemovedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(textWithAccessibility9, "addGuestCTA");
        Intrinsics.checkNotNullParameter(orionEmptyPartySection, "emptyPartySection");
        Intrinsics.checkNotNullParameter(map, "admissionTypes");
        Intrinsics.checkNotNullParameter(textWithAccessibility10, "ineligibleGuestSectionTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility11, "ineligibleGuestSectionDescription");
        Intrinsics.checkNotNullParameter(map2, "ineligibleReasons");
        Intrinsics.checkNotNullParameter(str4, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(textWithAccessibility12, "genieProductText");
        Intrinsics.checkNotNullParameter(textWithAccessibility13, "purchaseGenieCtaTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility14, "needsGeniePlusDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility15, "needsGeniePlusSectionTitle");
        this.pageTitle = textWithAccessibility;
        this.loader = textWithAccessibility2;
        this.selectAllCta = textWithAccessibility3;
        this.selectedProductCallout = textWithAccessibility4;
        this.selectedPartySectionTitle = textWithAccessibility5;
        this.unselectedPartySectionTitle = textWithAccessibility6;
        this.emptySelectedPartyTitle = textWithAccessibility7;
        this.continueCta = textWithAccessibility8;
        this.unableToDisplayMessage = orionTextWithIcon;
        this.userUnderAgeMessage = partySelectionGate;
        this.wrongCountryMessage = partySelectionGate2;
        this.unableToRetrieveGuestsMessage = partySelectionGate3;
        this.selectGuestActionAccessibility = str;
        this.errorBanners = errorBanners;
        this.guestAddedAccessibilityAnnouncement = str2;
        this.guestRemovedAccessibilityAnnouncement = str3;
        this.addGuestCTA = textWithAccessibility9;
        this.emptyPartySection = orionEmptyPartySection;
        this.admissionTypes = map;
        this.ineligibleGuestSectionTitle = textWithAccessibility10;
        this.ineligibleGuestSectionDescription = textWithAccessibility11;
        this.ineligibleReasons = map2;
        this.heightRequirementAccessibility = str4;
        this.genieProductText = textWithAccessibility12;
        this.purchaseGenieCtaTitle = textWithAccessibility13;
        this.needsGeniePlusDescription = textWithAccessibility14;
        this.needsGeniePlusSectionTitle = textWithAccessibility15;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPartySelectionScreenContent copy$default(OrionPartySelectionScreenContent orionPartySelectionScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, OrionTextWithIcon orionTextWithIcon, PartySelectionGate partySelectionGate, PartySelectionGate partySelectionGate2, PartySelectionGate partySelectionGate3, String str, ErrorBanners errorBanners, String str2, String str3, TextWithAccessibility textWithAccessibility9, OrionEmptyPartySection orionEmptyPartySection, Map map, TextWithAccessibility textWithAccessibility10, TextWithAccessibility textWithAccessibility11, Map map2, String str4, TextWithAccessibility textWithAccessibility12, TextWithAccessibility textWithAccessibility13, TextWithAccessibility textWithAccessibility14, TextWithAccessibility textWithAccessibility15, int i, Object obj) {
        TextWithAccessibility textWithAccessibility16;
        TextWithAccessibility textWithAccessibility17;
        TextWithAccessibility textWithAccessibility18 = (i & 1) != 0 ? orionPartySelectionScreenContent.pageTitle : textWithAccessibility;
        TextWithAccessibility textWithAccessibility19 = (i & 2) != 0 ? orionPartySelectionScreenContent.loader : textWithAccessibility2;
        TextWithAccessibility textWithAccessibility20 = (i & 4) != 0 ? orionPartySelectionScreenContent.selectAllCta : textWithAccessibility3;
        TextWithAccessibility textWithAccessibility21 = (i & 8) != 0 ? orionPartySelectionScreenContent.selectedProductCallout : textWithAccessibility4;
        TextWithAccessibility textWithAccessibility22 = (i & 16) != 0 ? orionPartySelectionScreenContent.selectedPartySectionTitle : textWithAccessibility5;
        TextWithAccessibility textWithAccessibility23 = (i & 32) != 0 ? orionPartySelectionScreenContent.unselectedPartySectionTitle : textWithAccessibility6;
        TextWithAccessibility textWithAccessibility24 = (i & 64) != 0 ? orionPartySelectionScreenContent.emptySelectedPartyTitle : textWithAccessibility7;
        TextWithAccessibility textWithAccessibility25 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? orionPartySelectionScreenContent.continueCta : textWithAccessibility8;
        OrionTextWithIcon orionTextWithIcon2 = (i & 256) != 0 ? orionPartySelectionScreenContent.unableToDisplayMessage : orionTextWithIcon;
        PartySelectionGate partySelectionGate4 = (i & 512) != 0 ? orionPartySelectionScreenContent.userUnderAgeMessage : partySelectionGate;
        PartySelectionGate partySelectionGate5 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionPartySelectionScreenContent.wrongCountryMessage : partySelectionGate2;
        PartySelectionGate partySelectionGate6 = (i & 2048) != 0 ? orionPartySelectionScreenContent.unableToRetrieveGuestsMessage : partySelectionGate3;
        String str5 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionPartySelectionScreenContent.selectGuestActionAccessibility : str;
        ErrorBanners errorBanners2 = (i & 8192) != 0 ? orionPartySelectionScreenContent.errorBanners : errorBanners;
        TextWithAccessibility textWithAccessibility26 = textWithAccessibility18;
        String str6 = (i & 16384) != 0 ? orionPartySelectionScreenContent.guestAddedAccessibilityAnnouncement : str2;
        String str7 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionPartySelectionScreenContent.guestRemovedAccessibilityAnnouncement : str3;
        TextWithAccessibility textWithAccessibility27 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? orionPartySelectionScreenContent.addGuestCTA : textWithAccessibility9;
        OrionEmptyPartySection orionEmptyPartySection2 = (i & 131072) != 0 ? orionPartySelectionScreenContent.emptyPartySection : orionEmptyPartySection;
        Map map3 = (i & 262144) != 0 ? orionPartySelectionScreenContent.admissionTypes : map;
        TextWithAccessibility textWithAccessibility28 = (i & 524288) != 0 ? orionPartySelectionScreenContent.ineligibleGuestSectionTitle : textWithAccessibility10;
        TextWithAccessibility textWithAccessibility29 = (i & 1048576) != 0 ? orionPartySelectionScreenContent.ineligibleGuestSectionDescription : textWithAccessibility11;
        Map map4 = (i & 2097152) != 0 ? orionPartySelectionScreenContent.ineligibleReasons : map2;
        String str8 = (i & 4194304) != 0 ? orionPartySelectionScreenContent.heightRequirementAccessibility : str4;
        TextWithAccessibility textWithAccessibility30 = (i & 8388608) != 0 ? orionPartySelectionScreenContent.genieProductText : textWithAccessibility12;
        TextWithAccessibility textWithAccessibility31 = (i & 16777216) != 0 ? orionPartySelectionScreenContent.purchaseGenieCtaTitle : textWithAccessibility13;
        TextWithAccessibility textWithAccessibility32 = (i & 33554432) != 0 ? orionPartySelectionScreenContent.needsGeniePlusDescription : textWithAccessibility14;
        if ((i & 67108864) != 0) {
            textWithAccessibility17 = textWithAccessibility32;
            textWithAccessibility16 = orionPartySelectionScreenContent.needsGeniePlusSectionTitle;
        } else {
            textWithAccessibility16 = textWithAccessibility15;
            textWithAccessibility17 = textWithAccessibility32;
        }
        return orionPartySelectionScreenContent.copy(textWithAccessibility26, textWithAccessibility19, textWithAccessibility20, textWithAccessibility21, textWithAccessibility22, textWithAccessibility23, textWithAccessibility24, textWithAccessibility25, orionTextWithIcon2, partySelectionGate4, partySelectionGate5, partySelectionGate6, str5, errorBanners2, str6, str7, textWithAccessibility27, orionEmptyPartySection2, map3, textWithAccessibility28, textWithAccessibility29, map4, str8, textWithAccessibility30, textWithAccessibility31, textWithAccessibility17, textWithAccessibility16);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PartySelectionGate getUserUnderAgeMessage() {
        return this.userUnderAgeMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final PartySelectionGate getWrongCountryMessage() {
        return this.wrongCountryMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PartySelectionGate getUnableToRetrieveGuestsMessage() {
        return this.unableToRetrieveGuestsMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSelectGuestActionAccessibility() {
        return this.selectGuestActionAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final TextWithAccessibility getAddGuestCTA() {
        return this.addGuestCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final OrionEmptyPartySection getEmptyPartySection() {
        return this.emptyPartySection;
    }

    @NotNull
    public final Map<String, OrionAdmissionType> component19() {
        return this.admissionTypes;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getLoader() {
        return this.loader;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final TextWithAccessibility getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final TextWithAccessibility getIneligibleGuestSectionDescription() {
        return this.ineligibleGuestSectionDescription;
    }

    @NotNull
    public final Map<String, OrionIneligibleReason> component22() {
        return this.ineligibleReasons;
    }

    @NotNull
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final TextWithAccessibility getGenieProductText() {
        return this.genieProductText;
    }

    @NotNull
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final TextWithAccessibility getPurchaseGenieCtaTitle() {
        return this.purchaseGenieCtaTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final TextWithAccessibility getNeedsGeniePlusDescription() {
        return this.needsGeniePlusDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final TextWithAccessibility getNeedsGeniePlusSectionTitle() {
        return this.needsGeniePlusSectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getSelectAllCta() {
        return this.selectAllCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getSelectedProductCallout() {
        return this.selectedProductCallout;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getSelectedPartySectionTitle() {
        return this.selectedPartySectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getUnselectedPartySectionTitle() {
        return this.unselectedPartySectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getEmptySelectedPartyTitle() {
        return this.emptySelectedPartyTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextWithAccessibility getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OrionTextWithIcon getUnableToDisplayMessage() {
        return this.unableToDisplayMessage;
    }

    @NotNull
    public final OrionPartySelectionScreenContent copy(@NotNull TextWithAccessibility pageTitle, @NotNull TextWithAccessibility loader, @NotNull TextWithAccessibility selectAllCta, @NotNull TextWithAccessibility selectedProductCallout, @NotNull TextWithAccessibility selectedPartySectionTitle, @NotNull TextWithAccessibility unselectedPartySectionTitle, @NotNull TextWithAccessibility emptySelectedPartyTitle, @NotNull TextWithAccessibility continueCta, @NotNull OrionTextWithIcon unableToDisplayMessage, @NotNull PartySelectionGate userUnderAgeMessage, @NotNull PartySelectionGate wrongCountryMessage, @NotNull PartySelectionGate unableToRetrieveGuestsMessage, @NotNull String selectGuestActionAccessibility, @NotNull ErrorBanners errorBanners, @NotNull String guestAddedAccessibilityAnnouncement, @NotNull String guestRemovedAccessibilityAnnouncement, @NotNull TextWithAccessibility addGuestCTA, @NotNull OrionEmptyPartySection emptyPartySection, @NotNull Map<String, OrionAdmissionType> admissionTypes, @NotNull TextWithAccessibility ineligibleGuestSectionTitle, @NotNull TextWithAccessibility ineligibleGuestSectionDescription, @NotNull Map<String, OrionIneligibleReason> ineligibleReasons, @NotNull String heightRequirementAccessibility, @NotNull TextWithAccessibility genieProductText, @NotNull TextWithAccessibility purchaseGenieCtaTitle, @NotNull TextWithAccessibility needsGeniePlusDescription, @NotNull TextWithAccessibility needsGeniePlusSectionTitle) {
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(selectAllCta, "selectAllCta");
        Intrinsics.checkNotNullParameter(selectedProductCallout, "selectedProductCallout");
        Intrinsics.checkNotNullParameter(selectedPartySectionTitle, "selectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(unselectedPartySectionTitle, "unselectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(emptySelectedPartyTitle, "emptySelectedPartyTitle");
        Intrinsics.checkNotNullParameter(continueCta, "continueCta");
        Intrinsics.checkNotNullParameter(unableToDisplayMessage, "unableToDisplayMessage");
        Intrinsics.checkNotNullParameter(userUnderAgeMessage, "userUnderAgeMessage");
        Intrinsics.checkNotNullParameter(wrongCountryMessage, "wrongCountryMessage");
        Intrinsics.checkNotNullParameter(unableToRetrieveGuestsMessage, "unableToRetrieveGuestsMessage");
        Intrinsics.checkNotNullParameter(selectGuestActionAccessibility, "selectGuestActionAccessibility");
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        Intrinsics.checkNotNullParameter(guestAddedAccessibilityAnnouncement, "guestAddedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(guestRemovedAccessibilityAnnouncement, "guestRemovedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(addGuestCTA, "addGuestCTA");
        Intrinsics.checkNotNullParameter(emptyPartySection, "emptyPartySection");
        Intrinsics.checkNotNullParameter(admissionTypes, "admissionTypes");
        Intrinsics.checkNotNullParameter(ineligibleGuestSectionTitle, "ineligibleGuestSectionTitle");
        Intrinsics.checkNotNullParameter(ineligibleGuestSectionDescription, "ineligibleGuestSectionDescription");
        Intrinsics.checkNotNullParameter(ineligibleReasons, "ineligibleReasons");
        Intrinsics.checkNotNullParameter(heightRequirementAccessibility, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(genieProductText, "genieProductText");
        Intrinsics.checkNotNullParameter(purchaseGenieCtaTitle, "purchaseGenieCtaTitle");
        Intrinsics.checkNotNullParameter(needsGeniePlusDescription, "needsGeniePlusDescription");
        Intrinsics.checkNotNullParameter(needsGeniePlusSectionTitle, "needsGeniePlusSectionTitle");
        return new OrionPartySelectionScreenContent(pageTitle, loader, selectAllCta, selectedProductCallout, selectedPartySectionTitle, unselectedPartySectionTitle, emptySelectedPartyTitle, continueCta, unableToDisplayMessage, userUnderAgeMessage, wrongCountryMessage, unableToRetrieveGuestsMessage, selectGuestActionAccessibility, errorBanners, guestAddedAccessibilityAnnouncement, guestRemovedAccessibilityAnnouncement, addGuestCTA, emptyPartySection, admissionTypes, ineligibleGuestSectionTitle, ineligibleGuestSectionDescription, ineligibleReasons, heightRequirementAccessibility, genieProductText, purchaseGenieCtaTitle, needsGeniePlusDescription, needsGeniePlusSectionTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPartySelectionScreenContent)) {
            return false;
        }
        OrionPartySelectionScreenContent orionPartySelectionScreenContent = (OrionPartySelectionScreenContent) other;
        return Intrinsics.areEqual(this.pageTitle, orionPartySelectionScreenContent.pageTitle) && Intrinsics.areEqual(this.loader, orionPartySelectionScreenContent.loader) && Intrinsics.areEqual(this.selectAllCta, orionPartySelectionScreenContent.selectAllCta) && Intrinsics.areEqual(this.selectedProductCallout, orionPartySelectionScreenContent.selectedProductCallout) && Intrinsics.areEqual(this.selectedPartySectionTitle, orionPartySelectionScreenContent.selectedPartySectionTitle) && Intrinsics.areEqual(this.unselectedPartySectionTitle, orionPartySelectionScreenContent.unselectedPartySectionTitle) && Intrinsics.areEqual(this.emptySelectedPartyTitle, orionPartySelectionScreenContent.emptySelectedPartyTitle) && Intrinsics.areEqual(this.continueCta, orionPartySelectionScreenContent.continueCta) && Intrinsics.areEqual(this.unableToDisplayMessage, orionPartySelectionScreenContent.unableToDisplayMessage) && Intrinsics.areEqual(this.userUnderAgeMessage, orionPartySelectionScreenContent.userUnderAgeMessage) && Intrinsics.areEqual(this.wrongCountryMessage, orionPartySelectionScreenContent.wrongCountryMessage) && Intrinsics.areEqual(this.unableToRetrieveGuestsMessage, orionPartySelectionScreenContent.unableToRetrieveGuestsMessage) && Intrinsics.areEqual(this.selectGuestActionAccessibility, orionPartySelectionScreenContent.selectGuestActionAccessibility) && Intrinsics.areEqual(this.errorBanners, orionPartySelectionScreenContent.errorBanners) && Intrinsics.areEqual(this.guestAddedAccessibilityAnnouncement, orionPartySelectionScreenContent.guestAddedAccessibilityAnnouncement) && Intrinsics.areEqual(this.guestRemovedAccessibilityAnnouncement, orionPartySelectionScreenContent.guestRemovedAccessibilityAnnouncement) && Intrinsics.areEqual(this.addGuestCTA, orionPartySelectionScreenContent.addGuestCTA) && Intrinsics.areEqual(this.emptyPartySection, orionPartySelectionScreenContent.emptyPartySection) && Intrinsics.areEqual(this.admissionTypes, orionPartySelectionScreenContent.admissionTypes) && Intrinsics.areEqual(this.ineligibleGuestSectionTitle, orionPartySelectionScreenContent.ineligibleGuestSectionTitle) && Intrinsics.areEqual(this.ineligibleGuestSectionDescription, orionPartySelectionScreenContent.ineligibleGuestSectionDescription) && Intrinsics.areEqual(this.ineligibleReasons, orionPartySelectionScreenContent.ineligibleReasons) && Intrinsics.areEqual(this.heightRequirementAccessibility, orionPartySelectionScreenContent.heightRequirementAccessibility) && Intrinsics.areEqual(this.genieProductText, orionPartySelectionScreenContent.genieProductText) && Intrinsics.areEqual(this.purchaseGenieCtaTitle, orionPartySelectionScreenContent.purchaseGenieCtaTitle) && Intrinsics.areEqual(this.needsGeniePlusDescription, orionPartySelectionScreenContent.needsGeniePlusDescription) && Intrinsics.areEqual(this.needsGeniePlusSectionTitle, orionPartySelectionScreenContent.needsGeniePlusSectionTitle);
    }

    @NotNull
    public final TextWithAccessibility getAddGuestCTA() {
        return this.addGuestCTA;
    }

    @NotNull
    public final Map<String, OrionAdmissionType> getAdmissionTypes() {
        return this.admissionTypes;
    }

    @NotNull
    public final TextWithAccessibility getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    public final OrionEmptyPartySection getEmptyPartySection() {
        return this.emptyPartySection;
    }

    @NotNull
    public final TextWithAccessibility getEmptySelectedPartyTitle() {
        return this.emptySelectedPartyTitle;
    }

    @NotNull
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    public final TextWithAccessibility getGenieProductText() {
        return this.genieProductText;
    }

    @NotNull
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent
    @NotNull
    public String getGuestAddedAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @NotNull
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent
    @NotNull
    public String getGuestRemovedAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @NotNull
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @NotNull
    public final TextWithAccessibility getIneligibleGuestSectionDescription() {
        return this.ineligibleGuestSectionDescription;
    }

    @NotNull
    public final TextWithAccessibility getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @NotNull
    public final Map<String, OrionIneligibleReason> getIneligibleReasons() {
        return this.ineligibleReasons;
    }

    @NotNull
    public final TextWithAccessibility getLoader() {
        return this.loader;
    }

    @NotNull
    public final TextWithAccessibility getNeedsGeniePlusDescription() {
        return this.needsGeniePlusDescription;
    }

    @NotNull
    public final TextWithAccessibility getNeedsGeniePlusSectionTitle() {
        return this.needsGeniePlusSectionTitle;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent
    @NotNull
    public TextWithAccessibility getNoGuestsSelectedTitle() {
        return new TextWithAccessibility("Friends and Family", (String) null, 2, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public final TextWithAccessibility getPurchaseGenieCtaTitle() {
        return this.purchaseGenieCtaTitle;
    }

    @NotNull
    public final TextWithAccessibility getSelectAllCta() {
        return this.selectAllCta;
    }

    @NotNull
    public final String getSelectGuestActionAccessibility() {
        return this.selectGuestActionAccessibility;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent
    @NotNull
    public TextWithAccessibility getSelectPartyTitle() {
        return this.selectedPartySectionTitle;
    }

    @NotNull
    public final TextWithAccessibility getSelectedPartySectionTitle() {
        return this.selectedPartySectionTitle;
    }

    @NotNull
    public final TextWithAccessibility getSelectedProductCallout() {
        return this.selectedProductCallout;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent
    @NotNull
    public TextWithAccessibility getUnSelectedPartyTitle() {
        return this.unselectedPartySectionTitle;
    }

    @NotNull
    public final OrionTextWithIcon getUnableToDisplayMessage() {
        return this.unableToDisplayMessage;
    }

    @NotNull
    public final PartySelectionGate getUnableToRetrieveGuestsMessage() {
        return this.unableToRetrieveGuestsMessage;
    }

    @NotNull
    public final TextWithAccessibility getUnselectedPartySectionTitle() {
        return this.unselectedPartySectionTitle;
    }

    @NotNull
    public final PartySelectionGate getUserUnderAgeMessage() {
        return this.userUnderAgeMessage;
    }

    @NotNull
    public final PartySelectionGate getWrongCountryMessage() {
        return this.wrongCountryMessage;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((this.pageTitle.hashCode() * 31) + this.loader.hashCode()) * 31) + this.selectAllCta.hashCode()) * 31) + this.selectedProductCallout.hashCode()) * 31) + this.selectedPartySectionTitle.hashCode()) * 31) + this.unselectedPartySectionTitle.hashCode()) * 31) + this.emptySelectedPartyTitle.hashCode()) * 31) + this.continueCta.hashCode()) * 31) + this.unableToDisplayMessage.hashCode()) * 31) + this.userUnderAgeMessage.hashCode()) * 31) + this.wrongCountryMessage.hashCode()) * 31) + this.unableToRetrieveGuestsMessage.hashCode()) * 31) + this.selectGuestActionAccessibility.hashCode()) * 31) + this.errorBanners.hashCode()) * 31) + this.guestAddedAccessibilityAnnouncement.hashCode()) * 31) + this.guestRemovedAccessibilityAnnouncement.hashCode()) * 31) + this.addGuestCTA.hashCode()) * 31) + this.emptyPartySection.hashCode()) * 31) + this.admissionTypes.hashCode()) * 31) + this.ineligibleGuestSectionTitle.hashCode()) * 31) + this.ineligibleGuestSectionDescription.hashCode()) * 31) + this.ineligibleReasons.hashCode()) * 31) + this.heightRequirementAccessibility.hashCode()) * 31) + this.genieProductText.hashCode()) * 31) + this.purchaseGenieCtaTitle.hashCode()) * 31) + this.needsGeniePlusDescription.hashCode()) * 31) + this.needsGeniePlusSectionTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPartySelectionScreenContent(pageTitle=" + this.pageTitle + ", loader=" + this.loader + ", selectAllCta=" + this.selectAllCta + ", selectedProductCallout=" + this.selectedProductCallout + ", selectedPartySectionTitle=" + this.selectedPartySectionTitle + ", unselectedPartySectionTitle=" + this.unselectedPartySectionTitle + ", emptySelectedPartyTitle=" + this.emptySelectedPartyTitle + ", continueCta=" + this.continueCta + ", unableToDisplayMessage=" + this.unableToDisplayMessage + ", userUnderAgeMessage=" + this.userUnderAgeMessage + ", wrongCountryMessage=" + this.wrongCountryMessage + ", unableToRetrieveGuestsMessage=" + this.unableToRetrieveGuestsMessage + ", selectGuestActionAccessibility=" + this.selectGuestActionAccessibility + ", errorBanners=" + this.errorBanners + ", guestAddedAccessibilityAnnouncement=" + this.guestAddedAccessibilityAnnouncement + ", guestRemovedAccessibilityAnnouncement=" + this.guestRemovedAccessibilityAnnouncement + ", addGuestCTA=" + this.addGuestCTA + ", emptyPartySection=" + this.emptyPartySection + ", admissionTypes=" + this.admissionTypes + ", ineligibleGuestSectionTitle=" + this.ineligibleGuestSectionTitle + ", ineligibleGuestSectionDescription=" + this.ineligibleGuestSectionDescription + ", ineligibleReasons=" + this.ineligibleReasons + ", heightRequirementAccessibility=" + this.heightRequirementAccessibility + ", genieProductText=" + this.genieProductText + ", purchaseGenieCtaTitle=" + this.purchaseGenieCtaTitle + ", needsGeniePlusDescription=" + this.needsGeniePlusDescription + ", needsGeniePlusSectionTitle=" + this.needsGeniePlusSectionTitle + ")";
    }
}
