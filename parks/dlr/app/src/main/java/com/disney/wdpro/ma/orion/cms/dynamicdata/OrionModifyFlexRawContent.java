package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.raw.TipBoardContent;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0003 !\"B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent;", "", "modifyExperience", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent;", "reviewDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent;", "selectionConfirmed", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsSelectionConfirmedRawContent;", "selectGuest", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionFlexModsModifyPartyRawContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsSelectionConfirmedRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionFlexModsModifyPartyRawContent;)V", "getModifyExperience", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent;", "getReviewDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent;", "getSelectionConfirmed", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsSelectionConfirmedRawContent;", "getSelectGuest", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionFlexModsModifyPartyRawContent;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "OrionFlexModifyExperienceRawContent", "OrionFlexModsSelectionConfirmedRawContent", "OrionFlexModsReviewDetailsRawContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionModifyFlexRawContent {

    @Nullable
    private final OrionFlexModifyExperienceRawContent modifyExperience;

    @Nullable
    private final OrionFlexModsReviewDetailsRawContent reviewDetails;

    @Nullable
    private final OrionFlexModsModifyPartyRawContent selectGuest;

    @Nullable
    private final OrionFlexModsSelectionConfirmedRawContent selectionConfirmed;

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0006XYZ[\\]Bó\u0001\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b \u0010!J\u0017\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0017\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0017\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u009d\u0002\u0010Q\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÆ\u0001J\u0013\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020VHÖ\u0001J\t\u0010W\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001f\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010%R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010%R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010%R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010%R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b8\u0010.R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<¨\u0006^"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent;", "", "pullToRefreshStates", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$AccessibleCopy;", "screenTitle", "screenTitleAccessibility", "loadingMessage", "loadingMessageAccessibility", "closedExperienceStates", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "existingEntitlementWindow", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ExistingEntitlementRawContent;", "entitlementOfferGroups", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionEntitlementGroupRawContent;", "flexOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionOfferStatesRawContent;", "itemAccessibility", "legalDisclaimer", "legalDisclaimerAccessibility", "modifyExperienceSectionHeader", "modifyExperienceSectionHeaderAccessibility", "modifyTimeSectionHeader", "modifyTimeSectionHeaderAccessibility", "nextShowOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ModsNextShowOffer;", "standByOffer", "experienceLoadingFailedError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ExperiencesLoadingFailedError;", "noExperiences", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionModsModifyExperienceNoExperiences;", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ExistingEntitlementRawContent;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionOfferStatesRawContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ModsNextShowOffer;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionOfferStatesRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ExperiencesLoadingFailedError;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionModsModifyExperienceNoExperiences;)V", "getPullToRefreshStates", "()Ljava/util/Map;", "getScreenTitle", "()Ljava/lang/String;", "getScreenTitleAccessibility", "getLoadingMessage", "getLoadingMessageAccessibility", "getClosedExperienceStates", "getExistingEntitlementWindow", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ExistingEntitlementRawContent;", "getEntitlementOfferGroups", "getFlexOffer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionOfferStatesRawContent;", "getItemAccessibility", "getLegalDisclaimer", "getLegalDisclaimerAccessibility", "getModifyExperienceSectionHeader", "getModifyExperienceSectionHeaderAccessibility", "getModifyTimeSectionHeader", "getModifyTimeSectionHeaderAccessibility", "getNextShowOffer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ModsNextShowOffer;", "getStandByOffer", "getExperienceLoadingFailedError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ExperiencesLoadingFailedError;", "getNoExperiences", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionModsModifyExperienceNoExperiences;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "", "other", "hashCode", "", "toString", "ExistingEntitlementRawContent", "ModsNextShowOffer", "OrionModsModifyExperienceNoExperiences", "OrionOfferStatesRawContent", "ExperiencesLoadingFailedError", "OrionEntitlementGroupRawContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexModifyExperienceRawContent {

        @Nullable
        private final Map<String, OrionCmsTextWithIcon> closedExperienceStates;

        @Nullable
        private final Map<String, OrionEntitlementGroupRawContent> entitlementOfferGroups;

        @Nullable
        private final ExistingEntitlementRawContent existingEntitlementWindow;

        @Nullable
        private final ExperiencesLoadingFailedError experienceLoadingFailedError;

        @Nullable
        private final OrionOfferStatesRawContent flexOffer;

        @Nullable
        private final String itemAccessibility;

        @Nullable
        private final String legalDisclaimer;

        @Nullable
        private final String legalDisclaimerAccessibility;

        @Nullable
        private final String loadingMessage;

        @Nullable
        private final String loadingMessageAccessibility;

        @Nullable
        private final String modifyExperienceSectionHeader;

        @Nullable
        private final String modifyExperienceSectionHeaderAccessibility;

        @Nullable
        private final String modifyTimeSectionHeader;

        @Nullable
        private final String modifyTimeSectionHeaderAccessibility;

        @Nullable
        private final ModsNextShowOffer nextShowOffer;

        @Nullable
        private final OrionModsModifyExperienceNoExperiences noExperiences;

        @Nullable
        private final Map<String, TipBoardContent.AccessibleCopy> pullToRefreshStates;

        @Nullable
        private final String screenTitle;

        @Nullable
        private final String screenTitleAccessibility;

        @Nullable
        private final OrionOfferStatesRawContent standByOffer;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ExistingEntitlementRawContent;", "", "assetId", "", "message", "messageAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getMessage", "getMessageAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ExistingEntitlementRawContent {

            @Nullable
            private final String assetId;

            @Nullable
            private final String message;

            @Nullable
            private final String messageAccessibility;

            public ExistingEntitlementRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                this.assetId = str;
                this.message = str2;
                this.messageAccessibility = str3;
            }

            public static /* synthetic */ ExistingEntitlementRawContent copy$default(ExistingEntitlementRawContent existingEntitlementRawContent, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = existingEntitlementRawContent.assetId;
                }
                if ((i & 2) != 0) {
                    str2 = existingEntitlementRawContent.message;
                }
                if ((i & 4) != 0) {
                    str3 = existingEntitlementRawContent.messageAccessibility;
                }
                return existingEntitlementRawContent.copy(str, str2, str3);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMessageAccessibility() {
                return this.messageAccessibility;
            }

            @NotNull
            public final ExistingEntitlementRawContent copy(@Nullable String assetId, @Nullable String message, @Nullable String messageAccessibility) {
                return new ExistingEntitlementRawContent(assetId, message, messageAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExistingEntitlementRawContent)) {
                    return false;
                }
                ExistingEntitlementRawContent existingEntitlementRawContent = (ExistingEntitlementRawContent) other;
                return Intrinsics.areEqual(this.assetId, existingEntitlementRawContent.assetId) && Intrinsics.areEqual(this.message, existingEntitlementRawContent.message) && Intrinsics.areEqual(this.messageAccessibility, existingEntitlementRawContent.messageAccessibility);
            }

            @Nullable
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final String getMessageAccessibility() {
                return this.messageAccessibility;
            }

            public int hashCode() {
                String str = this.assetId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.message;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.messageAccessibility;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "ExistingEntitlementRawContent(assetId=" + this.assetId + ", message=" + this.message + ", messageAccessibility=" + this.messageAccessibility + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ExperiencesLoadingFailedError;", "", "assetId", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "retryLinkText", "retryLinkTextAccessibility", "title", "titleAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getDescription", "getDescriptionAccessibility", "getRetryLinkText", "getRetryLinkTextAccessibility", "getTitle", "getTitleAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ExperiencesLoadingFailedError {

            @Nullable
            private final String assetId;

            @Nullable
            private final String description;

            @Nullable
            private final String descriptionAccessibility;

            @Nullable
            private final String retryLinkText;

            @Nullable
            private final String retryLinkTextAccessibility;

            @Nullable
            private final String title;

            @Nullable
            private final String titleAccessibility;

            public ExperiencesLoadingFailedError(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
                this.assetId = str;
                this.description = str2;
                this.descriptionAccessibility = str3;
                this.retryLinkText = str4;
                this.retryLinkTextAccessibility = str5;
                this.title = str6;
                this.titleAccessibility = str7;
            }

            public static /* synthetic */ ExperiencesLoadingFailedError copy$default(ExperiencesLoadingFailedError experiencesLoadingFailedError, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = experiencesLoadingFailedError.assetId;
                }
                if ((i & 2) != 0) {
                    str2 = experiencesLoadingFailedError.description;
                }
                if ((i & 4) != 0) {
                    str3 = experiencesLoadingFailedError.descriptionAccessibility;
                }
                if ((i & 8) != 0) {
                    str4 = experiencesLoadingFailedError.retryLinkText;
                }
                if ((i & 16) != 0) {
                    str5 = experiencesLoadingFailedError.retryLinkTextAccessibility;
                }
                if ((i & 32) != 0) {
                    str6 = experiencesLoadingFailedError.title;
                }
                if ((i & 64) != 0) {
                    str7 = experiencesLoadingFailedError.titleAccessibility;
                }
                String str8 = str6;
                String str9 = str7;
                String str10 = str5;
                String str11 = str3;
                return experiencesLoadingFailedError.copy(str, str2, str11, str4, str10, str8, str9);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getDescriptionAccessibility() {
                return this.descriptionAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getRetryLinkText() {
                return this.retryLinkText;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getRetryLinkTextAccessibility() {
                return this.retryLinkTextAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @Nullable
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getTitleAccessibility() {
                return this.titleAccessibility;
            }

            @NotNull
            public final ExperiencesLoadingFailedError copy(@Nullable String assetId, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String retryLinkText, @Nullable String retryLinkTextAccessibility, @Nullable String title, @Nullable String titleAccessibility) {
                return new ExperiencesLoadingFailedError(assetId, description, descriptionAccessibility, retryLinkText, retryLinkTextAccessibility, title, titleAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExperiencesLoadingFailedError)) {
                    return false;
                }
                ExperiencesLoadingFailedError experiencesLoadingFailedError = (ExperiencesLoadingFailedError) other;
                return Intrinsics.areEqual(this.assetId, experiencesLoadingFailedError.assetId) && Intrinsics.areEqual(this.description, experiencesLoadingFailedError.description) && Intrinsics.areEqual(this.descriptionAccessibility, experiencesLoadingFailedError.descriptionAccessibility) && Intrinsics.areEqual(this.retryLinkText, experiencesLoadingFailedError.retryLinkText) && Intrinsics.areEqual(this.retryLinkTextAccessibility, experiencesLoadingFailedError.retryLinkTextAccessibility) && Intrinsics.areEqual(this.title, experiencesLoadingFailedError.title) && Intrinsics.areEqual(this.titleAccessibility, experiencesLoadingFailedError.titleAccessibility);
            }

            @Nullable
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final String getDescriptionAccessibility() {
                return this.descriptionAccessibility;
            }

            @Nullable
            public final String getRetryLinkText() {
                return this.retryLinkText;
            }

            @Nullable
            public final String getRetryLinkTextAccessibility() {
                return this.retryLinkTextAccessibility;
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
                String str = this.assetId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.description;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.descriptionAccessibility;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.retryLinkText;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.retryLinkTextAccessibility;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.title;
                int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
                String str7 = this.titleAccessibility;
                return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "ExperiencesLoadingFailedError(assetId=" + this.assetId + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", retryLinkText=" + this.retryLinkText + ", retryLinkTextAccessibility=" + this.retryLinkTextAccessibility + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$ModsNextShowOffer;", "", "title", "", "productTypeAssetId", "states", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$ButtonState;", "secondaryHeader", "secondaryHeaderNegative", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getProductTypeAssetId", "getStates", "()Ljava/util/Map;", "getSecondaryHeader", "getSecondaryHeaderNegative", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ModsNextShowOffer {

            @Nullable
            private final String productTypeAssetId;

            @Nullable
            private final String secondaryHeader;

            @Nullable
            private final String secondaryHeaderNegative;

            @Nullable
            private final Map<String, TipBoardContent.ButtonState> states;

            @Nullable
            private final String title;

            public ModsNextShowOffer(@Nullable String str, @Nullable String str2, @Nullable Map<String, TipBoardContent.ButtonState> map, @Nullable String str3, @Nullable String str4) {
                this.title = str;
                this.productTypeAssetId = str2;
                this.states = map;
                this.secondaryHeader = str3;
                this.secondaryHeaderNegative = str4;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ModsNextShowOffer copy$default(ModsNextShowOffer modsNextShowOffer, String str, String str2, Map map, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = modsNextShowOffer.title;
                }
                if ((i & 2) != 0) {
                    str2 = modsNextShowOffer.productTypeAssetId;
                }
                if ((i & 4) != 0) {
                    map = modsNextShowOffer.states;
                }
                if ((i & 8) != 0) {
                    str3 = modsNextShowOffer.secondaryHeader;
                }
                if ((i & 16) != 0) {
                    str4 = modsNextShowOffer.secondaryHeaderNegative;
                }
                String str5 = str4;
                Map map2 = map;
                return modsNextShowOffer.copy(str, str2, map2, str3, str5);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getProductTypeAssetId() {
                return this.productTypeAssetId;
            }

            @Nullable
            public final Map<String, TipBoardContent.ButtonState> component3() {
                return this.states;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getSecondaryHeader() {
                return this.secondaryHeader;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getSecondaryHeaderNegative() {
                return this.secondaryHeaderNegative;
            }

            @NotNull
            public final ModsNextShowOffer copy(@Nullable String title, @Nullable String productTypeAssetId, @Nullable Map<String, TipBoardContent.ButtonState> states, @Nullable String secondaryHeader, @Nullable String secondaryHeaderNegative) {
                return new ModsNextShowOffer(title, productTypeAssetId, states, secondaryHeader, secondaryHeaderNegative);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ModsNextShowOffer)) {
                    return false;
                }
                ModsNextShowOffer modsNextShowOffer = (ModsNextShowOffer) other;
                return Intrinsics.areEqual(this.title, modsNextShowOffer.title) && Intrinsics.areEqual(this.productTypeAssetId, modsNextShowOffer.productTypeAssetId) && Intrinsics.areEqual(this.states, modsNextShowOffer.states) && Intrinsics.areEqual(this.secondaryHeader, modsNextShowOffer.secondaryHeader) && Intrinsics.areEqual(this.secondaryHeaderNegative, modsNextShowOffer.secondaryHeaderNegative);
            }

            @Nullable
            public final String getProductTypeAssetId() {
                return this.productTypeAssetId;
            }

            @Nullable
            public final String getSecondaryHeader() {
                return this.secondaryHeader;
            }

            @Nullable
            public final String getSecondaryHeaderNegative() {
                return this.secondaryHeaderNegative;
            }

            @Nullable
            public final Map<String, TipBoardContent.ButtonState> getStates() {
                return this.states;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.productTypeAssetId;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                Map<String, TipBoardContent.ButtonState> map = this.states;
                int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
                String str3 = this.secondaryHeader;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.secondaryHeaderNegative;
                return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "ModsNextShowOffer(title=" + this.title + ", productTypeAssetId=" + this.productTypeAssetId + ", states=" + this.states + ", secondaryHeader=" + this.secondaryHeader + ", secondaryHeaderNegative=" + this.secondaryHeaderNegative + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionEntitlementGroupRawContent;", "", "moreSectionHeader", "", "moreSectionHeaderAccessibility", "preferredSectionHeader", "preferredSectionHeaderAccessibility", "unavailableSectionHeader", "unavailableSectionHeaderAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMoreSectionHeader", "()Ljava/lang/String;", "getMoreSectionHeaderAccessibility", "getPreferredSectionHeader", "getPreferredSectionHeaderAccessibility", "getUnavailableSectionHeader", "getUnavailableSectionHeaderAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionEntitlementGroupRawContent {

            @Nullable
            private final String moreSectionHeader;

            @Nullable
            private final String moreSectionHeaderAccessibility;

            @Nullable
            private final String preferredSectionHeader;

            @Nullable
            private final String preferredSectionHeaderAccessibility;

            @Nullable
            private final String unavailableSectionHeader;

            @Nullable
            private final String unavailableSectionHeaderAccessibility;

            public OrionEntitlementGroupRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
                this.moreSectionHeader = str;
                this.moreSectionHeaderAccessibility = str2;
                this.preferredSectionHeader = str3;
                this.preferredSectionHeaderAccessibility = str4;
                this.unavailableSectionHeader = str5;
                this.unavailableSectionHeaderAccessibility = str6;
            }

            public static /* synthetic */ OrionEntitlementGroupRawContent copy$default(OrionEntitlementGroupRawContent orionEntitlementGroupRawContent, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionEntitlementGroupRawContent.moreSectionHeader;
                }
                if ((i & 2) != 0) {
                    str2 = orionEntitlementGroupRawContent.moreSectionHeaderAccessibility;
                }
                if ((i & 4) != 0) {
                    str3 = orionEntitlementGroupRawContent.preferredSectionHeader;
                }
                if ((i & 8) != 0) {
                    str4 = orionEntitlementGroupRawContent.preferredSectionHeaderAccessibility;
                }
                if ((i & 16) != 0) {
                    str5 = orionEntitlementGroupRawContent.unavailableSectionHeader;
                }
                if ((i & 32) != 0) {
                    str6 = orionEntitlementGroupRawContent.unavailableSectionHeaderAccessibility;
                }
                String str7 = str5;
                String str8 = str6;
                return orionEntitlementGroupRawContent.copy(str, str2, str3, str4, str7, str8);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMoreSectionHeader() {
                return this.moreSectionHeader;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMoreSectionHeaderAccessibility() {
                return this.moreSectionHeaderAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getPreferredSectionHeader() {
                return this.preferredSectionHeader;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getPreferredSectionHeaderAccessibility() {
                return this.preferredSectionHeaderAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getUnavailableSectionHeader() {
                return this.unavailableSectionHeader;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getUnavailableSectionHeaderAccessibility() {
                return this.unavailableSectionHeaderAccessibility;
            }

            @NotNull
            public final OrionEntitlementGroupRawContent copy(@Nullable String moreSectionHeader, @Nullable String moreSectionHeaderAccessibility, @Nullable String preferredSectionHeader, @Nullable String preferredSectionHeaderAccessibility, @Nullable String unavailableSectionHeader, @Nullable String unavailableSectionHeaderAccessibility) {
                return new OrionEntitlementGroupRawContent(moreSectionHeader, moreSectionHeaderAccessibility, preferredSectionHeader, preferredSectionHeaderAccessibility, unavailableSectionHeader, unavailableSectionHeaderAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionEntitlementGroupRawContent)) {
                    return false;
                }
                OrionEntitlementGroupRawContent orionEntitlementGroupRawContent = (OrionEntitlementGroupRawContent) other;
                return Intrinsics.areEqual(this.moreSectionHeader, orionEntitlementGroupRawContent.moreSectionHeader) && Intrinsics.areEqual(this.moreSectionHeaderAccessibility, orionEntitlementGroupRawContent.moreSectionHeaderAccessibility) && Intrinsics.areEqual(this.preferredSectionHeader, orionEntitlementGroupRawContent.preferredSectionHeader) && Intrinsics.areEqual(this.preferredSectionHeaderAccessibility, orionEntitlementGroupRawContent.preferredSectionHeaderAccessibility) && Intrinsics.areEqual(this.unavailableSectionHeader, orionEntitlementGroupRawContent.unavailableSectionHeader) && Intrinsics.areEqual(this.unavailableSectionHeaderAccessibility, orionEntitlementGroupRawContent.unavailableSectionHeaderAccessibility);
            }

            @Nullable
            public final String getMoreSectionHeader() {
                return this.moreSectionHeader;
            }

            @Nullable
            public final String getMoreSectionHeaderAccessibility() {
                return this.moreSectionHeaderAccessibility;
            }

            @Nullable
            public final String getPreferredSectionHeader() {
                return this.preferredSectionHeader;
            }

            @Nullable
            public final String getPreferredSectionHeaderAccessibility() {
                return this.preferredSectionHeaderAccessibility;
            }

            @Nullable
            public final String getUnavailableSectionHeader() {
                return this.unavailableSectionHeader;
            }

            @Nullable
            public final String getUnavailableSectionHeaderAccessibility() {
                return this.unavailableSectionHeaderAccessibility;
            }

            public int hashCode() {
                String str = this.moreSectionHeader;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.moreSectionHeaderAccessibility;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.preferredSectionHeader;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.preferredSectionHeaderAccessibility;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.unavailableSectionHeader;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.unavailableSectionHeaderAccessibility;
                return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionEntitlementGroupRawContent(moreSectionHeader=" + this.moreSectionHeader + ", moreSectionHeaderAccessibility=" + this.moreSectionHeaderAccessibility + ", preferredSectionHeader=" + this.preferredSectionHeader + ", preferredSectionHeaderAccessibility=" + this.preferredSectionHeaderAccessibility + ", unavailableSectionHeader=" + this.unavailableSectionHeader + ", unavailableSectionHeaderAccessibility=" + this.unavailableSectionHeaderAccessibility + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionModsModifyExperienceNoExperiences;", "", "assetId", "", "message", "messageAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getMessage", "getMessageAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionModsModifyExperienceNoExperiences {

            @Nullable
            private final String assetId;

            @Nullable
            private final String message;

            @Nullable
            private final String messageAccessibility;

            public OrionModsModifyExperienceNoExperiences(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                this.assetId = str;
                this.message = str2;
                this.messageAccessibility = str3;
            }

            public static /* synthetic */ OrionModsModifyExperienceNoExperiences copy$default(OrionModsModifyExperienceNoExperiences orionModsModifyExperienceNoExperiences, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionModsModifyExperienceNoExperiences.assetId;
                }
                if ((i & 2) != 0) {
                    str2 = orionModsModifyExperienceNoExperiences.message;
                }
                if ((i & 4) != 0) {
                    str3 = orionModsModifyExperienceNoExperiences.messageAccessibility;
                }
                return orionModsModifyExperienceNoExperiences.copy(str, str2, str3);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMessageAccessibility() {
                return this.messageAccessibility;
            }

            @NotNull
            public final OrionModsModifyExperienceNoExperiences copy(@Nullable String assetId, @Nullable String message, @Nullable String messageAccessibility) {
                return new OrionModsModifyExperienceNoExperiences(assetId, message, messageAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionModsModifyExperienceNoExperiences)) {
                    return false;
                }
                OrionModsModifyExperienceNoExperiences orionModsModifyExperienceNoExperiences = (OrionModsModifyExperienceNoExperiences) other;
                return Intrinsics.areEqual(this.assetId, orionModsModifyExperienceNoExperiences.assetId) && Intrinsics.areEqual(this.message, orionModsModifyExperienceNoExperiences.message) && Intrinsics.areEqual(this.messageAccessibility, orionModsModifyExperienceNoExperiences.messageAccessibility);
            }

            @Nullable
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final String getMessageAccessibility() {
                return this.messageAccessibility;
            }

            public int hashCode() {
                String str = this.assetId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.message;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.messageAccessibility;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionModsModifyExperienceNoExperiences(assetId=" + this.assetId + ", message=" + this.message + ", messageAccessibility=" + this.messageAccessibility + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B'\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionOfferStatesRawContent;", "", "states", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionOfferStatesRawContent$OrionModFlexOfferStateRawContent;", "title", "<init>", "(Ljava/util/Map;Ljava/lang/String;)V", "getStates", "()Ljava/util/Map;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionModFlexOfferStateRawContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionOfferStatesRawContent {

            @Nullable
            private final Map<String, OrionModFlexOfferStateRawContent> states;

            @Nullable
            private final String title;

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent$OrionOfferStatesRawContent$OrionModFlexOfferStateRawContent;", "", "accessibility", "", "linkText", "stateText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getLinkText", "getStateText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class OrionModFlexOfferStateRawContent {

                @Nullable
                private final String accessibility;

                @Nullable
                private final String linkText;

                @Nullable
                private final String stateText;

                public OrionModFlexOfferStateRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                    this.accessibility = str;
                    this.linkText = str2;
                    this.stateText = str3;
                }

                public static /* synthetic */ OrionModFlexOfferStateRawContent copy$default(OrionModFlexOfferStateRawContent orionModFlexOfferStateRawContent, String str, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = orionModFlexOfferStateRawContent.accessibility;
                    }
                    if ((i & 2) != 0) {
                        str2 = orionModFlexOfferStateRawContent.linkText;
                    }
                    if ((i & 4) != 0) {
                        str3 = orionModFlexOfferStateRawContent.stateText;
                    }
                    return orionModFlexOfferStateRawContent.copy(str, str2, str3);
                }

                @Nullable
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getAccessibility() {
                    return this.accessibility;
                }

                @Nullable
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getLinkText() {
                    return this.linkText;
                }

                @Nullable
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getStateText() {
                    return this.stateText;
                }

                @NotNull
                public final OrionModFlexOfferStateRawContent copy(@Nullable String accessibility, @Nullable String linkText, @Nullable String stateText) {
                    return new OrionModFlexOfferStateRawContent(accessibility, linkText, stateText);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof OrionModFlexOfferStateRawContent)) {
                        return false;
                    }
                    OrionModFlexOfferStateRawContent orionModFlexOfferStateRawContent = (OrionModFlexOfferStateRawContent) other;
                    return Intrinsics.areEqual(this.accessibility, orionModFlexOfferStateRawContent.accessibility) && Intrinsics.areEqual(this.linkText, orionModFlexOfferStateRawContent.linkText) && Intrinsics.areEqual(this.stateText, orionModFlexOfferStateRawContent.stateText);
                }

                @Nullable
                public final String getAccessibility() {
                    return this.accessibility;
                }

                @Nullable
                public final String getLinkText() {
                    return this.linkText;
                }

                @Nullable
                public final String getStateText() {
                    return this.stateText;
                }

                public int hashCode() {
                    String str = this.accessibility;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.linkText;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.stateText;
                    return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "OrionModFlexOfferStateRawContent(accessibility=" + this.accessibility + ", linkText=" + this.linkText + ", stateText=" + this.stateText + ")";
                }
            }

            public OrionOfferStatesRawContent(@Nullable Map<String, OrionModFlexOfferStateRawContent> map, @Nullable String str) {
                this.states = map;
                this.title = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OrionOfferStatesRawContent copy$default(OrionOfferStatesRawContent orionOfferStatesRawContent, Map map, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = orionOfferStatesRawContent.states;
                }
                if ((i & 2) != 0) {
                    str = orionOfferStatesRawContent.title;
                }
                return orionOfferStatesRawContent.copy(map, str);
            }

            @Nullable
            public final Map<String, OrionModFlexOfferStateRawContent> component1() {
                return this.states;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            public final OrionOfferStatesRawContent copy(@Nullable Map<String, OrionModFlexOfferStateRawContent> states, @Nullable String title) {
                return new OrionOfferStatesRawContent(states, title);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionOfferStatesRawContent)) {
                    return false;
                }
                OrionOfferStatesRawContent orionOfferStatesRawContent = (OrionOfferStatesRawContent) other;
                return Intrinsics.areEqual(this.states, orionOfferStatesRawContent.states) && Intrinsics.areEqual(this.title, orionOfferStatesRawContent.title);
            }

            @Nullable
            public final Map<String, OrionModFlexOfferStateRawContent> getStates() {
                return this.states;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                Map<String, OrionModFlexOfferStateRawContent> map = this.states;
                int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
                String str = this.title;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionOfferStatesRawContent(states=" + this.states + ", title=" + this.title + ")";
            }
        }

        public OrionFlexModifyExperienceRawContent(@Nullable Map<String, TipBoardContent.AccessibleCopy> map, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Map<String, OrionCmsTextWithIcon> map2, @Nullable ExistingEntitlementRawContent existingEntitlementRawContent, @Nullable Map<String, OrionEntitlementGroupRawContent> map3, @Nullable OrionOfferStatesRawContent orionOfferStatesRawContent, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable ModsNextShowOffer modsNextShowOffer, @Nullable OrionOfferStatesRawContent orionOfferStatesRawContent2, @Nullable ExperiencesLoadingFailedError experiencesLoadingFailedError, @Nullable OrionModsModifyExperienceNoExperiences orionModsModifyExperienceNoExperiences) {
            this.pullToRefreshStates = map;
            this.screenTitle = str;
            this.screenTitleAccessibility = str2;
            this.loadingMessage = str3;
            this.loadingMessageAccessibility = str4;
            this.closedExperienceStates = map2;
            this.existingEntitlementWindow = existingEntitlementRawContent;
            this.entitlementOfferGroups = map3;
            this.flexOffer = orionOfferStatesRawContent;
            this.itemAccessibility = str5;
            this.legalDisclaimer = str6;
            this.legalDisclaimerAccessibility = str7;
            this.modifyExperienceSectionHeader = str8;
            this.modifyExperienceSectionHeaderAccessibility = str9;
            this.modifyTimeSectionHeader = str10;
            this.modifyTimeSectionHeaderAccessibility = str11;
            this.nextShowOffer = modsNextShowOffer;
            this.standByOffer = orionOfferStatesRawContent2;
            this.experienceLoadingFailedError = experiencesLoadingFailedError;
            this.noExperiences = orionModsModifyExperienceNoExperiences;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionFlexModifyExperienceRawContent copy$default(OrionFlexModifyExperienceRawContent orionFlexModifyExperienceRawContent, Map map, String str, String str2, String str3, String str4, Map map2, ExistingEntitlementRawContent existingEntitlementRawContent, Map map3, OrionOfferStatesRawContent orionOfferStatesRawContent, String str5, String str6, String str7, String str8, String str9, String str10, String str11, ModsNextShowOffer modsNextShowOffer, OrionOfferStatesRawContent orionOfferStatesRawContent2, ExperiencesLoadingFailedError experiencesLoadingFailedError, OrionModsModifyExperienceNoExperiences orionModsModifyExperienceNoExperiences, int i, Object obj) {
            OrionModsModifyExperienceNoExperiences orionModsModifyExperienceNoExperiences2;
            ExperiencesLoadingFailedError experiencesLoadingFailedError2;
            Map map4 = (i & 1) != 0 ? orionFlexModifyExperienceRawContent.pullToRefreshStates : map;
            String str12 = (i & 2) != 0 ? orionFlexModifyExperienceRawContent.screenTitle : str;
            String str13 = (i & 4) != 0 ? orionFlexModifyExperienceRawContent.screenTitleAccessibility : str2;
            String str14 = (i & 8) != 0 ? orionFlexModifyExperienceRawContent.loadingMessage : str3;
            String str15 = (i & 16) != 0 ? orionFlexModifyExperienceRawContent.loadingMessageAccessibility : str4;
            Map map5 = (i & 32) != 0 ? orionFlexModifyExperienceRawContent.closedExperienceStates : map2;
            ExistingEntitlementRawContent existingEntitlementRawContent2 = (i & 64) != 0 ? orionFlexModifyExperienceRawContent.existingEntitlementWindow : existingEntitlementRawContent;
            Map map6 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? orionFlexModifyExperienceRawContent.entitlementOfferGroups : map3;
            OrionOfferStatesRawContent orionOfferStatesRawContent3 = (i & 256) != 0 ? orionFlexModifyExperienceRawContent.flexOffer : orionOfferStatesRawContent;
            String str16 = (i & 512) != 0 ? orionFlexModifyExperienceRawContent.itemAccessibility : str5;
            String str17 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionFlexModifyExperienceRawContent.legalDisclaimer : str6;
            String str18 = (i & 2048) != 0 ? orionFlexModifyExperienceRawContent.legalDisclaimerAccessibility : str7;
            String str19 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionFlexModifyExperienceRawContent.modifyExperienceSectionHeader : str8;
            String str20 = (i & 8192) != 0 ? orionFlexModifyExperienceRawContent.modifyExperienceSectionHeaderAccessibility : str9;
            Map map7 = map4;
            String str21 = (i & 16384) != 0 ? orionFlexModifyExperienceRawContent.modifyTimeSectionHeader : str10;
            String str22 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionFlexModifyExperienceRawContent.modifyTimeSectionHeaderAccessibility : str11;
            ModsNextShowOffer modsNextShowOffer2 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? orionFlexModifyExperienceRawContent.nextShowOffer : modsNextShowOffer;
            OrionOfferStatesRawContent orionOfferStatesRawContent4 = (i & 131072) != 0 ? orionFlexModifyExperienceRawContent.standByOffer : orionOfferStatesRawContent2;
            ExperiencesLoadingFailedError experiencesLoadingFailedError3 = (i & 262144) != 0 ? orionFlexModifyExperienceRawContent.experienceLoadingFailedError : experiencesLoadingFailedError;
            if ((i & 524288) != 0) {
                experiencesLoadingFailedError2 = experiencesLoadingFailedError3;
                orionModsModifyExperienceNoExperiences2 = orionFlexModifyExperienceRawContent.noExperiences;
            } else {
                orionModsModifyExperienceNoExperiences2 = orionModsModifyExperienceNoExperiences;
                experiencesLoadingFailedError2 = experiencesLoadingFailedError3;
            }
            return orionFlexModifyExperienceRawContent.copy(map7, str12, str13, str14, str15, map5, existingEntitlementRawContent2, map6, orionOfferStatesRawContent3, str16, str17, str18, str19, str20, str21, str22, modsNextShowOffer2, orionOfferStatesRawContent4, experiencesLoadingFailedError2, orionModsModifyExperienceNoExperiences2);
        }

        @Nullable
        public final Map<String, TipBoardContent.AccessibleCopy> component1() {
            return this.pullToRefreshStates;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getItemAccessibility() {
            return this.itemAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getLegalDisclaimer() {
            return this.legalDisclaimer;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getLegalDisclaimerAccessibility() {
            return this.legalDisclaimerAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getModifyExperienceSectionHeader() {
            return this.modifyExperienceSectionHeader;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getModifyExperienceSectionHeaderAccessibility() {
            return this.modifyExperienceSectionHeaderAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getModifyTimeSectionHeader() {
            return this.modifyTimeSectionHeader;
        }

        @Nullable
        /* JADX INFO: renamed from: component16, reason: from getter */
        public final String getModifyTimeSectionHeaderAccessibility() {
            return this.modifyTimeSectionHeaderAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component17, reason: from getter */
        public final ModsNextShowOffer getNextShowOffer() {
            return this.nextShowOffer;
        }

        @Nullable
        /* JADX INFO: renamed from: component18, reason: from getter */
        public final OrionOfferStatesRawContent getStandByOffer() {
            return this.standByOffer;
        }

        @Nullable
        /* JADX INFO: renamed from: component19, reason: from getter */
        public final ExperiencesLoadingFailedError getExperienceLoadingFailedError() {
            return this.experienceLoadingFailedError;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component20, reason: from getter */
        public final OrionModsModifyExperienceNoExperiences getNoExperiences() {
            return this.noExperiences;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getScreenTitleAccessibility() {
            return this.screenTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLoadingMessage() {
            return this.loadingMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getLoadingMessageAccessibility() {
            return this.loadingMessageAccessibility;
        }

        @Nullable
        public final Map<String, OrionCmsTextWithIcon> component6() {
            return this.closedExperienceStates;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final ExistingEntitlementRawContent getExistingEntitlementWindow() {
            return this.existingEntitlementWindow;
        }

        @Nullable
        public final Map<String, OrionEntitlementGroupRawContent> component8() {
            return this.entitlementOfferGroups;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final OrionOfferStatesRawContent getFlexOffer() {
            return this.flexOffer;
        }

        @NotNull
        public final OrionFlexModifyExperienceRawContent copy(@Nullable Map<String, TipBoardContent.AccessibleCopy> pullToRefreshStates, @Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable String loadingMessage, @Nullable String loadingMessageAccessibility, @Nullable Map<String, OrionCmsTextWithIcon> closedExperienceStates, @Nullable ExistingEntitlementRawContent existingEntitlementWindow, @Nullable Map<String, OrionEntitlementGroupRawContent> entitlementOfferGroups, @Nullable OrionOfferStatesRawContent flexOffer, @Nullable String itemAccessibility, @Nullable String legalDisclaimer, @Nullable String legalDisclaimerAccessibility, @Nullable String modifyExperienceSectionHeader, @Nullable String modifyExperienceSectionHeaderAccessibility, @Nullable String modifyTimeSectionHeader, @Nullable String modifyTimeSectionHeaderAccessibility, @Nullable ModsNextShowOffer nextShowOffer, @Nullable OrionOfferStatesRawContent standByOffer, @Nullable ExperiencesLoadingFailedError experienceLoadingFailedError, @Nullable OrionModsModifyExperienceNoExperiences noExperiences) {
            return new OrionFlexModifyExperienceRawContent(pullToRefreshStates, screenTitle, screenTitleAccessibility, loadingMessage, loadingMessageAccessibility, closedExperienceStates, existingEntitlementWindow, entitlementOfferGroups, flexOffer, itemAccessibility, legalDisclaimer, legalDisclaimerAccessibility, modifyExperienceSectionHeader, modifyExperienceSectionHeaderAccessibility, modifyTimeSectionHeader, modifyTimeSectionHeaderAccessibility, nextShowOffer, standByOffer, experienceLoadingFailedError, noExperiences);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexModifyExperienceRawContent)) {
                return false;
            }
            OrionFlexModifyExperienceRawContent orionFlexModifyExperienceRawContent = (OrionFlexModifyExperienceRawContent) other;
            return Intrinsics.areEqual(this.pullToRefreshStates, orionFlexModifyExperienceRawContent.pullToRefreshStates) && Intrinsics.areEqual(this.screenTitle, orionFlexModifyExperienceRawContent.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, orionFlexModifyExperienceRawContent.screenTitleAccessibility) && Intrinsics.areEqual(this.loadingMessage, orionFlexModifyExperienceRawContent.loadingMessage) && Intrinsics.areEqual(this.loadingMessageAccessibility, orionFlexModifyExperienceRawContent.loadingMessageAccessibility) && Intrinsics.areEqual(this.closedExperienceStates, orionFlexModifyExperienceRawContent.closedExperienceStates) && Intrinsics.areEqual(this.existingEntitlementWindow, orionFlexModifyExperienceRawContent.existingEntitlementWindow) && Intrinsics.areEqual(this.entitlementOfferGroups, orionFlexModifyExperienceRawContent.entitlementOfferGroups) && Intrinsics.areEqual(this.flexOffer, orionFlexModifyExperienceRawContent.flexOffer) && Intrinsics.areEqual(this.itemAccessibility, orionFlexModifyExperienceRawContent.itemAccessibility) && Intrinsics.areEqual(this.legalDisclaimer, orionFlexModifyExperienceRawContent.legalDisclaimer) && Intrinsics.areEqual(this.legalDisclaimerAccessibility, orionFlexModifyExperienceRawContent.legalDisclaimerAccessibility) && Intrinsics.areEqual(this.modifyExperienceSectionHeader, orionFlexModifyExperienceRawContent.modifyExperienceSectionHeader) && Intrinsics.areEqual(this.modifyExperienceSectionHeaderAccessibility, orionFlexModifyExperienceRawContent.modifyExperienceSectionHeaderAccessibility) && Intrinsics.areEqual(this.modifyTimeSectionHeader, orionFlexModifyExperienceRawContent.modifyTimeSectionHeader) && Intrinsics.areEqual(this.modifyTimeSectionHeaderAccessibility, orionFlexModifyExperienceRawContent.modifyTimeSectionHeaderAccessibility) && Intrinsics.areEqual(this.nextShowOffer, orionFlexModifyExperienceRawContent.nextShowOffer) && Intrinsics.areEqual(this.standByOffer, orionFlexModifyExperienceRawContent.standByOffer) && Intrinsics.areEqual(this.experienceLoadingFailedError, orionFlexModifyExperienceRawContent.experienceLoadingFailedError) && Intrinsics.areEqual(this.noExperiences, orionFlexModifyExperienceRawContent.noExperiences);
        }

        @Nullable
        public final Map<String, OrionCmsTextWithIcon> getClosedExperienceStates() {
            return this.closedExperienceStates;
        }

        @Nullable
        public final Map<String, OrionEntitlementGroupRawContent> getEntitlementOfferGroups() {
            return this.entitlementOfferGroups;
        }

        @Nullable
        public final ExistingEntitlementRawContent getExistingEntitlementWindow() {
            return this.existingEntitlementWindow;
        }

        @Nullable
        public final ExperiencesLoadingFailedError getExperienceLoadingFailedError() {
            return this.experienceLoadingFailedError;
        }

        @Nullable
        public final OrionOfferStatesRawContent getFlexOffer() {
            return this.flexOffer;
        }

        @Nullable
        public final String getItemAccessibility() {
            return this.itemAccessibility;
        }

        @Nullable
        public final String getLegalDisclaimer() {
            return this.legalDisclaimer;
        }

        @Nullable
        public final String getLegalDisclaimerAccessibility() {
            return this.legalDisclaimerAccessibility;
        }

        @Nullable
        public final String getLoadingMessage() {
            return this.loadingMessage;
        }

        @Nullable
        public final String getLoadingMessageAccessibility() {
            return this.loadingMessageAccessibility;
        }

        @Nullable
        public final String getModifyExperienceSectionHeader() {
            return this.modifyExperienceSectionHeader;
        }

        @Nullable
        public final String getModifyExperienceSectionHeaderAccessibility() {
            return this.modifyExperienceSectionHeaderAccessibility;
        }

        @Nullable
        public final String getModifyTimeSectionHeader() {
            return this.modifyTimeSectionHeader;
        }

        @Nullable
        public final String getModifyTimeSectionHeaderAccessibility() {
            return this.modifyTimeSectionHeaderAccessibility;
        }

        @Nullable
        public final ModsNextShowOffer getNextShowOffer() {
            return this.nextShowOffer;
        }

        @Nullable
        public final OrionModsModifyExperienceNoExperiences getNoExperiences() {
            return this.noExperiences;
        }

        @Nullable
        public final Map<String, TipBoardContent.AccessibleCopy> getPullToRefreshStates() {
            return this.pullToRefreshStates;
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
        public final OrionOfferStatesRawContent getStandByOffer() {
            return this.standByOffer;
        }

        public int hashCode() {
            Map<String, TipBoardContent.AccessibleCopy> map = this.pullToRefreshStates;
            int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
            String str = this.screenTitle;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.screenTitleAccessibility;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.loadingMessage;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.loadingMessageAccessibility;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Map<String, OrionCmsTextWithIcon> map2 = this.closedExperienceStates;
            int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
            ExistingEntitlementRawContent existingEntitlementRawContent = this.existingEntitlementWindow;
            int iHashCode7 = (iHashCode6 + (existingEntitlementRawContent == null ? 0 : existingEntitlementRawContent.hashCode())) * 31;
            Map<String, OrionEntitlementGroupRawContent> map3 = this.entitlementOfferGroups;
            int iHashCode8 = (iHashCode7 + (map3 == null ? 0 : map3.hashCode())) * 31;
            OrionOfferStatesRawContent orionOfferStatesRawContent = this.flexOffer;
            int iHashCode9 = (iHashCode8 + (orionOfferStatesRawContent == null ? 0 : orionOfferStatesRawContent.hashCode())) * 31;
            String str5 = this.itemAccessibility;
            int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.legalDisclaimer;
            int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.legalDisclaimerAccessibility;
            int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.modifyExperienceSectionHeader;
            int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.modifyExperienceSectionHeaderAccessibility;
            int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.modifyTimeSectionHeader;
            int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.modifyTimeSectionHeaderAccessibility;
            int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
            ModsNextShowOffer modsNextShowOffer = this.nextShowOffer;
            int iHashCode17 = (iHashCode16 + (modsNextShowOffer == null ? 0 : modsNextShowOffer.hashCode())) * 31;
            OrionOfferStatesRawContent orionOfferStatesRawContent2 = this.standByOffer;
            int iHashCode18 = (iHashCode17 + (orionOfferStatesRawContent2 == null ? 0 : orionOfferStatesRawContent2.hashCode())) * 31;
            ExperiencesLoadingFailedError experiencesLoadingFailedError = this.experienceLoadingFailedError;
            int iHashCode19 = (iHashCode18 + (experiencesLoadingFailedError == null ? 0 : experiencesLoadingFailedError.hashCode())) * 31;
            OrionModsModifyExperienceNoExperiences orionModsModifyExperienceNoExperiences = this.noExperiences;
            return iHashCode19 + (orionModsModifyExperienceNoExperiences != null ? orionModsModifyExperienceNoExperiences.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionFlexModifyExperienceRawContent(pullToRefreshStates=" + this.pullToRefreshStates + ", screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", loadingMessage=" + this.loadingMessage + ", loadingMessageAccessibility=" + this.loadingMessageAccessibility + ", closedExperienceStates=" + this.closedExperienceStates + ", existingEntitlementWindow=" + this.existingEntitlementWindow + ", entitlementOfferGroups=" + this.entitlementOfferGroups + ", flexOffer=" + this.flexOffer + ", itemAccessibility=" + this.itemAccessibility + ", legalDisclaimer=" + this.legalDisclaimer + ", legalDisclaimerAccessibility=" + this.legalDisclaimerAccessibility + ", modifyExperienceSectionHeader=" + this.modifyExperienceSectionHeader + ", modifyExperienceSectionHeaderAccessibility=" + this.modifyExperienceSectionHeaderAccessibility + ", modifyTimeSectionHeader=" + this.modifyTimeSectionHeader + ", modifyTimeSectionHeaderAccessibility=" + this.modifyTimeSectionHeaderAccessibility + ", nextShowOffer=" + this.nextShowOffer + ", standByOffer=" + this.standByOffer + ", experienceLoadingFailedError=" + this.experienceLoadingFailedError + ", noExperiences=" + this.noExperiences + ")";
        }
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0007PQRSTUVBÉ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0016\u0018\u00010\t\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0017\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0016\u0018\u00010\tHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u001cHÆ\u0003Jí\u0001\u0010I\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0016\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÆ\u0001J\u0013\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020NHÖ\u0001J\t\u0010O\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0016\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006W"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent;", "", "continueButtonCta", "", "continueButtonCtaAccessibility", "heightRequirementAccessibility", "ineligibleGuestSectionTitle", "ineligibleGuestSectionTitleAccessibility", "ineligibleReasons", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewIneligibleReason;", "newEntitlementSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsNewEntitlementSectionRawContent;", "partySection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewPartySection;", "redeemWindow", "redeemWindowAccessibility", "originalExperienceSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewOriginalExperienceSection;", "otherPlansSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewOtherPlansSection;", "offerTimeState", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "screenTitle", "screenTitleAccessibility", "soldOutError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewSoldOutState;", "offerNotAvailableError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$ModsOfferNotAvailableError;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsNewEntitlementSectionRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewPartySection;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewOriginalExperienceSection;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewOtherPlansSection;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewSoldOutState;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$ModsOfferNotAvailableError;)V", "getContinueButtonCta", "()Ljava/lang/String;", "getContinueButtonCtaAccessibility", "getHeightRequirementAccessibility", "getIneligibleGuestSectionTitle", "getIneligibleGuestSectionTitleAccessibility", "getIneligibleReasons", "()Ljava/util/Map;", "getNewEntitlementSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsNewEntitlementSectionRawContent;", "getPartySection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewPartySection;", "getRedeemWindow", "getRedeemWindowAccessibility", "getOriginalExperienceSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewOriginalExperienceSection;", "getOtherPlansSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewOtherPlansSection;", "getOfferTimeState", "getScreenTitle", "getScreenTitleAccessibility", "getSoldOutError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewSoldOutState;", "getOfferNotAvailableError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$ModsOfferNotAvailableError;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionFlexModsReviewOriginalExperienceSection", "OrionFlexModsReviewOtherPlansSection", "OrionFlexModsNewEntitlementSectionRawContent", "OrionFlexModsReviewSoldOutState", "OrionFlexModsReviewPartySection", "OrionFlexModsReviewIneligibleReason", "ModsOfferNotAvailableError", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexModsReviewDetailsRawContent {

        @Nullable
        private final String continueButtonCta;

        @Nullable
        private final String continueButtonCtaAccessibility;

        @Nullable
        private final String heightRequirementAccessibility;

        @Nullable
        private final String ineligibleGuestSectionTitle;

        @Nullable
        private final String ineligibleGuestSectionTitleAccessibility;

        @Nullable
        private final Map<String, OrionFlexModsReviewIneligibleReason> ineligibleReasons;

        @Nullable
        private final OrionFlexModsNewEntitlementSectionRawContent newEntitlementSection;

        @Nullable
        private final ModsOfferNotAvailableError offerNotAvailableError;

        @Nullable
        private final Map<String, OrionCmsTextWithIcon> offerTimeState;

        @Nullable
        private final OrionFlexModsReviewOriginalExperienceSection originalExperienceSection;

        @Nullable
        private final OrionFlexModsReviewOtherPlansSection otherPlansSection;

        @Nullable
        private final OrionFlexModsReviewPartySection partySection;

        @Nullable
        private final String redeemWindow;

        @Nullable
        private final String redeemWindowAccessibility;

        @Nullable
        private final String screenTitle;

        @Nullable
        private final String screenTitleAccessibility;

        @Nullable
        private final OrionFlexModsReviewSoldOutState soldOutError;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$ModsOfferNotAvailableError;", "", "title", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "ctaText", "ctaAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getCtaText", "getCtaAccessibility", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ModsOfferNotAvailableError {

            @Nullable
            private final String ctaAccessibility;

            @Nullable
            private final String ctaText;

            @Nullable
            private final String description;

            @Nullable
            private final String title;

            public ModsOfferNotAvailableError(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this.title = str;
                this.description = str2;
                this.ctaText = str3;
                this.ctaAccessibility = str4;
            }

            public static /* synthetic */ ModsOfferNotAvailableError copy$default(ModsOfferNotAvailableError modsOfferNotAvailableError, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = modsOfferNotAvailableError.title;
                }
                if ((i & 2) != 0) {
                    str2 = modsOfferNotAvailableError.description;
                }
                if ((i & 4) != 0) {
                    str3 = modsOfferNotAvailableError.ctaText;
                }
                if ((i & 8) != 0) {
                    str4 = modsOfferNotAvailableError.ctaAccessibility;
                }
                return modsOfferNotAvailableError.copy(str, str2, str3, str4);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getCtaText() {
                return this.ctaText;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getCtaAccessibility() {
                return this.ctaAccessibility;
            }

            @NotNull
            public final ModsOfferNotAvailableError copy(@Nullable String title, @Nullable String description, @Nullable String ctaText, @Nullable String ctaAccessibility) {
                return new ModsOfferNotAvailableError(title, description, ctaText, ctaAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ModsOfferNotAvailableError)) {
                    return false;
                }
                ModsOfferNotAvailableError modsOfferNotAvailableError = (ModsOfferNotAvailableError) other;
                return Intrinsics.areEqual(this.title, modsOfferNotAvailableError.title) && Intrinsics.areEqual(this.description, modsOfferNotAvailableError.description) && Intrinsics.areEqual(this.ctaText, modsOfferNotAvailableError.ctaText) && Intrinsics.areEqual(this.ctaAccessibility, modsOfferNotAvailableError.ctaAccessibility);
            }

            @Nullable
            public final String getCtaAccessibility() {
                return this.ctaAccessibility;
            }

            @Nullable
            public final String getCtaText() {
                return this.ctaText;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.description;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.ctaText;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.ctaAccessibility;
                return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "ModsOfferNotAvailableError(title=" + this.title + ", description=" + this.description + ", ctaText=" + this.ctaText + ", ctaAccessibility=" + this.ctaAccessibility + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsNewEntitlementSectionRawContent;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "descriptionAccessibility", "header", "headerAccessibility", "importantDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ImportantDetails;", "validDateLabel", "validDateLabelAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ImportantDetails;Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getDescriptionAccessibility", "getHeader", "getHeaderAccessibility", "getImportantDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ImportantDetails;", "getValidDateLabel", "getValidDateLabelAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionFlexModsNewEntitlementSectionRawContent {

            @Nullable
            private final String description;

            @Nullable
            private final String descriptionAccessibility;

            @Nullable
            private final String header;

            @Nullable
            private final String headerAccessibility;

            @Nullable
            private final ImportantDetails importantDetails;

            @Nullable
            private final String validDateLabel;

            @Nullable
            private final String validDateLabelAccessibility;

            public OrionFlexModsNewEntitlementSectionRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable ImportantDetails importantDetails, @Nullable String str5, @Nullable String str6) {
                this.description = str;
                this.descriptionAccessibility = str2;
                this.header = str3;
                this.headerAccessibility = str4;
                this.importantDetails = importantDetails;
                this.validDateLabel = str5;
                this.validDateLabelAccessibility = str6;
            }

            public static /* synthetic */ OrionFlexModsNewEntitlementSectionRawContent copy$default(OrionFlexModsNewEntitlementSectionRawContent orionFlexModsNewEntitlementSectionRawContent, String str, String str2, String str3, String str4, ImportantDetails importantDetails, String str5, String str6, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionFlexModsNewEntitlementSectionRawContent.description;
                }
                if ((i & 2) != 0) {
                    str2 = orionFlexModsNewEntitlementSectionRawContent.descriptionAccessibility;
                }
                if ((i & 4) != 0) {
                    str3 = orionFlexModsNewEntitlementSectionRawContent.header;
                }
                if ((i & 8) != 0) {
                    str4 = orionFlexModsNewEntitlementSectionRawContent.headerAccessibility;
                }
                if ((i & 16) != 0) {
                    importantDetails = orionFlexModsNewEntitlementSectionRawContent.importantDetails;
                }
                if ((i & 32) != 0) {
                    str5 = orionFlexModsNewEntitlementSectionRawContent.validDateLabel;
                }
                if ((i & 64) != 0) {
                    str6 = orionFlexModsNewEntitlementSectionRawContent.validDateLabelAccessibility;
                }
                String str7 = str5;
                String str8 = str6;
                ImportantDetails importantDetails2 = importantDetails;
                String str9 = str3;
                return orionFlexModsNewEntitlementSectionRawContent.copy(str, str2, str9, str4, importantDetails2, str7, str8);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDescriptionAccessibility() {
                return this.descriptionAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getHeader() {
                return this.header;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getHeaderAccessibility() {
                return this.headerAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final ImportantDetails getImportantDetails() {
                return this.importantDetails;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getValidDateLabel() {
                return this.validDateLabel;
            }

            @Nullable
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getValidDateLabelAccessibility() {
                return this.validDateLabelAccessibility;
            }

            @NotNull
            public final OrionFlexModsNewEntitlementSectionRawContent copy(@Nullable String description, @Nullable String descriptionAccessibility, @Nullable String header, @Nullable String headerAccessibility, @Nullable ImportantDetails importantDetails, @Nullable String validDateLabel, @Nullable String validDateLabelAccessibility) {
                return new OrionFlexModsNewEntitlementSectionRawContent(description, descriptionAccessibility, header, headerAccessibility, importantDetails, validDateLabel, validDateLabelAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionFlexModsNewEntitlementSectionRawContent)) {
                    return false;
                }
                OrionFlexModsNewEntitlementSectionRawContent orionFlexModsNewEntitlementSectionRawContent = (OrionFlexModsNewEntitlementSectionRawContent) other;
                return Intrinsics.areEqual(this.description, orionFlexModsNewEntitlementSectionRawContent.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionFlexModsNewEntitlementSectionRawContent.descriptionAccessibility) && Intrinsics.areEqual(this.header, orionFlexModsNewEntitlementSectionRawContent.header) && Intrinsics.areEqual(this.headerAccessibility, orionFlexModsNewEntitlementSectionRawContent.headerAccessibility) && Intrinsics.areEqual(this.importantDetails, orionFlexModsNewEntitlementSectionRawContent.importantDetails) && Intrinsics.areEqual(this.validDateLabel, orionFlexModsNewEntitlementSectionRawContent.validDateLabel) && Intrinsics.areEqual(this.validDateLabelAccessibility, orionFlexModsNewEntitlementSectionRawContent.validDateLabelAccessibility);
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final String getDescriptionAccessibility() {
                return this.descriptionAccessibility;
            }

            @Nullable
            public final String getHeader() {
                return this.header;
            }

            @Nullable
            public final String getHeaderAccessibility() {
                return this.headerAccessibility;
            }

            @Nullable
            public final ImportantDetails getImportantDetails() {
                return this.importantDetails;
            }

            @Nullable
            public final String getValidDateLabel() {
                return this.validDateLabel;
            }

            @Nullable
            public final String getValidDateLabelAccessibility() {
                return this.validDateLabelAccessibility;
            }

            public int hashCode() {
                String str = this.description;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.descriptionAccessibility;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.header;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.headerAccessibility;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                ImportantDetails importantDetails = this.importantDetails;
                int iHashCode5 = (iHashCode4 + (importantDetails == null ? 0 : importantDetails.hashCode())) * 31;
                String str5 = this.validDateLabel;
                int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.validDateLabelAccessibility;
                return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionFlexModsNewEntitlementSectionRawContent(description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", header=" + this.header + ", headerAccessibility=" + this.headerAccessibility + ", importantDetails=" + this.importantDetails + ", validDateLabel=" + this.validDateLabel + ", validDateLabelAccessibility=" + this.validDateLabelAccessibility + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewIneligibleReason;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "descriptionAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getDescriptionAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionFlexModsReviewIneligibleReason {

            @Nullable
            private final String description;

            @Nullable
            private final String descriptionAccessibility;

            public OrionFlexModsReviewIneligibleReason(@Nullable String str, @Nullable String str2) {
                this.description = str;
                this.descriptionAccessibility = str2;
            }

            public static /* synthetic */ OrionFlexModsReviewIneligibleReason copy$default(OrionFlexModsReviewIneligibleReason orionFlexModsReviewIneligibleReason, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionFlexModsReviewIneligibleReason.description;
                }
                if ((i & 2) != 0) {
                    str2 = orionFlexModsReviewIneligibleReason.descriptionAccessibility;
                }
                return orionFlexModsReviewIneligibleReason.copy(str, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDescriptionAccessibility() {
                return this.descriptionAccessibility;
            }

            @NotNull
            public final OrionFlexModsReviewIneligibleReason copy(@Nullable String description, @Nullable String descriptionAccessibility) {
                return new OrionFlexModsReviewIneligibleReason(description, descriptionAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionFlexModsReviewIneligibleReason)) {
                    return false;
                }
                OrionFlexModsReviewIneligibleReason orionFlexModsReviewIneligibleReason = (OrionFlexModsReviewIneligibleReason) other;
                return Intrinsics.areEqual(this.description, orionFlexModsReviewIneligibleReason.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionFlexModsReviewIneligibleReason.descriptionAccessibility);
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final String getDescriptionAccessibility() {
                return this.descriptionAccessibility;
            }

            public int hashCode() {
                String str = this.description;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.descriptionAccessibility;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionFlexModsReviewIneligibleReason(description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewOriginalExperienceSection;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "descriptionAccessibility", "headerExperience", "headerExperienceAccessibility", "headerTime", "headerTimeAccessibility", "partyCount", "partyCountAccessibility", "redeemWindow", "redeemWindowAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getDescriptionAccessibility", "getHeaderExperience", "getHeaderExperienceAccessibility", "getHeaderTime", "getHeaderTimeAccessibility", "getPartyCount", "getPartyCountAccessibility", "getRedeemWindow", "getRedeemWindowAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionFlexModsReviewOriginalExperienceSection {

            @Nullable
            private final String description;

            @Nullable
            private final String descriptionAccessibility;

            @Nullable
            private final String headerExperience;

            @Nullable
            private final String headerExperienceAccessibility;

            @Nullable
            private final String headerTime;

            @Nullable
            private final String headerTimeAccessibility;

            @Nullable
            private final String partyCount;

            @Nullable
            private final String partyCountAccessibility;

            @Nullable
            private final String redeemWindow;

            @Nullable
            private final String redeemWindowAccessibility;

            public OrionFlexModsReviewOriginalExperienceSection(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
                this.description = str;
                this.descriptionAccessibility = str2;
                this.headerExperience = str3;
                this.headerExperienceAccessibility = str4;
                this.headerTime = str5;
                this.headerTimeAccessibility = str6;
                this.partyCount = str7;
                this.partyCountAccessibility = str8;
                this.redeemWindow = str9;
                this.redeemWindowAccessibility = str10;
            }

            public static /* synthetic */ OrionFlexModsReviewOriginalExperienceSection copy$default(OrionFlexModsReviewOriginalExperienceSection orionFlexModsReviewOriginalExperienceSection, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionFlexModsReviewOriginalExperienceSection.description;
                }
                if ((i & 2) != 0) {
                    str2 = orionFlexModsReviewOriginalExperienceSection.descriptionAccessibility;
                }
                if ((i & 4) != 0) {
                    str3 = orionFlexModsReviewOriginalExperienceSection.headerExperience;
                }
                if ((i & 8) != 0) {
                    str4 = orionFlexModsReviewOriginalExperienceSection.headerExperienceAccessibility;
                }
                if ((i & 16) != 0) {
                    str5 = orionFlexModsReviewOriginalExperienceSection.headerTime;
                }
                if ((i & 32) != 0) {
                    str6 = orionFlexModsReviewOriginalExperienceSection.headerTimeAccessibility;
                }
                if ((i & 64) != 0) {
                    str7 = orionFlexModsReviewOriginalExperienceSection.partyCount;
                }
                if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
                    str8 = orionFlexModsReviewOriginalExperienceSection.partyCountAccessibility;
                }
                if ((i & 256) != 0) {
                    str9 = orionFlexModsReviewOriginalExperienceSection.redeemWindow;
                }
                if ((i & 512) != 0) {
                    str10 = orionFlexModsReviewOriginalExperienceSection.redeemWindowAccessibility;
                }
                String str11 = str9;
                String str12 = str10;
                String str13 = str7;
                String str14 = str8;
                String str15 = str5;
                String str16 = str6;
                return orionFlexModsReviewOriginalExperienceSection.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            /* JADX INFO: renamed from: component10, reason: from getter */
            public final String getRedeemWindowAccessibility() {
                return this.redeemWindowAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDescriptionAccessibility() {
                return this.descriptionAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getHeaderExperience() {
                return this.headerExperience;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getHeaderExperienceAccessibility() {
                return this.headerExperienceAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getHeaderTime() {
                return this.headerTime;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getHeaderTimeAccessibility() {
                return this.headerTimeAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getPartyCount() {
                return this.partyCount;
            }

            @Nullable
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final String getPartyCountAccessibility() {
                return this.partyCountAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component9, reason: from getter */
            public final String getRedeemWindow() {
                return this.redeemWindow;
            }

            @NotNull
            public final OrionFlexModsReviewOriginalExperienceSection copy(@Nullable String description, @Nullable String descriptionAccessibility, @Nullable String headerExperience, @Nullable String headerExperienceAccessibility, @Nullable String headerTime, @Nullable String headerTimeAccessibility, @Nullable String partyCount, @Nullable String partyCountAccessibility, @Nullable String redeemWindow, @Nullable String redeemWindowAccessibility) {
                return new OrionFlexModsReviewOriginalExperienceSection(description, descriptionAccessibility, headerExperience, headerExperienceAccessibility, headerTime, headerTimeAccessibility, partyCount, partyCountAccessibility, redeemWindow, redeemWindowAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionFlexModsReviewOriginalExperienceSection)) {
                    return false;
                }
                OrionFlexModsReviewOriginalExperienceSection orionFlexModsReviewOriginalExperienceSection = (OrionFlexModsReviewOriginalExperienceSection) other;
                return Intrinsics.areEqual(this.description, orionFlexModsReviewOriginalExperienceSection.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionFlexModsReviewOriginalExperienceSection.descriptionAccessibility) && Intrinsics.areEqual(this.headerExperience, orionFlexModsReviewOriginalExperienceSection.headerExperience) && Intrinsics.areEqual(this.headerExperienceAccessibility, orionFlexModsReviewOriginalExperienceSection.headerExperienceAccessibility) && Intrinsics.areEqual(this.headerTime, orionFlexModsReviewOriginalExperienceSection.headerTime) && Intrinsics.areEqual(this.headerTimeAccessibility, orionFlexModsReviewOriginalExperienceSection.headerTimeAccessibility) && Intrinsics.areEqual(this.partyCount, orionFlexModsReviewOriginalExperienceSection.partyCount) && Intrinsics.areEqual(this.partyCountAccessibility, orionFlexModsReviewOriginalExperienceSection.partyCountAccessibility) && Intrinsics.areEqual(this.redeemWindow, orionFlexModsReviewOriginalExperienceSection.redeemWindow) && Intrinsics.areEqual(this.redeemWindowAccessibility, orionFlexModsReviewOriginalExperienceSection.redeemWindowAccessibility);
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final String getDescriptionAccessibility() {
                return this.descriptionAccessibility;
            }

            @Nullable
            public final String getHeaderExperience() {
                return this.headerExperience;
            }

            @Nullable
            public final String getHeaderExperienceAccessibility() {
                return this.headerExperienceAccessibility;
            }

            @Nullable
            public final String getHeaderTime() {
                return this.headerTime;
            }

            @Nullable
            public final String getHeaderTimeAccessibility() {
                return this.headerTimeAccessibility;
            }

            @Nullable
            public final String getPartyCount() {
                return this.partyCount;
            }

            @Nullable
            public final String getPartyCountAccessibility() {
                return this.partyCountAccessibility;
            }

            @Nullable
            public final String getRedeemWindow() {
                return this.redeemWindow;
            }

            @Nullable
            public final String getRedeemWindowAccessibility() {
                return this.redeemWindowAccessibility;
            }

            public int hashCode() {
                String str = this.description;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.descriptionAccessibility;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.headerExperience;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.headerExperienceAccessibility;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.headerTime;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.headerTimeAccessibility;
                int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
                String str7 = this.partyCount;
                int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
                String str8 = this.partyCountAccessibility;
                int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
                String str9 = this.redeemWindow;
                int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
                String str10 = this.redeemWindowAccessibility;
                return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionFlexModsReviewOriginalExperienceSection(description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", headerExperience=" + this.headerExperience + ", headerExperienceAccessibility=" + this.headerExperienceAccessibility + ", headerTime=" + this.headerTime + ", headerTimeAccessibility=" + this.headerTimeAccessibility + ", partyCount=" + this.partyCount + ", partyCountAccessibility=" + this.partyCountAccessibility + ", redeemWindow=" + this.redeemWindow + ", redeemWindowAccessibility=" + this.redeemWindowAccessibility + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewOtherPlansSection;", "", "loaderAccessibility", "", "sectionTitle", "sectionTitleAccessibility", "state", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewOtherPlansSection$OrionFlexModsReviewOtherPlansState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getLoaderAccessibility", "()Ljava/lang/String;", "getSectionTitle", "getSectionTitleAccessibility", "getState", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionFlexModsReviewOtherPlansState", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionFlexModsReviewOtherPlansSection {

            @Nullable
            private final String loaderAccessibility;

            @Nullable
            private final String sectionTitle;

            @Nullable
            private final String sectionTitleAccessibility;

            @Nullable
            private final Map<String, OrionFlexModsReviewOtherPlansState> state;

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewOtherPlansSection$OrionFlexModsReviewOtherPlansState;", "", "assetId", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "link", "linkAccessibility", "sectionTitleAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getDescription", "getDescriptionAccessibility", "getLink", "getLinkAccessibility", "getSectionTitleAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class OrionFlexModsReviewOtherPlansState {

                @Nullable
                private final String assetId;

                @Nullable
                private final String description;

                @Nullable
                private final String descriptionAccessibility;

                @Nullable
                private final String link;

                @Nullable
                private final String linkAccessibility;

                @Nullable
                private final String sectionTitleAccessibility;

                public OrionFlexModsReviewOtherPlansState(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
                    this.assetId = str;
                    this.description = str2;
                    this.descriptionAccessibility = str3;
                    this.link = str4;
                    this.linkAccessibility = str5;
                    this.sectionTitleAccessibility = str6;
                }

                public static /* synthetic */ OrionFlexModsReviewOtherPlansState copy$default(OrionFlexModsReviewOtherPlansState orionFlexModsReviewOtherPlansState, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = orionFlexModsReviewOtherPlansState.assetId;
                    }
                    if ((i & 2) != 0) {
                        str2 = orionFlexModsReviewOtherPlansState.description;
                    }
                    if ((i & 4) != 0) {
                        str3 = orionFlexModsReviewOtherPlansState.descriptionAccessibility;
                    }
                    if ((i & 8) != 0) {
                        str4 = orionFlexModsReviewOtherPlansState.link;
                    }
                    if ((i & 16) != 0) {
                        str5 = orionFlexModsReviewOtherPlansState.linkAccessibility;
                    }
                    if ((i & 32) != 0) {
                        str6 = orionFlexModsReviewOtherPlansState.sectionTitleAccessibility;
                    }
                    String str7 = str5;
                    String str8 = str6;
                    return orionFlexModsReviewOtherPlansState.copy(str, str2, str3, str4, str7, str8);
                }

                @Nullable
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getAssetId() {
                    return this.assetId;
                }

                @Nullable
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getDescription() {
                    return this.description;
                }

                @Nullable
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getDescriptionAccessibility() {
                    return this.descriptionAccessibility;
                }

                @Nullable
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getLink() {
                    return this.link;
                }

                @Nullable
                /* JADX INFO: renamed from: component5, reason: from getter */
                public final String getLinkAccessibility() {
                    return this.linkAccessibility;
                }

                @Nullable
                /* JADX INFO: renamed from: component6, reason: from getter */
                public final String getSectionTitleAccessibility() {
                    return this.sectionTitleAccessibility;
                }

                @NotNull
                public final OrionFlexModsReviewOtherPlansState copy(@Nullable String assetId, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String link, @Nullable String linkAccessibility, @Nullable String sectionTitleAccessibility) {
                    return new OrionFlexModsReviewOtherPlansState(assetId, description, descriptionAccessibility, link, linkAccessibility, sectionTitleAccessibility);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof OrionFlexModsReviewOtherPlansState)) {
                        return false;
                    }
                    OrionFlexModsReviewOtherPlansState orionFlexModsReviewOtherPlansState = (OrionFlexModsReviewOtherPlansState) other;
                    return Intrinsics.areEqual(this.assetId, orionFlexModsReviewOtherPlansState.assetId) && Intrinsics.areEqual(this.description, orionFlexModsReviewOtherPlansState.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionFlexModsReviewOtherPlansState.descriptionAccessibility) && Intrinsics.areEqual(this.link, orionFlexModsReviewOtherPlansState.link) && Intrinsics.areEqual(this.linkAccessibility, orionFlexModsReviewOtherPlansState.linkAccessibility) && Intrinsics.areEqual(this.sectionTitleAccessibility, orionFlexModsReviewOtherPlansState.sectionTitleAccessibility);
                }

                @Nullable
                public final String getAssetId() {
                    return this.assetId;
                }

                @Nullable
                public final String getDescription() {
                    return this.description;
                }

                @Nullable
                public final String getDescriptionAccessibility() {
                    return this.descriptionAccessibility;
                }

                @Nullable
                public final String getLink() {
                    return this.link;
                }

                @Nullable
                public final String getLinkAccessibility() {
                    return this.linkAccessibility;
                }

                @Nullable
                public final String getSectionTitleAccessibility() {
                    return this.sectionTitleAccessibility;
                }

                public int hashCode() {
                    String str = this.assetId;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.description;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.descriptionAccessibility;
                    int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.link;
                    int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                    String str5 = this.linkAccessibility;
                    int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                    String str6 = this.sectionTitleAccessibility;
                    return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "OrionFlexModsReviewOtherPlansState(assetId=" + this.assetId + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", link=" + this.link + ", linkAccessibility=" + this.linkAccessibility + ", sectionTitleAccessibility=" + this.sectionTitleAccessibility + ")";
                }
            }

            public OrionFlexModsReviewOtherPlansSection(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, OrionFlexModsReviewOtherPlansState> map) {
                this.loaderAccessibility = str;
                this.sectionTitle = str2;
                this.sectionTitleAccessibility = str3;
                this.state = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OrionFlexModsReviewOtherPlansSection copy$default(OrionFlexModsReviewOtherPlansSection orionFlexModsReviewOtherPlansSection, String str, String str2, String str3, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionFlexModsReviewOtherPlansSection.loaderAccessibility;
                }
                if ((i & 2) != 0) {
                    str2 = orionFlexModsReviewOtherPlansSection.sectionTitle;
                }
                if ((i & 4) != 0) {
                    str3 = orionFlexModsReviewOtherPlansSection.sectionTitleAccessibility;
                }
                if ((i & 8) != 0) {
                    map = orionFlexModsReviewOtherPlansSection.state;
                }
                return orionFlexModsReviewOtherPlansSection.copy(str, str2, str3, map);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLoaderAccessibility() {
                return this.loaderAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getSectionTitle() {
                return this.sectionTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getSectionTitleAccessibility() {
                return this.sectionTitleAccessibility;
            }

            @Nullable
            public final Map<String, OrionFlexModsReviewOtherPlansState> component4() {
                return this.state;
            }

            @NotNull
            public final OrionFlexModsReviewOtherPlansSection copy(@Nullable String loaderAccessibility, @Nullable String sectionTitle, @Nullable String sectionTitleAccessibility, @Nullable Map<String, OrionFlexModsReviewOtherPlansState> state) {
                return new OrionFlexModsReviewOtherPlansSection(loaderAccessibility, sectionTitle, sectionTitleAccessibility, state);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionFlexModsReviewOtherPlansSection)) {
                    return false;
                }
                OrionFlexModsReviewOtherPlansSection orionFlexModsReviewOtherPlansSection = (OrionFlexModsReviewOtherPlansSection) other;
                return Intrinsics.areEqual(this.loaderAccessibility, orionFlexModsReviewOtherPlansSection.loaderAccessibility) && Intrinsics.areEqual(this.sectionTitle, orionFlexModsReviewOtherPlansSection.sectionTitle) && Intrinsics.areEqual(this.sectionTitleAccessibility, orionFlexModsReviewOtherPlansSection.sectionTitleAccessibility) && Intrinsics.areEqual(this.state, orionFlexModsReviewOtherPlansSection.state);
            }

            @Nullable
            public final String getLoaderAccessibility() {
                return this.loaderAccessibility;
            }

            @Nullable
            public final String getSectionTitle() {
                return this.sectionTitle;
            }

            @Nullable
            public final String getSectionTitleAccessibility() {
                return this.sectionTitleAccessibility;
            }

            @Nullable
            public final Map<String, OrionFlexModsReviewOtherPlansState> getState() {
                return this.state;
            }

            public int hashCode() {
                String str = this.loaderAccessibility;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.sectionTitle;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.sectionTitleAccessibility;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Map<String, OrionFlexModsReviewOtherPlansState> map = this.state;
                return iHashCode3 + (map != null ? map.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionFlexModsReviewOtherPlansSection(loaderAccessibility=" + this.loaderAccessibility + ", sectionTitle=" + this.sectionTitle + ", sectionTitleAccessibility=" + this.sectionTitleAccessibility + ", state=" + this.state + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewPartySection;", "", "partySectionTitle", "", "partySectionTitleAccessibility", "changePartyButtonCTA", "changePartyButtonCTAAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPartySectionTitle", "()Ljava/lang/String;", "getPartySectionTitleAccessibility", "getChangePartyButtonCTA", "getChangePartyButtonCTAAccessibility", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionFlexModsReviewPartySection {

            @Nullable
            private final String changePartyButtonCTA;

            @Nullable
            private final String changePartyButtonCTAAccessibility;

            @Nullable
            private final String partySectionTitle;

            @Nullable
            private final String partySectionTitleAccessibility;

            public OrionFlexModsReviewPartySection(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this.partySectionTitle = str;
                this.partySectionTitleAccessibility = str2;
                this.changePartyButtonCTA = str3;
                this.changePartyButtonCTAAccessibility = str4;
            }

            public static /* synthetic */ OrionFlexModsReviewPartySection copy$default(OrionFlexModsReviewPartySection orionFlexModsReviewPartySection, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionFlexModsReviewPartySection.partySectionTitle;
                }
                if ((i & 2) != 0) {
                    str2 = orionFlexModsReviewPartySection.partySectionTitleAccessibility;
                }
                if ((i & 4) != 0) {
                    str3 = orionFlexModsReviewPartySection.changePartyButtonCTA;
                }
                if ((i & 8) != 0) {
                    str4 = orionFlexModsReviewPartySection.changePartyButtonCTAAccessibility;
                }
                return orionFlexModsReviewPartySection.copy(str, str2, str3, str4);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPartySectionTitle() {
                return this.partySectionTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPartySectionTitleAccessibility() {
                return this.partySectionTitleAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getChangePartyButtonCTA() {
                return this.changePartyButtonCTA;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getChangePartyButtonCTAAccessibility() {
                return this.changePartyButtonCTAAccessibility;
            }

            @NotNull
            public final OrionFlexModsReviewPartySection copy(@Nullable String partySectionTitle, @Nullable String partySectionTitleAccessibility, @Nullable String changePartyButtonCTA, @Nullable String changePartyButtonCTAAccessibility) {
                return new OrionFlexModsReviewPartySection(partySectionTitle, partySectionTitleAccessibility, changePartyButtonCTA, changePartyButtonCTAAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionFlexModsReviewPartySection)) {
                    return false;
                }
                OrionFlexModsReviewPartySection orionFlexModsReviewPartySection = (OrionFlexModsReviewPartySection) other;
                return Intrinsics.areEqual(this.partySectionTitle, orionFlexModsReviewPartySection.partySectionTitle) && Intrinsics.areEqual(this.partySectionTitleAccessibility, orionFlexModsReviewPartySection.partySectionTitleAccessibility) && Intrinsics.areEqual(this.changePartyButtonCTA, orionFlexModsReviewPartySection.changePartyButtonCTA) && Intrinsics.areEqual(this.changePartyButtonCTAAccessibility, orionFlexModsReviewPartySection.changePartyButtonCTAAccessibility);
            }

            @Nullable
            public final String getChangePartyButtonCTA() {
                return this.changePartyButtonCTA;
            }

            @Nullable
            public final String getChangePartyButtonCTAAccessibility() {
                return this.changePartyButtonCTAAccessibility;
            }

            @Nullable
            public final String getPartySectionTitle() {
                return this.partySectionTitle;
            }

            @Nullable
            public final String getPartySectionTitleAccessibility() {
                return this.partySectionTitleAccessibility;
            }

            public int hashCode() {
                String str = this.partySectionTitle;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.partySectionTitleAccessibility;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.changePartyButtonCTA;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.changePartyButtonCTAAccessibility;
                return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionFlexModsReviewPartySection(partySectionTitle=" + this.partySectionTitle + ", partySectionTitleAccessibility=" + this.partySectionTitleAccessibility + ", changePartyButtonCTA=" + this.changePartyButtonCTA + ", changePartyButtonCTAAccessibility=" + this.changePartyButtonCTAAccessibility + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsReviewSoldOutState;", "", "screenTitle", "", "screenTitleAccessibility", "descriptionText", "descriptionTextAccessibility", "assetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Ljava/lang/String;", "getScreenTitleAccessibility", "getDescriptionText", "getDescriptionTextAccessibility", "getAssetId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionFlexModsReviewSoldOutState {

            @Nullable
            private final String assetId;

            @Nullable
            private final String descriptionText;

            @Nullable
            private final String descriptionTextAccessibility;

            @Nullable
            private final String screenTitle;

            @Nullable
            private final String screenTitleAccessibility;

            public OrionFlexModsReviewSoldOutState(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
                this.screenTitle = str;
                this.screenTitleAccessibility = str2;
                this.descriptionText = str3;
                this.descriptionTextAccessibility = str4;
                this.assetId = str5;
            }

            public static /* synthetic */ OrionFlexModsReviewSoldOutState copy$default(OrionFlexModsReviewSoldOutState orionFlexModsReviewSoldOutState, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionFlexModsReviewSoldOutState.screenTitle;
                }
                if ((i & 2) != 0) {
                    str2 = orionFlexModsReviewSoldOutState.screenTitleAccessibility;
                }
                if ((i & 4) != 0) {
                    str3 = orionFlexModsReviewSoldOutState.descriptionText;
                }
                if ((i & 8) != 0) {
                    str4 = orionFlexModsReviewSoldOutState.descriptionTextAccessibility;
                }
                if ((i & 16) != 0) {
                    str5 = orionFlexModsReviewSoldOutState.assetId;
                }
                String str6 = str5;
                String str7 = str3;
                return orionFlexModsReviewSoldOutState.copy(str, str2, str7, str4, str6);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getScreenTitle() {
                return this.screenTitle;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getScreenTitleAccessibility() {
                return this.screenTitleAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getDescriptionText() {
                return this.descriptionText;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getDescriptionTextAccessibility() {
                return this.descriptionTextAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getAssetId() {
                return this.assetId;
            }

            @NotNull
            public final OrionFlexModsReviewSoldOutState copy(@Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable String descriptionText, @Nullable String descriptionTextAccessibility, @Nullable String assetId) {
                return new OrionFlexModsReviewSoldOutState(screenTitle, screenTitleAccessibility, descriptionText, descriptionTextAccessibility, assetId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionFlexModsReviewSoldOutState)) {
                    return false;
                }
                OrionFlexModsReviewSoldOutState orionFlexModsReviewSoldOutState = (OrionFlexModsReviewSoldOutState) other;
                return Intrinsics.areEqual(this.screenTitle, orionFlexModsReviewSoldOutState.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, orionFlexModsReviewSoldOutState.screenTitleAccessibility) && Intrinsics.areEqual(this.descriptionText, orionFlexModsReviewSoldOutState.descriptionText) && Intrinsics.areEqual(this.descriptionTextAccessibility, orionFlexModsReviewSoldOutState.descriptionTextAccessibility) && Intrinsics.areEqual(this.assetId, orionFlexModsReviewSoldOutState.assetId);
            }

            @Nullable
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            public final String getDescriptionText() {
                return this.descriptionText;
            }

            @Nullable
            public final String getDescriptionTextAccessibility() {
                return this.descriptionTextAccessibility;
            }

            @Nullable
            public final String getScreenTitle() {
                return this.screenTitle;
            }

            @Nullable
            public final String getScreenTitleAccessibility() {
                return this.screenTitleAccessibility;
            }

            public int hashCode() {
                String str = this.screenTitle;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.screenTitleAccessibility;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.descriptionText;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.descriptionTextAccessibility;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.assetId;
                return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OrionFlexModsReviewSoldOutState(screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", descriptionText=" + this.descriptionText + ", descriptionTextAccessibility=" + this.descriptionTextAccessibility + ", assetId=" + this.assetId + ")";
            }
        }

        public OrionFlexModsReviewDetailsRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Map<String, OrionFlexModsReviewIneligibleReason> map, @Nullable OrionFlexModsNewEntitlementSectionRawContent orionFlexModsNewEntitlementSectionRawContent, @Nullable OrionFlexModsReviewPartySection orionFlexModsReviewPartySection, @Nullable String str6, @Nullable String str7, @Nullable OrionFlexModsReviewOriginalExperienceSection orionFlexModsReviewOriginalExperienceSection, @Nullable OrionFlexModsReviewOtherPlansSection orionFlexModsReviewOtherPlansSection, @Nullable Map<String, OrionCmsTextWithIcon> map2, @Nullable String str8, @Nullable String str9, @Nullable OrionFlexModsReviewSoldOutState orionFlexModsReviewSoldOutState, @Nullable ModsOfferNotAvailableError modsOfferNotAvailableError) {
            this.continueButtonCta = str;
            this.continueButtonCtaAccessibility = str2;
            this.heightRequirementAccessibility = str3;
            this.ineligibleGuestSectionTitle = str4;
            this.ineligibleGuestSectionTitleAccessibility = str5;
            this.ineligibleReasons = map;
            this.newEntitlementSection = orionFlexModsNewEntitlementSectionRawContent;
            this.partySection = orionFlexModsReviewPartySection;
            this.redeemWindow = str6;
            this.redeemWindowAccessibility = str7;
            this.originalExperienceSection = orionFlexModsReviewOriginalExperienceSection;
            this.otherPlansSection = orionFlexModsReviewOtherPlansSection;
            this.offerTimeState = map2;
            this.screenTitle = str8;
            this.screenTitleAccessibility = str9;
            this.soldOutError = orionFlexModsReviewSoldOutState;
            this.offerNotAvailableError = modsOfferNotAvailableError;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionFlexModsReviewDetailsRawContent copy$default(OrionFlexModsReviewDetailsRawContent orionFlexModsReviewDetailsRawContent, String str, String str2, String str3, String str4, String str5, Map map, OrionFlexModsNewEntitlementSectionRawContent orionFlexModsNewEntitlementSectionRawContent, OrionFlexModsReviewPartySection orionFlexModsReviewPartySection, String str6, String str7, OrionFlexModsReviewOriginalExperienceSection orionFlexModsReviewOriginalExperienceSection, OrionFlexModsReviewOtherPlansSection orionFlexModsReviewOtherPlansSection, Map map2, String str8, String str9, OrionFlexModsReviewSoldOutState orionFlexModsReviewSoldOutState, ModsOfferNotAvailableError modsOfferNotAvailableError, int i, Object obj) {
            ModsOfferNotAvailableError modsOfferNotAvailableError2;
            OrionFlexModsReviewSoldOutState orionFlexModsReviewSoldOutState2;
            String str10 = (i & 1) != 0 ? orionFlexModsReviewDetailsRawContent.continueButtonCta : str;
            String str11 = (i & 2) != 0 ? orionFlexModsReviewDetailsRawContent.continueButtonCtaAccessibility : str2;
            String str12 = (i & 4) != 0 ? orionFlexModsReviewDetailsRawContent.heightRequirementAccessibility : str3;
            String str13 = (i & 8) != 0 ? orionFlexModsReviewDetailsRawContent.ineligibleGuestSectionTitle : str4;
            String str14 = (i & 16) != 0 ? orionFlexModsReviewDetailsRawContent.ineligibleGuestSectionTitleAccessibility : str5;
            Map map3 = (i & 32) != 0 ? orionFlexModsReviewDetailsRawContent.ineligibleReasons : map;
            OrionFlexModsNewEntitlementSectionRawContent orionFlexModsNewEntitlementSectionRawContent2 = (i & 64) != 0 ? orionFlexModsReviewDetailsRawContent.newEntitlementSection : orionFlexModsNewEntitlementSectionRawContent;
            OrionFlexModsReviewPartySection orionFlexModsReviewPartySection2 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? orionFlexModsReviewDetailsRawContent.partySection : orionFlexModsReviewPartySection;
            String str15 = (i & 256) != 0 ? orionFlexModsReviewDetailsRawContent.redeemWindow : str6;
            String str16 = (i & 512) != 0 ? orionFlexModsReviewDetailsRawContent.redeemWindowAccessibility : str7;
            OrionFlexModsReviewOriginalExperienceSection orionFlexModsReviewOriginalExperienceSection2 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionFlexModsReviewDetailsRawContent.originalExperienceSection : orionFlexModsReviewOriginalExperienceSection;
            OrionFlexModsReviewOtherPlansSection orionFlexModsReviewOtherPlansSection2 = (i & 2048) != 0 ? orionFlexModsReviewDetailsRawContent.otherPlansSection : orionFlexModsReviewOtherPlansSection;
            Map map4 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionFlexModsReviewDetailsRawContent.offerTimeState : map2;
            String str17 = (i & 8192) != 0 ? orionFlexModsReviewDetailsRawContent.screenTitle : str8;
            String str18 = str10;
            String str19 = (i & 16384) != 0 ? orionFlexModsReviewDetailsRawContent.screenTitleAccessibility : str9;
            OrionFlexModsReviewSoldOutState orionFlexModsReviewSoldOutState3 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionFlexModsReviewDetailsRawContent.soldOutError : orionFlexModsReviewSoldOutState;
            if ((i & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                orionFlexModsReviewSoldOutState2 = orionFlexModsReviewSoldOutState3;
                modsOfferNotAvailableError2 = orionFlexModsReviewDetailsRawContent.offerNotAvailableError;
            } else {
                modsOfferNotAvailableError2 = modsOfferNotAvailableError;
                orionFlexModsReviewSoldOutState2 = orionFlexModsReviewSoldOutState3;
            }
            return orionFlexModsReviewDetailsRawContent.copy(str18, str11, str12, str13, str14, map3, orionFlexModsNewEntitlementSectionRawContent2, orionFlexModsReviewPartySection2, str15, str16, orionFlexModsReviewOriginalExperienceSection2, orionFlexModsReviewOtherPlansSection2, map4, str17, str19, orionFlexModsReviewSoldOutState2, modsOfferNotAvailableError2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContinueButtonCta() {
            return this.continueButtonCta;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getRedeemWindowAccessibility() {
            return this.redeemWindowAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final OrionFlexModsReviewOriginalExperienceSection getOriginalExperienceSection() {
            return this.originalExperienceSection;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final OrionFlexModsReviewOtherPlansSection getOtherPlansSection() {
            return this.otherPlansSection;
        }

        @Nullable
        public final Map<String, OrionCmsTextWithIcon> component13() {
            return this.offerTimeState;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getScreenTitleAccessibility() {
            return this.screenTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component16, reason: from getter */
        public final OrionFlexModsReviewSoldOutState getSoldOutError() {
            return this.soldOutError;
        }

        @Nullable
        /* JADX INFO: renamed from: component17, reason: from getter */
        public final ModsOfferNotAvailableError getOfferNotAvailableError() {
            return this.offerNotAvailableError;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContinueButtonCtaAccessibility() {
            return this.continueButtonCtaAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHeightRequirementAccessibility() {
            return this.heightRequirementAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getIneligibleGuestSectionTitle() {
            return this.ineligibleGuestSectionTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getIneligibleGuestSectionTitleAccessibility() {
            return this.ineligibleGuestSectionTitleAccessibility;
        }

        @Nullable
        public final Map<String, OrionFlexModsReviewIneligibleReason> component6() {
            return this.ineligibleReasons;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final OrionFlexModsNewEntitlementSectionRawContent getNewEntitlementSection() {
            return this.newEntitlementSection;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final OrionFlexModsReviewPartySection getPartySection() {
            return this.partySection;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getRedeemWindow() {
            return this.redeemWindow;
        }

        @NotNull
        public final OrionFlexModsReviewDetailsRawContent copy(@Nullable String continueButtonCta, @Nullable String continueButtonCtaAccessibility, @Nullable String heightRequirementAccessibility, @Nullable String ineligibleGuestSectionTitle, @Nullable String ineligibleGuestSectionTitleAccessibility, @Nullable Map<String, OrionFlexModsReviewIneligibleReason> ineligibleReasons, @Nullable OrionFlexModsNewEntitlementSectionRawContent newEntitlementSection, @Nullable OrionFlexModsReviewPartySection partySection, @Nullable String redeemWindow, @Nullable String redeemWindowAccessibility, @Nullable OrionFlexModsReviewOriginalExperienceSection originalExperienceSection, @Nullable OrionFlexModsReviewOtherPlansSection otherPlansSection, @Nullable Map<String, OrionCmsTextWithIcon> offerTimeState, @Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable OrionFlexModsReviewSoldOutState soldOutError, @Nullable ModsOfferNotAvailableError offerNotAvailableError) {
            return new OrionFlexModsReviewDetailsRawContent(continueButtonCta, continueButtonCtaAccessibility, heightRequirementAccessibility, ineligibleGuestSectionTitle, ineligibleGuestSectionTitleAccessibility, ineligibleReasons, newEntitlementSection, partySection, redeemWindow, redeemWindowAccessibility, originalExperienceSection, otherPlansSection, offerTimeState, screenTitle, screenTitleAccessibility, soldOutError, offerNotAvailableError);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexModsReviewDetailsRawContent)) {
                return false;
            }
            OrionFlexModsReviewDetailsRawContent orionFlexModsReviewDetailsRawContent = (OrionFlexModsReviewDetailsRawContent) other;
            return Intrinsics.areEqual(this.continueButtonCta, orionFlexModsReviewDetailsRawContent.continueButtonCta) && Intrinsics.areEqual(this.continueButtonCtaAccessibility, orionFlexModsReviewDetailsRawContent.continueButtonCtaAccessibility) && Intrinsics.areEqual(this.heightRequirementAccessibility, orionFlexModsReviewDetailsRawContent.heightRequirementAccessibility) && Intrinsics.areEqual(this.ineligibleGuestSectionTitle, orionFlexModsReviewDetailsRawContent.ineligibleGuestSectionTitle) && Intrinsics.areEqual(this.ineligibleGuestSectionTitleAccessibility, orionFlexModsReviewDetailsRawContent.ineligibleGuestSectionTitleAccessibility) && Intrinsics.areEqual(this.ineligibleReasons, orionFlexModsReviewDetailsRawContent.ineligibleReasons) && Intrinsics.areEqual(this.newEntitlementSection, orionFlexModsReviewDetailsRawContent.newEntitlementSection) && Intrinsics.areEqual(this.partySection, orionFlexModsReviewDetailsRawContent.partySection) && Intrinsics.areEqual(this.redeemWindow, orionFlexModsReviewDetailsRawContent.redeemWindow) && Intrinsics.areEqual(this.redeemWindowAccessibility, orionFlexModsReviewDetailsRawContent.redeemWindowAccessibility) && Intrinsics.areEqual(this.originalExperienceSection, orionFlexModsReviewDetailsRawContent.originalExperienceSection) && Intrinsics.areEqual(this.otherPlansSection, orionFlexModsReviewDetailsRawContent.otherPlansSection) && Intrinsics.areEqual(this.offerTimeState, orionFlexModsReviewDetailsRawContent.offerTimeState) && Intrinsics.areEqual(this.screenTitle, orionFlexModsReviewDetailsRawContent.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, orionFlexModsReviewDetailsRawContent.screenTitleAccessibility) && Intrinsics.areEqual(this.soldOutError, orionFlexModsReviewDetailsRawContent.soldOutError) && Intrinsics.areEqual(this.offerNotAvailableError, orionFlexModsReviewDetailsRawContent.offerNotAvailableError);
        }

        @Nullable
        public final String getContinueButtonCta() {
            return this.continueButtonCta;
        }

        @Nullable
        public final String getContinueButtonCtaAccessibility() {
            return this.continueButtonCtaAccessibility;
        }

        @Nullable
        public final String getHeightRequirementAccessibility() {
            return this.heightRequirementAccessibility;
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
        public final Map<String, OrionFlexModsReviewIneligibleReason> getIneligibleReasons() {
            return this.ineligibleReasons;
        }

        @Nullable
        public final OrionFlexModsNewEntitlementSectionRawContent getNewEntitlementSection() {
            return this.newEntitlementSection;
        }

        @Nullable
        public final ModsOfferNotAvailableError getOfferNotAvailableError() {
            return this.offerNotAvailableError;
        }

        @Nullable
        public final Map<String, OrionCmsTextWithIcon> getOfferTimeState() {
            return this.offerTimeState;
        }

        @Nullable
        public final OrionFlexModsReviewOriginalExperienceSection getOriginalExperienceSection() {
            return this.originalExperienceSection;
        }

        @Nullable
        public final OrionFlexModsReviewOtherPlansSection getOtherPlansSection() {
            return this.otherPlansSection;
        }

        @Nullable
        public final OrionFlexModsReviewPartySection getPartySection() {
            return this.partySection;
        }

        @Nullable
        public final String getRedeemWindow() {
            return this.redeemWindow;
        }

        @Nullable
        public final String getRedeemWindowAccessibility() {
            return this.redeemWindowAccessibility;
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
        public final OrionFlexModsReviewSoldOutState getSoldOutError() {
            return this.soldOutError;
        }

        public int hashCode() {
            String str = this.continueButtonCta;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.continueButtonCtaAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.heightRequirementAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.ineligibleGuestSectionTitle;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.ineligibleGuestSectionTitleAccessibility;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Map<String, OrionFlexModsReviewIneligibleReason> map = this.ineligibleReasons;
            int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
            OrionFlexModsNewEntitlementSectionRawContent orionFlexModsNewEntitlementSectionRawContent = this.newEntitlementSection;
            int iHashCode7 = (iHashCode6 + (orionFlexModsNewEntitlementSectionRawContent == null ? 0 : orionFlexModsNewEntitlementSectionRawContent.hashCode())) * 31;
            OrionFlexModsReviewPartySection orionFlexModsReviewPartySection = this.partySection;
            int iHashCode8 = (iHashCode7 + (orionFlexModsReviewPartySection == null ? 0 : orionFlexModsReviewPartySection.hashCode())) * 31;
            String str6 = this.redeemWindow;
            int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.redeemWindowAccessibility;
            int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
            OrionFlexModsReviewOriginalExperienceSection orionFlexModsReviewOriginalExperienceSection = this.originalExperienceSection;
            int iHashCode11 = (iHashCode10 + (orionFlexModsReviewOriginalExperienceSection == null ? 0 : orionFlexModsReviewOriginalExperienceSection.hashCode())) * 31;
            OrionFlexModsReviewOtherPlansSection orionFlexModsReviewOtherPlansSection = this.otherPlansSection;
            int iHashCode12 = (iHashCode11 + (orionFlexModsReviewOtherPlansSection == null ? 0 : orionFlexModsReviewOtherPlansSection.hashCode())) * 31;
            Map<String, OrionCmsTextWithIcon> map2 = this.offerTimeState;
            int iHashCode13 = (iHashCode12 + (map2 == null ? 0 : map2.hashCode())) * 31;
            String str8 = this.screenTitle;
            int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.screenTitleAccessibility;
            int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
            OrionFlexModsReviewSoldOutState orionFlexModsReviewSoldOutState = this.soldOutError;
            int iHashCode16 = (iHashCode15 + (orionFlexModsReviewSoldOutState == null ? 0 : orionFlexModsReviewSoldOutState.hashCode())) * 31;
            ModsOfferNotAvailableError modsOfferNotAvailableError = this.offerNotAvailableError;
            return iHashCode16 + (modsOfferNotAvailableError != null ? modsOfferNotAvailableError.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionFlexModsReviewDetailsRawContent(continueButtonCta=" + this.continueButtonCta + ", continueButtonCtaAccessibility=" + this.continueButtonCtaAccessibility + ", heightRequirementAccessibility=" + this.heightRequirementAccessibility + ", ineligibleGuestSectionTitle=" + this.ineligibleGuestSectionTitle + ", ineligibleGuestSectionTitleAccessibility=" + this.ineligibleGuestSectionTitleAccessibility + ", ineligibleReasons=" + this.ineligibleReasons + ", newEntitlementSection=" + this.newEntitlementSection + ", partySection=" + this.partySection + ", redeemWindow=" + this.redeemWindow + ", redeemWindowAccessibility=" + this.redeemWindowAccessibility + ", originalExperienceSection=" + this.originalExperienceSection + ", otherPlansSection=" + this.otherPlansSection + ", offerTimeState=" + this.offerTimeState + ", screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", soldOutError=" + this.soldOutError + ", offerNotAvailableError=" + this.offerNotAvailableError + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J±\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016¨\u0006;"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsSelectionConfirmedRawContent;", "", "bookAnotherMessage", "", "bookAnotherMessageAccessibility", "confirmationMessage", "confirmationMessageAccessibility", "continueButtonCta", "continueButtonCtaAccessibility", "heroImage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;", "newEntitlementSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsNewEntitlementSectionRawContent;", "partySectionTitle", "partySectionTitleAccessibility", "redeemWindow", "redeemWindowAccessibility", "screenTitle", "screenTitleAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsNewEntitlementSectionRawContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBookAnotherMessage", "()Ljava/lang/String;", "getBookAnotherMessageAccessibility", "getConfirmationMessage", "getConfirmationMessageAccessibility", "getContinueButtonCta", "getContinueButtonCtaAccessibility", "getHeroImage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;", "getNewEntitlementSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsNewEntitlementSectionRawContent;", "getPartySectionTitle", "getPartySectionTitleAccessibility", "getRedeemWindow", "getRedeemWindowAccessibility", "getScreenTitle", "getScreenTitleAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexModsSelectionConfirmedRawContent {

        @Nullable
        private final String bookAnotherMessage;

        @Nullable
        private final String bookAnotherMessageAccessibility;

        @Nullable
        private final String confirmationMessage;

        @Nullable
        private final String confirmationMessageAccessibility;

        @Nullable
        private final String continueButtonCta;

        @Nullable
        private final String continueButtonCtaAccessibility;

        @Nullable
        private final OrionLandingIntro.HeroImage heroImage;

        @Nullable
        private final OrionFlexModsReviewDetailsRawContent.OrionFlexModsNewEntitlementSectionRawContent newEntitlementSection;

        @Nullable
        private final String partySectionTitle;

        @Nullable
        private final String partySectionTitleAccessibility;

        @Nullable
        private final String redeemWindow;

        @Nullable
        private final String redeemWindowAccessibility;

        @Nullable
        private final String screenTitle;

        @Nullable
        private final String screenTitleAccessibility;

        public OrionFlexModsSelectionConfirmedRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable OrionLandingIntro.HeroImage heroImage, @Nullable OrionFlexModsReviewDetailsRawContent.OrionFlexModsNewEntitlementSectionRawContent orionFlexModsNewEntitlementSectionRawContent, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12) {
            this.bookAnotherMessage = str;
            this.bookAnotherMessageAccessibility = str2;
            this.confirmationMessage = str3;
            this.confirmationMessageAccessibility = str4;
            this.continueButtonCta = str5;
            this.continueButtonCtaAccessibility = str6;
            this.heroImage = heroImage;
            this.newEntitlementSection = orionFlexModsNewEntitlementSectionRawContent;
            this.partySectionTitle = str7;
            this.partySectionTitleAccessibility = str8;
            this.redeemWindow = str9;
            this.redeemWindowAccessibility = str10;
            this.screenTitle = str11;
            this.screenTitleAccessibility = str12;
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBookAnotherMessage() {
            return this.bookAnotherMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getPartySectionTitleAccessibility() {
            return this.partySectionTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getRedeemWindow() {
            return this.redeemWindow;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getRedeemWindowAccessibility() {
            return this.redeemWindowAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getScreenTitleAccessibility() {
            return this.screenTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBookAnotherMessageAccessibility() {
            return this.bookAnotherMessageAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getConfirmationMessage() {
            return this.confirmationMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getConfirmationMessageAccessibility() {
            return this.confirmationMessageAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getContinueButtonCta() {
            return this.continueButtonCta;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getContinueButtonCtaAccessibility() {
            return this.continueButtonCtaAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final OrionLandingIntro.HeroImage getHeroImage() {
            return this.heroImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final OrionFlexModsReviewDetailsRawContent.OrionFlexModsNewEntitlementSectionRawContent getNewEntitlementSection() {
            return this.newEntitlementSection;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getPartySectionTitle() {
            return this.partySectionTitle;
        }

        @NotNull
        public final OrionFlexModsSelectionConfirmedRawContent copy(@Nullable String bookAnotherMessage, @Nullable String bookAnotherMessageAccessibility, @Nullable String confirmationMessage, @Nullable String confirmationMessageAccessibility, @Nullable String continueButtonCta, @Nullable String continueButtonCtaAccessibility, @Nullable OrionLandingIntro.HeroImage heroImage, @Nullable OrionFlexModsReviewDetailsRawContent.OrionFlexModsNewEntitlementSectionRawContent newEntitlementSection, @Nullable String partySectionTitle, @Nullable String partySectionTitleAccessibility, @Nullable String redeemWindow, @Nullable String redeemWindowAccessibility, @Nullable String screenTitle, @Nullable String screenTitleAccessibility) {
            return new OrionFlexModsSelectionConfirmedRawContent(bookAnotherMessage, bookAnotherMessageAccessibility, confirmationMessage, confirmationMessageAccessibility, continueButtonCta, continueButtonCtaAccessibility, heroImage, newEntitlementSection, partySectionTitle, partySectionTitleAccessibility, redeemWindow, redeemWindowAccessibility, screenTitle, screenTitleAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexModsSelectionConfirmedRawContent)) {
                return false;
            }
            OrionFlexModsSelectionConfirmedRawContent orionFlexModsSelectionConfirmedRawContent = (OrionFlexModsSelectionConfirmedRawContent) other;
            return Intrinsics.areEqual(this.bookAnotherMessage, orionFlexModsSelectionConfirmedRawContent.bookAnotherMessage) && Intrinsics.areEqual(this.bookAnotherMessageAccessibility, orionFlexModsSelectionConfirmedRawContent.bookAnotherMessageAccessibility) && Intrinsics.areEqual(this.confirmationMessage, orionFlexModsSelectionConfirmedRawContent.confirmationMessage) && Intrinsics.areEqual(this.confirmationMessageAccessibility, orionFlexModsSelectionConfirmedRawContent.confirmationMessageAccessibility) && Intrinsics.areEqual(this.continueButtonCta, orionFlexModsSelectionConfirmedRawContent.continueButtonCta) && Intrinsics.areEqual(this.continueButtonCtaAccessibility, orionFlexModsSelectionConfirmedRawContent.continueButtonCtaAccessibility) && Intrinsics.areEqual(this.heroImage, orionFlexModsSelectionConfirmedRawContent.heroImage) && Intrinsics.areEqual(this.newEntitlementSection, orionFlexModsSelectionConfirmedRawContent.newEntitlementSection) && Intrinsics.areEqual(this.partySectionTitle, orionFlexModsSelectionConfirmedRawContent.partySectionTitle) && Intrinsics.areEqual(this.partySectionTitleAccessibility, orionFlexModsSelectionConfirmedRawContent.partySectionTitleAccessibility) && Intrinsics.areEqual(this.redeemWindow, orionFlexModsSelectionConfirmedRawContent.redeemWindow) && Intrinsics.areEqual(this.redeemWindowAccessibility, orionFlexModsSelectionConfirmedRawContent.redeemWindowAccessibility) && Intrinsics.areEqual(this.screenTitle, orionFlexModsSelectionConfirmedRawContent.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, orionFlexModsSelectionConfirmedRawContent.screenTitleAccessibility);
        }

        @Nullable
        public final String getBookAnotherMessage() {
            return this.bookAnotherMessage;
        }

        @Nullable
        public final String getBookAnotherMessageAccessibility() {
            return this.bookAnotherMessageAccessibility;
        }

        @Nullable
        public final String getConfirmationMessage() {
            return this.confirmationMessage;
        }

        @Nullable
        public final String getConfirmationMessageAccessibility() {
            return this.confirmationMessageAccessibility;
        }

        @Nullable
        public final String getContinueButtonCta() {
            return this.continueButtonCta;
        }

        @Nullable
        public final String getContinueButtonCtaAccessibility() {
            return this.continueButtonCtaAccessibility;
        }

        @Nullable
        public final OrionLandingIntro.HeroImage getHeroImage() {
            return this.heroImage;
        }

        @Nullable
        public final OrionFlexModsReviewDetailsRawContent.OrionFlexModsNewEntitlementSectionRawContent getNewEntitlementSection() {
            return this.newEntitlementSection;
        }

        @Nullable
        public final String getPartySectionTitle() {
            return this.partySectionTitle;
        }

        @Nullable
        public final String getPartySectionTitleAccessibility() {
            return this.partySectionTitleAccessibility;
        }

        @Nullable
        public final String getRedeemWindow() {
            return this.redeemWindow;
        }

        @Nullable
        public final String getRedeemWindowAccessibility() {
            return this.redeemWindowAccessibility;
        }

        @Nullable
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        public final String getScreenTitleAccessibility() {
            return this.screenTitleAccessibility;
        }

        public int hashCode() {
            String str = this.bookAnotherMessage;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.bookAnotherMessageAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.confirmationMessage;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.confirmationMessageAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.continueButtonCta;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.continueButtonCtaAccessibility;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            OrionLandingIntro.HeroImage heroImage = this.heroImage;
            int iHashCode7 = (iHashCode6 + (heroImage == null ? 0 : heroImage.hashCode())) * 31;
            OrionFlexModsReviewDetailsRawContent.OrionFlexModsNewEntitlementSectionRawContent orionFlexModsNewEntitlementSectionRawContent = this.newEntitlementSection;
            int iHashCode8 = (iHashCode7 + (orionFlexModsNewEntitlementSectionRawContent == null ? 0 : orionFlexModsNewEntitlementSectionRawContent.hashCode())) * 31;
            String str7 = this.partySectionTitle;
            int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.partySectionTitleAccessibility;
            int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.redeemWindow;
            int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.redeemWindowAccessibility;
            int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.screenTitle;
            int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.screenTitleAccessibility;
            return iHashCode13 + (str12 != null ? str12.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionFlexModsSelectionConfirmedRawContent(bookAnotherMessage=" + this.bookAnotherMessage + ", bookAnotherMessageAccessibility=" + this.bookAnotherMessageAccessibility + ", confirmationMessage=" + this.confirmationMessage + ", confirmationMessageAccessibility=" + this.confirmationMessageAccessibility + ", continueButtonCta=" + this.continueButtonCta + ", continueButtonCtaAccessibility=" + this.continueButtonCtaAccessibility + ", heroImage=" + this.heroImage + ", newEntitlementSection=" + this.newEntitlementSection + ", partySectionTitle=" + this.partySectionTitle + ", partySectionTitleAccessibility=" + this.partySectionTitleAccessibility + ", redeemWindow=" + this.redeemWindow + ", redeemWindowAccessibility=" + this.redeemWindowAccessibility + ", screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ")";
        }
    }

    public OrionModifyFlexRawContent(@Nullable OrionFlexModifyExperienceRawContent orionFlexModifyExperienceRawContent, @Nullable OrionFlexModsReviewDetailsRawContent orionFlexModsReviewDetailsRawContent, @Nullable OrionFlexModsSelectionConfirmedRawContent orionFlexModsSelectionConfirmedRawContent, @Nullable OrionFlexModsModifyPartyRawContent orionFlexModsModifyPartyRawContent) {
        this.modifyExperience = orionFlexModifyExperienceRawContent;
        this.reviewDetails = orionFlexModsReviewDetailsRawContent;
        this.selectionConfirmed = orionFlexModsSelectionConfirmedRawContent;
        this.selectGuest = orionFlexModsModifyPartyRawContent;
    }

    public static /* synthetic */ OrionModifyFlexRawContent copy$default(OrionModifyFlexRawContent orionModifyFlexRawContent, OrionFlexModifyExperienceRawContent orionFlexModifyExperienceRawContent, OrionFlexModsReviewDetailsRawContent orionFlexModsReviewDetailsRawContent, OrionFlexModsSelectionConfirmedRawContent orionFlexModsSelectionConfirmedRawContent, OrionFlexModsModifyPartyRawContent orionFlexModsModifyPartyRawContent, int i, Object obj) {
        if ((i & 1) != 0) {
            orionFlexModifyExperienceRawContent = orionModifyFlexRawContent.modifyExperience;
        }
        if ((i & 2) != 0) {
            orionFlexModsReviewDetailsRawContent = orionModifyFlexRawContent.reviewDetails;
        }
        if ((i & 4) != 0) {
            orionFlexModsSelectionConfirmedRawContent = orionModifyFlexRawContent.selectionConfirmed;
        }
        if ((i & 8) != 0) {
            orionFlexModsModifyPartyRawContent = orionModifyFlexRawContent.selectGuest;
        }
        return orionModifyFlexRawContent.copy(orionFlexModifyExperienceRawContent, orionFlexModsReviewDetailsRawContent, orionFlexModsSelectionConfirmedRawContent, orionFlexModsModifyPartyRawContent);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionFlexModifyExperienceRawContent getModifyExperience() {
        return this.modifyExperience;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionFlexModsReviewDetailsRawContent getReviewDetails() {
        return this.reviewDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionFlexModsSelectionConfirmedRawContent getSelectionConfirmed() {
        return this.selectionConfirmed;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionFlexModsModifyPartyRawContent getSelectGuest() {
        return this.selectGuest;
    }

    @NotNull
    public final OrionModifyFlexRawContent copy(@Nullable OrionFlexModifyExperienceRawContent modifyExperience, @Nullable OrionFlexModsReviewDetailsRawContent reviewDetails, @Nullable OrionFlexModsSelectionConfirmedRawContent selectionConfirmed, @Nullable OrionFlexModsModifyPartyRawContent selectGuest) {
        return new OrionModifyFlexRawContent(modifyExperience, reviewDetails, selectionConfirmed, selectGuest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionModifyFlexRawContent)) {
            return false;
        }
        OrionModifyFlexRawContent orionModifyFlexRawContent = (OrionModifyFlexRawContent) other;
        return Intrinsics.areEqual(this.modifyExperience, orionModifyFlexRawContent.modifyExperience) && Intrinsics.areEqual(this.reviewDetails, orionModifyFlexRawContent.reviewDetails) && Intrinsics.areEqual(this.selectionConfirmed, orionModifyFlexRawContent.selectionConfirmed) && Intrinsics.areEqual(this.selectGuest, orionModifyFlexRawContent.selectGuest);
    }

    @Nullable
    public final OrionFlexModifyExperienceRawContent getModifyExperience() {
        return this.modifyExperience;
    }

    @Nullable
    public final OrionFlexModsReviewDetailsRawContent getReviewDetails() {
        return this.reviewDetails;
    }

    @Nullable
    public final OrionFlexModsModifyPartyRawContent getSelectGuest() {
        return this.selectGuest;
    }

    @Nullable
    public final OrionFlexModsSelectionConfirmedRawContent getSelectionConfirmed() {
        return this.selectionConfirmed;
    }

    public int hashCode() {
        OrionFlexModifyExperienceRawContent orionFlexModifyExperienceRawContent = this.modifyExperience;
        int iHashCode = (orionFlexModifyExperienceRawContent == null ? 0 : orionFlexModifyExperienceRawContent.hashCode()) * 31;
        OrionFlexModsReviewDetailsRawContent orionFlexModsReviewDetailsRawContent = this.reviewDetails;
        int iHashCode2 = (iHashCode + (orionFlexModsReviewDetailsRawContent == null ? 0 : orionFlexModsReviewDetailsRawContent.hashCode())) * 31;
        OrionFlexModsSelectionConfirmedRawContent orionFlexModsSelectionConfirmedRawContent = this.selectionConfirmed;
        int iHashCode3 = (iHashCode2 + (orionFlexModsSelectionConfirmedRawContent == null ? 0 : orionFlexModsSelectionConfirmedRawContent.hashCode())) * 31;
        OrionFlexModsModifyPartyRawContent orionFlexModsModifyPartyRawContent = this.selectGuest;
        return iHashCode3 + (orionFlexModsModifyPartyRawContent != null ? orionFlexModsModifyPartyRawContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionModifyFlexRawContent(modifyExperience=" + this.modifyExperience + ", reviewDetails=" + this.reviewDetails + ", selectionConfirmed=" + this.selectionConfirmed + ", selectGuest=" + this.selectGuest + ")";
    }
}
