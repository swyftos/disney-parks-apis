package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.time.LocalDateTime;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 k2\u00020\u0001:\f`abcdefghijkB©\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ8\u0010<\u001a\u00020\u00062\b\u0010=\u001a\u0004\u0018\u00010\u00062\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0006J0\u0010D\u001a\u00020\u00062\b\u0010=\u001a\u0004\u0018\u00010\u00062\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u0006J\u001a\u0010E\u001a\u00020\u00032\b\u0010F\u001a\u0004\u0018\u00010G2\b\u0010H\u001a\u0004\u0018\u00010GJ\t\u0010I\u001a\u00020\u0003HÆ\u0003J\u0015\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0015\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\t\u0010L\u001a\u00020\nHÆ\u0003J\t\u0010M\u001a\u00020\fHÆ\u0003J\t\u0010N\u001a\u00020\bHÆ\u0003J\t\u0010O\u001a\u00020\u000fHÆ\u0003J\t\u0010P\u001a\u00020\u0006HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0016HÆ\u0003J\t\u0010V\u001a\u00020\u0018HÆ\u0003J\t\u0010W\u001a\u00020\u001aHÆ\u0003J\t\u0010X\u001a\u00020\u001cHÆ\u0003J\t\u0010Y\u001a\u00020\u0006HÆ\u0003JË\u0001\u0010Z\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u0006HÆ\u0001J\u0013\u0010[\u001a\u00020\\2\b\u0010]\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010^\u001a\u00020?HÖ\u0001J\t\u0010_\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010!R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\u001d\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b;\u0010.¨\u0006l"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ptrStates", "", "", "closedExperienceStates", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "entitlementOfferGroupsContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexEntitlementOfferGroupsContent;", "flexOfferWithTitleContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexOfferStatesWithTitleContent;", "existingEntitlementContent", "nextShowOffer", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OrionModsNextShowOfferContent;", "itemAccessibility", "legalDisclaimer", "loadingExperiences", "modifyExperienceSectionHeader", "modifyTimeSectionHeader", "standByOfferWithTitleContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$StandByOfferStatesWithTitleContent;", "experiencesLoadingFailedError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsExperiencesLoadingFailedError;", "noExperiences", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsNoExperiences;", "llSmallIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "operationalDateToday", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexEntitlementOfferGroupsContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexOfferStatesWithTitleContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OrionModsNextShowOfferContent;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$StandByOfferStatesWithTitleContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsExperiencesLoadingFailedError;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsNoExperiences;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getPtrStates", "()Ljava/util/Map;", "getClosedExperienceStates", "getEntitlementOfferGroupsContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexEntitlementOfferGroupsContent;", "getFlexOfferWithTitleContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexOfferStatesWithTitleContent;", "getExistingEntitlementContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getNextShowOffer", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OrionModsNextShowOfferContent;", "getItemAccessibility", "()Ljava/lang/String;", "getLegalDisclaimer", "getLoadingExperiences", "getModifyExperienceSectionHeader", "getModifyTimeSectionHeader", "getStandByOfferWithTitleContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$StandByOfferStatesWithTitleContent;", "getExperiencesLoadingFailedError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsExperiencesLoadingFailedError;", "getNoExperiences", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsNoExperiences;", "getLlSmallIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getOperationalDateToday", "getStandByNextShowOfferAvailableStateAccessibilityText", "placeholderCopy", "currentOption", "", "totalOptions", "productName", "timeText", "ctaText", "getStandByNextShowOfferUnavailableStateAccessibilityText", "getExistingEntitlementText", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "toString", "FlexEntitlementOfferGroupsContent", "FlexEntitlementOfferGroupContent", "FlexOfferStatesWithTitleContent", "FlexOfferStatesContent", "StandByOfferStatesWithTitleContent", "StandByOfferStatesContent", "OfferStateContent", "OrionModsNextShowOfferContent", "ModsOfferButtonStateContent", "ModsExperiencesLoadingFailedError", "ModsNoExperiences", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexModsModifyExperienceScreenContent {

    @NotNull
    private static final String COPY_PLACEHOLDER = "{copy}";

    @NotNull
    private static final String CTA_COPY_PLACEHOLDER = "{ctaCopy}";

    @NotNull
    private static final String ITEM_COUNT_PLACEHOLDER = "{itemCount}";

    @NotNull
    private static final String ITEM_POSITION_PLACEHOLDER = "{itemPosition}";

    @NotNull
    public static final String KEY_CLOSED_EXPERIENCES_CLOSED_STATE = "CLOSED";

    @NotNull
    private static final String TIME_WINDOW_PLACEHOLDER = "{timeWindow}";

    @NotNull
    private static final String TITLE_PLACEHOLDER = "{title}";

    @NotNull
    private final Map<String, OrionTextWithIcon> closedExperienceStates;

    @NotNull
    private final FlexEntitlementOfferGroupsContent entitlementOfferGroupsContent;

    @NotNull
    private final OrionTextWithIcon existingEntitlementContent;

    @NotNull
    private final ModsExperiencesLoadingFailedError experiencesLoadingFailedError;

    @NotNull
    private final FlexOfferStatesWithTitleContent flexOfferWithTitleContent;

    @NotNull
    private final String itemAccessibility;

    @NotNull
    private final TextWithAccessibility legalDisclaimer;

    @NotNull
    private final MAAssetType llSmallIcon;

    @NotNull
    private final TextWithAccessibility loadingExperiences;

    @NotNull
    private final TextWithAccessibility modifyExperienceSectionHeader;

    @NotNull
    private final TextWithAccessibility modifyTimeSectionHeader;

    @NotNull
    private final OrionModsNextShowOfferContent nextShowOffer;

    @NotNull
    private final ModsNoExperiences noExperiences;

    @NotNull
    private final String operationalDateToday;

    @NotNull
    private final Map<String, TextWithAccessibility> ptrStates;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final StandByOfferStatesWithTitleContent standByOfferWithTitleContent;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexEntitlementOfferGroupContent;", "", "moreSectionHeader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "preferredSectionHeader", "unavailableSectionHeader", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getMoreSectionHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getPreferredSectionHeader", "getUnavailableSectionHeader", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FlexEntitlementOfferGroupContent {

        @NotNull
        private final TextWithAccessibility moreSectionHeader;

        @NotNull
        private final TextWithAccessibility preferredSectionHeader;

        @NotNull
        private final TextWithAccessibility unavailableSectionHeader;

        public FlexEntitlementOfferGroupContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "moreSectionHeader");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "preferredSectionHeader");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "unavailableSectionHeader");
            this.moreSectionHeader = textWithAccessibility;
            this.preferredSectionHeader = textWithAccessibility2;
            this.unavailableSectionHeader = textWithAccessibility3;
        }

        public static /* synthetic */ FlexEntitlementOfferGroupContent copy$default(FlexEntitlementOfferGroupContent flexEntitlementOfferGroupContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = flexEntitlementOfferGroupContent.moreSectionHeader;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = flexEntitlementOfferGroupContent.preferredSectionHeader;
            }
            if ((i & 4) != 0) {
                textWithAccessibility3 = flexEntitlementOfferGroupContent.unavailableSectionHeader;
            }
            return flexEntitlementOfferGroupContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getMoreSectionHeader() {
            return this.moreSectionHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getPreferredSectionHeader() {
            return this.preferredSectionHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getUnavailableSectionHeader() {
            return this.unavailableSectionHeader;
        }

        @NotNull
        public final FlexEntitlementOfferGroupContent copy(@NotNull TextWithAccessibility moreSectionHeader, @NotNull TextWithAccessibility preferredSectionHeader, @NotNull TextWithAccessibility unavailableSectionHeader) {
            Intrinsics.checkNotNullParameter(moreSectionHeader, "moreSectionHeader");
            Intrinsics.checkNotNullParameter(preferredSectionHeader, "preferredSectionHeader");
            Intrinsics.checkNotNullParameter(unavailableSectionHeader, "unavailableSectionHeader");
            return new FlexEntitlementOfferGroupContent(moreSectionHeader, preferredSectionHeader, unavailableSectionHeader);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlexEntitlementOfferGroupContent)) {
                return false;
            }
            FlexEntitlementOfferGroupContent flexEntitlementOfferGroupContent = (FlexEntitlementOfferGroupContent) other;
            return Intrinsics.areEqual(this.moreSectionHeader, flexEntitlementOfferGroupContent.moreSectionHeader) && Intrinsics.areEqual(this.preferredSectionHeader, flexEntitlementOfferGroupContent.preferredSectionHeader) && Intrinsics.areEqual(this.unavailableSectionHeader, flexEntitlementOfferGroupContent.unavailableSectionHeader);
        }

        @NotNull
        public final TextWithAccessibility getMoreSectionHeader() {
            return this.moreSectionHeader;
        }

        @NotNull
        public final TextWithAccessibility getPreferredSectionHeader() {
            return this.preferredSectionHeader;
        }

        @NotNull
        public final TextWithAccessibility getUnavailableSectionHeader() {
            return this.unavailableSectionHeader;
        }

        public int hashCode() {
            return (((this.moreSectionHeader.hashCode() * 31) + this.preferredSectionHeader.hashCode()) * 31) + this.unavailableSectionHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlexEntitlementOfferGroupContent(moreSectionHeader=" + this.moreSectionHeader + ", preferredSectionHeader=" + this.preferredSectionHeader + ", unavailableSectionHeader=" + this.unavailableSectionHeader + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexEntitlementOfferGroupsContent;", "", "experiences", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexEntitlementOfferGroupContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexEntitlementOfferGroupContent;)V", "getExperiences", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexEntitlementOfferGroupContent;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FlexEntitlementOfferGroupsContent {

        @NotNull
        private final FlexEntitlementOfferGroupContent experiences;

        public FlexEntitlementOfferGroupsContent(@NotNull FlexEntitlementOfferGroupContent flexEntitlementOfferGroupContent) {
            Intrinsics.checkNotNullParameter(flexEntitlementOfferGroupContent, "experiences");
            this.experiences = flexEntitlementOfferGroupContent;
        }

        public static /* synthetic */ FlexEntitlementOfferGroupsContent copy$default(FlexEntitlementOfferGroupsContent flexEntitlementOfferGroupsContent, FlexEntitlementOfferGroupContent flexEntitlementOfferGroupContent, int i, Object obj) {
            if ((i & 1) != 0) {
                flexEntitlementOfferGroupContent = flexEntitlementOfferGroupsContent.experiences;
            }
            return flexEntitlementOfferGroupsContent.copy(flexEntitlementOfferGroupContent);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FlexEntitlementOfferGroupContent getExperiences() {
            return this.experiences;
        }

        @NotNull
        public final FlexEntitlementOfferGroupsContent copy(@NotNull FlexEntitlementOfferGroupContent experiences) {
            Intrinsics.checkNotNullParameter(experiences, "experiences");
            return new FlexEntitlementOfferGroupsContent(experiences);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlexEntitlementOfferGroupsContent) && Intrinsics.areEqual(this.experiences, ((FlexEntitlementOfferGroupsContent) other).experiences);
        }

        @NotNull
        public final FlexEntitlementOfferGroupContent getExperiences() {
            return this.experiences;
        }

        public int hashCode() {
            return this.experiences.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlexEntitlementOfferGroupsContent(experiences=" + this.experiences + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexOfferStatesContent;", "", "available", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;", "availableRopeDropped", "unavailable", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;)V", "getAvailable", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;", "getAvailableRopeDropped", "getUnavailable", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FlexOfferStatesContent {

        @NotNull
        private final OfferStateContent available;

        @NotNull
        private final OfferStateContent availableRopeDropped;

        @NotNull
        private final OfferStateContent unavailable;

        public FlexOfferStatesContent(@NotNull OfferStateContent offerStateContent, @NotNull OfferStateContent offerStateContent2, @NotNull OfferStateContent offerStateContent3) {
            Intrinsics.checkNotNullParameter(offerStateContent, "available");
            Intrinsics.checkNotNullParameter(offerStateContent2, "availableRopeDropped");
            Intrinsics.checkNotNullParameter(offerStateContent3, "unavailable");
            this.available = offerStateContent;
            this.availableRopeDropped = offerStateContent2;
            this.unavailable = offerStateContent3;
        }

        public static /* synthetic */ FlexOfferStatesContent copy$default(FlexOfferStatesContent flexOfferStatesContent, OfferStateContent offerStateContent, OfferStateContent offerStateContent2, OfferStateContent offerStateContent3, int i, Object obj) {
            if ((i & 1) != 0) {
                offerStateContent = flexOfferStatesContent.available;
            }
            if ((i & 2) != 0) {
                offerStateContent2 = flexOfferStatesContent.availableRopeDropped;
            }
            if ((i & 4) != 0) {
                offerStateContent3 = flexOfferStatesContent.unavailable;
            }
            return flexOfferStatesContent.copy(offerStateContent, offerStateContent2, offerStateContent3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OfferStateContent getAvailable() {
            return this.available;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OfferStateContent getAvailableRopeDropped() {
            return this.availableRopeDropped;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OfferStateContent getUnavailable() {
            return this.unavailable;
        }

        @NotNull
        public final FlexOfferStatesContent copy(@NotNull OfferStateContent available, @NotNull OfferStateContent availableRopeDropped, @NotNull OfferStateContent unavailable) {
            Intrinsics.checkNotNullParameter(available, "available");
            Intrinsics.checkNotNullParameter(availableRopeDropped, "availableRopeDropped");
            Intrinsics.checkNotNullParameter(unavailable, "unavailable");
            return new FlexOfferStatesContent(available, availableRopeDropped, unavailable);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlexOfferStatesContent)) {
                return false;
            }
            FlexOfferStatesContent flexOfferStatesContent = (FlexOfferStatesContent) other;
            return Intrinsics.areEqual(this.available, flexOfferStatesContent.available) && Intrinsics.areEqual(this.availableRopeDropped, flexOfferStatesContent.availableRopeDropped) && Intrinsics.areEqual(this.unavailable, flexOfferStatesContent.unavailable);
        }

        @NotNull
        public final OfferStateContent getAvailable() {
            return this.available;
        }

        @NotNull
        public final OfferStateContent getAvailableRopeDropped() {
            return this.availableRopeDropped;
        }

        @NotNull
        public final OfferStateContent getUnavailable() {
            return this.unavailable;
        }

        public int hashCode() {
            return (((this.available.hashCode() * 31) + this.availableRopeDropped.hashCode()) * 31) + this.unavailable.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlexOfferStatesContent(available=" + this.available + ", availableRopeDropped=" + this.availableRopeDropped + ", unavailable=" + this.unavailable + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexOfferStatesWithTitleContent;", "", "states", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexOfferStatesContent;", "title", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexOfferStatesContent;Ljava/lang/String;)V", "getStates", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$FlexOfferStatesContent;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FlexOfferStatesWithTitleContent {

        @NotNull
        private final FlexOfferStatesContent states;

        @NotNull
        private final String title;

        public FlexOfferStatesWithTitleContent(@NotNull FlexOfferStatesContent flexOfferStatesContent, @NotNull String str) {
            Intrinsics.checkNotNullParameter(flexOfferStatesContent, "states");
            Intrinsics.checkNotNullParameter(str, "title");
            this.states = flexOfferStatesContent;
            this.title = str;
        }

        public static /* synthetic */ FlexOfferStatesWithTitleContent copy$default(FlexOfferStatesWithTitleContent flexOfferStatesWithTitleContent, FlexOfferStatesContent flexOfferStatesContent, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                flexOfferStatesContent = flexOfferStatesWithTitleContent.states;
            }
            if ((i & 2) != 0) {
                str = flexOfferStatesWithTitleContent.title;
            }
            return flexOfferStatesWithTitleContent.copy(flexOfferStatesContent, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FlexOfferStatesContent getStates() {
            return this.states;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final FlexOfferStatesWithTitleContent copy(@NotNull FlexOfferStatesContent states, @NotNull String title) {
            Intrinsics.checkNotNullParameter(states, "states");
            Intrinsics.checkNotNullParameter(title, "title");
            return new FlexOfferStatesWithTitleContent(states, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlexOfferStatesWithTitleContent)) {
                return false;
            }
            FlexOfferStatesWithTitleContent flexOfferStatesWithTitleContent = (FlexOfferStatesWithTitleContent) other;
            return Intrinsics.areEqual(this.states, flexOfferStatesWithTitleContent.states) && Intrinsics.areEqual(this.title, flexOfferStatesWithTitleContent.title);
        }

        @NotNull
        public final FlexOfferStatesContent getStates() {
            return this.states;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.states.hashCode() * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlexOfferStatesWithTitleContent(states=" + this.states + ", title=" + this.title + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsExperiencesLoadingFailedError;", "", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "retryLinkText", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getRetryLinkText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ModsExperiencesLoadingFailedError {

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final MAAssetType icon;

        @NotNull
        private final TextWithAccessibility retryLinkText;

        @NotNull
        private final TextWithAccessibility title;

        public ModsExperiencesLoadingFailedError(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
            Intrinsics.checkNotNullParameter(mAAssetType, "icon");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "retryLinkText");
            this.icon = mAAssetType;
            this.title = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.retryLinkText = textWithAccessibility3;
        }

        public static /* synthetic */ ModsExperiencesLoadingFailedError copy$default(ModsExperiencesLoadingFailedError modsExperiencesLoadingFailedError, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = modsExperiencesLoadingFailedError.icon;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = modsExperiencesLoadingFailedError.title;
            }
            if ((i & 4) != 0) {
                textWithAccessibility2 = modsExperiencesLoadingFailedError.description;
            }
            if ((i & 8) != 0) {
                textWithAccessibility3 = modsExperiencesLoadingFailedError.retryLinkText;
            }
            return modsExperiencesLoadingFailedError.copy(mAAssetType, textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getRetryLinkText() {
            return this.retryLinkText;
        }

        @NotNull
        public final ModsExperiencesLoadingFailedError copy(@NotNull MAAssetType icon, @NotNull TextWithAccessibility title, @NotNull TextWithAccessibility description, @NotNull TextWithAccessibility retryLinkText) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(retryLinkText, "retryLinkText");
            return new ModsExperiencesLoadingFailedError(icon, title, description, retryLinkText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModsExperiencesLoadingFailedError)) {
                return false;
            }
            ModsExperiencesLoadingFailedError modsExperiencesLoadingFailedError = (ModsExperiencesLoadingFailedError) other;
            return Intrinsics.areEqual(this.icon, modsExperiencesLoadingFailedError.icon) && Intrinsics.areEqual(this.title, modsExperiencesLoadingFailedError.title) && Intrinsics.areEqual(this.description, modsExperiencesLoadingFailedError.description) && Intrinsics.areEqual(this.retryLinkText, modsExperiencesLoadingFailedError.retryLinkText);
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        public final TextWithAccessibility getRetryLinkText() {
            return this.retryLinkText;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.retryLinkText.hashCode();
        }

        @NotNull
        public String toString() {
            return "ModsExperiencesLoadingFailedError(icon=" + this.icon + ", title=" + this.title + ", description=" + this.description + ", retryLinkText=" + this.retryLinkText + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsNoExperiences;", "", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "message", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ModsNoExperiences {

        @NotNull
        private final MAAssetType icon;

        @NotNull
        private final TextWithAccessibility message;

        public ModsNoExperiences(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(mAAssetType, "icon");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
            this.icon = mAAssetType;
            this.message = textWithAccessibility;
        }

        public static /* synthetic */ ModsNoExperiences copy$default(ModsNoExperiences modsNoExperiences, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = modsNoExperiences.icon;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = modsNoExperiences.message;
            }
            return modsNoExperiences.copy(mAAssetType, textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getMessage() {
            return this.message;
        }

        @NotNull
        public final ModsNoExperiences copy(@NotNull MAAssetType icon, @NotNull TextWithAccessibility message) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(message, "message");
            return new ModsNoExperiences(icon, message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModsNoExperiences)) {
                return false;
            }
            ModsNoExperiences modsNoExperiences = (ModsNoExperiences) other;
            return Intrinsics.areEqual(this.icon, modsNoExperiences.icon) && Intrinsics.areEqual(this.message, modsNoExperiences.message);
        }

        @NotNull
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        public final TextWithAccessibility getMessage() {
            return this.message;
        }

        public int hashCode() {
            return (this.icon.hashCode() * 31) + this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "ModsNoExperiences(icon=" + this.icon + ", message=" + this.message + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsOfferButtonStateContent;", "", "linkText", "", "stateText", "accessibility", "enhancedStateText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLinkText", "()Ljava/lang/String;", "getStateText", "getAccessibility", "getEnhancedStateText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ModsOfferButtonStateContent {

        @NotNull
        private final String accessibility;

        @NotNull
        private final String enhancedStateText;

        @NotNull
        private final String linkText;

        @NotNull
        private final String stateText;

        public ModsOfferButtonStateContent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str, "linkText");
            Intrinsics.checkNotNullParameter(str2, "stateText");
            Intrinsics.checkNotNullParameter(str3, "accessibility");
            Intrinsics.checkNotNullParameter(str4, "enhancedStateText");
            this.linkText = str;
            this.stateText = str2;
            this.accessibility = str3;
            this.enhancedStateText = str4;
        }

        public static /* synthetic */ ModsOfferButtonStateContent copy$default(ModsOfferButtonStateContent modsOfferButtonStateContent, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = modsOfferButtonStateContent.linkText;
            }
            if ((i & 2) != 0) {
                str2 = modsOfferButtonStateContent.stateText;
            }
            if ((i & 4) != 0) {
                str3 = modsOfferButtonStateContent.accessibility;
            }
            if ((i & 8) != 0) {
                str4 = modsOfferButtonStateContent.enhancedStateText;
            }
            return modsOfferButtonStateContent.copy(str, str2, str3, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLinkText() {
            return this.linkText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStateText() {
            return this.stateText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getEnhancedStateText() {
            return this.enhancedStateText;
        }

        @NotNull
        public final ModsOfferButtonStateContent copy(@NotNull String linkText, @NotNull String stateText, @NotNull String accessibility, @NotNull String enhancedStateText) {
            Intrinsics.checkNotNullParameter(linkText, "linkText");
            Intrinsics.checkNotNullParameter(stateText, "stateText");
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(enhancedStateText, "enhancedStateText");
            return new ModsOfferButtonStateContent(linkText, stateText, accessibility, enhancedStateText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModsOfferButtonStateContent)) {
                return false;
            }
            ModsOfferButtonStateContent modsOfferButtonStateContent = (ModsOfferButtonStateContent) other;
            return Intrinsics.areEqual(this.linkText, modsOfferButtonStateContent.linkText) && Intrinsics.areEqual(this.stateText, modsOfferButtonStateContent.stateText) && Intrinsics.areEqual(this.accessibility, modsOfferButtonStateContent.accessibility) && Intrinsics.areEqual(this.enhancedStateText, modsOfferButtonStateContent.enhancedStateText);
        }

        @NotNull
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final String getEnhancedStateText() {
            return this.enhancedStateText;
        }

        @NotNull
        public final String getLinkText() {
            return this.linkText;
        }

        @NotNull
        public final String getStateText() {
            return this.stateText;
        }

        public int hashCode() {
            return (((((this.linkText.hashCode() * 31) + this.stateText.hashCode()) * 31) + this.accessibility.hashCode()) * 31) + this.enhancedStateText.hashCode();
        }

        @NotNull
        public String toString() {
            return "ModsOfferButtonStateContent(linkText=" + this.linkText + ", stateText=" + this.stateText + ", accessibility=" + this.accessibility + ", enhancedStateText=" + this.enhancedStateText + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u000eHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;", "", "accessibility", "", "linkText", "stateText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getLinkText", "getStateText", "getAccessibilityText", "currentOption", "", "totalOptions", "productName", "timeText", "ctaText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OfferStateContent {

        @NotNull
        private final String accessibility;

        @NotNull
        private final String linkText;

        @NotNull
        private final String stateText;

        public OfferStateContent(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "accessibility");
            Intrinsics.checkNotNullParameter(str2, "linkText");
            Intrinsics.checkNotNullParameter(str3, "stateText");
            this.accessibility = str;
            this.linkText = str2;
            this.stateText = str3;
        }

        public static /* synthetic */ OfferStateContent copy$default(OfferStateContent offerStateContent, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = offerStateContent.accessibility;
            }
            if ((i & 2) != 0) {
                str2 = offerStateContent.linkText;
            }
            if ((i & 4) != 0) {
                str3 = offerStateContent.stateText;
            }
            return offerStateContent.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLinkText() {
            return this.linkText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStateText() {
            return this.stateText;
        }

        @NotNull
        public final OfferStateContent copy(@NotNull String accessibility, @NotNull String linkText, @NotNull String stateText) {
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(linkText, "linkText");
            Intrinsics.checkNotNullParameter(stateText, "stateText");
            return new OfferStateContent(accessibility, linkText, stateText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfferStateContent)) {
                return false;
            }
            OfferStateContent offerStateContent = (OfferStateContent) other;
            return Intrinsics.areEqual(this.accessibility, offerStateContent.accessibility) && Intrinsics.areEqual(this.linkText, offerStateContent.linkText) && Intrinsics.areEqual(this.stateText, offerStateContent.stateText);
        }

        @NotNull
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final String getAccessibilityText(int currentOption, int totalOptions, @NotNull String productName, @NotNull String timeText, @NotNull String ctaText) {
            Intrinsics.checkNotNullParameter(productName, "productName");
            Intrinsics.checkNotNullParameter(timeText, "timeText");
            Intrinsics.checkNotNullParameter(ctaText, "ctaText");
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.accessibility, OrionFlexModsModifyExperienceScreenContent.ITEM_POSITION_PLACEHOLDER, String.valueOf(currentOption), false, 4, (Object) null), OrionFlexModsModifyExperienceScreenContent.ITEM_POSITION_PLACEHOLDER, String.valueOf(currentOption), false, 4, (Object) null), OrionFlexModsModifyExperienceScreenContent.ITEM_COUNT_PLACEHOLDER, String.valueOf(totalOptions), false, 4, (Object) null), OrionFlexModsModifyExperienceScreenContent.TITLE_PLACEHOLDER, productName, false, 4, (Object) null), OrionFlexModsModifyExperienceScreenContent.COPY_PLACEHOLDER, timeText, false, 4, (Object) null), OrionFlexModsModifyExperienceScreenContent.CTA_COPY_PLACEHOLDER, ctaText, false, 4, (Object) null);
        }

        @NotNull
        public final String getLinkText() {
            return this.linkText;
        }

        @NotNull
        public final String getStateText() {
            return this.stateText;
        }

        public int hashCode() {
            return (((this.accessibility.hashCode() * 31) + this.linkText.hashCode()) * 31) + this.stateText.hashCode();
        }

        @NotNull
        public String toString() {
            return "OfferStateContent(accessibility=" + this.accessibility + ", linkText=" + this.linkText + ", stateText=" + this.stateText + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OrionModsNextShowOfferContent;", "", "title", "", "secondaryHeader", "secondaryHeaderNegative", "productIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "states", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$ModsOfferButtonStateContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getSecondaryHeader", "getSecondaryHeaderNegative", "getProductIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getStates", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionModsNextShowOfferContent {

        @NotNull
        public static final String AVAILABLE = "AVAILABLE";

        @NotNull
        public static final String UNAVAILABLE = "UNAVAILABLE";

        @Nullable
        private final MAAssetType productIcon;

        @NotNull
        private final String secondaryHeader;

        @NotNull
        private final String secondaryHeaderNegative;

        @NotNull
        private final Map<String, ModsOfferButtonStateContent> states;

        @NotNull
        private final String title;

        public OrionModsNextShowOfferContent(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable MAAssetType mAAssetType, @NotNull Map<String, ModsOfferButtonStateContent> map) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "secondaryHeader");
            Intrinsics.checkNotNullParameter(str3, "secondaryHeaderNegative");
            Intrinsics.checkNotNullParameter(map, "states");
            this.title = str;
            this.secondaryHeader = str2;
            this.secondaryHeaderNegative = str3;
            this.productIcon = mAAssetType;
            this.states = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionModsNextShowOfferContent copy$default(OrionModsNextShowOfferContent orionModsNextShowOfferContent, String str, String str2, String str3, MAAssetType mAAssetType, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionModsNextShowOfferContent.title;
            }
            if ((i & 2) != 0) {
                str2 = orionModsNextShowOfferContent.secondaryHeader;
            }
            if ((i & 4) != 0) {
                str3 = orionModsNextShowOfferContent.secondaryHeaderNegative;
            }
            if ((i & 8) != 0) {
                mAAssetType = orionModsNextShowOfferContent.productIcon;
            }
            if ((i & 16) != 0) {
                map = orionModsNextShowOfferContent.states;
            }
            Map map2 = map;
            String str4 = str3;
            return orionModsNextShowOfferContent.copy(str, str2, str4, mAAssetType, map2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSecondaryHeader() {
            return this.secondaryHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSecondaryHeaderNegative() {
            return this.secondaryHeaderNegative;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final Map<String, ModsOfferButtonStateContent> component5() {
            return this.states;
        }

        @NotNull
        public final OrionModsNextShowOfferContent copy(@NotNull String title, @NotNull String secondaryHeader, @NotNull String secondaryHeaderNegative, @Nullable MAAssetType productIcon, @NotNull Map<String, ModsOfferButtonStateContent> states) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(secondaryHeader, "secondaryHeader");
            Intrinsics.checkNotNullParameter(secondaryHeaderNegative, "secondaryHeaderNegative");
            Intrinsics.checkNotNullParameter(states, "states");
            return new OrionModsNextShowOfferContent(title, secondaryHeader, secondaryHeaderNegative, productIcon, states);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionModsNextShowOfferContent)) {
                return false;
            }
            OrionModsNextShowOfferContent orionModsNextShowOfferContent = (OrionModsNextShowOfferContent) other;
            return Intrinsics.areEqual(this.title, orionModsNextShowOfferContent.title) && Intrinsics.areEqual(this.secondaryHeader, orionModsNextShowOfferContent.secondaryHeader) && Intrinsics.areEqual(this.secondaryHeaderNegative, orionModsNextShowOfferContent.secondaryHeaderNegative) && Intrinsics.areEqual(this.productIcon, orionModsNextShowOfferContent.productIcon) && Intrinsics.areEqual(this.states, orionModsNextShowOfferContent.states);
        }

        @Nullable
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final String getSecondaryHeader() {
            return this.secondaryHeader;
        }

        @NotNull
        public final String getSecondaryHeaderNegative() {
            return this.secondaryHeaderNegative;
        }

        @NotNull
        public final Map<String, ModsOfferButtonStateContent> getStates() {
            return this.states;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((((this.title.hashCode() * 31) + this.secondaryHeader.hashCode()) * 31) + this.secondaryHeaderNegative.hashCode()) * 31;
            MAAssetType mAAssetType = this.productIcon;
            return ((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.states.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionModsNextShowOfferContent(title=" + this.title + ", secondaryHeader=" + this.secondaryHeader + ", secondaryHeaderNegative=" + this.secondaryHeaderNegative + ", productIcon=" + this.productIcon + ", states=" + this.states + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$StandByOfferStatesContent;", "", "available", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;", "availableWaitTimeSuppressed", "unavailable", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;)V", "getAvailable", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OfferStateContent;", "getAvailableWaitTimeSuppressed", "getUnavailable", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StandByOfferStatesContent {

        @NotNull
        private final OfferStateContent available;

        @NotNull
        private final OfferStateContent availableWaitTimeSuppressed;

        @NotNull
        private final OfferStateContent unavailable;

        public StandByOfferStatesContent(@NotNull OfferStateContent offerStateContent, @NotNull OfferStateContent offerStateContent2, @NotNull OfferStateContent offerStateContent3) {
            Intrinsics.checkNotNullParameter(offerStateContent, "available");
            Intrinsics.checkNotNullParameter(offerStateContent2, "availableWaitTimeSuppressed");
            Intrinsics.checkNotNullParameter(offerStateContent3, "unavailable");
            this.available = offerStateContent;
            this.availableWaitTimeSuppressed = offerStateContent2;
            this.unavailable = offerStateContent3;
        }

        public static /* synthetic */ StandByOfferStatesContent copy$default(StandByOfferStatesContent standByOfferStatesContent, OfferStateContent offerStateContent, OfferStateContent offerStateContent2, OfferStateContent offerStateContent3, int i, Object obj) {
            if ((i & 1) != 0) {
                offerStateContent = standByOfferStatesContent.available;
            }
            if ((i & 2) != 0) {
                offerStateContent2 = standByOfferStatesContent.availableWaitTimeSuppressed;
            }
            if ((i & 4) != 0) {
                offerStateContent3 = standByOfferStatesContent.unavailable;
            }
            return standByOfferStatesContent.copy(offerStateContent, offerStateContent2, offerStateContent3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OfferStateContent getAvailable() {
            return this.available;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OfferStateContent getAvailableWaitTimeSuppressed() {
            return this.availableWaitTimeSuppressed;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OfferStateContent getUnavailable() {
            return this.unavailable;
        }

        @NotNull
        public final StandByOfferStatesContent copy(@NotNull OfferStateContent available, @NotNull OfferStateContent availableWaitTimeSuppressed, @NotNull OfferStateContent unavailable) {
            Intrinsics.checkNotNullParameter(available, "available");
            Intrinsics.checkNotNullParameter(availableWaitTimeSuppressed, "availableWaitTimeSuppressed");
            Intrinsics.checkNotNullParameter(unavailable, "unavailable");
            return new StandByOfferStatesContent(available, availableWaitTimeSuppressed, unavailable);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandByOfferStatesContent)) {
                return false;
            }
            StandByOfferStatesContent standByOfferStatesContent = (StandByOfferStatesContent) other;
            return Intrinsics.areEqual(this.available, standByOfferStatesContent.available) && Intrinsics.areEqual(this.availableWaitTimeSuppressed, standByOfferStatesContent.availableWaitTimeSuppressed) && Intrinsics.areEqual(this.unavailable, standByOfferStatesContent.unavailable);
        }

        @NotNull
        public final OfferStateContent getAvailable() {
            return this.available;
        }

        @NotNull
        public final OfferStateContent getAvailableWaitTimeSuppressed() {
            return this.availableWaitTimeSuppressed;
        }

        @NotNull
        public final OfferStateContent getUnavailable() {
            return this.unavailable;
        }

        public int hashCode() {
            return (((this.available.hashCode() * 31) + this.availableWaitTimeSuppressed.hashCode()) * 31) + this.unavailable.hashCode();
        }

        @NotNull
        public String toString() {
            return "StandByOfferStatesContent(available=" + this.available + ", availableWaitTimeSuppressed=" + this.availableWaitTimeSuppressed + ", unavailable=" + this.unavailable + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$StandByOfferStatesWithTitleContent;", "", "states", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$StandByOfferStatesContent;", "title", "", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$StandByOfferStatesContent;Ljava/lang/String;)V", "getStates", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$StandByOfferStatesContent;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StandByOfferStatesWithTitleContent {

        @NotNull
        private final StandByOfferStatesContent states;

        @NotNull
        private final String title;

        public StandByOfferStatesWithTitleContent(@NotNull StandByOfferStatesContent standByOfferStatesContent, @NotNull String str) {
            Intrinsics.checkNotNullParameter(standByOfferStatesContent, "states");
            Intrinsics.checkNotNullParameter(str, "title");
            this.states = standByOfferStatesContent;
            this.title = str;
        }

        public static /* synthetic */ StandByOfferStatesWithTitleContent copy$default(StandByOfferStatesWithTitleContent standByOfferStatesWithTitleContent, StandByOfferStatesContent standByOfferStatesContent, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                standByOfferStatesContent = standByOfferStatesWithTitleContent.states;
            }
            if ((i & 2) != 0) {
                str = standByOfferStatesWithTitleContent.title;
            }
            return standByOfferStatesWithTitleContent.copy(standByOfferStatesContent, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StandByOfferStatesContent getStates() {
            return this.states;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final StandByOfferStatesWithTitleContent copy(@NotNull StandByOfferStatesContent states, @NotNull String title) {
            Intrinsics.checkNotNullParameter(states, "states");
            Intrinsics.checkNotNullParameter(title, "title");
            return new StandByOfferStatesWithTitleContent(states, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandByOfferStatesWithTitleContent)) {
                return false;
            }
            StandByOfferStatesWithTitleContent standByOfferStatesWithTitleContent = (StandByOfferStatesWithTitleContent) other;
            return Intrinsics.areEqual(this.states, standByOfferStatesWithTitleContent.states) && Intrinsics.areEqual(this.title, standByOfferStatesWithTitleContent.title);
        }

        @NotNull
        public final StandByOfferStatesContent getStates() {
            return this.states;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.states.hashCode() * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "StandByOfferStatesWithTitleContent(states=" + this.states + ", title=" + this.title + ")";
        }
    }

    public OrionFlexModsModifyExperienceScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Map<String, TextWithAccessibility> map, @NotNull Map<String, OrionTextWithIcon> map2, @NotNull FlexEntitlementOfferGroupsContent flexEntitlementOfferGroupsContent, @NotNull FlexOfferStatesWithTitleContent flexOfferStatesWithTitleContent, @NotNull OrionTextWithIcon orionTextWithIcon, @NotNull OrionModsNextShowOfferContent orionModsNextShowOfferContent, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull StandByOfferStatesWithTitleContent standByOfferStatesWithTitleContent, @NotNull ModsExperiencesLoadingFailedError modsExperiencesLoadingFailedError, @NotNull ModsNoExperiences modsNoExperiences, @NotNull MAAssetType mAAssetType, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(map, "ptrStates");
        Intrinsics.checkNotNullParameter(map2, "closedExperienceStates");
        Intrinsics.checkNotNullParameter(flexEntitlementOfferGroupsContent, "entitlementOfferGroupsContent");
        Intrinsics.checkNotNullParameter(flexOfferStatesWithTitleContent, "flexOfferWithTitleContent");
        Intrinsics.checkNotNullParameter(orionTextWithIcon, "existingEntitlementContent");
        Intrinsics.checkNotNullParameter(orionModsNextShowOfferContent, "nextShowOffer");
        Intrinsics.checkNotNullParameter(str, "itemAccessibility");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "legalDisclaimer");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "loadingExperiences");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "modifyExperienceSectionHeader");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "modifyTimeSectionHeader");
        Intrinsics.checkNotNullParameter(standByOfferStatesWithTitleContent, "standByOfferWithTitleContent");
        Intrinsics.checkNotNullParameter(modsExperiencesLoadingFailedError, "experiencesLoadingFailedError");
        Intrinsics.checkNotNullParameter(modsNoExperiences, "noExperiences");
        Intrinsics.checkNotNullParameter(mAAssetType, "llSmallIcon");
        Intrinsics.checkNotNullParameter(str2, "operationalDateToday");
        this.screenTitle = textWithAccessibility;
        this.ptrStates = map;
        this.closedExperienceStates = map2;
        this.entitlementOfferGroupsContent = flexEntitlementOfferGroupsContent;
        this.flexOfferWithTitleContent = flexOfferStatesWithTitleContent;
        this.existingEntitlementContent = orionTextWithIcon;
        this.nextShowOffer = orionModsNextShowOfferContent;
        this.itemAccessibility = str;
        this.legalDisclaimer = textWithAccessibility2;
        this.loadingExperiences = textWithAccessibility3;
        this.modifyExperienceSectionHeader = textWithAccessibility4;
        this.modifyTimeSectionHeader = textWithAccessibility5;
        this.standByOfferWithTitleContent = standByOfferStatesWithTitleContent;
        this.experiencesLoadingFailedError = modsExperiencesLoadingFailedError;
        this.noExperiences = modsNoExperiences;
        this.llSmallIcon = mAAssetType;
        this.operationalDateToday = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionFlexModsModifyExperienceScreenContent copy$default(OrionFlexModsModifyExperienceScreenContent orionFlexModsModifyExperienceScreenContent, TextWithAccessibility textWithAccessibility, Map map, Map map2, FlexEntitlementOfferGroupsContent flexEntitlementOfferGroupsContent, FlexOfferStatesWithTitleContent flexOfferStatesWithTitleContent, OrionTextWithIcon orionTextWithIcon, OrionModsNextShowOfferContent orionModsNextShowOfferContent, String str, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, StandByOfferStatesWithTitleContent standByOfferStatesWithTitleContent, ModsExperiencesLoadingFailedError modsExperiencesLoadingFailedError, ModsNoExperiences modsNoExperiences, MAAssetType mAAssetType, String str2, int i, Object obj) {
        String str3;
        MAAssetType mAAssetType2;
        TextWithAccessibility textWithAccessibility6 = (i & 1) != 0 ? orionFlexModsModifyExperienceScreenContent.screenTitle : textWithAccessibility;
        Map map3 = (i & 2) != 0 ? orionFlexModsModifyExperienceScreenContent.ptrStates : map;
        Map map4 = (i & 4) != 0 ? orionFlexModsModifyExperienceScreenContent.closedExperienceStates : map2;
        FlexEntitlementOfferGroupsContent flexEntitlementOfferGroupsContent2 = (i & 8) != 0 ? orionFlexModsModifyExperienceScreenContent.entitlementOfferGroupsContent : flexEntitlementOfferGroupsContent;
        FlexOfferStatesWithTitleContent flexOfferStatesWithTitleContent2 = (i & 16) != 0 ? orionFlexModsModifyExperienceScreenContent.flexOfferWithTitleContent : flexOfferStatesWithTitleContent;
        OrionTextWithIcon orionTextWithIcon2 = (i & 32) != 0 ? orionFlexModsModifyExperienceScreenContent.existingEntitlementContent : orionTextWithIcon;
        OrionModsNextShowOfferContent orionModsNextShowOfferContent2 = (i & 64) != 0 ? orionFlexModsModifyExperienceScreenContent.nextShowOffer : orionModsNextShowOfferContent;
        String str4 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? orionFlexModsModifyExperienceScreenContent.itemAccessibility : str;
        TextWithAccessibility textWithAccessibility7 = (i & 256) != 0 ? orionFlexModsModifyExperienceScreenContent.legalDisclaimer : textWithAccessibility2;
        TextWithAccessibility textWithAccessibility8 = (i & 512) != 0 ? orionFlexModsModifyExperienceScreenContent.loadingExperiences : textWithAccessibility3;
        TextWithAccessibility textWithAccessibility9 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionFlexModsModifyExperienceScreenContent.modifyExperienceSectionHeader : textWithAccessibility4;
        TextWithAccessibility textWithAccessibility10 = (i & 2048) != 0 ? orionFlexModsModifyExperienceScreenContent.modifyTimeSectionHeader : textWithAccessibility5;
        StandByOfferStatesWithTitleContent standByOfferStatesWithTitleContent2 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionFlexModsModifyExperienceScreenContent.standByOfferWithTitleContent : standByOfferStatesWithTitleContent;
        ModsExperiencesLoadingFailedError modsExperiencesLoadingFailedError2 = (i & 8192) != 0 ? orionFlexModsModifyExperienceScreenContent.experiencesLoadingFailedError : modsExperiencesLoadingFailedError;
        TextWithAccessibility textWithAccessibility11 = textWithAccessibility6;
        ModsNoExperiences modsNoExperiences2 = (i & 16384) != 0 ? orionFlexModsModifyExperienceScreenContent.noExperiences : modsNoExperiences;
        MAAssetType mAAssetType3 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionFlexModsModifyExperienceScreenContent.llSmallIcon : mAAssetType;
        if ((i & Streams.DEFAULT_BUFFER_SIZE) != 0) {
            mAAssetType2 = mAAssetType3;
            str3 = orionFlexModsModifyExperienceScreenContent.operationalDateToday;
        } else {
            str3 = str2;
            mAAssetType2 = mAAssetType3;
        }
        return orionFlexModsModifyExperienceScreenContent.copy(textWithAccessibility11, map3, map4, flexEntitlementOfferGroupsContent2, flexOfferStatesWithTitleContent2, orionTextWithIcon2, orionModsNextShowOfferContent2, str4, textWithAccessibility7, textWithAccessibility8, textWithAccessibility9, textWithAccessibility10, standByOfferStatesWithTitleContent2, modsExperiencesLoadingFailedError2, modsNoExperiences2, mAAssetType2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getLoadingExperiences() {
        return this.loadingExperiences;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TextWithAccessibility getModifyExperienceSectionHeader() {
        return this.modifyExperienceSectionHeader;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TextWithAccessibility getModifyTimeSectionHeader() {
        return this.modifyTimeSectionHeader;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final StandByOfferStatesWithTitleContent getStandByOfferWithTitleContent() {
        return this.standByOfferWithTitleContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ModsExperiencesLoadingFailedError getExperiencesLoadingFailedError() {
        return this.experiencesLoadingFailedError;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final ModsNoExperiences getNoExperiences() {
        return this.noExperiences;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final MAAssetType getLlSmallIcon() {
        return this.llSmallIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    public final Map<String, TextWithAccessibility> component2() {
        return this.ptrStates;
    }

    @NotNull
    public final Map<String, OrionTextWithIcon> component3() {
        return this.closedExperienceStates;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FlexEntitlementOfferGroupsContent getEntitlementOfferGroupsContent() {
        return this.entitlementOfferGroupsContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FlexOfferStatesWithTitleContent getFlexOfferWithTitleContent() {
        return this.flexOfferWithTitleContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionTextWithIcon getExistingEntitlementContent() {
        return this.existingEntitlementContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionModsNextShowOfferContent getNextShowOffer() {
        return this.nextShowOffer;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getItemAccessibility() {
        return this.itemAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @NotNull
    public final OrionFlexModsModifyExperienceScreenContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull Map<String, TextWithAccessibility> ptrStates, @NotNull Map<String, OrionTextWithIcon> closedExperienceStates, @NotNull FlexEntitlementOfferGroupsContent entitlementOfferGroupsContent, @NotNull FlexOfferStatesWithTitleContent flexOfferWithTitleContent, @NotNull OrionTextWithIcon existingEntitlementContent, @NotNull OrionModsNextShowOfferContent nextShowOffer, @NotNull String itemAccessibility, @NotNull TextWithAccessibility legalDisclaimer, @NotNull TextWithAccessibility loadingExperiences, @NotNull TextWithAccessibility modifyExperienceSectionHeader, @NotNull TextWithAccessibility modifyTimeSectionHeader, @NotNull StandByOfferStatesWithTitleContent standByOfferWithTitleContent, @NotNull ModsExperiencesLoadingFailedError experiencesLoadingFailedError, @NotNull ModsNoExperiences noExperiences, @NotNull MAAssetType llSmallIcon, @NotNull String operationalDateToday) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(ptrStates, "ptrStates");
        Intrinsics.checkNotNullParameter(closedExperienceStates, "closedExperienceStates");
        Intrinsics.checkNotNullParameter(entitlementOfferGroupsContent, "entitlementOfferGroupsContent");
        Intrinsics.checkNotNullParameter(flexOfferWithTitleContent, "flexOfferWithTitleContent");
        Intrinsics.checkNotNullParameter(existingEntitlementContent, "existingEntitlementContent");
        Intrinsics.checkNotNullParameter(nextShowOffer, "nextShowOffer");
        Intrinsics.checkNotNullParameter(itemAccessibility, "itemAccessibility");
        Intrinsics.checkNotNullParameter(legalDisclaimer, "legalDisclaimer");
        Intrinsics.checkNotNullParameter(loadingExperiences, "loadingExperiences");
        Intrinsics.checkNotNullParameter(modifyExperienceSectionHeader, "modifyExperienceSectionHeader");
        Intrinsics.checkNotNullParameter(modifyTimeSectionHeader, "modifyTimeSectionHeader");
        Intrinsics.checkNotNullParameter(standByOfferWithTitleContent, "standByOfferWithTitleContent");
        Intrinsics.checkNotNullParameter(experiencesLoadingFailedError, "experiencesLoadingFailedError");
        Intrinsics.checkNotNullParameter(noExperiences, "noExperiences");
        Intrinsics.checkNotNullParameter(llSmallIcon, "llSmallIcon");
        Intrinsics.checkNotNullParameter(operationalDateToday, "operationalDateToday");
        return new OrionFlexModsModifyExperienceScreenContent(screenTitle, ptrStates, closedExperienceStates, entitlementOfferGroupsContent, flexOfferWithTitleContent, existingEntitlementContent, nextShowOffer, itemAccessibility, legalDisclaimer, loadingExperiences, modifyExperienceSectionHeader, modifyTimeSectionHeader, standByOfferWithTitleContent, experiencesLoadingFailedError, noExperiences, llSmallIcon, operationalDateToday);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexModsModifyExperienceScreenContent)) {
            return false;
        }
        OrionFlexModsModifyExperienceScreenContent orionFlexModsModifyExperienceScreenContent = (OrionFlexModsModifyExperienceScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionFlexModsModifyExperienceScreenContent.screenTitle) && Intrinsics.areEqual(this.ptrStates, orionFlexModsModifyExperienceScreenContent.ptrStates) && Intrinsics.areEqual(this.closedExperienceStates, orionFlexModsModifyExperienceScreenContent.closedExperienceStates) && Intrinsics.areEqual(this.entitlementOfferGroupsContent, orionFlexModsModifyExperienceScreenContent.entitlementOfferGroupsContent) && Intrinsics.areEqual(this.flexOfferWithTitleContent, orionFlexModsModifyExperienceScreenContent.flexOfferWithTitleContent) && Intrinsics.areEqual(this.existingEntitlementContent, orionFlexModsModifyExperienceScreenContent.existingEntitlementContent) && Intrinsics.areEqual(this.nextShowOffer, orionFlexModsModifyExperienceScreenContent.nextShowOffer) && Intrinsics.areEqual(this.itemAccessibility, orionFlexModsModifyExperienceScreenContent.itemAccessibility) && Intrinsics.areEqual(this.legalDisclaimer, orionFlexModsModifyExperienceScreenContent.legalDisclaimer) && Intrinsics.areEqual(this.loadingExperiences, orionFlexModsModifyExperienceScreenContent.loadingExperiences) && Intrinsics.areEqual(this.modifyExperienceSectionHeader, orionFlexModsModifyExperienceScreenContent.modifyExperienceSectionHeader) && Intrinsics.areEqual(this.modifyTimeSectionHeader, orionFlexModsModifyExperienceScreenContent.modifyTimeSectionHeader) && Intrinsics.areEqual(this.standByOfferWithTitleContent, orionFlexModsModifyExperienceScreenContent.standByOfferWithTitleContent) && Intrinsics.areEqual(this.experiencesLoadingFailedError, orionFlexModsModifyExperienceScreenContent.experiencesLoadingFailedError) && Intrinsics.areEqual(this.noExperiences, orionFlexModsModifyExperienceScreenContent.noExperiences) && Intrinsics.areEqual(this.llSmallIcon, orionFlexModsModifyExperienceScreenContent.llSmallIcon) && Intrinsics.areEqual(this.operationalDateToday, orionFlexModsModifyExperienceScreenContent.operationalDateToday);
    }

    @NotNull
    public final Map<String, OrionTextWithIcon> getClosedExperienceStates() {
        return this.closedExperienceStates;
    }

    @NotNull
    public final FlexEntitlementOfferGroupsContent getEntitlementOfferGroupsContent() {
        return this.entitlementOfferGroupsContent;
    }

    @NotNull
    public final OrionTextWithIcon getExistingEntitlementContent() {
        return this.existingEntitlementContent;
    }

    @NotNull
    public final TextWithAccessibility getExistingEntitlementText(@Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime) {
        String str = startDateTime != null ? startDateTime.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern()) : null;
        String str2 = endDateTime != null ? endDateTime.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern()) : null;
        if (str != null && str2 != null) {
            str = str + " - " + str2;
        }
        String str3 = str;
        return str3 != null ? new TextWithAccessibility(StringsKt.replace$default(this.existingEntitlementContent.getText().getText(), TIME_WINDOW_PLACEHOLDER, str3, false, 4, (Object) null), StringsKt.replace$default(this.existingEntitlementContent.getText().getAccessibilityText(), TIME_WINDOW_PLACEHOLDER, str3, false, 4, (Object) null)) : TextWithAccessibility.Companion.empty();
    }

    @NotNull
    public final ModsExperiencesLoadingFailedError getExperiencesLoadingFailedError() {
        return this.experiencesLoadingFailedError;
    }

    @NotNull
    public final FlexOfferStatesWithTitleContent getFlexOfferWithTitleContent() {
        return this.flexOfferWithTitleContent;
    }

    @NotNull
    public final String getItemAccessibility() {
        return this.itemAccessibility;
    }

    @NotNull
    public final TextWithAccessibility getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @NotNull
    public final MAAssetType getLlSmallIcon() {
        return this.llSmallIcon;
    }

    @NotNull
    public final TextWithAccessibility getLoadingExperiences() {
        return this.loadingExperiences;
    }

    @NotNull
    public final TextWithAccessibility getModifyExperienceSectionHeader() {
        return this.modifyExperienceSectionHeader;
    }

    @NotNull
    public final TextWithAccessibility getModifyTimeSectionHeader() {
        return this.modifyTimeSectionHeader;
    }

    @NotNull
    public final OrionModsNextShowOfferContent getNextShowOffer() {
        return this.nextShowOffer;
    }

    @NotNull
    public final ModsNoExperiences getNoExperiences() {
        return this.noExperiences;
    }

    @NotNull
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    public final Map<String, TextWithAccessibility> getPtrStates() {
        return this.ptrStates;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getStandByNextShowOfferAvailableStateAccessibilityText(@Nullable String placeholderCopy, int currentOption, int totalOptions, @NotNull String productName, @NotNull String timeText, @NotNull String ctaText) {
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        String strReplace$default4;
        String strReplace$default5;
        String strReplace$default6;
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(timeText, "timeText");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        return (placeholderCopy == null || (strReplace$default = StringsKt.replace$default(placeholderCopy, ITEM_POSITION_PLACEHOLDER, String.valueOf(currentOption), false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, ITEM_POSITION_PLACEHOLDER, String.valueOf(currentOption), false, 4, (Object) null)) == null || (strReplace$default3 = StringsKt.replace$default(strReplace$default2, ITEM_COUNT_PLACEHOLDER, String.valueOf(totalOptions), false, 4, (Object) null)) == null || (strReplace$default4 = StringsKt.replace$default(strReplace$default3, TITLE_PLACEHOLDER, productName, false, 4, (Object) null)) == null || (strReplace$default5 = StringsKt.replace$default(strReplace$default4, COPY_PLACEHOLDER, timeText, false, 4, (Object) null)) == null || (strReplace$default6 = StringsKt.replace$default(strReplace$default5, CTA_COPY_PLACEHOLDER, ctaText, false, 4, (Object) null)) == null) ? "" : strReplace$default6;
    }

    @NotNull
    public final String getStandByNextShowOfferUnavailableStateAccessibilityText(@Nullable String placeholderCopy, int currentOption, int totalOptions, @NotNull String productName, @NotNull String timeText) {
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        String strReplace$default4;
        String strReplace$default5;
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(timeText, "timeText");
        return (placeholderCopy == null || (strReplace$default = StringsKt.replace$default(placeholderCopy, ITEM_POSITION_PLACEHOLDER, String.valueOf(currentOption), false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, ITEM_POSITION_PLACEHOLDER, String.valueOf(currentOption), false, 4, (Object) null)) == null || (strReplace$default3 = StringsKt.replace$default(strReplace$default2, ITEM_COUNT_PLACEHOLDER, String.valueOf(totalOptions), false, 4, (Object) null)) == null || (strReplace$default4 = StringsKt.replace$default(strReplace$default3, TITLE_PLACEHOLDER, productName, false, 4, (Object) null)) == null || (strReplace$default5 = StringsKt.replace$default(strReplace$default4, COPY_PLACEHOLDER, timeText, false, 4, (Object) null)) == null) ? "" : strReplace$default5;
    }

    @NotNull
    public final StandByOfferStatesWithTitleContent getStandByOfferWithTitleContent() {
        return this.standByOfferWithTitleContent;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((this.screenTitle.hashCode() * 31) + this.ptrStates.hashCode()) * 31) + this.closedExperienceStates.hashCode()) * 31) + this.entitlementOfferGroupsContent.hashCode()) * 31) + this.flexOfferWithTitleContent.hashCode()) * 31) + this.existingEntitlementContent.hashCode()) * 31) + this.nextShowOffer.hashCode()) * 31) + this.itemAccessibility.hashCode()) * 31) + this.legalDisclaimer.hashCode()) * 31) + this.loadingExperiences.hashCode()) * 31) + this.modifyExperienceSectionHeader.hashCode()) * 31) + this.modifyTimeSectionHeader.hashCode()) * 31) + this.standByOfferWithTitleContent.hashCode()) * 31) + this.experiencesLoadingFailedError.hashCode()) * 31) + this.noExperiences.hashCode()) * 31) + this.llSmallIcon.hashCode()) * 31) + this.operationalDateToday.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionFlexModsModifyExperienceScreenContent(screenTitle=" + this.screenTitle + ", ptrStates=" + this.ptrStates + ", closedExperienceStates=" + this.closedExperienceStates + ", entitlementOfferGroupsContent=" + this.entitlementOfferGroupsContent + ", flexOfferWithTitleContent=" + this.flexOfferWithTitleContent + ", existingEntitlementContent=" + this.existingEntitlementContent + ", nextShowOffer=" + this.nextShowOffer + ", itemAccessibility=" + this.itemAccessibility + ", legalDisclaimer=" + this.legalDisclaimer + ", loadingExperiences=" + this.loadingExperiences + ", modifyExperienceSectionHeader=" + this.modifyExperienceSectionHeader + ", modifyTimeSectionHeader=" + this.modifyTimeSectionHeader + ", standByOfferWithTitleContent=" + this.standByOfferWithTitleContent + ", experiencesLoadingFailedError=" + this.experiencesLoadingFailedError + ", noExperiences=" + this.noExperiences + ", llSmallIcon=" + this.llSmallIcon + ", operationalDateToday=" + this.operationalDateToday + ")";
    }

    public /* synthetic */ OrionFlexModsModifyExperienceScreenContent(TextWithAccessibility textWithAccessibility, Map map, Map map2, FlexEntitlementOfferGroupsContent flexEntitlementOfferGroupsContent, FlexOfferStatesWithTitleContent flexOfferStatesWithTitleContent, OrionTextWithIcon orionTextWithIcon, OrionModsNextShowOfferContent orionModsNextShowOfferContent, String str, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, StandByOfferStatesWithTitleContent standByOfferStatesWithTitleContent, ModsExperiencesLoadingFailedError modsExperiencesLoadingFailedError, ModsNoExperiences modsNoExperiences, MAAssetType mAAssetType, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, map, map2, flexEntitlementOfferGroupsContent, flexOfferStatesWithTitleContent, orionTextWithIcon, orionModsNextShowOfferContent, str, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, textWithAccessibility5, standByOfferStatesWithTitleContent, modsExperiencesLoadingFailedError, modsNoExperiences, mAAssetType, (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "Today" : str2);
    }
}
