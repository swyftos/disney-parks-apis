package com.disney.wdpro.eservices_ui.resort.dto;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/Branding;", "Ljava/io/Serializable;", "title", "", ResortConfigurationModel.MB_DESC_KEY, "imageURL", "cta", "videoURL", "analyticsAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getImageURL", "getCta", "getVideoURL", "getAnalyticsAction", "isValidRequiredData", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Branding implements Serializable {

    @SerializedName("analyticsTrackAction")
    @Nullable
    private final String analyticsAction;

    @Nullable
    private final String cta;

    @Nullable
    private final String description;

    @Nullable
    private final String imageURL;

    @Nullable
    private final String title;

    @Nullable
    private final String videoURL;

    public Branding(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.title = str;
        this.description = str2;
        this.imageURL = str3;
        this.cta = str4;
        this.videoURL = str5;
        this.analyticsAction = str6;
    }

    public static /* synthetic */ Branding copy$default(Branding branding, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = branding.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = branding.getDescription();
        }
        if ((i & 4) != 0) {
            str3 = branding.getImageURL();
        }
        if ((i & 8) != 0) {
            str4 = branding.getCta();
        }
        if ((i & 16) != 0) {
            str5 = branding.getVideoURL();
        }
        if ((i & 32) != 0) {
            str6 = branding.getAnalyticsAction();
        }
        String str7 = str5;
        String str8 = str6;
        return branding.copy(str, str2, str3, str4, str7, str8);
    }

    @Nullable
    public final String component1() {
        return getTitle();
    }

    @Nullable
    public final String component2() {
        return getDescription();
    }

    @Nullable
    public final String component3() {
        return getImageURL();
    }

    @Nullable
    public final String component4() {
        return getCta();
    }

    @Nullable
    public final String component5() {
        return getVideoURL();
    }

    @Nullable
    public final String component6() {
        return getAnalyticsAction();
    }

    @NotNull
    public final Branding copy(@Nullable String title, @Nullable String description, @Nullable String imageURL, @Nullable String cta, @Nullable String videoURL, @Nullable String analyticsAction) {
        return new Branding(title, description, imageURL, cta, videoURL, analyticsAction);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Branding)) {
            return false;
        }
        Branding branding = (Branding) other;
        return Intrinsics.areEqual(getTitle(), branding.getTitle()) && Intrinsics.areEqual(getDescription(), branding.getDescription()) && Intrinsics.areEqual(getImageURL(), branding.getImageURL()) && Intrinsics.areEqual(getCta(), branding.getCta()) && Intrinsics.areEqual(getVideoURL(), branding.getVideoURL()) && Intrinsics.areEqual(getAnalyticsAction(), branding.getAnalyticsAction());
    }

    @Nullable
    public String getAnalyticsAction() {
        return this.analyticsAction;
    }

    @Nullable
    public String getCta() {
        return this.cta;
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public String getImageURL() {
        return this.imageURL;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    @Nullable
    public String getVideoURL() {
        return this.videoURL;
    }

    public int hashCode() {
        return ((((((((((getTitle() == null ? 0 : getTitle().hashCode()) * 31) + (getDescription() == null ? 0 : getDescription().hashCode())) * 31) + (getImageURL() == null ? 0 : getImageURL().hashCode())) * 31) + (getCta() == null ? 0 : getCta().hashCode())) * 31) + (getVideoURL() == null ? 0 : getVideoURL().hashCode())) * 31) + (getAnalyticsAction() != null ? getAnalyticsAction().hashCode() : 0);
    }

    public boolean isValidRequiredData() {
        return (getTitle() == null || getDescription() == null || getImageURL() == null || getCta() == null || getVideoURL() == null || getAnalyticsAction() == null) ? false : true;
    }

    @NotNull
    public String toString() {
        return "Branding(title=" + getTitle() + ", description=" + getDescription() + ", imageURL=" + getImageURL() + ", cta=" + getCta() + ", videoURL=" + getVideoURL() + ", analyticsAction=" + getAnalyticsAction() + ")";
    }
}
