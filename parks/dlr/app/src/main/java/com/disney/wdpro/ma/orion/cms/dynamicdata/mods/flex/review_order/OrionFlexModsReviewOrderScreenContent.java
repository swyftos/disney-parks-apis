package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.review_order;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionIneligibleMessageHandler;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionPartyIneligibleReason;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionYourPartySection;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.couchbase.extensions.MACouchbaseStringExtensions;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.time.LocalDate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\u0018\u0000 L2\u00020\u00012\u00020\u0002:\u0007MNOPQRLB\u0083\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010#\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b.\u0010*R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b3\u00104R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b8\u0010-R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0015\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010(\u001a\u0004\bB\u0010*R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010F\u001a\u0004\bG\u0010HR&\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010I\u001a\u0004\bJ\u0010K¨\u0006S"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent;", "Lcom/disney/wdpro/ma/support/couchbase/extensions/MACouchbaseStringExtensions;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionIneligibleMessageHandler;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "continueButton", "", "heightRequirementAccessibility", "ineligibleGuestSectionTitle", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsNewEntitlementSection;", "newEntitlementSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferNotAvailableDialog;", "offerNotAvailableError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferTime;", "offerTime", "operationalDateToday", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsReviewOriginalExperienceSection;", "originalExperienceSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "otherOffersSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "yourPartySection", "screenTitle", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsExperienceSoldOutError;", "soldOutError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "failedToLoadAnythingError", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionPartyIneligibleReason;", "ineligibleReasons", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsNewEntitlementSection;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferNotAvailableDialog;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsReviewOriginalExperienceSection;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsExperienceSoldOutError;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Ljava/util/Map;)V", "Ljava/time/LocalDate;", "date", "Lcom/disney/wdpro/commons/x;", "time", "getValidDateWithTodayText", "(Ljava/time/LocalDate;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "facilityHeight", "getHeightRequirementText", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getContinueButton", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/lang/String;", "getHeightRequirementAccessibility", "()Ljava/lang/String;", "getIneligibleGuestSectionTitle", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsNewEntitlementSection;", "getNewEntitlementSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsNewEntitlementSection;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferNotAvailableDialog;", "getOfferNotAvailableError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferNotAvailableDialog;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferTime;", "getOfferTime", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferTime;", "getOperationalDateToday", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsReviewOriginalExperienceSection;", "getOriginalExperienceSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsReviewOriginalExperienceSection;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "getOtherOffersSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "getYourPartySection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "getScreenTitle", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsExperienceSoldOutError;", "getSoldOutError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsExperienceSoldOutError;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getFailedToLoadAnythingError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "Ljava/util/Map;", "getIneligibleReasons", "()Ljava/util/Map;", "Companion", "OrionFlexModsNewEntitlementSection", "OrionFlexModsImportantDetailsLink", "OrionModsOfferNotAvailableDialog", "OrionModsOfferTime", "OrionFlexModsReviewOriginalExperienceSection", "OrionModsExperienceSoldOutError", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsReviewOrderScreenContent implements MACouchbaseStringExtensions, OrionIneligibleMessageHandler {

    @NotNull
    public static final String HEIGHT_REQUIREMENT_PLACEHOLDER = "{height}";

    @NotNull
    public static final String PARTY_COUNT_PLACEHOLDER = "{partyCount}";

    @NotNull
    private final TextWithAccessibility continueButton;

    @NotNull
    private final OrionTextWithIcon failedToLoadAnythingError;

    @NotNull
    private final String heightRequirementAccessibility;

    @NotNull
    private final TextWithAccessibility ineligibleGuestSectionTitle;

    @NotNull
    private final Map<String, OrionPartyIneligibleReason> ineligibleReasons;

    @NotNull
    private final OrionFlexModsNewEntitlementSection newEntitlementSection;

    @NotNull
    private final OrionModsOfferNotAvailableDialog offerNotAvailableError;

    @NotNull
    private final OrionModsOfferTime offerTime;

    @NotNull
    private final String operationalDateToday;

    @NotNull
    private final OrionFlexModsReviewOriginalExperienceSection originalExperienceSection;

    @NotNull
    private final OrionCommonContent.OrionOtherPlansSection otherOffersSection;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final OrionModsExperienceSoldOutError soldOutError;

    @NotNull
    private final OrionYourPartySection yourPartySection;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsImportantDetailsLink;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "link", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLink", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexModsImportantDetailsLink {

        @NotNull
        private final String link;

        @NotNull
        private final TextWithAccessibility text;

        public OrionFlexModsImportantDetailsLink(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(str, "link");
            this.text = textWithAccessibility;
            this.link = str;
        }

        public static /* synthetic */ OrionFlexModsImportantDetailsLink copy$default(OrionFlexModsImportantDetailsLink orionFlexModsImportantDetailsLink, TextWithAccessibility textWithAccessibility, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionFlexModsImportantDetailsLink.text;
            }
            if ((i & 2) != 0) {
                str = orionFlexModsImportantDetailsLink.link;
            }
            return orionFlexModsImportantDetailsLink.copy(textWithAccessibility, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        @NotNull
        public final OrionFlexModsImportantDetailsLink copy(@NotNull TextWithAccessibility text, @NotNull String link) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(link, "link");
            return new OrionFlexModsImportantDetailsLink(text, link);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexModsImportantDetailsLink)) {
                return false;
            }
            OrionFlexModsImportantDetailsLink orionFlexModsImportantDetailsLink = (OrionFlexModsImportantDetailsLink) other;
            return Intrinsics.areEqual(this.text, orionFlexModsImportantDetailsLink.text) && Intrinsics.areEqual(this.link, orionFlexModsImportantDetailsLink.link);
        }

        @NotNull
        public final String getLink() {
            return this.link;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.link.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionFlexModsImportantDetailsLink(text=" + this.text + ", link=" + this.link + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsNewEntitlementSection;", "", "header", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "validDate", "importantDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsImportantDetailsLink;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsImportantDetailsLink;)V", "getHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getValidDate", "getImportantDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsImportantDetailsLink;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexModsNewEntitlementSection {

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility header;

        @NotNull
        private final OrionFlexModsImportantDetailsLink importantDetails;

        @NotNull
        private final TextWithAccessibility validDate;

        public OrionFlexModsNewEntitlementSection(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull OrionFlexModsImportantDetailsLink orionFlexModsImportantDetailsLink) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "header");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "validDate");
            Intrinsics.checkNotNullParameter(orionFlexModsImportantDetailsLink, "importantDetails");
            this.header = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.validDate = textWithAccessibility3;
            this.importantDetails = orionFlexModsImportantDetailsLink;
        }

        public static /* synthetic */ OrionFlexModsNewEntitlementSection copy$default(OrionFlexModsNewEntitlementSection orionFlexModsNewEntitlementSection, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, OrionFlexModsImportantDetailsLink orionFlexModsImportantDetailsLink, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionFlexModsNewEntitlementSection.header;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionFlexModsNewEntitlementSection.description;
            }
            if ((i & 4) != 0) {
                textWithAccessibility3 = orionFlexModsNewEntitlementSection.validDate;
            }
            if ((i & 8) != 0) {
                orionFlexModsImportantDetailsLink = orionFlexModsNewEntitlementSection.importantDetails;
            }
            return orionFlexModsNewEntitlementSection.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, orionFlexModsImportantDetailsLink);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeader() {
            return this.header;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getValidDate() {
            return this.validDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrionFlexModsImportantDetailsLink getImportantDetails() {
            return this.importantDetails;
        }

        @NotNull
        public final OrionFlexModsNewEntitlementSection copy(@NotNull TextWithAccessibility header, @NotNull TextWithAccessibility description, @NotNull TextWithAccessibility validDate, @NotNull OrionFlexModsImportantDetailsLink importantDetails) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(validDate, "validDate");
            Intrinsics.checkNotNullParameter(importantDetails, "importantDetails");
            return new OrionFlexModsNewEntitlementSection(header, description, validDate, importantDetails);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexModsNewEntitlementSection)) {
                return false;
            }
            OrionFlexModsNewEntitlementSection orionFlexModsNewEntitlementSection = (OrionFlexModsNewEntitlementSection) other;
            return Intrinsics.areEqual(this.header, orionFlexModsNewEntitlementSection.header) && Intrinsics.areEqual(this.description, orionFlexModsNewEntitlementSection.description) && Intrinsics.areEqual(this.validDate, orionFlexModsNewEntitlementSection.validDate) && Intrinsics.areEqual(this.importantDetails, orionFlexModsNewEntitlementSection.importantDetails);
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final TextWithAccessibility getHeader() {
            return this.header;
        }

        @NotNull
        public final OrionFlexModsImportantDetailsLink getImportantDetails() {
            return this.importantDetails;
        }

        @NotNull
        public final TextWithAccessibility getValidDate() {
            return this.validDate;
        }

        public int hashCode() {
            return (((((this.header.hashCode() * 31) + this.description.hashCode()) * 31) + this.validDate.hashCode()) * 31) + this.importantDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionFlexModsNewEntitlementSection(header=" + this.header + ", description=" + this.description + ", validDate=" + this.validDate + ", importantDetails=" + this.importantDetails + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionFlexModsReviewOriginalExperienceSection;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "headerExperience", "headerTime", "partyCount", "redeemWindow", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeaderExperience", "getHeaderTime", "getPartyCount", "getRedeemWindow", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexModsReviewOriginalExperienceSection {

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility headerExperience;

        @NotNull
        private final TextWithAccessibility headerTime;

        @NotNull
        private final TextWithAccessibility partyCount;

        @NotNull
        private final TextWithAccessibility redeemWindow;

        public OrionFlexModsReviewOriginalExperienceSection(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "headerExperience");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "headerTime");
            Intrinsics.checkNotNullParameter(textWithAccessibility4, "partyCount");
            Intrinsics.checkNotNullParameter(textWithAccessibility5, "redeemWindow");
            this.description = textWithAccessibility;
            this.headerExperience = textWithAccessibility2;
            this.headerTime = textWithAccessibility3;
            this.partyCount = textWithAccessibility4;
            this.redeemWindow = textWithAccessibility5;
        }

        public static /* synthetic */ OrionFlexModsReviewOriginalExperienceSection copy$default(OrionFlexModsReviewOriginalExperienceSection orionFlexModsReviewOriginalExperienceSection, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionFlexModsReviewOriginalExperienceSection.description;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionFlexModsReviewOriginalExperienceSection.headerExperience;
            }
            if ((i & 4) != 0) {
                textWithAccessibility3 = orionFlexModsReviewOriginalExperienceSection.headerTime;
            }
            if ((i & 8) != 0) {
                textWithAccessibility4 = orionFlexModsReviewOriginalExperienceSection.partyCount;
            }
            if ((i & 16) != 0) {
                textWithAccessibility5 = orionFlexModsReviewOriginalExperienceSection.redeemWindow;
            }
            TextWithAccessibility textWithAccessibility6 = textWithAccessibility5;
            TextWithAccessibility textWithAccessibility7 = textWithAccessibility3;
            return orionFlexModsReviewOriginalExperienceSection.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility7, textWithAccessibility4, textWithAccessibility6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getHeaderExperience() {
            return this.headerExperience;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getHeaderTime() {
            return this.headerTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getPartyCount() {
            return this.partyCount;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TextWithAccessibility getRedeemWindow() {
            return this.redeemWindow;
        }

        @NotNull
        public final OrionFlexModsReviewOriginalExperienceSection copy(@NotNull TextWithAccessibility description, @NotNull TextWithAccessibility headerExperience, @NotNull TextWithAccessibility headerTime, @NotNull TextWithAccessibility partyCount, @NotNull TextWithAccessibility redeemWindow) {
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(headerExperience, "headerExperience");
            Intrinsics.checkNotNullParameter(headerTime, "headerTime");
            Intrinsics.checkNotNullParameter(partyCount, "partyCount");
            Intrinsics.checkNotNullParameter(redeemWindow, "redeemWindow");
            return new OrionFlexModsReviewOriginalExperienceSection(description, headerExperience, headerTime, partyCount, redeemWindow);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexModsReviewOriginalExperienceSection)) {
                return false;
            }
            OrionFlexModsReviewOriginalExperienceSection orionFlexModsReviewOriginalExperienceSection = (OrionFlexModsReviewOriginalExperienceSection) other;
            return Intrinsics.areEqual(this.description, orionFlexModsReviewOriginalExperienceSection.description) && Intrinsics.areEqual(this.headerExperience, orionFlexModsReviewOriginalExperienceSection.headerExperience) && Intrinsics.areEqual(this.headerTime, orionFlexModsReviewOriginalExperienceSection.headerTime) && Intrinsics.areEqual(this.partyCount, orionFlexModsReviewOriginalExperienceSection.partyCount) && Intrinsics.areEqual(this.redeemWindow, orionFlexModsReviewOriginalExperienceSection.redeemWindow);
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final TextWithAccessibility getHeaderExperience() {
            return this.headerExperience;
        }

        @NotNull
        public final TextWithAccessibility getHeaderTime() {
            return this.headerTime;
        }

        @NotNull
        public final TextWithAccessibility getPartyCount() {
            return this.partyCount;
        }

        @NotNull
        public final TextWithAccessibility getRedeemWindow() {
            return this.redeemWindow;
        }

        public int hashCode() {
            return (((((((this.description.hashCode() * 31) + this.headerExperience.hashCode()) * 31) + this.headerTime.hashCode()) * 31) + this.partyCount.hashCode()) * 31) + this.redeemWindow.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionFlexModsReviewOriginalExperienceSection(description=" + this.description + ", headerExperience=" + this.headerExperience + ", headerTime=" + this.headerTime + ", partyCount=" + this.partyCount + ", redeemWindow=" + this.redeemWindow + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsExperienceSoldOutError;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "experienceUnavailableRow", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getExperienceUnavailableRow", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionModsExperienceSoldOutError {

        @NotNull
        private final OrionTextWithIcon experienceUnavailableRow;

        @NotNull
        private final TextWithAccessibility screenTitle;

        public OrionModsExperienceSoldOutError(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionTextWithIcon orionTextWithIcon) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(orionTextWithIcon, "experienceUnavailableRow");
            this.screenTitle = textWithAccessibility;
            this.experienceUnavailableRow = orionTextWithIcon;
        }

        public static /* synthetic */ OrionModsExperienceSoldOutError copy$default(OrionModsExperienceSoldOutError orionModsExperienceSoldOutError, TextWithAccessibility textWithAccessibility, OrionTextWithIcon orionTextWithIcon, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionModsExperienceSoldOutError.screenTitle;
            }
            if ((i & 2) != 0) {
                orionTextWithIcon = orionModsExperienceSoldOutError.experienceUnavailableRow;
            }
            return orionModsExperienceSoldOutError.copy(textWithAccessibility, orionTextWithIcon);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionTextWithIcon getExperienceUnavailableRow() {
            return this.experienceUnavailableRow;
        }

        @NotNull
        public final OrionModsExperienceSoldOutError copy(@NotNull TextWithAccessibility screenTitle, @NotNull OrionTextWithIcon experienceUnavailableRow) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(experienceUnavailableRow, "experienceUnavailableRow");
            return new OrionModsExperienceSoldOutError(screenTitle, experienceUnavailableRow);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionModsExperienceSoldOutError)) {
                return false;
            }
            OrionModsExperienceSoldOutError orionModsExperienceSoldOutError = (OrionModsExperienceSoldOutError) other;
            return Intrinsics.areEqual(this.screenTitle, orionModsExperienceSoldOutError.screenTitle) && Intrinsics.areEqual(this.experienceUnavailableRow, orionModsExperienceSoldOutError.experienceUnavailableRow);
        }

        @NotNull
        public final OrionTextWithIcon getExperienceUnavailableRow() {
            return this.experienceUnavailableRow;
        }

        @NotNull
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            return (this.screenTitle.hashCode() * 31) + this.experienceUnavailableRow.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionModsExperienceSoldOutError(screenTitle=" + this.screenTitle + ", experienceUnavailableRow=" + this.experienceUnavailableRow + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferNotAvailableDialog;", "", "title", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "confirmationButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getConfirmationButton", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionModsOfferNotAvailableDialog {

        @NotNull
        private final String confirmationButton;

        @NotNull
        private final String description;

        @NotNull
        private final String title;

        public OrionModsOfferNotAvailableDialog(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(str3, "confirmationButton");
            this.title = str;
            this.description = str2;
            this.confirmationButton = str3;
        }

        public static /* synthetic */ OrionModsOfferNotAvailableDialog copy$default(OrionModsOfferNotAvailableDialog orionModsOfferNotAvailableDialog, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionModsOfferNotAvailableDialog.title;
            }
            if ((i & 2) != 0) {
                str2 = orionModsOfferNotAvailableDialog.description;
            }
            if ((i & 4) != 0) {
                str3 = orionModsOfferNotAvailableDialog.confirmationButton;
            }
            return orionModsOfferNotAvailableDialog.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getConfirmationButton() {
            return this.confirmationButton;
        }

        @NotNull
        public final OrionModsOfferNotAvailableDialog copy(@NotNull String title, @NotNull String description, @NotNull String confirmationButton) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(confirmationButton, "confirmationButton");
            return new OrionModsOfferNotAvailableDialog(title, description, confirmationButton);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionModsOfferNotAvailableDialog)) {
                return false;
            }
            OrionModsOfferNotAvailableDialog orionModsOfferNotAvailableDialog = (OrionModsOfferNotAvailableDialog) other;
            return Intrinsics.areEqual(this.title, orionModsOfferNotAvailableDialog.title) && Intrinsics.areEqual(this.description, orionModsOfferNotAvailableDialog.description) && Intrinsics.areEqual(this.confirmationButton, orionModsOfferNotAvailableDialog.confirmationButton);
        }

        @NotNull
        public final String getConfirmationButton() {
            return this.confirmationButton;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.confirmationButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionModsOfferNotAvailableDialog(title=" + this.title + ", description=" + this.description + ", confirmationButton=" + this.confirmationButton + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/review_order/OrionFlexModsReviewOrderScreenContent$OrionModsOfferTime;", "", "label", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "state", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;)V", "getLabel", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getState", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionModsOfferTime {

        @NotNull
        private final TextWithAccessibility label;

        @NotNull
        private final Map<String, OrionTextWithIcon> state;

        public OrionModsOfferTime(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Map<String, OrionTextWithIcon> map) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "label");
            Intrinsics.checkNotNullParameter(map, "state");
            this.label = textWithAccessibility;
            this.state = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionModsOfferTime copy$default(OrionModsOfferTime orionModsOfferTime, TextWithAccessibility textWithAccessibility, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionModsOfferTime.label;
            }
            if ((i & 2) != 0) {
                map = orionModsOfferTime.state;
            }
            return orionModsOfferTime.copy(textWithAccessibility, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getLabel() {
            return this.label;
        }

        @NotNull
        public final Map<String, OrionTextWithIcon> component2() {
            return this.state;
        }

        @NotNull
        public final OrionModsOfferTime copy(@NotNull TextWithAccessibility label, @NotNull Map<String, OrionTextWithIcon> state) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(state, "state");
            return new OrionModsOfferTime(label, state);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionModsOfferTime)) {
                return false;
            }
            OrionModsOfferTime orionModsOfferTime = (OrionModsOfferTime) other;
            return Intrinsics.areEqual(this.label, orionModsOfferTime.label) && Intrinsics.areEqual(this.state, orionModsOfferTime.state);
        }

        @NotNull
        public final TextWithAccessibility getLabel() {
            return this.label;
        }

        @NotNull
        public final Map<String, OrionTextWithIcon> getState() {
            return this.state;
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.state.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionModsOfferTime(label=" + this.label + ", state=" + this.state + ")";
        }
    }

    public OrionFlexModsReviewOrderScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull OrionFlexModsNewEntitlementSection orionFlexModsNewEntitlementSection, @NotNull OrionModsOfferNotAvailableDialog orionModsOfferNotAvailableDialog, @NotNull OrionModsOfferTime orionModsOfferTime, @NotNull String str2, @NotNull OrionFlexModsReviewOriginalExperienceSection orionFlexModsReviewOriginalExperienceSection, @NotNull OrionCommonContent.OrionOtherPlansSection orionOtherPlansSection, @NotNull OrionYourPartySection orionYourPartySection, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull OrionModsExperienceSoldOutError orionModsExperienceSoldOutError, @NotNull OrionTextWithIcon orionTextWithIcon, @NotNull Map<String, OrionPartyIneligibleReason> map) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "continueButton");
        Intrinsics.checkNotNullParameter(str, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "ineligibleGuestSectionTitle");
        Intrinsics.checkNotNullParameter(orionFlexModsNewEntitlementSection, "newEntitlementSection");
        Intrinsics.checkNotNullParameter(orionModsOfferNotAvailableDialog, "offerNotAvailableError");
        Intrinsics.checkNotNullParameter(orionModsOfferTime, "offerTime");
        Intrinsics.checkNotNullParameter(str2, "operationalDateToday");
        Intrinsics.checkNotNullParameter(orionFlexModsReviewOriginalExperienceSection, "originalExperienceSection");
        Intrinsics.checkNotNullParameter(orionOtherPlansSection, "otherOffersSection");
        Intrinsics.checkNotNullParameter(orionYourPartySection, "yourPartySection");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "screenTitle");
        Intrinsics.checkNotNullParameter(orionModsExperienceSoldOutError, "soldOutError");
        Intrinsics.checkNotNullParameter(orionTextWithIcon, "failedToLoadAnythingError");
        Intrinsics.checkNotNullParameter(map, "ineligibleReasons");
        this.continueButton = textWithAccessibility;
        this.heightRequirementAccessibility = str;
        this.ineligibleGuestSectionTitle = textWithAccessibility2;
        this.newEntitlementSection = orionFlexModsNewEntitlementSection;
        this.offerNotAvailableError = orionModsOfferNotAvailableDialog;
        this.offerTime = orionModsOfferTime;
        this.operationalDateToday = str2;
        this.originalExperienceSection = orionFlexModsReviewOriginalExperienceSection;
        this.otherOffersSection = orionOtherPlansSection;
        this.yourPartySection = orionYourPartySection;
        this.screenTitle = textWithAccessibility3;
        this.soldOutError = orionModsExperienceSoldOutError;
        this.failedToLoadAnythingError = orionTextWithIcon;
        this.ineligibleReasons = map;
    }

    @NotNull
    public final TextWithAccessibility getContinueButton() {
        return this.continueButton;
    }

    @NotNull
    public final OrionTextWithIcon getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @NotNull
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @NotNull
    public final String getHeightRequirementText(@NotNull String facilityHeight) {
        Intrinsics.checkNotNullParameter(facilityHeight, "facilityHeight");
        return StringsKt.replace$default(this.heightRequirementAccessibility, "{height}", facilityHeight, false, 4, (Object) null);
    }

    @NotNull
    public final TextWithAccessibility getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionIneligibleMessageHandler
    @NotNull
    public /* bridge */ TextWithAccessibility getIneligibleMessage(@NotNull o oVar, @Nullable String str, @Nullable String str2) {
        return super.getIneligibleMessage(oVar, str, str2);
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionIneligibleMessageHandler
    @NotNull
    public Map<String, OrionPartyIneligibleReason> getIneligibleReasons() {
        return this.ineligibleReasons;
    }

    @NotNull
    public final OrionFlexModsNewEntitlementSection getNewEntitlementSection() {
        return this.newEntitlementSection;
    }

    @NotNull
    public final OrionModsOfferNotAvailableDialog getOfferNotAvailableError() {
        return this.offerNotAvailableError;
    }

    @NotNull
    public final OrionModsOfferTime getOfferTime() {
        return this.offerTime;
    }

    @NotNull
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    public final OrionFlexModsReviewOriginalExperienceSection getOriginalExperienceSection() {
        return this.originalExperienceSection;
    }

    @NotNull
    public final OrionCommonContent.OrionOtherPlansSection getOtherOffersSection() {
        return this.otherOffersSection;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final OrionModsExperienceSoldOutError getSoldOutError() {
        return this.soldOutError;
    }

    @NotNull
    public final String getValidDateWithTodayText(@Nullable LocalDate date, @NotNull x time) {
        Intrinsics.checkNotNullParameter(time, "time");
        if (date != null) {
            String str = Intrinsics.areEqual(TimeExtensionsKt.toLocalDate(time), date) ? this.operationalDateToday : "";
            String strReplace$default = StringsKt.replace$default(this.newEntitlementSection.getValidDate().getText(), "{date}", str + ", " + date.format(DateTimeFormatterPatterns.INSTANCE.getMonthLongDayYearPattern()), false, 4, (Object) null);
            if (strReplace$default != null) {
                return strReplace$default;
            }
        }
        return "";
    }

    @NotNull
    public final OrionYourPartySection getYourPartySection() {
        return this.yourPartySection;
    }

    @NotNull
    public /* bridge */ String replacePlurals(@NotNull String str, int i, @NotNull String str2) {
        return super.replacePlurals(str, i, str2);
    }
}
