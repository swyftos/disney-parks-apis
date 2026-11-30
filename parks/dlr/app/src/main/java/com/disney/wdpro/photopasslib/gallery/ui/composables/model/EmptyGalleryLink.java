package com.disney.wdpro.photopasslib.gallery.ui.composables.model;

import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopasslib.ui.NavigationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/EmptyGalleryLink;", "", "linkText", "", "navigationType", "Lcom/disney/wdpro/photopasslib/ui/NavigationType;", "navigateTo", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/photopasslib/ui/NavigationType;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "getLinkText", "()Ljava/lang/String;", "getNavigationType", "()Lcom/disney/wdpro/photopasslib/ui/NavigationType;", "getNavigateTo", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EmptyGalleryLink {
    public static final int $stable = 8;

    @Nullable
    private final CBAnalytics analytics;

    @NotNull
    private final String linkText;

    @NotNull
    private final String navigateTo;

    @NotNull
    private final NavigationType navigationType;

    public EmptyGalleryLink(@NotNull String str, @NotNull NavigationType navigationType, @NotNull String str2, @Nullable CBAnalytics cBAnalytics) {
        Intrinsics.checkNotNullParameter(str, "linkText");
        Intrinsics.checkNotNullParameter(navigationType, "navigationType");
        Intrinsics.checkNotNullParameter(str2, "navigateTo");
        this.linkText = str;
        this.navigationType = navigationType;
        this.navigateTo = str2;
        this.analytics = cBAnalytics;
    }

    public static /* synthetic */ EmptyGalleryLink copy$default(EmptyGalleryLink emptyGalleryLink, String str, NavigationType navigationType, String str2, CBAnalytics cBAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            str = emptyGalleryLink.linkText;
        }
        if ((i & 2) != 0) {
            navigationType = emptyGalleryLink.navigationType;
        }
        if ((i & 4) != 0) {
            str2 = emptyGalleryLink.navigateTo;
        }
        if ((i & 8) != 0) {
            cBAnalytics = emptyGalleryLink.analytics;
        }
        return emptyGalleryLink.copy(str, navigationType, str2, cBAnalytics);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NavigationType getNavigationType() {
        return this.navigationType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNavigateTo() {
        return this.navigateTo;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final EmptyGalleryLink copy(@NotNull String linkText, @NotNull NavigationType navigationType, @NotNull String navigateTo, @Nullable CBAnalytics analytics) {
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(navigationType, "navigationType");
        Intrinsics.checkNotNullParameter(navigateTo, "navigateTo");
        return new EmptyGalleryLink(linkText, navigationType, navigateTo, analytics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmptyGalleryLink)) {
            return false;
        }
        EmptyGalleryLink emptyGalleryLink = (EmptyGalleryLink) other;
        return Intrinsics.areEqual(this.linkText, emptyGalleryLink.linkText) && this.navigationType == emptyGalleryLink.navigationType && Intrinsics.areEqual(this.navigateTo, emptyGalleryLink.navigateTo) && Intrinsics.areEqual(this.analytics, emptyGalleryLink.analytics);
    }

    @Nullable
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getLinkText() {
        return this.linkText;
    }

    @NotNull
    public final String getNavigateTo() {
        return this.navigateTo;
    }

    @NotNull
    public final NavigationType getNavigationType() {
        return this.navigationType;
    }

    public int hashCode() {
        int iHashCode = ((((this.linkText.hashCode() * 31) + this.navigationType.hashCode()) * 31) + this.navigateTo.hashCode()) * 31;
        CBAnalytics cBAnalytics = this.analytics;
        return iHashCode + (cBAnalytics == null ? 0 : cBAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "EmptyGalleryLink(linkText=" + this.linkText + ", navigationType=" + this.navigationType + ", navigateTo=" + this.navigateTo + ", analytics=" + this.analytics + ")";
    }
}
