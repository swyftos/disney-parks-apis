package com.disney.wdpro.eservices_ui.resort.dto;

import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/WelcomeMoment;", "Ljava/io/Serializable;", "title", "", ResortConfigurationModel.MB_DESC_KEY, "animation", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getAnimation", "getDeepLink", "isValidRequiredData", "", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class WelcomeMoment implements Serializable {

    @Nullable
    private final String animation;

    @SerializedName("deeplink")
    @Nullable
    private final String deepLink;

    @Nullable
    private final String description;

    @Nullable
    private final String title;

    public WelcomeMoment(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.title = str;
        this.description = str2;
        this.animation = str3;
        this.deepLink = str4;
    }

    public static /* synthetic */ WelcomeMoment copy$default(WelcomeMoment welcomeMoment, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = welcomeMoment.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = welcomeMoment.getDescription();
        }
        if ((i & 4) != 0) {
            str3 = welcomeMoment.getAnimation();
        }
        if ((i & 8) != 0) {
            str4 = welcomeMoment.getDeepLink();
        }
        return welcomeMoment.copy(str, str2, str3, str4);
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
        return getAnimation();
    }

    @Nullable
    public final String component4() {
        return getDeepLink();
    }

    @NotNull
    public final WelcomeMoment copy(@Nullable String title, @Nullable String description, @Nullable String animation, @Nullable String deepLink) {
        return new WelcomeMoment(title, description, animation, deepLink);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WelcomeMoment)) {
            return false;
        }
        WelcomeMoment welcomeMoment = (WelcomeMoment) other;
        return Intrinsics.areEqual(getTitle(), welcomeMoment.getTitle()) && Intrinsics.areEqual(getDescription(), welcomeMoment.getDescription()) && Intrinsics.areEqual(getAnimation(), welcomeMoment.getAnimation()) && Intrinsics.areEqual(getDeepLink(), welcomeMoment.getDeepLink());
    }

    @Nullable
    public String getAnimation() {
        return this.animation;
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
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return ((((((getTitle() == null ? 0 : getTitle().hashCode()) * 31) + (getDescription() == null ? 0 : getDescription().hashCode())) * 31) + (getAnimation() == null ? 0 : getAnimation().hashCode())) * 31) + (getDeepLink() != null ? getDeepLink().hashCode() : 0);
    }

    public boolean isValidRequiredData() {
        return (getTitle() == null || getDescription() == null || getAnimation() == null) ? false : true;
    }

    @NotNull
    public String toString() {
        return "WelcomeMoment(title=" + getTitle() + ", description=" + getDescription() + ", animation=" + getAnimation() + ", deepLink=" + getDeepLink() + ")";
    }
}
