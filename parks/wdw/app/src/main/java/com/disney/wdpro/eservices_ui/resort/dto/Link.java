package com.disney.wdpro.eservices_ui.resort.dto;

import com.disney.wdpro.facility.model.FacilityFacet;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0013\u001a\u00020\u0007H\u0016J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/Link;", "Ljava/io/Serializable;", "iconCode", "", "title", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "enable", "", "analyticsAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getIconCode", "()Ljava/lang/String;", "getTitle", "getDeepLink", "getEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAnalyticsAction", "isValidRequiredData", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/resort/dto/Link;", "equals", "other", "", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Link implements Serializable {

    @SerializedName("analytics")
    @Nullable
    private final String analyticsAction;

    @SerializedName("deeplink")
    @Nullable
    private final String deepLink;

    @Nullable
    private final Boolean enable;

    @Nullable
    private final String iconCode;

    @Nullable
    private final String title;

    public Link(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable String str4) {
        this.iconCode = str;
        this.title = str2;
        this.deepLink = str3;
        this.enable = bool;
        this.analyticsAction = str4;
    }

    public static /* synthetic */ Link copy$default(Link link, String str, String str2, String str3, Boolean bool, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = link.getIconCode();
        }
        if ((i & 2) != 0) {
            str2 = link.getTitle();
        }
        if ((i & 4) != 0) {
            str3 = link.getDeepLink();
        }
        if ((i & 8) != 0) {
            bool = link.getEnable();
        }
        if ((i & 16) != 0) {
            str4 = link.getAnalyticsAction();
        }
        String str5 = str4;
        String str6 = str3;
        return link.copy(str, str2, str6, bool, str5);
    }

    @Nullable
    public final String component1() {
        return getIconCode();
    }

    @Nullable
    public final String component2() {
        return getTitle();
    }

    @Nullable
    public final String component3() {
        return getDeepLink();
    }

    @Nullable
    public final Boolean component4() {
        return getEnable();
    }

    @Nullable
    public final String component5() {
        return getAnalyticsAction();
    }

    @NotNull
    public final Link copy(@Nullable String iconCode, @Nullable String title, @Nullable String deepLink, @Nullable Boolean enable, @Nullable String analyticsAction) {
        return new Link(iconCode, title, deepLink, enable, analyticsAction);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Link)) {
            return false;
        }
        Link link = (Link) other;
        return Intrinsics.areEqual(getIconCode(), link.getIconCode()) && Intrinsics.areEqual(getTitle(), link.getTitle()) && Intrinsics.areEqual(getDeepLink(), link.getDeepLink()) && Intrinsics.areEqual(getEnable(), link.getEnable()) && Intrinsics.areEqual(getAnalyticsAction(), link.getAnalyticsAction());
    }

    @Nullable
    public String getAnalyticsAction() {
        return this.analyticsAction;
    }

    @Nullable
    public String getDeepLink() {
        return this.deepLink;
    }

    @Nullable
    public Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public String getIconCode() {
        return this.iconCode;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return ((((((((getIconCode() == null ? 0 : getIconCode().hashCode()) * 31) + (getTitle() == null ? 0 : getTitle().hashCode())) * 31) + (getDeepLink() == null ? 0 : getDeepLink().hashCode())) * 31) + (getEnable() == null ? 0 : getEnable().hashCode())) * 31) + (getAnalyticsAction() != null ? getAnalyticsAction().hashCode() : 0);
    }

    public boolean isValidRequiredData() {
        return (getIconCode() == null || getTitle() == null || getDeepLink() == null || getEnable() == null || getAnalyticsAction() == null) ? false : true;
    }

    @NotNull
    public String toString() {
        return "Link(iconCode=" + getIconCode() + ", title=" + getTitle() + ", deepLink=" + getDeepLink() + ", enable=" + getEnable() + ", analyticsAction=" + getAnalyticsAction() + ")";
    }
}
