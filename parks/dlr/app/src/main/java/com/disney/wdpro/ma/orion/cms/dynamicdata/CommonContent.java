package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0007YZ[\\]^_BÏ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001f\u0010 J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jù\u0001\u0010R\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010V\u001a\u00020WHÖ\u0001J\t\u0010X\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\"R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\"R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\"R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\"R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\"R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\"R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\"¨\u0006`"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;", "", "changePartyButtonCTA", "", "checkbox", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$Checkbox;", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$CommonErrorBanners;", "expeditedAccess", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$ExpeditedAccessCmsContent;", "failedToLoadAnythingError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "operationalDateToday", "operationalDateTomorrow", "otherPlansSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$OtherPlansSection;", "selectedPartyTitle", "yourPartySection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$YourPartySection;", "loader", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$LoaderDocument;", "validDateLabel", "experienceTimeLabel", "experienceTimeLabelAccessibility", "usd", "pluralTemplates", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$PluralTemplatesRawContent;", "closeAccessibility", "currentUserSuffix", "guestPass", "idEnding", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$Checkbox;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$CommonErrorBanners;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$ExpeditedAccessCmsContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$OtherPlansSection;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$YourPartySection;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$LoaderDocument;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$PluralTemplatesRawContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getChangePartyButtonCTA", "()Ljava/lang/String;", "getCheckbox", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$Checkbox;", "getErrorBanners", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$CommonErrorBanners;", "getExpeditedAccess", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$ExpeditedAccessCmsContent;", "getFailedToLoadAnythingError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "getOperationalDateToday", "getOperationalDateTomorrow", "getOtherPlansSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$OtherPlansSection;", "getSelectedPartyTitle", "getYourPartySection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$YourPartySection;", "getLoader", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$LoaderDocument;", "getValidDateLabel", "getExperienceTimeLabel", "getExperienceTimeLabelAccessibility", "getUsd", "getPluralTemplates", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$PluralTemplatesRawContent;", "getCloseAccessibility", "getCurrentUserSuffix", "getGuestPass", "getIdEnding", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "", "other", "hashCode", "", "toString", "PluralTemplatesRawContent", "LoaderDocument", "Checkbox", "ExpeditedAccessCmsContent", "CommonErrorBanners", "OtherPlansSection", "YourPartySection", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CommonContent {

    @Nullable
    private final String changePartyButtonCTA;

    @Nullable
    private final Checkbox checkbox;

    @Nullable
    private final String closeAccessibility;

    @Nullable
    private final String currentUserSuffix;

    @Nullable
    private final CommonErrorBanners errorBanners;

    @Nullable
    private final ExpeditedAccessCmsContent expeditedAccess;

    @Nullable
    private final String experienceTimeLabel;

    @Nullable
    private final String experienceTimeLabelAccessibility;

    @Nullable
    private final OrionCmsTextWithIcon failedToLoadAnythingError;

    @Nullable
    private final String guestPass;

    @Nullable
    private final String idEnding;

    @Nullable
    private final LoaderDocument loader;

    @Nullable
    private final String operationalDateToday;

    @Nullable
    private final String operationalDateTomorrow;

    @Nullable
    private final OtherPlansSection otherPlansSection;

    @Nullable
    private final PluralTemplatesRawContent pluralTemplates;

    @Nullable
    private final String selectedPartyTitle;

    @Nullable
    private final String usd;

    @Nullable
    private final String validDateLabel;

    @Nullable
    private final YourPartySection yourPartySection;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$Checkbox;", "", "checked", "", "unchecked", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getChecked", "()Ljava/lang/String;", "getUnchecked", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Checkbox {

        @Nullable
        private final String checked;

        @Nullable
        private final String unchecked;

        public Checkbox(@Nullable String str, @Nullable String str2) {
            this.checked = str;
            this.unchecked = str2;
        }

        public static /* synthetic */ Checkbox copy$default(Checkbox checkbox, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = checkbox.checked;
            }
            if ((i & 2) != 0) {
                str2 = checkbox.unchecked;
            }
            return checkbox.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getChecked() {
            return this.checked;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUnchecked() {
            return this.unchecked;
        }

        @NotNull
        public final Checkbox copy(@Nullable String checked, @Nullable String unchecked) {
            return new Checkbox(checked, unchecked);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Checkbox)) {
                return false;
            }
            Checkbox checkbox = (Checkbox) other;
            return Intrinsics.areEqual(this.checked, checkbox.checked) && Intrinsics.areEqual(this.unchecked, checkbox.unchecked);
        }

        @Nullable
        public final String getChecked() {
            return this.checked;
        }

        @Nullable
        public final String getUnchecked() {
            return this.unchecked;
        }

        public int hashCode() {
            String str = this.checked;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.unchecked;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Checkbox(checked=" + this.checked + ", unchecked=" + this.unchecked + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$CommonErrorBanners;", "", "loadingScreenErrorTitle", "", "loadingScreenErrorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLoadingScreenErrorTitle", "()Ljava/lang/String;", "getLoadingScreenErrorMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CommonErrorBanners {

        @Nullable
        private final String loadingScreenErrorMessage;

        @Nullable
        private final String loadingScreenErrorTitle;

        public CommonErrorBanners(@Nullable String str, @Nullable String str2) {
            this.loadingScreenErrorTitle = str;
            this.loadingScreenErrorMessage = str2;
        }

        public static /* synthetic */ CommonErrorBanners copy$default(CommonErrorBanners commonErrorBanners, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = commonErrorBanners.loadingScreenErrorTitle;
            }
            if ((i & 2) != 0) {
                str2 = commonErrorBanners.loadingScreenErrorMessage;
            }
            return commonErrorBanners.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLoadingScreenErrorTitle() {
            return this.loadingScreenErrorTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLoadingScreenErrorMessage() {
            return this.loadingScreenErrorMessage;
        }

        @NotNull
        public final CommonErrorBanners copy(@Nullable String loadingScreenErrorTitle, @Nullable String loadingScreenErrorMessage) {
            return new CommonErrorBanners(loadingScreenErrorTitle, loadingScreenErrorMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CommonErrorBanners)) {
                return false;
            }
            CommonErrorBanners commonErrorBanners = (CommonErrorBanners) other;
            return Intrinsics.areEqual(this.loadingScreenErrorTitle, commonErrorBanners.loadingScreenErrorTitle) && Intrinsics.areEqual(this.loadingScreenErrorMessage, commonErrorBanners.loadingScreenErrorMessage);
        }

        @Nullable
        public final String getLoadingScreenErrorMessage() {
            return this.loadingScreenErrorMessage;
        }

        @Nullable
        public final String getLoadingScreenErrorTitle() {
            return this.loadingScreenErrorTitle;
        }

        public int hashCode() {
            String str = this.loadingScreenErrorTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.loadingScreenErrorMessage;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CommonErrorBanners(loadingScreenErrorTitle=" + this.loadingScreenErrorTitle + ", loadingScreenErrorMessage=" + this.loadingScreenErrorMessage + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$ExpeditedAccessCmsContent;", "", "includedWithGeniePlusAccessibility", "", "includedWithGeniePlusText", "productGroupText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIncludedWithGeniePlusAccessibility", "()Ljava/lang/String;", "getIncludedWithGeniePlusText", "getProductGroupText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ExpeditedAccessCmsContent {

        @Nullable
        private final String includedWithGeniePlusAccessibility;

        @Nullable
        private final String includedWithGeniePlusText;

        @Nullable
        private final String productGroupText;

        public ExpeditedAccessCmsContent(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.includedWithGeniePlusAccessibility = str;
            this.includedWithGeniePlusText = str2;
            this.productGroupText = str3;
        }

        public static /* synthetic */ ExpeditedAccessCmsContent copy$default(ExpeditedAccessCmsContent expeditedAccessCmsContent, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = expeditedAccessCmsContent.includedWithGeniePlusAccessibility;
            }
            if ((i & 2) != 0) {
                str2 = expeditedAccessCmsContent.includedWithGeniePlusText;
            }
            if ((i & 4) != 0) {
                str3 = expeditedAccessCmsContent.productGroupText;
            }
            return expeditedAccessCmsContent.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIncludedWithGeniePlusAccessibility() {
            return this.includedWithGeniePlusAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIncludedWithGeniePlusText() {
            return this.includedWithGeniePlusText;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getProductGroupText() {
            return this.productGroupText;
        }

        @NotNull
        public final ExpeditedAccessCmsContent copy(@Nullable String includedWithGeniePlusAccessibility, @Nullable String includedWithGeniePlusText, @Nullable String productGroupText) {
            return new ExpeditedAccessCmsContent(includedWithGeniePlusAccessibility, includedWithGeniePlusText, productGroupText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpeditedAccessCmsContent)) {
                return false;
            }
            ExpeditedAccessCmsContent expeditedAccessCmsContent = (ExpeditedAccessCmsContent) other;
            return Intrinsics.areEqual(this.includedWithGeniePlusAccessibility, expeditedAccessCmsContent.includedWithGeniePlusAccessibility) && Intrinsics.areEqual(this.includedWithGeniePlusText, expeditedAccessCmsContent.includedWithGeniePlusText) && Intrinsics.areEqual(this.productGroupText, expeditedAccessCmsContent.productGroupText);
        }

        @Nullable
        public final String getIncludedWithGeniePlusAccessibility() {
            return this.includedWithGeniePlusAccessibility;
        }

        @Nullable
        public final String getIncludedWithGeniePlusText() {
            return this.includedWithGeniePlusText;
        }

        @Nullable
        public final String getProductGroupText() {
            return this.productGroupText;
        }

        public int hashCode() {
            String str = this.includedWithGeniePlusAccessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.includedWithGeniePlusText;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.productGroupText;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ExpeditedAccessCmsContent(includedWithGeniePlusAccessibility=" + this.includedWithGeniePlusAccessibility + ", includedWithGeniePlusText=" + this.includedWithGeniePlusText + ", productGroupText=" + this.productGroupText + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$LoaderDocument;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textAccessibility", "elapsedLoadingMessage", "elapsedLoadingMessageAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTextAccessibility", "getElapsedLoadingMessage", "getElapsedLoadingMessageAccessibility", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LoaderDocument {

        @Nullable
        private final String elapsedLoadingMessage;

        @Nullable
        private final String elapsedLoadingMessageAccessibility;

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        public LoaderDocument(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.text = str;
            this.textAccessibility = str2;
            this.elapsedLoadingMessage = str3;
            this.elapsedLoadingMessageAccessibility = str4;
        }

        public static /* synthetic */ LoaderDocument copy$default(LoaderDocument loaderDocument, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = loaderDocument.text;
            }
            if ((i & 2) != 0) {
                str2 = loaderDocument.textAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = loaderDocument.elapsedLoadingMessage;
            }
            if ((i & 8) != 0) {
                str4 = loaderDocument.elapsedLoadingMessageAccessibility;
            }
            return loaderDocument.copy(str, str2, str3, str4);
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

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getElapsedLoadingMessage() {
            return this.elapsedLoadingMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getElapsedLoadingMessageAccessibility() {
            return this.elapsedLoadingMessageAccessibility;
        }

        @NotNull
        public final LoaderDocument copy(@Nullable String text, @Nullable String textAccessibility, @Nullable String elapsedLoadingMessage, @Nullable String elapsedLoadingMessageAccessibility) {
            return new LoaderDocument(text, textAccessibility, elapsedLoadingMessage, elapsedLoadingMessageAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoaderDocument)) {
                return false;
            }
            LoaderDocument loaderDocument = (LoaderDocument) other;
            return Intrinsics.areEqual(this.text, loaderDocument.text) && Intrinsics.areEqual(this.textAccessibility, loaderDocument.textAccessibility) && Intrinsics.areEqual(this.elapsedLoadingMessage, loaderDocument.elapsedLoadingMessage) && Intrinsics.areEqual(this.elapsedLoadingMessageAccessibility, loaderDocument.elapsedLoadingMessageAccessibility);
        }

        @Nullable
        public final String getElapsedLoadingMessage() {
            return this.elapsedLoadingMessage;
        }

        @Nullable
        public final String getElapsedLoadingMessageAccessibility() {
            return this.elapsedLoadingMessageAccessibility;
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
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.elapsedLoadingMessage;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.elapsedLoadingMessageAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LoaderDocument(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ", elapsedLoadingMessage=" + this.elapsedLoadingMessage + ", elapsedLoadingMessageAccessibility=" + this.elapsedLoadingMessageAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$OtherPlansSection;", "", "loaderAccessibility", "", "sectionTitle", "sectionTitleAccessibility", "state", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$OtherPlansSection$OtherPlanSectionState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getLoaderAccessibility", "()Ljava/lang/String;", "getSectionTitle", "getSectionTitleAccessibility", "getState", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "OtherPlanSectionState", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OtherPlansSection {

        @Nullable
        private final String loaderAccessibility;

        @Nullable
        private final String sectionTitle;

        @Nullable
        private final String sectionTitleAccessibility;

        @Nullable
        private final Map<String, OtherPlanSectionState> state;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$OtherPlansSection$OtherPlanSectionState;", "", "sectionTitleAccessibility", "", "assetId", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "link", "linkAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSectionTitleAccessibility", "()Ljava/lang/String;", "getAssetId", "getDescription", "getDescriptionAccessibility", "getLink", "getLinkAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OtherPlanSectionState {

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

            public OtherPlanSectionState(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
                this.sectionTitleAccessibility = str;
                this.assetId = str2;
                this.description = str3;
                this.descriptionAccessibility = str4;
                this.link = str5;
                this.linkAccessibility = str6;
            }

            public static /* synthetic */ OtherPlanSectionState copy$default(OtherPlanSectionState otherPlanSectionState, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = otherPlanSectionState.sectionTitleAccessibility;
                }
                if ((i & 2) != 0) {
                    str2 = otherPlanSectionState.assetId;
                }
                if ((i & 4) != 0) {
                    str3 = otherPlanSectionState.description;
                }
                if ((i & 8) != 0) {
                    str4 = otherPlanSectionState.descriptionAccessibility;
                }
                if ((i & 16) != 0) {
                    str5 = otherPlanSectionState.link;
                }
                if ((i & 32) != 0) {
                    str6 = otherPlanSectionState.linkAccessibility;
                }
                String str7 = str5;
                String str8 = str6;
                return otherPlanSectionState.copy(str, str2, str3, str4, str7, str8);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSectionTitleAccessibility() {
                return this.sectionTitleAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getDescriptionAccessibility() {
                return this.descriptionAccessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getLink() {
                return this.link;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getLinkAccessibility() {
                return this.linkAccessibility;
            }

            @NotNull
            public final OtherPlanSectionState copy(@Nullable String sectionTitleAccessibility, @Nullable String assetId, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String link, @Nullable String linkAccessibility) {
                return new OtherPlanSectionState(sectionTitleAccessibility, assetId, description, descriptionAccessibility, link, linkAccessibility);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OtherPlanSectionState)) {
                    return false;
                }
                OtherPlanSectionState otherPlanSectionState = (OtherPlanSectionState) other;
                return Intrinsics.areEqual(this.sectionTitleAccessibility, otherPlanSectionState.sectionTitleAccessibility) && Intrinsics.areEqual(this.assetId, otherPlanSectionState.assetId) && Intrinsics.areEqual(this.description, otherPlanSectionState.description) && Intrinsics.areEqual(this.descriptionAccessibility, otherPlanSectionState.descriptionAccessibility) && Intrinsics.areEqual(this.link, otherPlanSectionState.link) && Intrinsics.areEqual(this.linkAccessibility, otherPlanSectionState.linkAccessibility);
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
                String str = this.sectionTitleAccessibility;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.assetId;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.description;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.descriptionAccessibility;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.link;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.linkAccessibility;
                return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "OtherPlanSectionState(sectionTitleAccessibility=" + this.sectionTitleAccessibility + ", assetId=" + this.assetId + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", link=" + this.link + ", linkAccessibility=" + this.linkAccessibility + ")";
            }
        }

        public OtherPlansSection(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, OtherPlanSectionState> map) {
            this.loaderAccessibility = str;
            this.sectionTitle = str2;
            this.sectionTitleAccessibility = str3;
            this.state = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OtherPlansSection copy$default(OtherPlansSection otherPlansSection, String str, String str2, String str3, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = otherPlansSection.loaderAccessibility;
            }
            if ((i & 2) != 0) {
                str2 = otherPlansSection.sectionTitle;
            }
            if ((i & 4) != 0) {
                str3 = otherPlansSection.sectionTitleAccessibility;
            }
            if ((i & 8) != 0) {
                map = otherPlansSection.state;
            }
            return otherPlansSection.copy(str, str2, str3, map);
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
        public final Map<String, OtherPlanSectionState> component4() {
            return this.state;
        }

        @NotNull
        public final OtherPlansSection copy(@Nullable String loaderAccessibility, @Nullable String sectionTitle, @Nullable String sectionTitleAccessibility, @Nullable Map<String, OtherPlanSectionState> state) {
            return new OtherPlansSection(loaderAccessibility, sectionTitle, sectionTitleAccessibility, state);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OtherPlansSection)) {
                return false;
            }
            OtherPlansSection otherPlansSection = (OtherPlansSection) other;
            return Intrinsics.areEqual(this.loaderAccessibility, otherPlansSection.loaderAccessibility) && Intrinsics.areEqual(this.sectionTitle, otherPlansSection.sectionTitle) && Intrinsics.areEqual(this.sectionTitleAccessibility, otherPlansSection.sectionTitleAccessibility) && Intrinsics.areEqual(this.state, otherPlansSection.state);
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
        public final Map<String, OtherPlanSectionState> getState() {
            return this.state;
        }

        public int hashCode() {
            String str = this.loaderAccessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.sectionTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.sectionTitleAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Map<String, OtherPlanSectionState> map = this.state;
            return iHashCode3 + (map != null ? map.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OtherPlansSection(loaderAccessibility=" + this.loaderAccessibility + ", sectionTitle=" + this.sectionTitle + ", sectionTitleAccessibility=" + this.sectionTitleAccessibility + ", state=" + this.state + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$PluralTemplatesRawContent;", "", "guestTemplateSingular", "", "guestTemplatePlural", "pluralSuffixSingular", "pluralSuffixPlural", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGuestTemplateSingular", "()Ljava/lang/String;", "getGuestTemplatePlural", "getPluralSuffixSingular", "getPluralSuffixPlural", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PluralTemplatesRawContent {

        @Nullable
        private final String guestTemplatePlural;

        @Nullable
        private final String guestTemplateSingular;

        @Nullable
        private final String pluralSuffixPlural;

        @Nullable
        private final String pluralSuffixSingular;

        public PluralTemplatesRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.guestTemplateSingular = str;
            this.guestTemplatePlural = str2;
            this.pluralSuffixSingular = str3;
            this.pluralSuffixPlural = str4;
        }

        public static /* synthetic */ PluralTemplatesRawContent copy$default(PluralTemplatesRawContent pluralTemplatesRawContent, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pluralTemplatesRawContent.guestTemplateSingular;
            }
            if ((i & 2) != 0) {
                str2 = pluralTemplatesRawContent.guestTemplatePlural;
            }
            if ((i & 4) != 0) {
                str3 = pluralTemplatesRawContent.pluralSuffixSingular;
            }
            if ((i & 8) != 0) {
                str4 = pluralTemplatesRawContent.pluralSuffixPlural;
            }
            return pluralTemplatesRawContent.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGuestTemplateSingular() {
            return this.guestTemplateSingular;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGuestTemplatePlural() {
            return this.guestTemplatePlural;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPluralSuffixSingular() {
            return this.pluralSuffixSingular;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPluralSuffixPlural() {
            return this.pluralSuffixPlural;
        }

        @NotNull
        public final PluralTemplatesRawContent copy(@Nullable String guestTemplateSingular, @Nullable String guestTemplatePlural, @Nullable String pluralSuffixSingular, @Nullable String pluralSuffixPlural) {
            return new PluralTemplatesRawContent(guestTemplateSingular, guestTemplatePlural, pluralSuffixSingular, pluralSuffixPlural);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PluralTemplatesRawContent)) {
                return false;
            }
            PluralTemplatesRawContent pluralTemplatesRawContent = (PluralTemplatesRawContent) other;
            return Intrinsics.areEqual(this.guestTemplateSingular, pluralTemplatesRawContent.guestTemplateSingular) && Intrinsics.areEqual(this.guestTemplatePlural, pluralTemplatesRawContent.guestTemplatePlural) && Intrinsics.areEqual(this.pluralSuffixSingular, pluralTemplatesRawContent.pluralSuffixSingular) && Intrinsics.areEqual(this.pluralSuffixPlural, pluralTemplatesRawContent.pluralSuffixPlural);
        }

        @Nullable
        public final String getGuestTemplatePlural() {
            return this.guestTemplatePlural;
        }

        @Nullable
        public final String getGuestTemplateSingular() {
            return this.guestTemplateSingular;
        }

        @Nullable
        public final String getPluralSuffixPlural() {
            return this.pluralSuffixPlural;
        }

        @Nullable
        public final String getPluralSuffixSingular() {
            return this.pluralSuffixSingular;
        }

        public int hashCode() {
            String str = this.guestTemplateSingular;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.guestTemplatePlural;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.pluralSuffixSingular;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.pluralSuffixPlural;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PluralTemplatesRawContent(guestTemplateSingular=" + this.guestTemplateSingular + ", guestTemplatePlural=" + this.guestTemplatePlural + ", pluralSuffixSingular=" + this.pluralSuffixSingular + ", pluralSuffixPlural=" + this.pluralSuffixPlural + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J]\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent$YourPartySection;", "", "eligiblePartySectionTitle", "", "eligiblePartySectionTitleAccessibility", "emptyEligibleParty", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "guestNameAccessibility", "ineligiblePartySectionTitle", "ineligiblePartySectionTitleAccessibility", "ineligibleToPurchaseMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;)V", "getEligiblePartySectionTitle", "()Ljava/lang/String;", "getEligiblePartySectionTitleAccessibility", "getEmptyEligibleParty", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "getGuestNameAccessibility", "getIneligiblePartySectionTitle", "getIneligiblePartySectionTitleAccessibility", "getIneligibleToPurchaseMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class YourPartySection {

        @Nullable
        private final String eligiblePartySectionTitle;

        @Nullable
        private final String eligiblePartySectionTitleAccessibility;

        @Nullable
        private final OrionCmsTextWithIcon emptyEligibleParty;

        @Nullable
        private final String guestNameAccessibility;

        @Nullable
        private final String ineligiblePartySectionTitle;

        @Nullable
        private final String ineligiblePartySectionTitleAccessibility;

        @Nullable
        private final OrionCmsTextWithIcon ineligibleToPurchaseMessage;

        public YourPartySection(@Nullable String str, @Nullable String str2, @Nullable OrionCmsTextWithIcon orionCmsTextWithIcon, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable OrionCmsTextWithIcon orionCmsTextWithIcon2) {
            this.eligiblePartySectionTitle = str;
            this.eligiblePartySectionTitleAccessibility = str2;
            this.emptyEligibleParty = orionCmsTextWithIcon;
            this.guestNameAccessibility = str3;
            this.ineligiblePartySectionTitle = str4;
            this.ineligiblePartySectionTitleAccessibility = str5;
            this.ineligibleToPurchaseMessage = orionCmsTextWithIcon2;
        }

        public static /* synthetic */ YourPartySection copy$default(YourPartySection yourPartySection, String str, String str2, OrionCmsTextWithIcon orionCmsTextWithIcon, String str3, String str4, String str5, OrionCmsTextWithIcon orionCmsTextWithIcon2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = yourPartySection.eligiblePartySectionTitle;
            }
            if ((i & 2) != 0) {
                str2 = yourPartySection.eligiblePartySectionTitleAccessibility;
            }
            if ((i & 4) != 0) {
                orionCmsTextWithIcon = yourPartySection.emptyEligibleParty;
            }
            if ((i & 8) != 0) {
                str3 = yourPartySection.guestNameAccessibility;
            }
            if ((i & 16) != 0) {
                str4 = yourPartySection.ineligiblePartySectionTitle;
            }
            if ((i & 32) != 0) {
                str5 = yourPartySection.ineligiblePartySectionTitleAccessibility;
            }
            if ((i & 64) != 0) {
                orionCmsTextWithIcon2 = yourPartySection.ineligibleToPurchaseMessage;
            }
            String str6 = str5;
            OrionCmsTextWithIcon orionCmsTextWithIcon3 = orionCmsTextWithIcon2;
            String str7 = str4;
            OrionCmsTextWithIcon orionCmsTextWithIcon4 = orionCmsTextWithIcon;
            return yourPartySection.copy(str, str2, orionCmsTextWithIcon4, str3, str7, str6, orionCmsTextWithIcon3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEligiblePartySectionTitle() {
            return this.eligiblePartySectionTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEligiblePartySectionTitleAccessibility() {
            return this.eligiblePartySectionTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionCmsTextWithIcon getEmptyEligibleParty() {
            return this.emptyEligibleParty;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getGuestNameAccessibility() {
            return this.guestNameAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getIneligiblePartySectionTitle() {
            return this.ineligiblePartySectionTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getIneligiblePartySectionTitleAccessibility() {
            return this.ineligiblePartySectionTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final OrionCmsTextWithIcon getIneligibleToPurchaseMessage() {
            return this.ineligibleToPurchaseMessage;
        }

        @NotNull
        public final YourPartySection copy(@Nullable String eligiblePartySectionTitle, @Nullable String eligiblePartySectionTitleAccessibility, @Nullable OrionCmsTextWithIcon emptyEligibleParty, @Nullable String guestNameAccessibility, @Nullable String ineligiblePartySectionTitle, @Nullable String ineligiblePartySectionTitleAccessibility, @Nullable OrionCmsTextWithIcon ineligibleToPurchaseMessage) {
            return new YourPartySection(eligiblePartySectionTitle, eligiblePartySectionTitleAccessibility, emptyEligibleParty, guestNameAccessibility, ineligiblePartySectionTitle, ineligiblePartySectionTitleAccessibility, ineligibleToPurchaseMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof YourPartySection)) {
                return false;
            }
            YourPartySection yourPartySection = (YourPartySection) other;
            return Intrinsics.areEqual(this.eligiblePartySectionTitle, yourPartySection.eligiblePartySectionTitle) && Intrinsics.areEqual(this.eligiblePartySectionTitleAccessibility, yourPartySection.eligiblePartySectionTitleAccessibility) && Intrinsics.areEqual(this.emptyEligibleParty, yourPartySection.emptyEligibleParty) && Intrinsics.areEqual(this.guestNameAccessibility, yourPartySection.guestNameAccessibility) && Intrinsics.areEqual(this.ineligiblePartySectionTitle, yourPartySection.ineligiblePartySectionTitle) && Intrinsics.areEqual(this.ineligiblePartySectionTitleAccessibility, yourPartySection.ineligiblePartySectionTitleAccessibility) && Intrinsics.areEqual(this.ineligibleToPurchaseMessage, yourPartySection.ineligibleToPurchaseMessage);
        }

        @Nullable
        public final String getEligiblePartySectionTitle() {
            return this.eligiblePartySectionTitle;
        }

        @Nullable
        public final String getEligiblePartySectionTitleAccessibility() {
            return this.eligiblePartySectionTitleAccessibility;
        }

        @Nullable
        public final OrionCmsTextWithIcon getEmptyEligibleParty() {
            return this.emptyEligibleParty;
        }

        @Nullable
        public final String getGuestNameAccessibility() {
            return this.guestNameAccessibility;
        }

        @Nullable
        public final String getIneligiblePartySectionTitle() {
            return this.ineligiblePartySectionTitle;
        }

        @Nullable
        public final String getIneligiblePartySectionTitleAccessibility() {
            return this.ineligiblePartySectionTitleAccessibility;
        }

        @Nullable
        public final OrionCmsTextWithIcon getIneligibleToPurchaseMessage() {
            return this.ineligibleToPurchaseMessage;
        }

        public int hashCode() {
            String str = this.eligiblePartySectionTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.eligiblePartySectionTitleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            OrionCmsTextWithIcon orionCmsTextWithIcon = this.emptyEligibleParty;
            int iHashCode3 = (iHashCode2 + (orionCmsTextWithIcon == null ? 0 : orionCmsTextWithIcon.hashCode())) * 31;
            String str3 = this.guestNameAccessibility;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.ineligiblePartySectionTitle;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.ineligiblePartySectionTitleAccessibility;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            OrionCmsTextWithIcon orionCmsTextWithIcon2 = this.ineligibleToPurchaseMessage;
            return iHashCode6 + (orionCmsTextWithIcon2 != null ? orionCmsTextWithIcon2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "YourPartySection(eligiblePartySectionTitle=" + this.eligiblePartySectionTitle + ", eligiblePartySectionTitleAccessibility=" + this.eligiblePartySectionTitleAccessibility + ", emptyEligibleParty=" + this.emptyEligibleParty + ", guestNameAccessibility=" + this.guestNameAccessibility + ", ineligiblePartySectionTitle=" + this.ineligiblePartySectionTitle + ", ineligiblePartySectionTitleAccessibility=" + this.ineligiblePartySectionTitleAccessibility + ", ineligibleToPurchaseMessage=" + this.ineligibleToPurchaseMessage + ")";
        }
    }

    public CommonContent(@Nullable String str, @Nullable Checkbox checkbox, @Nullable CommonErrorBanners commonErrorBanners, @Nullable ExpeditedAccessCmsContent expeditedAccessCmsContent, @Nullable OrionCmsTextWithIcon orionCmsTextWithIcon, @Nullable String str2, @Nullable String str3, @Nullable OtherPlansSection otherPlansSection, @Nullable String str4, @Nullable YourPartySection yourPartySection, @Nullable LoaderDocument loaderDocument, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable PluralTemplatesRawContent pluralTemplatesRawContent, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12) {
        this.changePartyButtonCTA = str;
        this.checkbox = checkbox;
        this.errorBanners = commonErrorBanners;
        this.expeditedAccess = expeditedAccessCmsContent;
        this.failedToLoadAnythingError = orionCmsTextWithIcon;
        this.operationalDateToday = str2;
        this.operationalDateTomorrow = str3;
        this.otherPlansSection = otherPlansSection;
        this.selectedPartyTitle = str4;
        this.yourPartySection = yourPartySection;
        this.loader = loaderDocument;
        this.validDateLabel = str5;
        this.experienceTimeLabel = str6;
        this.experienceTimeLabelAccessibility = str7;
        this.usd = str8;
        this.pluralTemplates = pluralTemplatesRawContent;
        this.closeAccessibility = str9;
        this.currentUserSuffix = str10;
        this.guestPass = str11;
        this.idEnding = str12;
    }

    public static /* synthetic */ CommonContent copy$default(CommonContent commonContent, String str, Checkbox checkbox, CommonErrorBanners commonErrorBanners, ExpeditedAccessCmsContent expeditedAccessCmsContent, OrionCmsTextWithIcon orionCmsTextWithIcon, String str2, String str3, OtherPlansSection otherPlansSection, String str4, YourPartySection yourPartySection, LoaderDocument loaderDocument, String str5, String str6, String str7, String str8, PluralTemplatesRawContent pluralTemplatesRawContent, String str9, String str10, String str11, String str12, int i, Object obj) {
        String str13;
        String str14;
        String str15 = (i & 1) != 0 ? commonContent.changePartyButtonCTA : str;
        Checkbox checkbox2 = (i & 2) != 0 ? commonContent.checkbox : checkbox;
        CommonErrorBanners commonErrorBanners2 = (i & 4) != 0 ? commonContent.errorBanners : commonErrorBanners;
        ExpeditedAccessCmsContent expeditedAccessCmsContent2 = (i & 8) != 0 ? commonContent.expeditedAccess : expeditedAccessCmsContent;
        OrionCmsTextWithIcon orionCmsTextWithIcon2 = (i & 16) != 0 ? commonContent.failedToLoadAnythingError : orionCmsTextWithIcon;
        String str16 = (i & 32) != 0 ? commonContent.operationalDateToday : str2;
        String str17 = (i & 64) != 0 ? commonContent.operationalDateTomorrow : str3;
        OtherPlansSection otherPlansSection2 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? commonContent.otherPlansSection : otherPlansSection;
        String str18 = (i & 256) != 0 ? commonContent.selectedPartyTitle : str4;
        YourPartySection yourPartySection2 = (i & 512) != 0 ? commonContent.yourPartySection : yourPartySection;
        LoaderDocument loaderDocument2 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? commonContent.loader : loaderDocument;
        String str19 = (i & 2048) != 0 ? commonContent.validDateLabel : str5;
        String str20 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? commonContent.experienceTimeLabel : str6;
        String str21 = (i & 8192) != 0 ? commonContent.experienceTimeLabelAccessibility : str7;
        String str22 = str15;
        String str23 = (i & 16384) != 0 ? commonContent.usd : str8;
        PluralTemplatesRawContent pluralTemplatesRawContent2 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? commonContent.pluralTemplates : pluralTemplatesRawContent;
        String str24 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? commonContent.closeAccessibility : str9;
        String str25 = (i & 131072) != 0 ? commonContent.currentUserSuffix : str10;
        String str26 = (i & 262144) != 0 ? commonContent.guestPass : str11;
        if ((i & 524288) != 0) {
            str14 = str26;
            str13 = commonContent.idEnding;
        } else {
            str13 = str12;
            str14 = str26;
        }
        return commonContent.copy(str22, checkbox2, commonErrorBanners2, expeditedAccessCmsContent2, orionCmsTextWithIcon2, str16, str17, otherPlansSection2, str18, yourPartySection2, loaderDocument2, str19, str20, str21, str23, pluralTemplatesRawContent2, str24, str25, str14, str13);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChangePartyButtonCTA() {
        return this.changePartyButtonCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final YourPartySection getYourPartySection() {
        return this.yourPartySection;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final LoaderDocument getLoader() {
        return this.loader;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getValidDateLabel() {
        return this.validDateLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getExperienceTimeLabel() {
        return this.experienceTimeLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getExperienceTimeLabelAccessibility() {
        return this.experienceTimeLabelAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getUsd() {
        return this.usd;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final PluralTemplatesRawContent getPluralTemplates() {
        return this.pluralTemplates;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getCloseAccessibility() {
        return this.closeAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getGuestPass() {
        return this.guestPass;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Checkbox getCheckbox() {
        return this.checkbox;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getIdEnding() {
        return this.idEnding;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CommonErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ExpeditedAccessCmsContent getExpeditedAccess() {
        return this.expeditedAccess;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionCmsTextWithIcon getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOperationalDateTomorrow() {
        return this.operationalDateTomorrow;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OtherPlansSection getOtherPlansSection() {
        return this.otherPlansSection;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @NotNull
    public final CommonContent copy(@Nullable String changePartyButtonCTA, @Nullable Checkbox checkbox, @Nullable CommonErrorBanners errorBanners, @Nullable ExpeditedAccessCmsContent expeditedAccess, @Nullable OrionCmsTextWithIcon failedToLoadAnythingError, @Nullable String operationalDateToday, @Nullable String operationalDateTomorrow, @Nullable OtherPlansSection otherPlansSection, @Nullable String selectedPartyTitle, @Nullable YourPartySection yourPartySection, @Nullable LoaderDocument loader, @Nullable String validDateLabel, @Nullable String experienceTimeLabel, @Nullable String experienceTimeLabelAccessibility, @Nullable String usd, @Nullable PluralTemplatesRawContent pluralTemplates, @Nullable String closeAccessibility, @Nullable String currentUserSuffix, @Nullable String guestPass, @Nullable String idEnding) {
        return new CommonContent(changePartyButtonCTA, checkbox, errorBanners, expeditedAccess, failedToLoadAnythingError, operationalDateToday, operationalDateTomorrow, otherPlansSection, selectedPartyTitle, yourPartySection, loader, validDateLabel, experienceTimeLabel, experienceTimeLabelAccessibility, usd, pluralTemplates, closeAccessibility, currentUserSuffix, guestPass, idEnding);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonContent)) {
            return false;
        }
        CommonContent commonContent = (CommonContent) other;
        return Intrinsics.areEqual(this.changePartyButtonCTA, commonContent.changePartyButtonCTA) && Intrinsics.areEqual(this.checkbox, commonContent.checkbox) && Intrinsics.areEqual(this.errorBanners, commonContent.errorBanners) && Intrinsics.areEqual(this.expeditedAccess, commonContent.expeditedAccess) && Intrinsics.areEqual(this.failedToLoadAnythingError, commonContent.failedToLoadAnythingError) && Intrinsics.areEqual(this.operationalDateToday, commonContent.operationalDateToday) && Intrinsics.areEqual(this.operationalDateTomorrow, commonContent.operationalDateTomorrow) && Intrinsics.areEqual(this.otherPlansSection, commonContent.otherPlansSection) && Intrinsics.areEqual(this.selectedPartyTitle, commonContent.selectedPartyTitle) && Intrinsics.areEqual(this.yourPartySection, commonContent.yourPartySection) && Intrinsics.areEqual(this.loader, commonContent.loader) && Intrinsics.areEqual(this.validDateLabel, commonContent.validDateLabel) && Intrinsics.areEqual(this.experienceTimeLabel, commonContent.experienceTimeLabel) && Intrinsics.areEqual(this.experienceTimeLabelAccessibility, commonContent.experienceTimeLabelAccessibility) && Intrinsics.areEqual(this.usd, commonContent.usd) && Intrinsics.areEqual(this.pluralTemplates, commonContent.pluralTemplates) && Intrinsics.areEqual(this.closeAccessibility, commonContent.closeAccessibility) && Intrinsics.areEqual(this.currentUserSuffix, commonContent.currentUserSuffix) && Intrinsics.areEqual(this.guestPass, commonContent.guestPass) && Intrinsics.areEqual(this.idEnding, commonContent.idEnding);
    }

    @Nullable
    public final String getChangePartyButtonCTA() {
        return this.changePartyButtonCTA;
    }

    @Nullable
    public final Checkbox getCheckbox() {
        return this.checkbox;
    }

    @Nullable
    public final String getCloseAccessibility() {
        return this.closeAccessibility;
    }

    @Nullable
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    @Nullable
    public final CommonErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final ExpeditedAccessCmsContent getExpeditedAccess() {
        return this.expeditedAccess;
    }

    @Nullable
    public final String getExperienceTimeLabel() {
        return this.experienceTimeLabel;
    }

    @Nullable
    public final String getExperienceTimeLabelAccessibility() {
        return this.experienceTimeLabelAccessibility;
    }

    @Nullable
    public final OrionCmsTextWithIcon getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @Nullable
    public final String getGuestPass() {
        return this.guestPass;
    }

    @Nullable
    public final String getIdEnding() {
        return this.idEnding;
    }

    @Nullable
    public final LoaderDocument getLoader() {
        return this.loader;
    }

    @Nullable
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @Nullable
    public final String getOperationalDateTomorrow() {
        return this.operationalDateTomorrow;
    }

    @Nullable
    public final OtherPlansSection getOtherPlansSection() {
        return this.otherPlansSection;
    }

    @Nullable
    public final PluralTemplatesRawContent getPluralTemplates() {
        return this.pluralTemplates;
    }

    @Nullable
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @Nullable
    public final String getUsd() {
        return this.usd;
    }

    @Nullable
    public final String getValidDateLabel() {
        return this.validDateLabel;
    }

    @Nullable
    public final YourPartySection getYourPartySection() {
        return this.yourPartySection;
    }

    public int hashCode() {
        String str = this.changePartyButtonCTA;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Checkbox checkbox = this.checkbox;
        int iHashCode2 = (iHashCode + (checkbox == null ? 0 : checkbox.hashCode())) * 31;
        CommonErrorBanners commonErrorBanners = this.errorBanners;
        int iHashCode3 = (iHashCode2 + (commonErrorBanners == null ? 0 : commonErrorBanners.hashCode())) * 31;
        ExpeditedAccessCmsContent expeditedAccessCmsContent = this.expeditedAccess;
        int iHashCode4 = (iHashCode3 + (expeditedAccessCmsContent == null ? 0 : expeditedAccessCmsContent.hashCode())) * 31;
        OrionCmsTextWithIcon orionCmsTextWithIcon = this.failedToLoadAnythingError;
        int iHashCode5 = (iHashCode4 + (orionCmsTextWithIcon == null ? 0 : orionCmsTextWithIcon.hashCode())) * 31;
        String str2 = this.operationalDateToday;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.operationalDateTomorrow;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        OtherPlansSection otherPlansSection = this.otherPlansSection;
        int iHashCode8 = (iHashCode7 + (otherPlansSection == null ? 0 : otherPlansSection.hashCode())) * 31;
        String str4 = this.selectedPartyTitle;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        YourPartySection yourPartySection = this.yourPartySection;
        int iHashCode10 = (iHashCode9 + (yourPartySection == null ? 0 : yourPartySection.hashCode())) * 31;
        LoaderDocument loaderDocument = this.loader;
        int iHashCode11 = (iHashCode10 + (loaderDocument == null ? 0 : loaderDocument.hashCode())) * 31;
        String str5 = this.validDateLabel;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.experienceTimeLabel;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.experienceTimeLabelAccessibility;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.usd;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        PluralTemplatesRawContent pluralTemplatesRawContent = this.pluralTemplates;
        int iHashCode16 = (iHashCode15 + (pluralTemplatesRawContent == null ? 0 : pluralTemplatesRawContent.hashCode())) * 31;
        String str9 = this.closeAccessibility;
        int iHashCode17 = (iHashCode16 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.currentUserSuffix;
        int iHashCode18 = (iHashCode17 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.guestPass;
        int iHashCode19 = (iHashCode18 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.idEnding;
        return iHashCode19 + (str12 != null ? str12.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommonContent(changePartyButtonCTA=" + this.changePartyButtonCTA + ", checkbox=" + this.checkbox + ", errorBanners=" + this.errorBanners + ", expeditedAccess=" + this.expeditedAccess + ", failedToLoadAnythingError=" + this.failedToLoadAnythingError + ", operationalDateToday=" + this.operationalDateToday + ", operationalDateTomorrow=" + this.operationalDateTomorrow + ", otherPlansSection=" + this.otherPlansSection + ", selectedPartyTitle=" + this.selectedPartyTitle + ", yourPartySection=" + this.yourPartySection + ", loader=" + this.loader + ", validDateLabel=" + this.validDateLabel + ", experienceTimeLabel=" + this.experienceTimeLabel + ", experienceTimeLabelAccessibility=" + this.experienceTimeLabelAccessibility + ", usd=" + this.usd + ", pluralTemplates=" + this.pluralTemplates + ", closeAccessibility=" + this.closeAccessibility + ", currentUserSuffix=" + this.currentUserSuffix + ", guestPass=" + this.guestPass + ", idEnding=" + this.idEnding + ")";
    }
}
