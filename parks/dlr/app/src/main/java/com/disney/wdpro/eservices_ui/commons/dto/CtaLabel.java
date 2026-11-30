package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.facility.model.FacilityFacet;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/CtaLabel;", "Ljava/io/Serializable;", "pageName", "", "text", "primary", "", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "analyticsTrackAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getPageName", "()Ljava/lang/String;", "getText", "getPrimary", "()Z", "getDeepLink", "getAnalyticsTrackAction", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class CtaLabel implements Serializable {

    @NotNull
    private final String analyticsTrackAction;

    @NotNull
    private final String deepLink;

    @NotNull
    private final String pageName;
    private final boolean primary;

    @NotNull
    private final String text;

    @JvmOverloads
    public CtaLabel() {
        this(null, null, false, null, null, 31, null);
    }

    public static /* synthetic */ CtaLabel copy$default(CtaLabel ctaLabel, String str, String str2, boolean z, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = ctaLabel.getPageName();
        }
        if ((i & 2) != 0) {
            str2 = ctaLabel.getText();
        }
        if ((i & 4) != 0) {
            z = ctaLabel.getPrimary();
        }
        if ((i & 8) != 0) {
            str3 = ctaLabel.getDeepLink();
        }
        if ((i & 16) != 0) {
            str4 = ctaLabel.getAnalyticsTrackAction();
        }
        String str5 = str4;
        boolean z2 = z;
        return ctaLabel.copy(str, str2, z2, str3, str5);
    }

    @NotNull
    public final String component1() {
        return getPageName();
    }

    @NotNull
    public final String component2() {
        return getText();
    }

    public final boolean component3() {
        return getPrimary();
    }

    @NotNull
    public final String component4() {
        return getDeepLink();
    }

    @NotNull
    public final String component5() {
        return getAnalyticsTrackAction();
    }

    @NotNull
    public final CtaLabel copy(@NotNull String pageName, @NotNull String text, boolean primary, @NotNull String deepLink, @NotNull String analyticsTrackAction) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(deepLink, FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP);
        Intrinsics.checkNotNullParameter(analyticsTrackAction, "analyticsTrackAction");
        return new CtaLabel(pageName, text, primary, deepLink, analyticsTrackAction);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaLabel)) {
            return false;
        }
        CtaLabel ctaLabel = (CtaLabel) other;
        return Intrinsics.areEqual(getPageName(), ctaLabel.getPageName()) && Intrinsics.areEqual(getText(), ctaLabel.getText()) && getPrimary() == ctaLabel.getPrimary() && Intrinsics.areEqual(getDeepLink(), ctaLabel.getDeepLink()) && Intrinsics.areEqual(getAnalyticsTrackAction(), ctaLabel.getAnalyticsTrackAction());
    }

    @NotNull
    public String getAnalyticsTrackAction() {
        return this.analyticsTrackAction;
    }

    @NotNull
    public String getDeepLink() {
        return this.deepLink;
    }

    @NotNull
    public String getPageName() {
        return this.pageName;
    }

    public boolean getPrimary() {
        return this.primary;
    }

    @NotNull
    public String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((((((getPageName().hashCode() * 31) + getText().hashCode()) * 31) + Boolean.hashCode(getPrimary())) * 31) + getDeepLink().hashCode()) * 31) + getAnalyticsTrackAction().hashCode();
    }

    @NotNull
    public String toString() {
        return "CtaLabel(pageName=" + getPageName() + ", text=" + getText() + ", primary=" + getPrimary() + ", deepLink=" + getDeepLink() + ", analyticsTrackAction=" + getAnalyticsTrackAction() + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CtaLabel(@NotNull String str) {
        this(str, null, false, null, null, 30, null);
        Intrinsics.checkNotNullParameter(str, "pageName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CtaLabel(@NotNull String str, @NotNull String str2) {
        this(str, str2, false, null, null, 28, null);
        Intrinsics.checkNotNullParameter(str, "pageName");
        Intrinsics.checkNotNullParameter(str2, "text");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CtaLabel(@NotNull String str, @NotNull String str2, boolean z) {
        this(str, str2, z, null, null, 24, null);
        Intrinsics.checkNotNullParameter(str, "pageName");
        Intrinsics.checkNotNullParameter(str2, "text");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CtaLabel(@NotNull String str, @NotNull String str2, boolean z, @NotNull String str3) {
        this(str, str2, z, str3, null, 16, null);
        Intrinsics.checkNotNullParameter(str, "pageName");
        Intrinsics.checkNotNullParameter(str2, "text");
        Intrinsics.checkNotNullParameter(str3, FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP);
    }

    @JvmOverloads
    public CtaLabel(@NotNull String str, @NotNull String str2, boolean z, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "pageName");
        Intrinsics.checkNotNullParameter(str2, "text");
        Intrinsics.checkNotNullParameter(str3, FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP);
        Intrinsics.checkNotNullParameter(str4, "analyticsTrackAction");
        this.pageName = str;
        this.text = str2;
        this.primary = z;
        this.deepLink = str3;
        this.analyticsTrackAction = str4;
    }

    public /* synthetic */ CtaLabel(String str, String str2, boolean z, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4);
    }
}
