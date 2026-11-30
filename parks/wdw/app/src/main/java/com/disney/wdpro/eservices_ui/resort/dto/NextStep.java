package com.disney.wdpro.eservices_ui.resort.dto;

import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/NextStep;", "Ljava/io/Serializable;", "title", "", "icon", ResortConfigurationModel.MB_DESC_KEY, "buttonText", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "analyticsAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getIcon", "getDescription", "getButtonText", "getDeepLink", "getAnalyticsAction", "isValidRequiredData", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class NextStep implements Serializable {

    @SerializedName("analyticsTrackAction")
    @Nullable
    private final String analyticsAction;

    @Nullable
    private final String buttonText;

    @SerializedName("deeplink")
    @Nullable
    private final String deepLink;

    @Nullable
    private final String description;

    @Nullable
    private final String icon;

    @Nullable
    private final String title;

    public NextStep(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.title = str;
        this.icon = str2;
        this.description = str3;
        this.buttonText = str4;
        this.deepLink = str5;
        this.analyticsAction = str6;
    }

    public static /* synthetic */ NextStep copy$default(NextStep nextStep, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = nextStep.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = nextStep.getIcon();
        }
        if ((i & 4) != 0) {
            str3 = nextStep.getDescription();
        }
        if ((i & 8) != 0) {
            str4 = nextStep.getButtonText();
        }
        if ((i & 16) != 0) {
            str5 = nextStep.getDeepLink();
        }
        if ((i & 32) != 0) {
            str6 = nextStep.getAnalyticsAction();
        }
        String str7 = str5;
        String str8 = str6;
        return nextStep.copy(str, str2, str3, str4, str7, str8);
    }

    @Nullable
    public final String component1() {
        return getTitle();
    }

    @Nullable
    public final String component2() {
        return getIcon();
    }

    @Nullable
    public final String component3() {
        return getDescription();
    }

    @Nullable
    public final String component4() {
        return getButtonText();
    }

    @Nullable
    public final String component5() {
        return getDeepLink();
    }

    @Nullable
    public final String component6() {
        return getAnalyticsAction();
    }

    @NotNull
    public final NextStep copy(@Nullable String title, @Nullable String icon, @Nullable String description, @Nullable String buttonText, @Nullable String deepLink, @Nullable String analyticsAction) {
        return new NextStep(title, icon, description, buttonText, deepLink, analyticsAction);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NextStep)) {
            return false;
        }
        NextStep nextStep = (NextStep) other;
        return Intrinsics.areEqual(getTitle(), nextStep.getTitle()) && Intrinsics.areEqual(getIcon(), nextStep.getIcon()) && Intrinsics.areEqual(getDescription(), nextStep.getDescription()) && Intrinsics.areEqual(getButtonText(), nextStep.getButtonText()) && Intrinsics.areEqual(getDeepLink(), nextStep.getDeepLink()) && Intrinsics.areEqual(getAnalyticsAction(), nextStep.getAnalyticsAction());
    }

    @Nullable
    public String getAnalyticsAction() {
        return this.analyticsAction;
    }

    @Nullable
    public String getButtonText() {
        return this.buttonText;
    }

    @Nullable
    public String getDeepLink() {
        return this.deepLink;
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public String getIcon() {
        return this.icon;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return ((((((((((getTitle() == null ? 0 : getTitle().hashCode()) * 31) + (getIcon() == null ? 0 : getIcon().hashCode())) * 31) + (getDescription() == null ? 0 : getDescription().hashCode())) * 31) + (getButtonText() == null ? 0 : getButtonText().hashCode())) * 31) + (getDeepLink() == null ? 0 : getDeepLink().hashCode())) * 31) + (getAnalyticsAction() != null ? getAnalyticsAction().hashCode() : 0);
    }

    public boolean isValidRequiredData() {
        return (getTitle() == null || getDescription() == null) ? false : true;
    }

    @NotNull
    public String toString() {
        return "NextStep(title=" + getTitle() + ", icon=" + getIcon() + ", description=" + getDescription() + ", buttonText=" + getButtonText() + ", deepLink=" + getDeepLink() + ", analyticsAction=" + getAnalyticsAction() + ")";
    }

    public /* synthetic */ NextStep(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, str3, (i & 8) != 0 ? null : str4, str5, str6);
    }
}
