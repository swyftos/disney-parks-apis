package com.disney.wdpro.ma.orion.cms.dynamicdata.select_time;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionIneligibleMessageHandler;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionPartyIneligibleReason;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionYourPartySection;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\fHÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003J\u0015\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010HÆ\u0003Jy\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00066"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionIneligibleMessageHandler;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "searchByHourTitle", "reserveATimeTitle", "otherPlansSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "yourPartySection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "continueButton", "failedToLoadAnythingError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "noTimesAvailableError", "timeOptionsLimitedError", "ineligibleReasons", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionPartyIneligibleReason;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Ljava/util/Map;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSearchByHourTitle", "getReserveATimeTitle", "getOtherPlansSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "getYourPartySection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "getContinueButton", "getFailedToLoadAnythingError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getNoTimesAvailableError", "getTimeOptionsLimitedError", "getIneligibleReasons", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionSelectTimeScreenContent implements OrionIneligibleMessageHandler {

    @NotNull
    private final TextWithAccessibility continueButton;

    @NotNull
    private final OrionTextWithIcon failedToLoadAnythingError;

    @NotNull
    private final Map<String, OrionPartyIneligibleReason> ineligibleReasons;

    @NotNull
    private final OrionTextWithIcon noTimesAvailableError;

    @NotNull
    private final OrionCommonContent.OrionOtherPlansSection otherPlansSection;

    @NotNull
    private final TextWithAccessibility reserveATimeTitle;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final TextWithAccessibility searchByHourTitle;

    @NotNull
    private final OrionTextWithIcon timeOptionsLimitedError;

    @NotNull
    private final OrionYourPartySection yourPartySection;

    public OrionSelectTimeScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull OrionCommonContent.OrionOtherPlansSection orionOtherPlansSection, @NotNull OrionYourPartySection orionYourPartySection, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull OrionTextWithIcon orionTextWithIcon, @NotNull OrionTextWithIcon orionTextWithIcon2, @NotNull OrionTextWithIcon orionTextWithIcon3, @NotNull Map<String, OrionPartyIneligibleReason> map) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "searchByHourTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "reserveATimeTitle");
        Intrinsics.checkNotNullParameter(orionOtherPlansSection, "otherPlansSection");
        Intrinsics.checkNotNullParameter(orionYourPartySection, "yourPartySection");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "continueButton");
        Intrinsics.checkNotNullParameter(orionTextWithIcon, "failedToLoadAnythingError");
        Intrinsics.checkNotNullParameter(orionTextWithIcon2, "noTimesAvailableError");
        Intrinsics.checkNotNullParameter(orionTextWithIcon3, "timeOptionsLimitedError");
        Intrinsics.checkNotNullParameter(map, "ineligibleReasons");
        this.screenTitle = textWithAccessibility;
        this.searchByHourTitle = textWithAccessibility2;
        this.reserveATimeTitle = textWithAccessibility3;
        this.otherPlansSection = orionOtherPlansSection;
        this.yourPartySection = orionYourPartySection;
        this.continueButton = textWithAccessibility4;
        this.failedToLoadAnythingError = orionTextWithIcon;
        this.noTimesAvailableError = orionTextWithIcon2;
        this.timeOptionsLimitedError = orionTextWithIcon3;
        this.ineligibleReasons = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionSelectTimeScreenContent copy$default(OrionSelectTimeScreenContent orionSelectTimeScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, OrionCommonContent.OrionOtherPlansSection orionOtherPlansSection, OrionYourPartySection orionYourPartySection, TextWithAccessibility textWithAccessibility4, OrionTextWithIcon orionTextWithIcon, OrionTextWithIcon orionTextWithIcon2, OrionTextWithIcon orionTextWithIcon3, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionSelectTimeScreenContent.screenTitle;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionSelectTimeScreenContent.searchByHourTitle;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = orionSelectTimeScreenContent.reserveATimeTitle;
        }
        if ((i & 8) != 0) {
            orionOtherPlansSection = orionSelectTimeScreenContent.otherPlansSection;
        }
        if ((i & 16) != 0) {
            orionYourPartySection = orionSelectTimeScreenContent.yourPartySection;
        }
        if ((i & 32) != 0) {
            textWithAccessibility4 = orionSelectTimeScreenContent.continueButton;
        }
        if ((i & 64) != 0) {
            orionTextWithIcon = orionSelectTimeScreenContent.failedToLoadAnythingError;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            orionTextWithIcon2 = orionSelectTimeScreenContent.noTimesAvailableError;
        }
        if ((i & 256) != 0) {
            orionTextWithIcon3 = orionSelectTimeScreenContent.timeOptionsLimitedError;
        }
        if ((i & 512) != 0) {
            map = orionSelectTimeScreenContent.ineligibleReasons;
        }
        OrionTextWithIcon orionTextWithIcon4 = orionTextWithIcon3;
        Map map2 = map;
        OrionTextWithIcon orionTextWithIcon5 = orionTextWithIcon;
        OrionTextWithIcon orionTextWithIcon6 = orionTextWithIcon2;
        OrionYourPartySection orionYourPartySection2 = orionYourPartySection;
        TextWithAccessibility textWithAccessibility5 = textWithAccessibility4;
        return orionSelectTimeScreenContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, orionOtherPlansSection, orionYourPartySection2, textWithAccessibility5, orionTextWithIcon5, orionTextWithIcon6, orionTextWithIcon4, map2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final Map<String, OrionPartyIneligibleReason> component10() {
        return this.ineligibleReasons;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getSearchByHourTitle() {
        return this.searchByHourTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getReserveATimeTitle() {
        return this.reserveATimeTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionCommonContent.OrionOtherPlansSection getOtherPlansSection() {
        return this.otherPlansSection;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionYourPartySection getYourPartySection() {
        return this.yourPartySection;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getContinueButton() {
        return this.continueButton;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionTextWithIcon getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionTextWithIcon getNoTimesAvailableError() {
        return this.noTimesAvailableError;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OrionTextWithIcon getTimeOptionsLimitedError() {
        return this.timeOptionsLimitedError;
    }

    @NotNull
    public final OrionSelectTimeScreenContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility searchByHourTitle, @NotNull TextWithAccessibility reserveATimeTitle, @NotNull OrionCommonContent.OrionOtherPlansSection otherPlansSection, @NotNull OrionYourPartySection yourPartySection, @NotNull TextWithAccessibility continueButton, @NotNull OrionTextWithIcon failedToLoadAnythingError, @NotNull OrionTextWithIcon noTimesAvailableError, @NotNull OrionTextWithIcon timeOptionsLimitedError, @NotNull Map<String, OrionPartyIneligibleReason> ineligibleReasons) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(searchByHourTitle, "searchByHourTitle");
        Intrinsics.checkNotNullParameter(reserveATimeTitle, "reserveATimeTitle");
        Intrinsics.checkNotNullParameter(otherPlansSection, "otherPlansSection");
        Intrinsics.checkNotNullParameter(yourPartySection, "yourPartySection");
        Intrinsics.checkNotNullParameter(continueButton, "continueButton");
        Intrinsics.checkNotNullParameter(failedToLoadAnythingError, "failedToLoadAnythingError");
        Intrinsics.checkNotNullParameter(noTimesAvailableError, "noTimesAvailableError");
        Intrinsics.checkNotNullParameter(timeOptionsLimitedError, "timeOptionsLimitedError");
        Intrinsics.checkNotNullParameter(ineligibleReasons, "ineligibleReasons");
        return new OrionSelectTimeScreenContent(screenTitle, searchByHourTitle, reserveATimeTitle, otherPlansSection, yourPartySection, continueButton, failedToLoadAnythingError, noTimesAvailableError, timeOptionsLimitedError, ineligibleReasons);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectTimeScreenContent)) {
            return false;
        }
        OrionSelectTimeScreenContent orionSelectTimeScreenContent = (OrionSelectTimeScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionSelectTimeScreenContent.screenTitle) && Intrinsics.areEqual(this.searchByHourTitle, orionSelectTimeScreenContent.searchByHourTitle) && Intrinsics.areEqual(this.reserveATimeTitle, orionSelectTimeScreenContent.reserveATimeTitle) && Intrinsics.areEqual(this.otherPlansSection, orionSelectTimeScreenContent.otherPlansSection) && Intrinsics.areEqual(this.yourPartySection, orionSelectTimeScreenContent.yourPartySection) && Intrinsics.areEqual(this.continueButton, orionSelectTimeScreenContent.continueButton) && Intrinsics.areEqual(this.failedToLoadAnythingError, orionSelectTimeScreenContent.failedToLoadAnythingError) && Intrinsics.areEqual(this.noTimesAvailableError, orionSelectTimeScreenContent.noTimesAvailableError) && Intrinsics.areEqual(this.timeOptionsLimitedError, orionSelectTimeScreenContent.timeOptionsLimitedError) && Intrinsics.areEqual(this.ineligibleReasons, orionSelectTimeScreenContent.ineligibleReasons);
    }

    @NotNull
    public final TextWithAccessibility getContinueButton() {
        return this.continueButton;
    }

    @NotNull
    public final OrionTextWithIcon getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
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
    public final OrionTextWithIcon getNoTimesAvailableError() {
        return this.noTimesAvailableError;
    }

    @NotNull
    public final OrionCommonContent.OrionOtherPlansSection getOtherPlansSection() {
        return this.otherPlansSection;
    }

    @NotNull
    public final TextWithAccessibility getReserveATimeTitle() {
        return this.reserveATimeTitle;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final TextWithAccessibility getSearchByHourTitle() {
        return this.searchByHourTitle;
    }

    @NotNull
    public final OrionTextWithIcon getTimeOptionsLimitedError() {
        return this.timeOptionsLimitedError;
    }

    @NotNull
    public final OrionYourPartySection getYourPartySection() {
        return this.yourPartySection;
    }

    public int hashCode() {
        return (((((((((((((((((this.screenTitle.hashCode() * 31) + this.searchByHourTitle.hashCode()) * 31) + this.reserveATimeTitle.hashCode()) * 31) + this.otherPlansSection.hashCode()) * 31) + this.yourPartySection.hashCode()) * 31) + this.continueButton.hashCode()) * 31) + this.failedToLoadAnythingError.hashCode()) * 31) + this.noTimesAvailableError.hashCode()) * 31) + this.timeOptionsLimitedError.hashCode()) * 31) + this.ineligibleReasons.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionSelectTimeScreenContent(screenTitle=" + this.screenTitle + ", searchByHourTitle=" + this.searchByHourTitle + ", reserveATimeTitle=" + this.reserveATimeTitle + ", otherPlansSection=" + this.otherPlansSection + ", yourPartySection=" + this.yourPartySection + ", continueButton=" + this.continueButton + ", failedToLoadAnythingError=" + this.failedToLoadAnythingError + ", noTimesAvailableError=" + this.noTimesAvailableError + ", timeOptionsLimitedError=" + this.timeOptionsLimitedError + ", ineligibleReasons=" + this.ineligibleReasons + ")";
    }
}
