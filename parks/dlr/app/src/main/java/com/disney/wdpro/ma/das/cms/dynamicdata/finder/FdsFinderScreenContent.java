package com.disney.wdpro.ma.das.cms.dynamicdata.finder;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderScreenContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "icon", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "titleBold", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "subtitle", "subtitleBold", "error", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderErrorScreenContent;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderErrorScreenContent;)V", "getIcon", "()Ljava/lang/String;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTitleBold", "()Z", "getSubtitle", "getSubtitleBold", "getError", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderErrorScreenContent;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FdsFinderScreenContent {

    @NotNull
    public static final String RETURN_TIME_TEMPLATE = "{returnTime}";

    @NotNull
    private final FdsFinderErrorScreenContent error;

    @NotNull
    private final String icon;

    @NotNull
    private final TextWithAccessibility subtitle;
    private final boolean subtitleBold;

    @NotNull
    private final TextWithAccessibility title;
    private final boolean titleBold;

    public FdsFinderScreenContent(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, boolean z, @NotNull TextWithAccessibility textWithAccessibility2, boolean z2, @NotNull FdsFinderErrorScreenContent fdsFinderErrorScreenContent) {
        Intrinsics.checkNotNullParameter(str, "icon");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "subtitle");
        Intrinsics.checkNotNullParameter(fdsFinderErrorScreenContent, "error");
        this.icon = str;
        this.title = textWithAccessibility;
        this.titleBold = z;
        this.subtitle = textWithAccessibility2;
        this.subtitleBold = z2;
        this.error = fdsFinderErrorScreenContent;
    }

    public static /* synthetic */ FdsFinderScreenContent copy$default(FdsFinderScreenContent fdsFinderScreenContent, String str, TextWithAccessibility textWithAccessibility, boolean z, TextWithAccessibility textWithAccessibility2, boolean z2, FdsFinderErrorScreenContent fdsFinderErrorScreenContent, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fdsFinderScreenContent.icon;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = fdsFinderScreenContent.title;
        }
        if ((i & 4) != 0) {
            z = fdsFinderScreenContent.titleBold;
        }
        if ((i & 8) != 0) {
            textWithAccessibility2 = fdsFinderScreenContent.subtitle;
        }
        if ((i & 16) != 0) {
            z2 = fdsFinderScreenContent.subtitleBold;
        }
        if ((i & 32) != 0) {
            fdsFinderErrorScreenContent = fdsFinderScreenContent.error;
        }
        boolean z3 = z2;
        FdsFinderErrorScreenContent fdsFinderErrorScreenContent2 = fdsFinderErrorScreenContent;
        return fdsFinderScreenContent.copy(str, textWithAccessibility, z, textWithAccessibility2, z3, fdsFinderErrorScreenContent2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getTitleBold() {
        return this.titleBold;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSubtitleBold() {
        return this.subtitleBold;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FdsFinderErrorScreenContent getError() {
        return this.error;
    }

    @NotNull
    public final FdsFinderScreenContent copy(@NotNull String icon, @NotNull TextWithAccessibility title, boolean titleBold, @NotNull TextWithAccessibility subtitle, boolean subtitleBold, @NotNull FdsFinderErrorScreenContent error) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(error, "error");
        return new FdsFinderScreenContent(icon, title, titleBold, subtitle, subtitleBold, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FdsFinderScreenContent)) {
            return false;
        }
        FdsFinderScreenContent fdsFinderScreenContent = (FdsFinderScreenContent) other;
        return Intrinsics.areEqual(this.icon, fdsFinderScreenContent.icon) && Intrinsics.areEqual(this.title, fdsFinderScreenContent.title) && this.titleBold == fdsFinderScreenContent.titleBold && Intrinsics.areEqual(this.subtitle, fdsFinderScreenContent.subtitle) && this.subtitleBold == fdsFinderScreenContent.subtitleBold && Intrinsics.areEqual(this.error, fdsFinderScreenContent.error);
    }

    @NotNull
    public final FdsFinderErrorScreenContent getError() {
        return this.error;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final TextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    public final boolean getSubtitleBold() {
        return this.subtitleBold;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public final boolean getTitleBold() {
        return this.titleBold;
    }

    public int hashCode() {
        return (((((((((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.titleBold)) * 31) + this.subtitle.hashCode()) * 31) + Boolean.hashCode(this.subtitleBold)) * 31) + this.error.hashCode();
    }

    @NotNull
    public String toString() {
        return "FdsFinderScreenContent(icon=" + this.icon + ", title=" + this.title + ", titleBold=" + this.titleBold + ", subtitle=" + this.subtitle + ", subtitleBold=" + this.subtitleBold + ", error=" + this.error + ")";
    }
}
