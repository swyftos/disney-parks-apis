package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002EFBw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\tHÆ\u0003J\t\u00104\u001a\u00020\u000bHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u000eHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0012HÆ\u0003J\t\u0010:\u001a\u00020\u0014HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u0095\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0003HÆ\u0001J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020CHÖ\u0001J\t\u0010D\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001bR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001b¨\u0006G"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent;", "", "changePartyCta", "", "checkbox", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCheckBoxContent;", "errorBanner", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;", "expeditedAccess", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionExpeditedAccessContent;", "failedToLoadAnythingError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "operationalDateToday", "otherPlans", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "selectedPartyTitle", "validOn", "experienceTime", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "yourParty", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "currentUserSuffix", "guestPass", "idEnding", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCheckBoxContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionExpeditedAccessContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getChangePartyCta", "()Ljava/lang/String;", "getCheckbox", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCheckBoxContent;", "getErrorBanner", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;", "getExpeditedAccess", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionExpeditedAccessContent;", "getFailedToLoadAnythingError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getOperationalDateToday", "getOtherPlans", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "getSelectedPartyTitle", "getValidOn", "getExperienceTime", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getYourParty", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "getCurrentUserSuffix", "getGuestPass", "getIdEnding", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionOtherPlansSection", "OrionExpeditedAccessContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCommonContent {

    @NotNull
    private final String changePartyCta;

    @NotNull
    private final OrionCheckBoxContent checkbox;

    @NotNull
    private final String currentUserSuffix;

    @NotNull
    private final OrionErrorBanner errorBanner;

    @NotNull
    private final OrionExpeditedAccessContent expeditedAccess;

    @NotNull
    private final TextWithAccessibility experienceTime;

    @NotNull
    private final OrionTextWithIcon failedToLoadAnythingError;

    @NotNull
    private final String guestPass;

    @NotNull
    private final String idEnding;

    @NotNull
    private final String operationalDateToday;

    @NotNull
    private final OrionOtherPlansSection otherPlans;

    @NotNull
    private final String selectedPartyTitle;

    @NotNull
    private final String validOn;

    @NotNull
    private final OrionYourPartySection yourParty;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionExpeditedAccessContent;", "", "includedWithGeniePlus", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "productGroupText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getIncludedWithGeniePlus", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getProductGroupText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionExpeditedAccessContent {

        @NotNull
        private final TextWithAccessibility includedWithGeniePlus;

        @NotNull
        private final TextWithAccessibility productGroupText;

        public OrionExpeditedAccessContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "includedWithGeniePlus");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "productGroupText");
            this.includedWithGeniePlus = textWithAccessibility;
            this.productGroupText = textWithAccessibility2;
        }

        public static /* synthetic */ OrionExpeditedAccessContent copy$default(OrionExpeditedAccessContent orionExpeditedAccessContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionExpeditedAccessContent.includedWithGeniePlus;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionExpeditedAccessContent.productGroupText;
            }
            return orionExpeditedAccessContent.copy(textWithAccessibility, textWithAccessibility2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getIncludedWithGeniePlus() {
            return this.includedWithGeniePlus;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getProductGroupText() {
            return this.productGroupText;
        }

        @NotNull
        public final OrionExpeditedAccessContent copy(@NotNull TextWithAccessibility includedWithGeniePlus, @NotNull TextWithAccessibility productGroupText) {
            Intrinsics.checkNotNullParameter(includedWithGeniePlus, "includedWithGeniePlus");
            Intrinsics.checkNotNullParameter(productGroupText, "productGroupText");
            return new OrionExpeditedAccessContent(includedWithGeniePlus, productGroupText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionExpeditedAccessContent)) {
                return false;
            }
            OrionExpeditedAccessContent orionExpeditedAccessContent = (OrionExpeditedAccessContent) other;
            return Intrinsics.areEqual(this.includedWithGeniePlus, orionExpeditedAccessContent.includedWithGeniePlus) && Intrinsics.areEqual(this.productGroupText, orionExpeditedAccessContent.productGroupText);
        }

        @NotNull
        public final TextWithAccessibility getIncludedWithGeniePlus() {
            return this.includedWithGeniePlus;
        }

        @NotNull
        public final TextWithAccessibility getProductGroupText() {
            return this.productGroupText;
        }

        public int hashCode() {
            return (this.includedWithGeniePlus.hashCode() * 31) + this.productGroupText.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionExpeditedAccessContent(includedWithGeniePlus=" + this.includedWithGeniePlus + ", productGroupText=" + this.productGroupText + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "", "title", "", "loaderAccessibility", "state", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection$OtherPlanState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getTitle", "()Ljava/lang/String;", "getLoaderAccessibility", "getState", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "OtherPlanState", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionOtherPlansSection {

        @NotNull
        private final String loaderAccessibility;

        @NotNull
        private final Map<String, OtherPlanState> state;

        @NotNull
        private final String title;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection$OtherPlanState;", "", "sectionTitleAccessibility", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "link", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getSectionTitleAccessibility", "()Ljava/lang/String;", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getLink", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OtherPlanState {

            @NotNull
            public static final String LOADING_STATE_KEY = "LOADING";

            @NotNull
            public static final String NO_PLANS_STATE_KEY = "NO_PLANS";

            @NotNull
            public static final String SERVICE_FAILURE_KEY = "FAILED_TO_RETRIEVE";

            @NotNull
            public static final String WITH_PLANS_STATE_KEY = "WITH_PLANS";

            @NotNull
            private final MAAssetType asset;

            @NotNull
            private final TextWithAccessibility description;

            @Nullable
            private final TextWithAccessibility link;

            @Nullable
            private final String sectionTitleAccessibility;

            public OtherPlanState(@Nullable String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @Nullable TextWithAccessibility textWithAccessibility2) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
                Intrinsics.checkNotNullParameter(mAAssetType, "asset");
                this.sectionTitleAccessibility = str;
                this.description = textWithAccessibility;
                this.asset = mAAssetType;
                this.link = textWithAccessibility2;
            }

            public static /* synthetic */ OtherPlanState copy$default(OtherPlanState otherPlanState, String str, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = otherPlanState.sectionTitleAccessibility;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = otherPlanState.description;
                }
                if ((i & 4) != 0) {
                    mAAssetType = otherPlanState.asset;
                }
                if ((i & 8) != 0) {
                    textWithAccessibility2 = otherPlanState.link;
                }
                return otherPlanState.copy(str, textWithAccessibility, mAAssetType, textWithAccessibility2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSectionTitleAccessibility() {
                return this.sectionTitleAccessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getDescription() {
                return this.description;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final MAAssetType getAsset() {
                return this.asset;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final TextWithAccessibility getLink() {
                return this.link;
            }

            @NotNull
            public final OtherPlanState copy(@Nullable String sectionTitleAccessibility, @NotNull TextWithAccessibility description, @NotNull MAAssetType asset, @Nullable TextWithAccessibility link) {
                Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
                Intrinsics.checkNotNullParameter(asset, "asset");
                return new OtherPlanState(sectionTitleAccessibility, description, asset, link);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OtherPlanState)) {
                    return false;
                }
                OtherPlanState otherPlanState = (OtherPlanState) other;
                return Intrinsics.areEqual(this.sectionTitleAccessibility, otherPlanState.sectionTitleAccessibility) && Intrinsics.areEqual(this.description, otherPlanState.description) && Intrinsics.areEqual(this.asset, otherPlanState.asset) && Intrinsics.areEqual(this.link, otherPlanState.link);
            }

            @NotNull
            public final MAAssetType getAsset() {
                return this.asset;
            }

            @NotNull
            public final TextWithAccessibility getDescription() {
                return this.description;
            }

            @Nullable
            public final TextWithAccessibility getLink() {
                return this.link;
            }

            @Nullable
            public final String getSectionTitleAccessibility() {
                return this.sectionTitleAccessibility;
            }

            public int hashCode() {
                String str = this.sectionTitleAccessibility;
                int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.description.hashCode()) * 31) + this.asset.hashCode()) * 31;
                TextWithAccessibility textWithAccessibility = this.link;
                return iHashCode + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OtherPlanState(sectionTitleAccessibility=" + this.sectionTitleAccessibility + ", description=" + this.description + ", asset=" + this.asset + ", link=" + this.link + ")";
            }
        }

        public OrionOtherPlansSection(@NotNull String str, @NotNull String str2, @NotNull Map<String, OtherPlanState> map) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "loaderAccessibility");
            Intrinsics.checkNotNullParameter(map, "state");
            this.title = str;
            this.loaderAccessibility = str2;
            this.state = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionOtherPlansSection copy$default(OrionOtherPlansSection orionOtherPlansSection, String str, String str2, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionOtherPlansSection.title;
            }
            if ((i & 2) != 0) {
                str2 = orionOtherPlansSection.loaderAccessibility;
            }
            if ((i & 4) != 0) {
                map = orionOtherPlansSection.state;
            }
            return orionOtherPlansSection.copy(str, str2, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLoaderAccessibility() {
            return this.loaderAccessibility;
        }

        @NotNull
        public final Map<String, OtherPlanState> component3() {
            return this.state;
        }

        @NotNull
        public final OrionOtherPlansSection copy(@NotNull String title, @NotNull String loaderAccessibility, @NotNull Map<String, OtherPlanState> state) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(loaderAccessibility, "loaderAccessibility");
            Intrinsics.checkNotNullParameter(state, "state");
            return new OrionOtherPlansSection(title, loaderAccessibility, state);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionOtherPlansSection)) {
                return false;
            }
            OrionOtherPlansSection orionOtherPlansSection = (OrionOtherPlansSection) other;
            return Intrinsics.areEqual(this.title, orionOtherPlansSection.title) && Intrinsics.areEqual(this.loaderAccessibility, orionOtherPlansSection.loaderAccessibility) && Intrinsics.areEqual(this.state, orionOtherPlansSection.state);
        }

        @NotNull
        public final String getLoaderAccessibility() {
            return this.loaderAccessibility;
        }

        @NotNull
        public final Map<String, OtherPlanState> getState() {
            return this.state;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.loaderAccessibility.hashCode()) * 31) + this.state.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionOtherPlansSection(title=" + this.title + ", loaderAccessibility=" + this.loaderAccessibility + ", state=" + this.state + ")";
        }
    }

    public OrionCommonContent(@NotNull String str, @NotNull OrionCheckBoxContent orionCheckBoxContent, @NotNull OrionErrorBanner orionErrorBanner, @NotNull OrionExpeditedAccessContent orionExpeditedAccessContent, @NotNull OrionTextWithIcon orionTextWithIcon, @NotNull String str2, @NotNull OrionOtherPlansSection orionOtherPlansSection, @NotNull String str3, @NotNull String str4, @NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionYourPartySection orionYourPartySection, @NotNull String str5, @NotNull String str6, @NotNull String str7) {
        Intrinsics.checkNotNullParameter(str, "changePartyCta");
        Intrinsics.checkNotNullParameter(orionCheckBoxContent, "checkbox");
        Intrinsics.checkNotNullParameter(orionErrorBanner, "errorBanner");
        Intrinsics.checkNotNullParameter(orionExpeditedAccessContent, "expeditedAccess");
        Intrinsics.checkNotNullParameter(orionTextWithIcon, "failedToLoadAnythingError");
        Intrinsics.checkNotNullParameter(str2, "operationalDateToday");
        Intrinsics.checkNotNullParameter(orionOtherPlansSection, "otherPlans");
        Intrinsics.checkNotNullParameter(str3, "selectedPartyTitle");
        Intrinsics.checkNotNullParameter(str4, "validOn");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "experienceTime");
        Intrinsics.checkNotNullParameter(orionYourPartySection, "yourParty");
        Intrinsics.checkNotNullParameter(str5, "currentUserSuffix");
        Intrinsics.checkNotNullParameter(str6, "guestPass");
        Intrinsics.checkNotNullParameter(str7, "idEnding");
        this.changePartyCta = str;
        this.checkbox = orionCheckBoxContent;
        this.errorBanner = orionErrorBanner;
        this.expeditedAccess = orionExpeditedAccessContent;
        this.failedToLoadAnythingError = orionTextWithIcon;
        this.operationalDateToday = str2;
        this.otherPlans = orionOtherPlansSection;
        this.selectedPartyTitle = str3;
        this.validOn = str4;
        this.experienceTime = textWithAccessibility;
        this.yourParty = orionYourPartySection;
        this.currentUserSuffix = str5;
        this.guestPass = str6;
        this.idEnding = str7;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChangePartyCta() {
        return this.changePartyCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getExperienceTime() {
        return this.experienceTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final OrionYourPartySection getYourParty() {
        return this.yourParty;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getGuestPass() {
        return this.guestPass;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getIdEnding() {
        return this.idEnding;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionCheckBoxContent getCheckbox() {
        return this.checkbox;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionErrorBanner getErrorBanner() {
        return this.errorBanner;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionExpeditedAccessContent getExpeditedAccess() {
        return this.expeditedAccess;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionTextWithIcon getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionOtherPlansSection getOtherPlans() {
        return this.otherPlans;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getValidOn() {
        return this.validOn;
    }

    @NotNull
    public final OrionCommonContent copy(@NotNull String changePartyCta, @NotNull OrionCheckBoxContent checkbox, @NotNull OrionErrorBanner errorBanner, @NotNull OrionExpeditedAccessContent expeditedAccess, @NotNull OrionTextWithIcon failedToLoadAnythingError, @NotNull String operationalDateToday, @NotNull OrionOtherPlansSection otherPlans, @NotNull String selectedPartyTitle, @NotNull String validOn, @NotNull TextWithAccessibility experienceTime, @NotNull OrionYourPartySection yourParty, @NotNull String currentUserSuffix, @NotNull String guestPass, @NotNull String idEnding) {
        Intrinsics.checkNotNullParameter(changePartyCta, "changePartyCta");
        Intrinsics.checkNotNullParameter(checkbox, "checkbox");
        Intrinsics.checkNotNullParameter(errorBanner, "errorBanner");
        Intrinsics.checkNotNullParameter(expeditedAccess, "expeditedAccess");
        Intrinsics.checkNotNullParameter(failedToLoadAnythingError, "failedToLoadAnythingError");
        Intrinsics.checkNotNullParameter(operationalDateToday, "operationalDateToday");
        Intrinsics.checkNotNullParameter(otherPlans, "otherPlans");
        Intrinsics.checkNotNullParameter(selectedPartyTitle, "selectedPartyTitle");
        Intrinsics.checkNotNullParameter(validOn, "validOn");
        Intrinsics.checkNotNullParameter(experienceTime, "experienceTime");
        Intrinsics.checkNotNullParameter(yourParty, "yourParty");
        Intrinsics.checkNotNullParameter(currentUserSuffix, "currentUserSuffix");
        Intrinsics.checkNotNullParameter(guestPass, "guestPass");
        Intrinsics.checkNotNullParameter(idEnding, "idEnding");
        return new OrionCommonContent(changePartyCta, checkbox, errorBanner, expeditedAccess, failedToLoadAnythingError, operationalDateToday, otherPlans, selectedPartyTitle, validOn, experienceTime, yourParty, currentUserSuffix, guestPass, idEnding);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCommonContent)) {
            return false;
        }
        OrionCommonContent orionCommonContent = (OrionCommonContent) other;
        return Intrinsics.areEqual(this.changePartyCta, orionCommonContent.changePartyCta) && Intrinsics.areEqual(this.checkbox, orionCommonContent.checkbox) && Intrinsics.areEqual(this.errorBanner, orionCommonContent.errorBanner) && Intrinsics.areEqual(this.expeditedAccess, orionCommonContent.expeditedAccess) && Intrinsics.areEqual(this.failedToLoadAnythingError, orionCommonContent.failedToLoadAnythingError) && Intrinsics.areEqual(this.operationalDateToday, orionCommonContent.operationalDateToday) && Intrinsics.areEqual(this.otherPlans, orionCommonContent.otherPlans) && Intrinsics.areEqual(this.selectedPartyTitle, orionCommonContent.selectedPartyTitle) && Intrinsics.areEqual(this.validOn, orionCommonContent.validOn) && Intrinsics.areEqual(this.experienceTime, orionCommonContent.experienceTime) && Intrinsics.areEqual(this.yourParty, orionCommonContent.yourParty) && Intrinsics.areEqual(this.currentUserSuffix, orionCommonContent.currentUserSuffix) && Intrinsics.areEqual(this.guestPass, orionCommonContent.guestPass) && Intrinsics.areEqual(this.idEnding, orionCommonContent.idEnding);
    }

    @NotNull
    public final String getChangePartyCta() {
        return this.changePartyCta;
    }

    @NotNull
    public final OrionCheckBoxContent getCheckbox() {
        return this.checkbox;
    }

    @NotNull
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    @NotNull
    public final OrionErrorBanner getErrorBanner() {
        return this.errorBanner;
    }

    @NotNull
    public final OrionExpeditedAccessContent getExpeditedAccess() {
        return this.expeditedAccess;
    }

    @NotNull
    public final TextWithAccessibility getExperienceTime() {
        return this.experienceTime;
    }

    @NotNull
    public final OrionTextWithIcon getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @NotNull
    public final String getGuestPass() {
        return this.guestPass;
    }

    @NotNull
    public final String getIdEnding() {
        return this.idEnding;
    }

    @NotNull
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    public final OrionOtherPlansSection getOtherPlans() {
        return this.otherPlans;
    }

    @NotNull
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @NotNull
    public final String getValidOn() {
        return this.validOn;
    }

    @NotNull
    public final OrionYourPartySection getYourParty() {
        return this.yourParty;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.changePartyCta.hashCode() * 31) + this.checkbox.hashCode()) * 31) + this.errorBanner.hashCode()) * 31) + this.expeditedAccess.hashCode()) * 31) + this.failedToLoadAnythingError.hashCode()) * 31) + this.operationalDateToday.hashCode()) * 31) + this.otherPlans.hashCode()) * 31) + this.selectedPartyTitle.hashCode()) * 31) + this.validOn.hashCode()) * 31) + this.experienceTime.hashCode()) * 31) + this.yourParty.hashCode()) * 31) + this.currentUserSuffix.hashCode()) * 31) + this.guestPass.hashCode()) * 31) + this.idEnding.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionCommonContent(changePartyCta=" + this.changePartyCta + ", checkbox=" + this.checkbox + ", errorBanner=" + this.errorBanner + ", expeditedAccess=" + this.expeditedAccess + ", failedToLoadAnythingError=" + this.failedToLoadAnythingError + ", operationalDateToday=" + this.operationalDateToday + ", otherPlans=" + this.otherPlans + ", selectedPartyTitle=" + this.selectedPartyTitle + ", validOn=" + this.validOn + ", experienceTime=" + this.experienceTime + ", yourParty=" + this.yourParty + ", currentUserSuffix=" + this.currentUserSuffix + ", guestPass=" + this.guestPass + ", idEnding=" + this.idEnding + ")";
    }
}
