package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party;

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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0005UVWXYB¯\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001a0\u0015\u0012\u0006\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u00106\u001a\u00020\u000fH\u0016J\b\u00107\u001a\u00020\u000fH\u0016J\b\u00108\u001a\u00020\u0003H\u0016J\b\u00109\u001a\u00020\u0003H\u0016J\b\u0010:\u001a\u00020\u0003H\u0016J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u000bHÆ\u0003J\t\u0010C\u001a\u00020\rHÆ\u0003J\t\u0010D\u001a\u00020\u000fHÆ\u0003J\t\u0010E\u001a\u00020\u0011HÆ\u0003J\t\u0010F\u001a\u00020\u000fHÆ\u0003J\t\u0010G\u001a\u00020\u000fHÆ\u0003J\u0015\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u0015HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\u0015\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001a0\u0015HÆ\u0003J\t\u0010L\u001a\u00020\u000fHÆ\u0003JÕ\u0001\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001a0\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u000fHÆ\u0001J\u0013\u0010N\u001a\u00020O2\b\u0010P\u001a\u0004\u0018\u00010QHÖ\u0003J\t\u0010R\u001a\u00020SHÖ\u0001J\t\u0010T\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010+R\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010+R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001fR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001fR\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001a0\u0015¢\u0006\b\n\u0000\u001a\u0004\b4\u00101R\u0011\u0010\u001b\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b5\u0010+¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyAccessibilityScreenContent;", "pageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loader", "selectAllCta", "modificationMessage", "selectedPartySectionTitle", "unselectedPartySectionTitle", "continueCta", "unableToDisplayMessage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "unableToRetrieveGuestsMessage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$PartySelectionGate;", "selectGuestActionAccessibility", "", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$ErrorBanners;", "guestAddedAccessibilityAnnouncement", "guestRemovedAccessibilityAnnouncement", "admissionTypes", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$OrionAdmissionType;", "ineligibleGuestSectionTitle", "ineligibleGuestSectionDescription", "ineligibleReasons", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$OrionIneligibleReason;", "heightRequirementAccessibility", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$PartySelectionGate;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$ErrorBanners;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Ljava/lang/String;)V", "getPageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoader", "getSelectAllCta", "getModificationMessage", "getSelectedPartySectionTitle", "getUnselectedPartySectionTitle", "getContinueCta", "getUnableToDisplayMessage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getUnableToRetrieveGuestsMessage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$PartySelectionGate;", "getSelectGuestActionAccessibility", "()Ljava/lang/String;", "getErrorBanners", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$ErrorBanners;", "getGuestAddedAccessibilityAnnouncement", "getGuestRemovedAccessibilityAnnouncement", "getAdmissionTypes", "()Ljava/util/Map;", "getIneligibleGuestSectionTitle", "getIneligibleGuestSectionDescription", "getIneligibleReasons", "getHeightRequirementAccessibility", "getGuestAddedAnnouncement", "getGuestRemovedAnnouncement", "getSelectPartyTitle", "getUnSelectedPartyTitle", "getNoGuestsSelectedTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "", "other", "", "hashCode", "", "toString", "PartySelectionGate", "ErrorBanners", "OrionEmptyPartySection", "OrionAdmissionType", "OrionIneligibleReason", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexModsModifyPartyScreenContent implements OrionFlexModsModifyPartyAccessibilityScreenContent {

    @NotNull
    private final Map<String, OrionAdmissionType> admissionTypes;

    @NotNull
    private final TextWithAccessibility continueCta;

    @NotNull
    private final ErrorBanners errorBanners;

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
    private final TextWithAccessibility modificationMessage;

    @NotNull
    private final TextWithAccessibility pageTitle;

    @NotNull
    private final TextWithAccessibility selectAllCta;

    @NotNull
    private final String selectGuestActionAccessibility;

    @NotNull
    private final TextWithAccessibility selectedPartySectionTitle;

    @NotNull
    private final OrionTextWithIcon unableToDisplayMessage;

    @NotNull
    private final PartySelectionGate unableToRetrieveGuestsMessage;

    @NotNull
    private final TextWithAccessibility unselectedPartySectionTitle;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$ErrorBanners;", "", "maxPartySelectedMessage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;", "eligibilityFailure", "unableToDisplay", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;)V", "getMaxPartySelectedMessage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;", "getEligibilityFailure", "getUnableToDisplay", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$OrionAdmissionType;", "", "message", "", "assetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getAssetId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$OrionEmptyPartySection;", "", "body", "", "", "title", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getBody", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$OrionIneligibleReason;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_party/OrionFlexModsModifyPartyScreenContent$PartySelectionGate;", "", "pageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "informationMessage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;)V", "getPageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getInformationMessage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public OrionFlexModsModifyPartyScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull OrionTextWithIcon orionTextWithIcon, @NotNull PartySelectionGate partySelectionGate, @NotNull String str, @NotNull ErrorBanners errorBanners, @NotNull String str2, @NotNull String str3, @NotNull Map<String, OrionAdmissionType> map, @NotNull TextWithAccessibility textWithAccessibility8, @NotNull TextWithAccessibility textWithAccessibility9, @NotNull Map<String, OrionIneligibleReason> map2, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "pageTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "loader");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "selectAllCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "modificationMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "selectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "unselectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "continueCta");
        Intrinsics.checkNotNullParameter(orionTextWithIcon, "unableToDisplayMessage");
        Intrinsics.checkNotNullParameter(partySelectionGate, "unableToRetrieveGuestsMessage");
        Intrinsics.checkNotNullParameter(str, "selectGuestActionAccessibility");
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        Intrinsics.checkNotNullParameter(str2, "guestAddedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(str3, "guestRemovedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(map, "admissionTypes");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "ineligibleGuestSectionTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility9, "ineligibleGuestSectionDescription");
        Intrinsics.checkNotNullParameter(map2, "ineligibleReasons");
        Intrinsics.checkNotNullParameter(str4, "heightRequirementAccessibility");
        this.pageTitle = textWithAccessibility;
        this.loader = textWithAccessibility2;
        this.selectAllCta = textWithAccessibility3;
        this.modificationMessage = textWithAccessibility4;
        this.selectedPartySectionTitle = textWithAccessibility5;
        this.unselectedPartySectionTitle = textWithAccessibility6;
        this.continueCta = textWithAccessibility7;
        this.unableToDisplayMessage = orionTextWithIcon;
        this.unableToRetrieveGuestsMessage = partySelectionGate;
        this.selectGuestActionAccessibility = str;
        this.errorBanners = errorBanners;
        this.guestAddedAccessibilityAnnouncement = str2;
        this.guestRemovedAccessibilityAnnouncement = str3;
        this.admissionTypes = map;
        this.ineligibleGuestSectionTitle = textWithAccessibility8;
        this.ineligibleGuestSectionDescription = textWithAccessibility9;
        this.ineligibleReasons = map2;
        this.heightRequirementAccessibility = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionFlexModsModifyPartyScreenContent copy$default(OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, OrionTextWithIcon orionTextWithIcon, PartySelectionGate partySelectionGate, String str, ErrorBanners errorBanners, String str2, String str3, Map map, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, Map map2, String str4, int i, Object obj) {
        String str5;
        Map map3;
        TextWithAccessibility textWithAccessibility10 = (i & 1) != 0 ? orionFlexModsModifyPartyScreenContent.pageTitle : textWithAccessibility;
        TextWithAccessibility textWithAccessibility11 = (i & 2) != 0 ? orionFlexModsModifyPartyScreenContent.loader : textWithAccessibility2;
        TextWithAccessibility textWithAccessibility12 = (i & 4) != 0 ? orionFlexModsModifyPartyScreenContent.selectAllCta : textWithAccessibility3;
        TextWithAccessibility textWithAccessibility13 = (i & 8) != 0 ? orionFlexModsModifyPartyScreenContent.modificationMessage : textWithAccessibility4;
        TextWithAccessibility textWithAccessibility14 = (i & 16) != 0 ? orionFlexModsModifyPartyScreenContent.selectedPartySectionTitle : textWithAccessibility5;
        TextWithAccessibility textWithAccessibility15 = (i & 32) != 0 ? orionFlexModsModifyPartyScreenContent.unselectedPartySectionTitle : textWithAccessibility6;
        TextWithAccessibility textWithAccessibility16 = (i & 64) != 0 ? orionFlexModsModifyPartyScreenContent.continueCta : textWithAccessibility7;
        OrionTextWithIcon orionTextWithIcon2 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? orionFlexModsModifyPartyScreenContent.unableToDisplayMessage : orionTextWithIcon;
        PartySelectionGate partySelectionGate2 = (i & 256) != 0 ? orionFlexModsModifyPartyScreenContent.unableToRetrieveGuestsMessage : partySelectionGate;
        String str6 = (i & 512) != 0 ? orionFlexModsModifyPartyScreenContent.selectGuestActionAccessibility : str;
        ErrorBanners errorBanners2 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionFlexModsModifyPartyScreenContent.errorBanners : errorBanners;
        String str7 = (i & 2048) != 0 ? orionFlexModsModifyPartyScreenContent.guestAddedAccessibilityAnnouncement : str2;
        String str8 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionFlexModsModifyPartyScreenContent.guestRemovedAccessibilityAnnouncement : str3;
        Map map4 = (i & 8192) != 0 ? orionFlexModsModifyPartyScreenContent.admissionTypes : map;
        TextWithAccessibility textWithAccessibility17 = textWithAccessibility10;
        TextWithAccessibility textWithAccessibility18 = (i & 16384) != 0 ? orionFlexModsModifyPartyScreenContent.ineligibleGuestSectionTitle : textWithAccessibility8;
        TextWithAccessibility textWithAccessibility19 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionFlexModsModifyPartyScreenContent.ineligibleGuestSectionDescription : textWithAccessibility9;
        Map map5 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? orionFlexModsModifyPartyScreenContent.ineligibleReasons : map2;
        if ((i & 131072) != 0) {
            map3 = map5;
            str5 = orionFlexModsModifyPartyScreenContent.heightRequirementAccessibility;
        } else {
            str5 = str4;
            map3 = map5;
        }
        return orionFlexModsModifyPartyScreenContent.copy(textWithAccessibility17, textWithAccessibility11, textWithAccessibility12, textWithAccessibility13, textWithAccessibility14, textWithAccessibility15, textWithAccessibility16, orionTextWithIcon2, partySelectionGate2, str6, errorBanners2, str7, str8, map4, textWithAccessibility18, textWithAccessibility19, map3, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSelectGuestActionAccessibility() {
        return this.selectGuestActionAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @NotNull
    public final Map<String, OrionAdmissionType> component14() {
        return this.admissionTypes;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final TextWithAccessibility getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final TextWithAccessibility getIneligibleGuestSectionDescription() {
        return this.ineligibleGuestSectionDescription;
    }

    @NotNull
    public final Map<String, OrionIneligibleReason> component17() {
        return this.ineligibleReasons;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getLoader() {
        return this.loader;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getSelectAllCta() {
        return this.selectAllCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getModificationMessage() {
        return this.modificationMessage;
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
    public final TextWithAccessibility getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionTextWithIcon getUnableToDisplayMessage() {
        return this.unableToDisplayMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PartySelectionGate getUnableToRetrieveGuestsMessage() {
        return this.unableToRetrieveGuestsMessage;
    }

    @NotNull
    public final OrionFlexModsModifyPartyScreenContent copy(@NotNull TextWithAccessibility pageTitle, @NotNull TextWithAccessibility loader, @NotNull TextWithAccessibility selectAllCta, @NotNull TextWithAccessibility modificationMessage, @NotNull TextWithAccessibility selectedPartySectionTitle, @NotNull TextWithAccessibility unselectedPartySectionTitle, @NotNull TextWithAccessibility continueCta, @NotNull OrionTextWithIcon unableToDisplayMessage, @NotNull PartySelectionGate unableToRetrieveGuestsMessage, @NotNull String selectGuestActionAccessibility, @NotNull ErrorBanners errorBanners, @NotNull String guestAddedAccessibilityAnnouncement, @NotNull String guestRemovedAccessibilityAnnouncement, @NotNull Map<String, OrionAdmissionType> admissionTypes, @NotNull TextWithAccessibility ineligibleGuestSectionTitle, @NotNull TextWithAccessibility ineligibleGuestSectionDescription, @NotNull Map<String, OrionIneligibleReason> ineligibleReasons, @NotNull String heightRequirementAccessibility) {
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(selectAllCta, "selectAllCta");
        Intrinsics.checkNotNullParameter(modificationMessage, "modificationMessage");
        Intrinsics.checkNotNullParameter(selectedPartySectionTitle, "selectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(unselectedPartySectionTitle, "unselectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(continueCta, "continueCta");
        Intrinsics.checkNotNullParameter(unableToDisplayMessage, "unableToDisplayMessage");
        Intrinsics.checkNotNullParameter(unableToRetrieveGuestsMessage, "unableToRetrieveGuestsMessage");
        Intrinsics.checkNotNullParameter(selectGuestActionAccessibility, "selectGuestActionAccessibility");
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        Intrinsics.checkNotNullParameter(guestAddedAccessibilityAnnouncement, "guestAddedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(guestRemovedAccessibilityAnnouncement, "guestRemovedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(admissionTypes, "admissionTypes");
        Intrinsics.checkNotNullParameter(ineligibleGuestSectionTitle, "ineligibleGuestSectionTitle");
        Intrinsics.checkNotNullParameter(ineligibleGuestSectionDescription, "ineligibleGuestSectionDescription");
        Intrinsics.checkNotNullParameter(ineligibleReasons, "ineligibleReasons");
        Intrinsics.checkNotNullParameter(heightRequirementAccessibility, "heightRequirementAccessibility");
        return new OrionFlexModsModifyPartyScreenContent(pageTitle, loader, selectAllCta, modificationMessage, selectedPartySectionTitle, unselectedPartySectionTitle, continueCta, unableToDisplayMessage, unableToRetrieveGuestsMessage, selectGuestActionAccessibility, errorBanners, guestAddedAccessibilityAnnouncement, guestRemovedAccessibilityAnnouncement, admissionTypes, ineligibleGuestSectionTitle, ineligibleGuestSectionDescription, ineligibleReasons, heightRequirementAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexModsModifyPartyScreenContent)) {
            return false;
        }
        OrionFlexModsModifyPartyScreenContent orionFlexModsModifyPartyScreenContent = (OrionFlexModsModifyPartyScreenContent) other;
        return Intrinsics.areEqual(this.pageTitle, orionFlexModsModifyPartyScreenContent.pageTitle) && Intrinsics.areEqual(this.loader, orionFlexModsModifyPartyScreenContent.loader) && Intrinsics.areEqual(this.selectAllCta, orionFlexModsModifyPartyScreenContent.selectAllCta) && Intrinsics.areEqual(this.modificationMessage, orionFlexModsModifyPartyScreenContent.modificationMessage) && Intrinsics.areEqual(this.selectedPartySectionTitle, orionFlexModsModifyPartyScreenContent.selectedPartySectionTitle) && Intrinsics.areEqual(this.unselectedPartySectionTitle, orionFlexModsModifyPartyScreenContent.unselectedPartySectionTitle) && Intrinsics.areEqual(this.continueCta, orionFlexModsModifyPartyScreenContent.continueCta) && Intrinsics.areEqual(this.unableToDisplayMessage, orionFlexModsModifyPartyScreenContent.unableToDisplayMessage) && Intrinsics.areEqual(this.unableToRetrieveGuestsMessage, orionFlexModsModifyPartyScreenContent.unableToRetrieveGuestsMessage) && Intrinsics.areEqual(this.selectGuestActionAccessibility, orionFlexModsModifyPartyScreenContent.selectGuestActionAccessibility) && Intrinsics.areEqual(this.errorBanners, orionFlexModsModifyPartyScreenContent.errorBanners) && Intrinsics.areEqual(this.guestAddedAccessibilityAnnouncement, orionFlexModsModifyPartyScreenContent.guestAddedAccessibilityAnnouncement) && Intrinsics.areEqual(this.guestRemovedAccessibilityAnnouncement, orionFlexModsModifyPartyScreenContent.guestRemovedAccessibilityAnnouncement) && Intrinsics.areEqual(this.admissionTypes, orionFlexModsModifyPartyScreenContent.admissionTypes) && Intrinsics.areEqual(this.ineligibleGuestSectionTitle, orionFlexModsModifyPartyScreenContent.ineligibleGuestSectionTitle) && Intrinsics.areEqual(this.ineligibleGuestSectionDescription, orionFlexModsModifyPartyScreenContent.ineligibleGuestSectionDescription) && Intrinsics.areEqual(this.ineligibleReasons, orionFlexModsModifyPartyScreenContent.ineligibleReasons) && Intrinsics.areEqual(this.heightRequirementAccessibility, orionFlexModsModifyPartyScreenContent.heightRequirementAccessibility);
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
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party.OrionFlexModsModifyPartyAccessibilityScreenContent
    @NotNull
    public String getGuestAddedAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @NotNull
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party.OrionFlexModsModifyPartyAccessibilityScreenContent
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
    public final TextWithAccessibility getModificationMessage() {
        return this.modificationMessage;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party.OrionFlexModsModifyPartyAccessibilityScreenContent
    @NotNull
    public TextWithAccessibility getNoGuestsSelectedTitle() {
        return new TextWithAccessibility("Friends and Family", (String) null, 2, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public final TextWithAccessibility getSelectAllCta() {
        return this.selectAllCta;
    }

    @NotNull
    public final String getSelectGuestActionAccessibility() {
        return this.selectGuestActionAccessibility;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party.OrionFlexModsModifyPartyAccessibilityScreenContent
    @NotNull
    public TextWithAccessibility getSelectPartyTitle() {
        return this.selectedPartySectionTitle;
    }

    @NotNull
    public final TextWithAccessibility getSelectedPartySectionTitle() {
        return this.selectedPartySectionTitle;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_party.OrionFlexModsModifyPartyAccessibilityScreenContent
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

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((this.pageTitle.hashCode() * 31) + this.loader.hashCode()) * 31) + this.selectAllCta.hashCode()) * 31) + this.modificationMessage.hashCode()) * 31) + this.selectedPartySectionTitle.hashCode()) * 31) + this.unselectedPartySectionTitle.hashCode()) * 31) + this.continueCta.hashCode()) * 31) + this.unableToDisplayMessage.hashCode()) * 31) + this.unableToRetrieveGuestsMessage.hashCode()) * 31) + this.selectGuestActionAccessibility.hashCode()) * 31) + this.errorBanners.hashCode()) * 31) + this.guestAddedAccessibilityAnnouncement.hashCode()) * 31) + this.guestRemovedAccessibilityAnnouncement.hashCode()) * 31) + this.admissionTypes.hashCode()) * 31) + this.ineligibleGuestSectionTitle.hashCode()) * 31) + this.ineligibleGuestSectionDescription.hashCode()) * 31) + this.ineligibleReasons.hashCode()) * 31) + this.heightRequirementAccessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionFlexModsModifyPartyScreenContent(pageTitle=" + this.pageTitle + ", loader=" + this.loader + ", selectAllCta=" + this.selectAllCta + ", modificationMessage=" + this.modificationMessage + ", selectedPartySectionTitle=" + this.selectedPartySectionTitle + ", unselectedPartySectionTitle=" + this.unselectedPartySectionTitle + ", continueCta=" + this.continueCta + ", unableToDisplayMessage=" + this.unableToDisplayMessage + ", unableToRetrieveGuestsMessage=" + this.unableToRetrieveGuestsMessage + ", selectGuestActionAccessibility=" + this.selectGuestActionAccessibility + ", errorBanners=" + this.errorBanners + ", guestAddedAccessibilityAnnouncement=" + this.guestAddedAccessibilityAnnouncement + ", guestRemovedAccessibilityAnnouncement=" + this.guestRemovedAccessibilityAnnouncement + ", admissionTypes=" + this.admissionTypes + ", ineligibleGuestSectionTitle=" + this.ineligibleGuestSectionTitle + ", ineligibleGuestSectionDescription=" + this.ineligibleGuestSectionDescription + ", ineligibleReasons=" + this.ineligibleReasons + ", heightRequirementAccessibility=" + this.heightRequirementAccessibility + ")";
    }
}
