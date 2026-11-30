package com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionSpecificContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loader", "title", "message", "continueCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoader", "getTitle", "getMessage", "getContinueCta", "component1", "component2", "component3", "component4", "component5", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasPrimarySelectionSpecificContent {

    @NotNull
    private final TextWithAccessibility continueCta;

    @NotNull
    private final TextWithAccessibility loader;

    @NotNull
    private final TextWithAccessibility message;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final TextWithAccessibility title;

    public DasPrimarySelectionSpecificContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "loader");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "message");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "continueCta");
        this.screenTitle = textWithAccessibility;
        this.loader = textWithAccessibility2;
        this.title = textWithAccessibility3;
        this.message = textWithAccessibility4;
        this.continueCta = textWithAccessibility5;
    }

    public static /* synthetic */ DasPrimarySelectionSpecificContent copy$default(DasPrimarySelectionSpecificContent dasPrimarySelectionSpecificContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = dasPrimarySelectionSpecificContent.screenTitle;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = dasPrimarySelectionSpecificContent.loader;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = dasPrimarySelectionSpecificContent.title;
        }
        if ((i & 8) != 0) {
            textWithAccessibility4 = dasPrimarySelectionSpecificContent.message;
        }
        if ((i & 16) != 0) {
            textWithAccessibility5 = dasPrimarySelectionSpecificContent.continueCta;
        }
        TextWithAccessibility textWithAccessibility6 = textWithAccessibility5;
        TextWithAccessibility textWithAccessibility7 = textWithAccessibility3;
        return dasPrimarySelectionSpecificContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility7, textWithAccessibility4, textWithAccessibility6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getLoader() {
        return this.loader;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    public final DasPrimarySelectionSpecificContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility loader, @NotNull TextWithAccessibility title, @NotNull TextWithAccessibility message, @NotNull TextWithAccessibility continueCta) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(continueCta, "continueCta");
        return new DasPrimarySelectionSpecificContent(screenTitle, loader, title, message, continueCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasPrimarySelectionSpecificContent)) {
            return false;
        }
        DasPrimarySelectionSpecificContent dasPrimarySelectionSpecificContent = (DasPrimarySelectionSpecificContent) other;
        return Intrinsics.areEqual(this.screenTitle, dasPrimarySelectionSpecificContent.screenTitle) && Intrinsics.areEqual(this.loader, dasPrimarySelectionSpecificContent.loader) && Intrinsics.areEqual(this.title, dasPrimarySelectionSpecificContent.title) && Intrinsics.areEqual(this.message, dasPrimarySelectionSpecificContent.message) && Intrinsics.areEqual(this.continueCta, dasPrimarySelectionSpecificContent.continueCta);
    }

    @NotNull
    public final TextWithAccessibility getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    public final TextWithAccessibility getLoader() {
        return this.loader;
    }

    @NotNull
    public final TextWithAccessibility getMessage() {
        return this.message;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((this.screenTitle.hashCode() * 31) + this.loader.hashCode()) * 31) + this.title.hashCode()) * 31) + this.message.hashCode()) * 31) + this.continueCta.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasPrimarySelectionSpecificContent(screenTitle=" + this.screenTitle + ", loader=" + this.loader + ", title=" + this.title + ", message=" + this.message + ", continueCta=" + this.continueCta + ")";
    }
}
