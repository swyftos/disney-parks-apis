package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionIneligibleReasonRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.TextWithAccessibilityRawContent;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0006cdefghB\u008d\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\"\u0018\u00010\u0015¢\u0006\u0004\b#\u0010$J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010T\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\t\u0010Y\u001a\u00020\u001eHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010 HÆ\u0003J\u0017\u0010[\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\"\u0018\u00010\u0015HÆ\u0003J¿\u0002\u0010\\\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\"\u0018\u00010\u0015HÆ\u0001J\u0013\u0010]\u001a\u00020^2\b\u0010_\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010`\u001a\u00020aHÖ\u0001J\t\u0010b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010&R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010&R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010&R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010&R\u001f\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010&R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010&R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u001f\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\"\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\bC\u00108¨\u0006i"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent;", "", "screenTitle", "", "screenTitleAccessibility", "multipleParks", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/TextWithAccessibilityRawContent;", "selectAllMessage", "selectAllMessageAccessibility", "selectGuestAccessibility", "emptySelectedPartyTitle", "emptySelectedPartyTitleAccessibility", "selectedPartyTitle", "selectedPartyTitleAccessibility", "nonSelectedPartyTitle", "nonSelectedPartyTitleAccessibility", "guestAddedAccessibilityAnnouncement", "guestRemovedAccessibilityAnnouncement", "ineligibleGuestSectionTitle", "ineligibleGuestSectionTitleAccessibility", "ineligibleReasons", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionIneligibleReasonRawContent;", "continueCTA", "continueCTAAccessibility", "emptyPartySection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2EmptyPartySectionRawContent;", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2ErrorBannerRawContent;", "dialogs", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2DialogsRawContent;", "linkTicketCTA", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectLinkTicketCTA;", "admissionTypes", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionAdmissionTypeRawContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/TextWithAccessibilityRawContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2EmptyPartySectionRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2ErrorBannerRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2DialogsRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectLinkTicketCTA;Ljava/util/Map;)V", "getScreenTitle", "()Ljava/lang/String;", "getScreenTitleAccessibility", "getMultipleParks", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/TextWithAccessibilityRawContent;", "getSelectAllMessage", "getSelectAllMessageAccessibility", "getSelectGuestAccessibility", "getEmptySelectedPartyTitle", "getEmptySelectedPartyTitleAccessibility", "getSelectedPartyTitle", "getSelectedPartyTitleAccessibility", "getNonSelectedPartyTitle", "getNonSelectedPartyTitleAccessibility", "getGuestAddedAccessibilityAnnouncement", "getGuestRemovedAccessibilityAnnouncement", "getIneligibleGuestSectionTitle", "getIneligibleGuestSectionTitleAccessibility", "getIneligibleReasons", "()Ljava/util/Map;", "getContinueCTA", "getContinueCTAAccessibility", "getEmptyPartySection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2EmptyPartySectionRawContent;", "getErrorBanners", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2ErrorBannerRawContent;", "getDialogs", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2DialogsRawContent;", "getLinkTicketCTA", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectLinkTicketCTA;", "getAdmissionTypes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionSelectGuestsV2ErrorBannerRawContent", "OrionSelectGuestsV2EmptyPartySectionRawContent", "OrionSelectGuestsV2DialogsRawContent", "EmptyPartyMessage", "OrionSelectLinkTicketCTA", "OrionAdmissionTypeRawContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieSelectGuestV2RawContent {

    @Nullable
    private final Map<String, OrionAdmissionTypeRawContent> admissionTypes;

    @Nullable
    private final String continueCTA;

    @Nullable
    private final String continueCTAAccessibility;

    @NotNull
    private final OrionSelectGuestsV2DialogsRawContent dialogs;

    @Nullable
    private final OrionSelectGuestsV2EmptyPartySectionRawContent emptyPartySection;

    @Nullable
    private final String emptySelectedPartyTitle;

    @Nullable
    private final String emptySelectedPartyTitleAccessibility;

    @Nullable
    private final OrionSelectGuestsV2ErrorBannerRawContent errorBanners;

    @Nullable
    private final String guestAddedAccessibilityAnnouncement;

    @Nullable
    private final String guestRemovedAccessibilityAnnouncement;

    @Nullable
    private final String ineligibleGuestSectionTitle;

    @Nullable
    private final String ineligibleGuestSectionTitleAccessibility;

    @Nullable
    private final Map<String, OrionIneligibleReasonRawContent> ineligibleReasons;

    @Nullable
    private final OrionSelectLinkTicketCTA linkTicketCTA;

    @Nullable
    private final TextWithAccessibilityRawContent multipleParks;

    @Nullable
    private final String nonSelectedPartyTitle;

    @Nullable
    private final String nonSelectedPartyTitleAccessibility;

    @Nullable
    private final String screenTitle;

    @Nullable
    private final String screenTitleAccessibility;

    @Nullable
    private final String selectAllMessage;

    @Nullable
    private final String selectAllMessageAccessibility;

    @Nullable
    private final String selectGuestAccessibility;

    @Nullable
    private final String selectedPartyTitle;

    @Nullable
    private final String selectedPartyTitleAccessibility;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$EmptyPartyMessage;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTextAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EmptyPartyMessage {

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        public EmptyPartyMessage(@Nullable String str, @Nullable String str2) {
            this.text = str;
            this.textAccessibility = str2;
        }

        public static /* synthetic */ EmptyPartyMessage copy$default(EmptyPartyMessage emptyPartyMessage, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = emptyPartyMessage.text;
            }
            if ((i & 2) != 0) {
                str2 = emptyPartyMessage.textAccessibility;
            }
            return emptyPartyMessage.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        @NotNull
        public final EmptyPartyMessage copy(@Nullable String text, @Nullable String textAccessibility) {
            return new EmptyPartyMessage(text, textAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmptyPartyMessage)) {
                return false;
            }
            EmptyPartyMessage emptyPartyMessage = (EmptyPartyMessage) other;
            return Intrinsics.areEqual(this.text, emptyPartyMessage.text) && Intrinsics.areEqual(this.textAccessibility, emptyPartyMessage.textAccessibility);
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EmptyPartyMessage(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionAdmissionTypeRawContent;", "", "message", "", "assetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getAssetId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionAdmissionTypeRawContent {

        @Nullable
        private final String assetId;

        @Nullable
        private final String message;

        public OrionAdmissionTypeRawContent(@Nullable String str, @Nullable String str2) {
            this.message = str;
            this.assetId = str2;
        }

        public static /* synthetic */ OrionAdmissionTypeRawContent copy$default(OrionAdmissionTypeRawContent orionAdmissionTypeRawContent, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionAdmissionTypeRawContent.message;
            }
            if ((i & 2) != 0) {
                str2 = orionAdmissionTypeRawContent.assetId;
            }
            return orionAdmissionTypeRawContent.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @NotNull
        public final OrionAdmissionTypeRawContent copy(@Nullable String message, @Nullable String assetId) {
            return new OrionAdmissionTypeRawContent(message, assetId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionAdmissionTypeRawContent)) {
                return false;
            }
            OrionAdmissionTypeRawContent orionAdmissionTypeRawContent = (OrionAdmissionTypeRawContent) other;
            return Intrinsics.areEqual(this.message, orionAdmissionTypeRawContent.message) && Intrinsics.areEqual(this.assetId, orionAdmissionTypeRawContent.assetId);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            String str = this.message;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.assetId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionAdmissionTypeRawContent(message=" + this.message + ", assetId=" + this.assetId + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2DialogsRawContent;", "", "expired", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionRawContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionRawContent;)V", "getExpired", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionRawContent;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionSelectGuestsV2DialogsRawContent {

        @NotNull
        private final OrionDialogWithSingleOptionRawContent expired;

        public OrionSelectGuestsV2DialogsRawContent(@NotNull OrionDialogWithSingleOptionRawContent orionDialogWithSingleOptionRawContent) {
            Intrinsics.checkNotNullParameter(orionDialogWithSingleOptionRawContent, "expired");
            this.expired = orionDialogWithSingleOptionRawContent;
        }

        public static /* synthetic */ OrionSelectGuestsV2DialogsRawContent copy$default(OrionSelectGuestsV2DialogsRawContent orionSelectGuestsV2DialogsRawContent, OrionDialogWithSingleOptionRawContent orionDialogWithSingleOptionRawContent, int i, Object obj) {
            if ((i & 1) != 0) {
                orionDialogWithSingleOptionRawContent = orionSelectGuestsV2DialogsRawContent.expired;
            }
            return orionSelectGuestsV2DialogsRawContent.copy(orionDialogWithSingleOptionRawContent);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionDialogWithSingleOptionRawContent getExpired() {
            return this.expired;
        }

        @NotNull
        public final OrionSelectGuestsV2DialogsRawContent copy(@NotNull OrionDialogWithSingleOptionRawContent expired) {
            Intrinsics.checkNotNullParameter(expired, "expired");
            return new OrionSelectGuestsV2DialogsRawContent(expired);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrionSelectGuestsV2DialogsRawContent) && Intrinsics.areEqual(this.expired, ((OrionSelectGuestsV2DialogsRawContent) other).expired);
        }

        @NotNull
        public final OrionDialogWithSingleOptionRawContent getExpired() {
            return this.expired;
        }

        public int hashCode() {
            return this.expired.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionSelectGuestsV2DialogsRawContent(expired=" + this.expired + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2EmptyPartySectionRawContent;", "", "title", "", "titleAccessibility", "body", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$EmptyPartyMessage;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getBody", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionSelectGuestsV2EmptyPartySectionRawContent {

        @Nullable
        private final List<EmptyPartyMessage> body;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public OrionSelectGuestsV2EmptyPartySectionRawContent(@Nullable String str, @Nullable String str2, @Nullable List<EmptyPartyMessage> list) {
            this.title = str;
            this.titleAccessibility = str2;
            this.body = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionSelectGuestsV2EmptyPartySectionRawContent copy$default(OrionSelectGuestsV2EmptyPartySectionRawContent orionSelectGuestsV2EmptyPartySectionRawContent, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionSelectGuestsV2EmptyPartySectionRawContent.title;
            }
            if ((i & 2) != 0) {
                str2 = orionSelectGuestsV2EmptyPartySectionRawContent.titleAccessibility;
            }
            if ((i & 4) != 0) {
                list = orionSelectGuestsV2EmptyPartySectionRawContent.body;
            }
            return orionSelectGuestsV2EmptyPartySectionRawContent.copy(str, str2, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        public final List<EmptyPartyMessage> component3() {
            return this.body;
        }

        @NotNull
        public final OrionSelectGuestsV2EmptyPartySectionRawContent copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable List<EmptyPartyMessage> body) {
            return new OrionSelectGuestsV2EmptyPartySectionRawContent(title, titleAccessibility, body);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionSelectGuestsV2EmptyPartySectionRawContent)) {
                return false;
            }
            OrionSelectGuestsV2EmptyPartySectionRawContent orionSelectGuestsV2EmptyPartySectionRawContent = (OrionSelectGuestsV2EmptyPartySectionRawContent) other;
            return Intrinsics.areEqual(this.title, orionSelectGuestsV2EmptyPartySectionRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, orionSelectGuestsV2EmptyPartySectionRawContent.titleAccessibility) && Intrinsics.areEqual(this.body, orionSelectGuestsV2EmptyPartySectionRawContent.body);
        }

        @Nullable
        public final List<EmptyPartyMessage> getBody() {
            return this.body;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<EmptyPartyMessage> list = this.body;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionSelectGuestsV2EmptyPartySectionRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", body=" + this.body + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2ErrorBannerRawContent;", "", "purchaseTransactionLimit", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerRawContent;", "purchaseTransactionLimitWithGuestsAlreadySelected", "serviceError", "purchaseBasketLimit", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerRawContent;)V", "getPurchaseTransactionLimit", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerRawContent;", "getPurchaseTransactionLimitWithGuestsAlreadySelected", "getServiceError", "getPurchaseBasketLimit", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionSelectGuestsV2ErrorBannerRawContent {

        @Nullable
        private final OrionErrorBannerRawContent purchaseBasketLimit;

        @Nullable
        private final OrionErrorBannerRawContent purchaseTransactionLimit;

        @Nullable
        private final OrionErrorBannerRawContent purchaseTransactionLimitWithGuestsAlreadySelected;

        @Nullable
        private final OrionErrorBannerRawContent serviceError;

        public OrionSelectGuestsV2ErrorBannerRawContent(@Nullable OrionErrorBannerRawContent orionErrorBannerRawContent, @Nullable OrionErrorBannerRawContent orionErrorBannerRawContent2, @Nullable OrionErrorBannerRawContent orionErrorBannerRawContent3, @Nullable OrionErrorBannerRawContent orionErrorBannerRawContent4) {
            this.purchaseTransactionLimit = orionErrorBannerRawContent;
            this.purchaseTransactionLimitWithGuestsAlreadySelected = orionErrorBannerRawContent2;
            this.serviceError = orionErrorBannerRawContent3;
            this.purchaseBasketLimit = orionErrorBannerRawContent4;
        }

        public static /* synthetic */ OrionSelectGuestsV2ErrorBannerRawContent copy$default(OrionSelectGuestsV2ErrorBannerRawContent orionSelectGuestsV2ErrorBannerRawContent, OrionErrorBannerRawContent orionErrorBannerRawContent, OrionErrorBannerRawContent orionErrorBannerRawContent2, OrionErrorBannerRawContent orionErrorBannerRawContent3, OrionErrorBannerRawContent orionErrorBannerRawContent4, int i, Object obj) {
            if ((i & 1) != 0) {
                orionErrorBannerRawContent = orionSelectGuestsV2ErrorBannerRawContent.purchaseTransactionLimit;
            }
            if ((i & 2) != 0) {
                orionErrorBannerRawContent2 = orionSelectGuestsV2ErrorBannerRawContent.purchaseTransactionLimitWithGuestsAlreadySelected;
            }
            if ((i & 4) != 0) {
                orionErrorBannerRawContent3 = orionSelectGuestsV2ErrorBannerRawContent.serviceError;
            }
            if ((i & 8) != 0) {
                orionErrorBannerRawContent4 = orionSelectGuestsV2ErrorBannerRawContent.purchaseBasketLimit;
            }
            return orionSelectGuestsV2ErrorBannerRawContent.copy(orionErrorBannerRawContent, orionErrorBannerRawContent2, orionErrorBannerRawContent3, orionErrorBannerRawContent4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionErrorBannerRawContent getPurchaseTransactionLimit() {
            return this.purchaseTransactionLimit;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionErrorBannerRawContent getPurchaseTransactionLimitWithGuestsAlreadySelected() {
            return this.purchaseTransactionLimitWithGuestsAlreadySelected;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionErrorBannerRawContent getServiceError() {
            return this.serviceError;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrionErrorBannerRawContent getPurchaseBasketLimit() {
            return this.purchaseBasketLimit;
        }

        @NotNull
        public final OrionSelectGuestsV2ErrorBannerRawContent copy(@Nullable OrionErrorBannerRawContent purchaseTransactionLimit, @Nullable OrionErrorBannerRawContent purchaseTransactionLimitWithGuestsAlreadySelected, @Nullable OrionErrorBannerRawContent serviceError, @Nullable OrionErrorBannerRawContent purchaseBasketLimit) {
            return new OrionSelectGuestsV2ErrorBannerRawContent(purchaseTransactionLimit, purchaseTransactionLimitWithGuestsAlreadySelected, serviceError, purchaseBasketLimit);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionSelectGuestsV2ErrorBannerRawContent)) {
                return false;
            }
            OrionSelectGuestsV2ErrorBannerRawContent orionSelectGuestsV2ErrorBannerRawContent = (OrionSelectGuestsV2ErrorBannerRawContent) other;
            return Intrinsics.areEqual(this.purchaseTransactionLimit, orionSelectGuestsV2ErrorBannerRawContent.purchaseTransactionLimit) && Intrinsics.areEqual(this.purchaseTransactionLimitWithGuestsAlreadySelected, orionSelectGuestsV2ErrorBannerRawContent.purchaseTransactionLimitWithGuestsAlreadySelected) && Intrinsics.areEqual(this.serviceError, orionSelectGuestsV2ErrorBannerRawContent.serviceError) && Intrinsics.areEqual(this.purchaseBasketLimit, orionSelectGuestsV2ErrorBannerRawContent.purchaseBasketLimit);
        }

        @Nullable
        public final OrionErrorBannerRawContent getPurchaseBasketLimit() {
            return this.purchaseBasketLimit;
        }

        @Nullable
        public final OrionErrorBannerRawContent getPurchaseTransactionLimit() {
            return this.purchaseTransactionLimit;
        }

        @Nullable
        public final OrionErrorBannerRawContent getPurchaseTransactionLimitWithGuestsAlreadySelected() {
            return this.purchaseTransactionLimitWithGuestsAlreadySelected;
        }

        @Nullable
        public final OrionErrorBannerRawContent getServiceError() {
            return this.serviceError;
        }

        public int hashCode() {
            OrionErrorBannerRawContent orionErrorBannerRawContent = this.purchaseTransactionLimit;
            int iHashCode = (orionErrorBannerRawContent == null ? 0 : orionErrorBannerRawContent.hashCode()) * 31;
            OrionErrorBannerRawContent orionErrorBannerRawContent2 = this.purchaseTransactionLimitWithGuestsAlreadySelected;
            int iHashCode2 = (iHashCode + (orionErrorBannerRawContent2 == null ? 0 : orionErrorBannerRawContent2.hashCode())) * 31;
            OrionErrorBannerRawContent orionErrorBannerRawContent3 = this.serviceError;
            int iHashCode3 = (iHashCode2 + (orionErrorBannerRawContent3 == null ? 0 : orionErrorBannerRawContent3.hashCode())) * 31;
            OrionErrorBannerRawContent orionErrorBannerRawContent4 = this.purchaseBasketLimit;
            return iHashCode3 + (orionErrorBannerRawContent4 != null ? orionErrorBannerRawContent4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionSelectGuestsV2ErrorBannerRawContent(purchaseTransactionLimit=" + this.purchaseTransactionLimit + ", purchaseTransactionLimitWithGuestsAlreadySelected=" + this.purchaseTransactionLimitWithGuestsAlreadySelected + ", serviceError=" + this.serviceError + ", purchaseBasketLimit=" + this.purchaseBasketLimit + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectLinkTicketCTA;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textAccessibility", "deeplinkId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTextAccessibility", "getDeeplinkId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionSelectLinkTicketCTA {

        @Nullable
        private final String deeplinkId;

        @Nullable
        private final String text;

        @NotNull
        private final String textAccessibility;

        public OrionSelectLinkTicketCTA(@Nullable String str, @NotNull String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(str2, "textAccessibility");
            this.text = str;
            this.textAccessibility = str2;
            this.deeplinkId = str3;
        }

        public static /* synthetic */ OrionSelectLinkTicketCTA copy$default(OrionSelectLinkTicketCTA orionSelectLinkTicketCTA, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionSelectLinkTicketCTA.text;
            }
            if ((i & 2) != 0) {
                str2 = orionSelectLinkTicketCTA.textAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = orionSelectLinkTicketCTA.deeplinkId;
            }
            return orionSelectLinkTicketCTA.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDeeplinkId() {
            return this.deeplinkId;
        }

        @NotNull
        public final OrionSelectLinkTicketCTA copy(@Nullable String text, @NotNull String textAccessibility, @Nullable String deeplinkId) {
            Intrinsics.checkNotNullParameter(textAccessibility, "textAccessibility");
            return new OrionSelectLinkTicketCTA(text, textAccessibility, deeplinkId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionSelectLinkTicketCTA)) {
                return false;
            }
            OrionSelectLinkTicketCTA orionSelectLinkTicketCTA = (OrionSelectLinkTicketCTA) other;
            return Intrinsics.areEqual(this.text, orionSelectLinkTicketCTA.text) && Intrinsics.areEqual(this.textAccessibility, orionSelectLinkTicketCTA.textAccessibility) && Intrinsics.areEqual(this.deeplinkId, orionSelectLinkTicketCTA.deeplinkId);
        }

        @Nullable
        public final String getDeeplinkId() {
            return this.deeplinkId;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.textAccessibility.hashCode()) * 31;
            String str2 = this.deeplinkId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionSelectLinkTicketCTA(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ", deeplinkId=" + this.deeplinkId + ")";
        }
    }

    public OrionGenieSelectGuestV2RawContent(@Nullable String str, @Nullable String str2, @Nullable TextWithAccessibilityRawContent textWithAccessibilityRawContent, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable Map<String, OrionIneligibleReasonRawContent> map, @Nullable String str16, @Nullable String str17, @Nullable OrionSelectGuestsV2EmptyPartySectionRawContent orionSelectGuestsV2EmptyPartySectionRawContent, @Nullable OrionSelectGuestsV2ErrorBannerRawContent orionSelectGuestsV2ErrorBannerRawContent, @NotNull OrionSelectGuestsV2DialogsRawContent orionSelectGuestsV2DialogsRawContent, @Nullable OrionSelectLinkTicketCTA orionSelectLinkTicketCTA, @Nullable Map<String, OrionAdmissionTypeRawContent> map2) {
        Intrinsics.checkNotNullParameter(orionSelectGuestsV2DialogsRawContent, "dialogs");
        this.screenTitle = str;
        this.screenTitleAccessibility = str2;
        this.multipleParks = textWithAccessibilityRawContent;
        this.selectAllMessage = str3;
        this.selectAllMessageAccessibility = str4;
        this.selectGuestAccessibility = str5;
        this.emptySelectedPartyTitle = str6;
        this.emptySelectedPartyTitleAccessibility = str7;
        this.selectedPartyTitle = str8;
        this.selectedPartyTitleAccessibility = str9;
        this.nonSelectedPartyTitle = str10;
        this.nonSelectedPartyTitleAccessibility = str11;
        this.guestAddedAccessibilityAnnouncement = str12;
        this.guestRemovedAccessibilityAnnouncement = str13;
        this.ineligibleGuestSectionTitle = str14;
        this.ineligibleGuestSectionTitleAccessibility = str15;
        this.ineligibleReasons = map;
        this.continueCTA = str16;
        this.continueCTAAccessibility = str17;
        this.emptyPartySection = orionSelectGuestsV2EmptyPartySectionRawContent;
        this.errorBanners = orionSelectGuestsV2ErrorBannerRawContent;
        this.dialogs = orionSelectGuestsV2DialogsRawContent;
        this.linkTicketCTA = orionSelectLinkTicketCTA;
        this.admissionTypes = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGenieSelectGuestV2RawContent copy$default(OrionGenieSelectGuestV2RawContent orionGenieSelectGuestV2RawContent, String str, String str2, TextWithAccessibilityRawContent textWithAccessibilityRawContent, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Map map, String str16, String str17, OrionSelectGuestsV2EmptyPartySectionRawContent orionSelectGuestsV2EmptyPartySectionRawContent, OrionSelectGuestsV2ErrorBannerRawContent orionSelectGuestsV2ErrorBannerRawContent, OrionSelectGuestsV2DialogsRawContent orionSelectGuestsV2DialogsRawContent, OrionSelectLinkTicketCTA orionSelectLinkTicketCTA, Map map2, int i, Object obj) {
        Map map3;
        OrionSelectLinkTicketCTA orionSelectLinkTicketCTA2;
        String str18 = (i & 1) != 0 ? orionGenieSelectGuestV2RawContent.screenTitle : str;
        String str19 = (i & 2) != 0 ? orionGenieSelectGuestV2RawContent.screenTitleAccessibility : str2;
        TextWithAccessibilityRawContent textWithAccessibilityRawContent2 = (i & 4) != 0 ? orionGenieSelectGuestV2RawContent.multipleParks : textWithAccessibilityRawContent;
        String str20 = (i & 8) != 0 ? orionGenieSelectGuestV2RawContent.selectAllMessage : str3;
        String str21 = (i & 16) != 0 ? orionGenieSelectGuestV2RawContent.selectAllMessageAccessibility : str4;
        String str22 = (i & 32) != 0 ? orionGenieSelectGuestV2RawContent.selectGuestAccessibility : str5;
        String str23 = (i & 64) != 0 ? orionGenieSelectGuestV2RawContent.emptySelectedPartyTitle : str6;
        String str24 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? orionGenieSelectGuestV2RawContent.emptySelectedPartyTitleAccessibility : str7;
        String str25 = (i & 256) != 0 ? orionGenieSelectGuestV2RawContent.selectedPartyTitle : str8;
        String str26 = (i & 512) != 0 ? orionGenieSelectGuestV2RawContent.selectedPartyTitleAccessibility : str9;
        String str27 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionGenieSelectGuestV2RawContent.nonSelectedPartyTitle : str10;
        String str28 = (i & 2048) != 0 ? orionGenieSelectGuestV2RawContent.nonSelectedPartyTitleAccessibility : str11;
        String str29 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionGenieSelectGuestV2RawContent.guestAddedAccessibilityAnnouncement : str12;
        String str30 = (i & 8192) != 0 ? orionGenieSelectGuestV2RawContent.guestRemovedAccessibilityAnnouncement : str13;
        String str31 = str18;
        String str32 = (i & 16384) != 0 ? orionGenieSelectGuestV2RawContent.ineligibleGuestSectionTitle : str14;
        String str33 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionGenieSelectGuestV2RawContent.ineligibleGuestSectionTitleAccessibility : str15;
        Map map4 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? orionGenieSelectGuestV2RawContent.ineligibleReasons : map;
        String str34 = (i & 131072) != 0 ? orionGenieSelectGuestV2RawContent.continueCTA : str16;
        String str35 = (i & 262144) != 0 ? orionGenieSelectGuestV2RawContent.continueCTAAccessibility : str17;
        OrionSelectGuestsV2EmptyPartySectionRawContent orionSelectGuestsV2EmptyPartySectionRawContent2 = (i & 524288) != 0 ? orionGenieSelectGuestV2RawContent.emptyPartySection : orionSelectGuestsV2EmptyPartySectionRawContent;
        OrionSelectGuestsV2ErrorBannerRawContent orionSelectGuestsV2ErrorBannerRawContent2 = (i & 1048576) != 0 ? orionGenieSelectGuestV2RawContent.errorBanners : orionSelectGuestsV2ErrorBannerRawContent;
        OrionSelectGuestsV2DialogsRawContent orionSelectGuestsV2DialogsRawContent2 = (i & 2097152) != 0 ? orionGenieSelectGuestV2RawContent.dialogs : orionSelectGuestsV2DialogsRawContent;
        OrionSelectLinkTicketCTA orionSelectLinkTicketCTA3 = (i & 4194304) != 0 ? orionGenieSelectGuestV2RawContent.linkTicketCTA : orionSelectLinkTicketCTA;
        if ((i & 8388608) != 0) {
            orionSelectLinkTicketCTA2 = orionSelectLinkTicketCTA3;
            map3 = orionGenieSelectGuestV2RawContent.admissionTypes;
        } else {
            map3 = map2;
            orionSelectLinkTicketCTA2 = orionSelectLinkTicketCTA3;
        }
        return orionGenieSelectGuestV2RawContent.copy(str31, str19, textWithAccessibilityRawContent2, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str32, str33, map4, str34, str35, orionSelectGuestsV2EmptyPartySectionRawContent2, orionSelectGuestsV2ErrorBannerRawContent2, orionSelectGuestsV2DialogsRawContent2, orionSelectLinkTicketCTA2, map3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSelectedPartyTitleAccessibility() {
        return this.selectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getNonSelectedPartyTitleAccessibility() {
        return this.nonSelectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getIneligibleGuestSectionTitleAccessibility() {
        return this.ineligibleGuestSectionTitleAccessibility;
    }

    @Nullable
    public final Map<String, OrionIneligibleReasonRawContent> component17() {
        return this.ineligibleReasons;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final OrionSelectGuestsV2EmptyPartySectionRawContent getEmptyPartySection() {
        return this.emptyPartySection;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final OrionSelectGuestsV2ErrorBannerRawContent getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final OrionSelectGuestsV2DialogsRawContent getDialogs() {
        return this.dialogs;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final OrionSelectLinkTicketCTA getLinkTicketCTA() {
        return this.linkTicketCTA;
    }

    @Nullable
    public final Map<String, OrionAdmissionTypeRawContent> component24() {
        return this.admissionTypes;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibilityRawContent getMultipleParks() {
        return this.multipleParks;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSelectAllMessageAccessibility() {
        return this.selectAllMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEmptySelectedPartyTitle() {
        return this.emptySelectedPartyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEmptySelectedPartyTitleAccessibility() {
        return this.emptySelectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @NotNull
    public final OrionGenieSelectGuestV2RawContent copy(@Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable TextWithAccessibilityRawContent multipleParks, @Nullable String selectAllMessage, @Nullable String selectAllMessageAccessibility, @Nullable String selectGuestAccessibility, @Nullable String emptySelectedPartyTitle, @Nullable String emptySelectedPartyTitleAccessibility, @Nullable String selectedPartyTitle, @Nullable String selectedPartyTitleAccessibility, @Nullable String nonSelectedPartyTitle, @Nullable String nonSelectedPartyTitleAccessibility, @Nullable String guestAddedAccessibilityAnnouncement, @Nullable String guestRemovedAccessibilityAnnouncement, @Nullable String ineligibleGuestSectionTitle, @Nullable String ineligibleGuestSectionTitleAccessibility, @Nullable Map<String, OrionIneligibleReasonRawContent> ineligibleReasons, @Nullable String continueCTA, @Nullable String continueCTAAccessibility, @Nullable OrionSelectGuestsV2EmptyPartySectionRawContent emptyPartySection, @Nullable OrionSelectGuestsV2ErrorBannerRawContent errorBanners, @NotNull OrionSelectGuestsV2DialogsRawContent dialogs, @Nullable OrionSelectLinkTicketCTA linkTicketCTA, @Nullable Map<String, OrionAdmissionTypeRawContent> admissionTypes) {
        Intrinsics.checkNotNullParameter(dialogs, "dialogs");
        return new OrionGenieSelectGuestV2RawContent(screenTitle, screenTitleAccessibility, multipleParks, selectAllMessage, selectAllMessageAccessibility, selectGuestAccessibility, emptySelectedPartyTitle, emptySelectedPartyTitleAccessibility, selectedPartyTitle, selectedPartyTitleAccessibility, nonSelectedPartyTitle, nonSelectedPartyTitleAccessibility, guestAddedAccessibilityAnnouncement, guestRemovedAccessibilityAnnouncement, ineligibleGuestSectionTitle, ineligibleGuestSectionTitleAccessibility, ineligibleReasons, continueCTA, continueCTAAccessibility, emptyPartySection, errorBanners, dialogs, linkTicketCTA, admissionTypes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieSelectGuestV2RawContent)) {
            return false;
        }
        OrionGenieSelectGuestV2RawContent orionGenieSelectGuestV2RawContent = (OrionGenieSelectGuestV2RawContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionGenieSelectGuestV2RawContent.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, orionGenieSelectGuestV2RawContent.screenTitleAccessibility) && Intrinsics.areEqual(this.multipleParks, orionGenieSelectGuestV2RawContent.multipleParks) && Intrinsics.areEqual(this.selectAllMessage, orionGenieSelectGuestV2RawContent.selectAllMessage) && Intrinsics.areEqual(this.selectAllMessageAccessibility, orionGenieSelectGuestV2RawContent.selectAllMessageAccessibility) && Intrinsics.areEqual(this.selectGuestAccessibility, orionGenieSelectGuestV2RawContent.selectGuestAccessibility) && Intrinsics.areEqual(this.emptySelectedPartyTitle, orionGenieSelectGuestV2RawContent.emptySelectedPartyTitle) && Intrinsics.areEqual(this.emptySelectedPartyTitleAccessibility, orionGenieSelectGuestV2RawContent.emptySelectedPartyTitleAccessibility) && Intrinsics.areEqual(this.selectedPartyTitle, orionGenieSelectGuestV2RawContent.selectedPartyTitle) && Intrinsics.areEqual(this.selectedPartyTitleAccessibility, orionGenieSelectGuestV2RawContent.selectedPartyTitleAccessibility) && Intrinsics.areEqual(this.nonSelectedPartyTitle, orionGenieSelectGuestV2RawContent.nonSelectedPartyTitle) && Intrinsics.areEqual(this.nonSelectedPartyTitleAccessibility, orionGenieSelectGuestV2RawContent.nonSelectedPartyTitleAccessibility) && Intrinsics.areEqual(this.guestAddedAccessibilityAnnouncement, orionGenieSelectGuestV2RawContent.guestAddedAccessibilityAnnouncement) && Intrinsics.areEqual(this.guestRemovedAccessibilityAnnouncement, orionGenieSelectGuestV2RawContent.guestRemovedAccessibilityAnnouncement) && Intrinsics.areEqual(this.ineligibleGuestSectionTitle, orionGenieSelectGuestV2RawContent.ineligibleGuestSectionTitle) && Intrinsics.areEqual(this.ineligibleGuestSectionTitleAccessibility, orionGenieSelectGuestV2RawContent.ineligibleGuestSectionTitleAccessibility) && Intrinsics.areEqual(this.ineligibleReasons, orionGenieSelectGuestV2RawContent.ineligibleReasons) && Intrinsics.areEqual(this.continueCTA, orionGenieSelectGuestV2RawContent.continueCTA) && Intrinsics.areEqual(this.continueCTAAccessibility, orionGenieSelectGuestV2RawContent.continueCTAAccessibility) && Intrinsics.areEqual(this.emptyPartySection, orionGenieSelectGuestV2RawContent.emptyPartySection) && Intrinsics.areEqual(this.errorBanners, orionGenieSelectGuestV2RawContent.errorBanners) && Intrinsics.areEqual(this.dialogs, orionGenieSelectGuestV2RawContent.dialogs) && Intrinsics.areEqual(this.linkTicketCTA, orionGenieSelectGuestV2RawContent.linkTicketCTA) && Intrinsics.areEqual(this.admissionTypes, orionGenieSelectGuestV2RawContent.admissionTypes);
    }

    @Nullable
    public final Map<String, OrionAdmissionTypeRawContent> getAdmissionTypes() {
        return this.admissionTypes;
    }

    @Nullable
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @NotNull
    public final OrionSelectGuestsV2DialogsRawContent getDialogs() {
        return this.dialogs;
    }

    @Nullable
    public final OrionSelectGuestsV2EmptyPartySectionRawContent getEmptyPartySection() {
        return this.emptyPartySection;
    }

    @Nullable
    public final String getEmptySelectedPartyTitle() {
        return this.emptySelectedPartyTitle;
    }

    @Nullable
    public final String getEmptySelectedPartyTitleAccessibility() {
        return this.emptySelectedPartyTitleAccessibility;
    }

    @Nullable
    public final OrionSelectGuestsV2ErrorBannerRawContent getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Nullable
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @Nullable
    public final String getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @Nullable
    public final String getIneligibleGuestSectionTitleAccessibility() {
        return this.ineligibleGuestSectionTitleAccessibility;
    }

    @Nullable
    public final Map<String, OrionIneligibleReasonRawContent> getIneligibleReasons() {
        return this.ineligibleReasons;
    }

    @Nullable
    public final OrionSelectLinkTicketCTA getLinkTicketCTA() {
        return this.linkTicketCTA;
    }

    @Nullable
    public final TextWithAccessibilityRawContent getMultipleParks() {
        return this.multipleParks;
    }

    @Nullable
    public final String getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @Nullable
    public final String getNonSelectedPartyTitleAccessibility() {
        return this.nonSelectedPartyTitleAccessibility;
    }

    @Nullable
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    public final String getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @Nullable
    public final String getSelectAllMessageAccessibility() {
        return this.selectAllMessageAccessibility;
    }

    @Nullable
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @Nullable
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @Nullable
    public final String getSelectedPartyTitleAccessibility() {
        return this.selectedPartyTitleAccessibility;
    }

    public int hashCode() {
        String str = this.screenTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.screenTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        TextWithAccessibilityRawContent textWithAccessibilityRawContent = this.multipleParks;
        int iHashCode3 = (iHashCode2 + (textWithAccessibilityRawContent == null ? 0 : textWithAccessibilityRawContent.hashCode())) * 31;
        String str3 = this.selectAllMessage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.selectAllMessageAccessibility;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.selectGuestAccessibility;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.emptySelectedPartyTitle;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.emptySelectedPartyTitleAccessibility;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.selectedPartyTitle;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.selectedPartyTitleAccessibility;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.nonSelectedPartyTitle;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.nonSelectedPartyTitleAccessibility;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.guestAddedAccessibilityAnnouncement;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.guestRemovedAccessibilityAnnouncement;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.ineligibleGuestSectionTitle;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.ineligibleGuestSectionTitleAccessibility;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Map<String, OrionIneligibleReasonRawContent> map = this.ineligibleReasons;
        int iHashCode17 = (iHashCode16 + (map == null ? 0 : map.hashCode())) * 31;
        String str16 = this.continueCTA;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.continueCTAAccessibility;
        int iHashCode19 = (iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        OrionSelectGuestsV2EmptyPartySectionRawContent orionSelectGuestsV2EmptyPartySectionRawContent = this.emptyPartySection;
        int iHashCode20 = (iHashCode19 + (orionSelectGuestsV2EmptyPartySectionRawContent == null ? 0 : orionSelectGuestsV2EmptyPartySectionRawContent.hashCode())) * 31;
        OrionSelectGuestsV2ErrorBannerRawContent orionSelectGuestsV2ErrorBannerRawContent = this.errorBanners;
        int iHashCode21 = (((iHashCode20 + (orionSelectGuestsV2ErrorBannerRawContent == null ? 0 : orionSelectGuestsV2ErrorBannerRawContent.hashCode())) * 31) + this.dialogs.hashCode()) * 31;
        OrionSelectLinkTicketCTA orionSelectLinkTicketCTA = this.linkTicketCTA;
        int iHashCode22 = (iHashCode21 + (orionSelectLinkTicketCTA == null ? 0 : orionSelectLinkTicketCTA.hashCode())) * 31;
        Map<String, OrionAdmissionTypeRawContent> map2 = this.admissionTypes;
        return iHashCode22 + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionGenieSelectGuestV2RawContent(screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", multipleParks=" + this.multipleParks + ", selectAllMessage=" + this.selectAllMessage + ", selectAllMessageAccessibility=" + this.selectAllMessageAccessibility + ", selectGuestAccessibility=" + this.selectGuestAccessibility + ", emptySelectedPartyTitle=" + this.emptySelectedPartyTitle + ", emptySelectedPartyTitleAccessibility=" + this.emptySelectedPartyTitleAccessibility + ", selectedPartyTitle=" + this.selectedPartyTitle + ", selectedPartyTitleAccessibility=" + this.selectedPartyTitleAccessibility + ", nonSelectedPartyTitle=" + this.nonSelectedPartyTitle + ", nonSelectedPartyTitleAccessibility=" + this.nonSelectedPartyTitleAccessibility + ", guestAddedAccessibilityAnnouncement=" + this.guestAddedAccessibilityAnnouncement + ", guestRemovedAccessibilityAnnouncement=" + this.guestRemovedAccessibilityAnnouncement + ", ineligibleGuestSectionTitle=" + this.ineligibleGuestSectionTitle + ", ineligibleGuestSectionTitleAccessibility=" + this.ineligibleGuestSectionTitleAccessibility + ", ineligibleReasons=" + this.ineligibleReasons + ", continueCTA=" + this.continueCTA + ", continueCTAAccessibility=" + this.continueCTAAccessibility + ", emptyPartySection=" + this.emptyPartySection + ", errorBanners=" + this.errorBanners + ", dialogs=" + this.dialogs + ", linkTicketCTA=" + this.linkTicketCTA + ", admissionTypes=" + this.admissionTypes + ")";
    }
}
