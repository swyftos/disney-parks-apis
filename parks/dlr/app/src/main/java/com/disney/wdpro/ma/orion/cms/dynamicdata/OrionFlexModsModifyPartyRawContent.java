package com.disney.wdpro.ma.orion.cms.dynamicdata;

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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002TUBï\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009d\u0002\u0010M\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010N\u001a\u00020O2\b\u0010P\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Q\u001a\u00020RHÖ\u0001J\t\u0010S\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001fR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001fR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001fR\u001f\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001f¨\u0006V"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionFlexModsModifyPartyRawContent;", "", "pageTitle", "", "pageTitleAccessibility", "modificationMessage", "modificationMessageAccessibility", "selectAllMessage", "selectAllMessageAccessibility", "selectedPartyTitle", "selectedPartyTitleAccessibility", "selectGuestAccessibility", "nonSelectedPartyTitle", "nonSelectedPartyTitleAccessibility", "continueCTA", "continueCTAAccessibility", "loaderText", "loaderTextAccessibility", "ineligibleGuestSectionTitle", "ineligibleGuestSectionTitleAccessibility", "ineligibleGuestSectionDescription", "ineligibleGuestSectionDescriptionAccessibility", "ineligibleReasons", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionFlexModsModifyPartyRawContent$IneligibleReason;", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionFlexModsModifyPartyRawContent$ErrorBanners;", "heightRequirementAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionFlexModsModifyPartyRawContent$ErrorBanners;Ljava/lang/String;)V", "getPageTitle", "()Ljava/lang/String;", "getPageTitleAccessibility", "getModificationMessage", "getModificationMessageAccessibility", "getSelectAllMessage", "getSelectAllMessageAccessibility", "getSelectedPartyTitle", "getSelectedPartyTitleAccessibility", "getSelectGuestAccessibility", "getNonSelectedPartyTitle", "getNonSelectedPartyTitleAccessibility", "getContinueCTA", "getContinueCTAAccessibility", "getLoaderText", "getLoaderTextAccessibility", "getIneligibleGuestSectionTitle", "getIneligibleGuestSectionTitleAccessibility", "getIneligibleGuestSectionDescription", "getIneligibleGuestSectionDescriptionAccessibility", "getIneligibleReasons", "()Ljava/util/Map;", "getErrorBanners", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionFlexModsModifyPartyRawContent$ErrorBanners;", "getHeightRequirementAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "equals", "", "other", "hashCode", "", "toString", "ErrorBanners", "IneligibleReason", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexModsModifyPartyRawContent {

    @Nullable
    private final String continueCTA;

    @Nullable
    private final String continueCTAAccessibility;

    @Nullable
    private final ErrorBanners errorBanners;

    @Nullable
    private final String heightRequirementAccessibility;

    @Nullable
    private final String ineligibleGuestSectionDescription;

    @Nullable
    private final String ineligibleGuestSectionDescriptionAccessibility;

    @Nullable
    private final String ineligibleGuestSectionTitle;

    @Nullable
    private final String ineligibleGuestSectionTitleAccessibility;

    @Nullable
    private final Map<String, IneligibleReason> ineligibleReasons;

    @Nullable
    private final String loaderText;

    @Nullable
    private final String loaderTextAccessibility;

    @Nullable
    private final String modificationMessage;

    @Nullable
    private final String modificationMessageAccessibility;

    @Nullable
    private final String nonSelectedPartyTitle;

    @Nullable
    private final String nonSelectedPartyTitleAccessibility;

    @Nullable
    private final String pageTitle;

    @Nullable
    private final String pageTitleAccessibility;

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

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionFlexModsModifyPartyRawContent$ErrorBanners;", "", "maxPartySelectedMessage", "", "eligibilityFailureTitle", "eligibilityFailureMessage", "unableToDisplayTitle", "unableToDisplayMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMaxPartySelectedMessage", "()Ljava/lang/String;", "getEligibilityFailureTitle", "getEligibilityFailureMessage", "getUnableToDisplayTitle", "getUnableToDisplayMessage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorBanners {

        @Nullable
        private final String eligibilityFailureMessage;

        @Nullable
        private final String eligibilityFailureTitle;

        @Nullable
        private final String maxPartySelectedMessage;

        @Nullable
        private final String unableToDisplayMessage;

        @Nullable
        private final String unableToDisplayTitle;

        public ErrorBanners(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.maxPartySelectedMessage = str;
            this.eligibilityFailureTitle = str2;
            this.eligibilityFailureMessage = str3;
            this.unableToDisplayTitle = str4;
            this.unableToDisplayMessage = str5;
        }

        public static /* synthetic */ ErrorBanners copy$default(ErrorBanners errorBanners, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorBanners.maxPartySelectedMessage;
            }
            if ((i & 2) != 0) {
                str2 = errorBanners.eligibilityFailureTitle;
            }
            if ((i & 4) != 0) {
                str3 = errorBanners.eligibilityFailureMessage;
            }
            if ((i & 8) != 0) {
                str4 = errorBanners.unableToDisplayTitle;
            }
            if ((i & 16) != 0) {
                str5 = errorBanners.unableToDisplayMessage;
            }
            String str6 = str5;
            String str7 = str3;
            return errorBanners.copy(str, str2, str7, str4, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMaxPartySelectedMessage() {
            return this.maxPartySelectedMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEligibilityFailureTitle() {
            return this.eligibilityFailureTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEligibilityFailureMessage() {
            return this.eligibilityFailureMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getUnableToDisplayTitle() {
            return this.unableToDisplayTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getUnableToDisplayMessage() {
            return this.unableToDisplayMessage;
        }

        @NotNull
        public final ErrorBanners copy(@Nullable String maxPartySelectedMessage, @Nullable String eligibilityFailureTitle, @Nullable String eligibilityFailureMessage, @Nullable String unableToDisplayTitle, @Nullable String unableToDisplayMessage) {
            return new ErrorBanners(maxPartySelectedMessage, eligibilityFailureTitle, eligibilityFailureMessage, unableToDisplayTitle, unableToDisplayMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorBanners)) {
                return false;
            }
            ErrorBanners errorBanners = (ErrorBanners) other;
            return Intrinsics.areEqual(this.maxPartySelectedMessage, errorBanners.maxPartySelectedMessage) && Intrinsics.areEqual(this.eligibilityFailureTitle, errorBanners.eligibilityFailureTitle) && Intrinsics.areEqual(this.eligibilityFailureMessage, errorBanners.eligibilityFailureMessage) && Intrinsics.areEqual(this.unableToDisplayTitle, errorBanners.unableToDisplayTitle) && Intrinsics.areEqual(this.unableToDisplayMessage, errorBanners.unableToDisplayMessage);
        }

        @Nullable
        public final String getEligibilityFailureMessage() {
            return this.eligibilityFailureMessage;
        }

        @Nullable
        public final String getEligibilityFailureTitle() {
            return this.eligibilityFailureTitle;
        }

        @Nullable
        public final String getMaxPartySelectedMessage() {
            return this.maxPartySelectedMessage;
        }

        @Nullable
        public final String getUnableToDisplayMessage() {
            return this.unableToDisplayMessage;
        }

        @Nullable
        public final String getUnableToDisplayTitle() {
            return this.unableToDisplayTitle;
        }

        public int hashCode() {
            String str = this.maxPartySelectedMessage;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.eligibilityFailureTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.eligibilityFailureMessage;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.unableToDisplayTitle;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.unableToDisplayMessage;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ErrorBanners(maxPartySelectedMessage=" + this.maxPartySelectedMessage + ", eligibilityFailureTitle=" + this.eligibilityFailureTitle + ", eligibilityFailureMessage=" + this.eligibilityFailureMessage + ", unableToDisplayTitle=" + this.unableToDisplayTitle + ", unableToDisplayMessage=" + this.unableToDisplayMessage + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionFlexModsModifyPartyRawContent$IneligibleReason;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "descriptionAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getDescriptionAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IneligibleReason {

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        public IneligibleReason(@Nullable String str, @Nullable String str2) {
            this.description = str;
            this.descriptionAccessibility = str2;
        }

        public static /* synthetic */ IneligibleReason copy$default(IneligibleReason ineligibleReason, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ineligibleReason.description;
            }
            if ((i & 2) != 0) {
                str2 = ineligibleReason.descriptionAccessibility;
            }
            return ineligibleReason.copy(str, str2);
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
        public final IneligibleReason copy(@Nullable String description, @Nullable String descriptionAccessibility) {
            return new IneligibleReason(description, descriptionAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IneligibleReason)) {
                return false;
            }
            IneligibleReason ineligibleReason = (IneligibleReason) other;
            return Intrinsics.areEqual(this.description, ineligibleReason.description) && Intrinsics.areEqual(this.descriptionAccessibility, ineligibleReason.descriptionAccessibility);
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
            return "IneligibleReason(description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ")";
        }
    }

    public OrionFlexModsModifyPartyRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable Map<String, IneligibleReason> map, @Nullable ErrorBanners errorBanners, @Nullable String str20) {
        this.pageTitle = str;
        this.pageTitleAccessibility = str2;
        this.modificationMessage = str3;
        this.modificationMessageAccessibility = str4;
        this.selectAllMessage = str5;
        this.selectAllMessageAccessibility = str6;
        this.selectedPartyTitle = str7;
        this.selectedPartyTitleAccessibility = str8;
        this.selectGuestAccessibility = str9;
        this.nonSelectedPartyTitle = str10;
        this.nonSelectedPartyTitleAccessibility = str11;
        this.continueCTA = str12;
        this.continueCTAAccessibility = str13;
        this.loaderText = str14;
        this.loaderTextAccessibility = str15;
        this.ineligibleGuestSectionTitle = str16;
        this.ineligibleGuestSectionTitleAccessibility = str17;
        this.ineligibleGuestSectionDescription = str18;
        this.ineligibleGuestSectionDescriptionAccessibility = str19;
        this.ineligibleReasons = map;
        this.errorBanners = errorBanners;
        this.heightRequirementAccessibility = str20;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionFlexModsModifyPartyRawContent copy$default(OrionFlexModsModifyPartyRawContent orionFlexModsModifyPartyRawContent, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, Map map, ErrorBanners errorBanners, String str20, int i, Object obj) {
        String str21;
        ErrorBanners errorBanners2;
        String str22 = (i & 1) != 0 ? orionFlexModsModifyPartyRawContent.pageTitle : str;
        String str23 = (i & 2) != 0 ? orionFlexModsModifyPartyRawContent.pageTitleAccessibility : str2;
        String str24 = (i & 4) != 0 ? orionFlexModsModifyPartyRawContent.modificationMessage : str3;
        String str25 = (i & 8) != 0 ? orionFlexModsModifyPartyRawContent.modificationMessageAccessibility : str4;
        String str26 = (i & 16) != 0 ? orionFlexModsModifyPartyRawContent.selectAllMessage : str5;
        String str27 = (i & 32) != 0 ? orionFlexModsModifyPartyRawContent.selectAllMessageAccessibility : str6;
        String str28 = (i & 64) != 0 ? orionFlexModsModifyPartyRawContent.selectedPartyTitle : str7;
        String str29 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? orionFlexModsModifyPartyRawContent.selectedPartyTitleAccessibility : str8;
        String str30 = (i & 256) != 0 ? orionFlexModsModifyPartyRawContent.selectGuestAccessibility : str9;
        String str31 = (i & 512) != 0 ? orionFlexModsModifyPartyRawContent.nonSelectedPartyTitle : str10;
        String str32 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionFlexModsModifyPartyRawContent.nonSelectedPartyTitleAccessibility : str11;
        String str33 = (i & 2048) != 0 ? orionFlexModsModifyPartyRawContent.continueCTA : str12;
        String str34 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionFlexModsModifyPartyRawContent.continueCTAAccessibility : str13;
        String str35 = (i & 8192) != 0 ? orionFlexModsModifyPartyRawContent.loaderText : str14;
        String str36 = str22;
        String str37 = (i & 16384) != 0 ? orionFlexModsModifyPartyRawContent.loaderTextAccessibility : str15;
        String str38 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionFlexModsModifyPartyRawContent.ineligibleGuestSectionTitle : str16;
        String str39 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? orionFlexModsModifyPartyRawContent.ineligibleGuestSectionTitleAccessibility : str17;
        String str40 = (i & 131072) != 0 ? orionFlexModsModifyPartyRawContent.ineligibleGuestSectionDescription : str18;
        String str41 = (i & 262144) != 0 ? orionFlexModsModifyPartyRawContent.ineligibleGuestSectionDescriptionAccessibility : str19;
        Map map2 = (i & 524288) != 0 ? orionFlexModsModifyPartyRawContent.ineligibleReasons : map;
        ErrorBanners errorBanners3 = (i & 1048576) != 0 ? orionFlexModsModifyPartyRawContent.errorBanners : errorBanners;
        if ((i & 2097152) != 0) {
            errorBanners2 = errorBanners3;
            str21 = orionFlexModsModifyPartyRawContent.heightRequirementAccessibility;
        } else {
            str21 = str20;
            errorBanners2 = errorBanners3;
        }
        return orionFlexModsModifyPartyRawContent.copy(str36, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str37, str38, str39, str40, str41, map2, errorBanners2, str21);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getNonSelectedPartyTitleAccessibility() {
        return this.nonSelectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getLoaderText() {
        return this.loaderText;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getLoaderTextAccessibility() {
        return this.loaderTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getIneligibleGuestSectionTitle() {
        return this.ineligibleGuestSectionTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getIneligibleGuestSectionTitleAccessibility() {
        return this.ineligibleGuestSectionTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getIneligibleGuestSectionDescription() {
        return this.ineligibleGuestSectionDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getIneligibleGuestSectionDescriptionAccessibility() {
        return this.ineligibleGuestSectionDescriptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    public final Map<String, IneligibleReason> component20() {
        return this.ineligibleReasons;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModificationMessage() {
        return this.modificationMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getModificationMessageAccessibility() {
        return this.modificationMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSelectAllMessageAccessibility() {
        return this.selectAllMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSelectedPartyTitleAccessibility() {
        return this.selectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @NotNull
    public final OrionFlexModsModifyPartyRawContent copy(@Nullable String pageTitle, @Nullable String pageTitleAccessibility, @Nullable String modificationMessage, @Nullable String modificationMessageAccessibility, @Nullable String selectAllMessage, @Nullable String selectAllMessageAccessibility, @Nullable String selectedPartyTitle, @Nullable String selectedPartyTitleAccessibility, @Nullable String selectGuestAccessibility, @Nullable String nonSelectedPartyTitle, @Nullable String nonSelectedPartyTitleAccessibility, @Nullable String continueCTA, @Nullable String continueCTAAccessibility, @Nullable String loaderText, @Nullable String loaderTextAccessibility, @Nullable String ineligibleGuestSectionTitle, @Nullable String ineligibleGuestSectionTitleAccessibility, @Nullable String ineligibleGuestSectionDescription, @Nullable String ineligibleGuestSectionDescriptionAccessibility, @Nullable Map<String, IneligibleReason> ineligibleReasons, @Nullable ErrorBanners errorBanners, @Nullable String heightRequirementAccessibility) {
        return new OrionFlexModsModifyPartyRawContent(pageTitle, pageTitleAccessibility, modificationMessage, modificationMessageAccessibility, selectAllMessage, selectAllMessageAccessibility, selectedPartyTitle, selectedPartyTitleAccessibility, selectGuestAccessibility, nonSelectedPartyTitle, nonSelectedPartyTitleAccessibility, continueCTA, continueCTAAccessibility, loaderText, loaderTextAccessibility, ineligibleGuestSectionTitle, ineligibleGuestSectionTitleAccessibility, ineligibleGuestSectionDescription, ineligibleGuestSectionDescriptionAccessibility, ineligibleReasons, errorBanners, heightRequirementAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexModsModifyPartyRawContent)) {
            return false;
        }
        OrionFlexModsModifyPartyRawContent orionFlexModsModifyPartyRawContent = (OrionFlexModsModifyPartyRawContent) other;
        return Intrinsics.areEqual(this.pageTitle, orionFlexModsModifyPartyRawContent.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, orionFlexModsModifyPartyRawContent.pageTitleAccessibility) && Intrinsics.areEqual(this.modificationMessage, orionFlexModsModifyPartyRawContent.modificationMessage) && Intrinsics.areEqual(this.modificationMessageAccessibility, orionFlexModsModifyPartyRawContent.modificationMessageAccessibility) && Intrinsics.areEqual(this.selectAllMessage, orionFlexModsModifyPartyRawContent.selectAllMessage) && Intrinsics.areEqual(this.selectAllMessageAccessibility, orionFlexModsModifyPartyRawContent.selectAllMessageAccessibility) && Intrinsics.areEqual(this.selectedPartyTitle, orionFlexModsModifyPartyRawContent.selectedPartyTitle) && Intrinsics.areEqual(this.selectedPartyTitleAccessibility, orionFlexModsModifyPartyRawContent.selectedPartyTitleAccessibility) && Intrinsics.areEqual(this.selectGuestAccessibility, orionFlexModsModifyPartyRawContent.selectGuestAccessibility) && Intrinsics.areEqual(this.nonSelectedPartyTitle, orionFlexModsModifyPartyRawContent.nonSelectedPartyTitle) && Intrinsics.areEqual(this.nonSelectedPartyTitleAccessibility, orionFlexModsModifyPartyRawContent.nonSelectedPartyTitleAccessibility) && Intrinsics.areEqual(this.continueCTA, orionFlexModsModifyPartyRawContent.continueCTA) && Intrinsics.areEqual(this.continueCTAAccessibility, orionFlexModsModifyPartyRawContent.continueCTAAccessibility) && Intrinsics.areEqual(this.loaderText, orionFlexModsModifyPartyRawContent.loaderText) && Intrinsics.areEqual(this.loaderTextAccessibility, orionFlexModsModifyPartyRawContent.loaderTextAccessibility) && Intrinsics.areEqual(this.ineligibleGuestSectionTitle, orionFlexModsModifyPartyRawContent.ineligibleGuestSectionTitle) && Intrinsics.areEqual(this.ineligibleGuestSectionTitleAccessibility, orionFlexModsModifyPartyRawContent.ineligibleGuestSectionTitleAccessibility) && Intrinsics.areEqual(this.ineligibleGuestSectionDescription, orionFlexModsModifyPartyRawContent.ineligibleGuestSectionDescription) && Intrinsics.areEqual(this.ineligibleGuestSectionDescriptionAccessibility, orionFlexModsModifyPartyRawContent.ineligibleGuestSectionDescriptionAccessibility) && Intrinsics.areEqual(this.ineligibleReasons, orionFlexModsModifyPartyRawContent.ineligibleReasons) && Intrinsics.areEqual(this.errorBanners, orionFlexModsModifyPartyRawContent.errorBanners) && Intrinsics.areEqual(this.heightRequirementAccessibility, orionFlexModsModifyPartyRawContent.heightRequirementAccessibility);
    }

    @Nullable
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @Nullable
    public final String getIneligibleGuestSectionDescription() {
        return this.ineligibleGuestSectionDescription;
    }

    @Nullable
    public final String getIneligibleGuestSectionDescriptionAccessibility() {
        return this.ineligibleGuestSectionDescriptionAccessibility;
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
    public final Map<String, IneligibleReason> getIneligibleReasons() {
        return this.ineligibleReasons;
    }

    @Nullable
    public final String getLoaderText() {
        return this.loaderText;
    }

    @Nullable
    public final String getLoaderTextAccessibility() {
        return this.loaderTextAccessibility;
    }

    @Nullable
    public final String getModificationMessage() {
        return this.modificationMessage;
    }

    @Nullable
    public final String getModificationMessageAccessibility() {
        return this.modificationMessageAccessibility;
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
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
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
        String str = this.pageTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.modificationMessage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.modificationMessageAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.selectAllMessage;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.selectAllMessageAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.selectedPartyTitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.selectedPartyTitleAccessibility;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.selectGuestAccessibility;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.nonSelectedPartyTitle;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.nonSelectedPartyTitleAccessibility;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.continueCTA;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.continueCTAAccessibility;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.loaderText;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.loaderTextAccessibility;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.ineligibleGuestSectionTitle;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.ineligibleGuestSectionTitleAccessibility;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.ineligibleGuestSectionDescription;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.ineligibleGuestSectionDescriptionAccessibility;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Map<String, IneligibleReason> map = this.ineligibleReasons;
        int iHashCode20 = (iHashCode19 + (map == null ? 0 : map.hashCode())) * 31;
        ErrorBanners errorBanners = this.errorBanners;
        int iHashCode21 = (iHashCode20 + (errorBanners == null ? 0 : errorBanners.hashCode())) * 31;
        String str20 = this.heightRequirementAccessibility;
        return iHashCode21 + (str20 != null ? str20.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionFlexModsModifyPartyRawContent(pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", modificationMessage=" + this.modificationMessage + ", modificationMessageAccessibility=" + this.modificationMessageAccessibility + ", selectAllMessage=" + this.selectAllMessage + ", selectAllMessageAccessibility=" + this.selectAllMessageAccessibility + ", selectedPartyTitle=" + this.selectedPartyTitle + ", selectedPartyTitleAccessibility=" + this.selectedPartyTitleAccessibility + ", selectGuestAccessibility=" + this.selectGuestAccessibility + ", nonSelectedPartyTitle=" + this.nonSelectedPartyTitle + ", nonSelectedPartyTitleAccessibility=" + this.nonSelectedPartyTitleAccessibility + ", continueCTA=" + this.continueCTA + ", continueCTAAccessibility=" + this.continueCTAAccessibility + ", loaderText=" + this.loaderText + ", loaderTextAccessibility=" + this.loaderTextAccessibility + ", ineligibleGuestSectionTitle=" + this.ineligibleGuestSectionTitle + ", ineligibleGuestSectionTitleAccessibility=" + this.ineligibleGuestSectionTitleAccessibility + ", ineligibleGuestSectionDescription=" + this.ineligibleGuestSectionDescription + ", ineligibleGuestSectionDescriptionAccessibility=" + this.ineligibleGuestSectionDescriptionAccessibility + ", ineligibleReasons=" + this.ineligibleReasons + ", errorBanners=" + this.errorBanners + ", heightRequirementAccessibility=" + this.heightRequirementAccessibility + ")";
    }
}
