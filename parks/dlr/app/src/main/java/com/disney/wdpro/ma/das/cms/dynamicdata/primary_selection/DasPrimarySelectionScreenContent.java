package com.disney.wdpro.ma.das.cms.dynamicdata.primary_selection;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loader", "title", "message", "continueCta", "dlrAdmissionTypes", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonScreenContent$DasAdmissionType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoader", "getTitle", "getMessage", "getContinueCta", "getDlrAdmissionTypes", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasPrimarySelectionScreenContent {

    @NotNull
    private final TextWithAccessibility continueCta;

    @NotNull
    private final Map<String, DasCommonScreenContent.DasAdmissionType> dlrAdmissionTypes;

    @NotNull
    private final TextWithAccessibility loader;

    @NotNull
    private final TextWithAccessibility message;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final TextWithAccessibility title;

    public DasPrimarySelectionScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull Map<String, DasCommonScreenContent.DasAdmissionType> map) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "loader");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "message");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "continueCta");
        Intrinsics.checkNotNullParameter(map, "dlrAdmissionTypes");
        this.screenTitle = textWithAccessibility;
        this.loader = textWithAccessibility2;
        this.title = textWithAccessibility3;
        this.message = textWithAccessibility4;
        this.continueCta = textWithAccessibility5;
        this.dlrAdmissionTypes = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasPrimarySelectionScreenContent copy$default(DasPrimarySelectionScreenContent dasPrimarySelectionScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = dasPrimarySelectionScreenContent.screenTitle;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = dasPrimarySelectionScreenContent.loader;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = dasPrimarySelectionScreenContent.title;
        }
        if ((i & 8) != 0) {
            textWithAccessibility4 = dasPrimarySelectionScreenContent.message;
        }
        if ((i & 16) != 0) {
            textWithAccessibility5 = dasPrimarySelectionScreenContent.continueCta;
        }
        if ((i & 32) != 0) {
            map = dasPrimarySelectionScreenContent.dlrAdmissionTypes;
        }
        TextWithAccessibility textWithAccessibility6 = textWithAccessibility5;
        Map map2 = map;
        return dasPrimarySelectionScreenContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, textWithAccessibility6, map2);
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
    public final Map<String, DasCommonScreenContent.DasAdmissionType> component6() {
        return this.dlrAdmissionTypes;
    }

    @NotNull
    public final DasPrimarySelectionScreenContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility loader, @NotNull TextWithAccessibility title, @NotNull TextWithAccessibility message, @NotNull TextWithAccessibility continueCta, @NotNull Map<String, DasCommonScreenContent.DasAdmissionType> dlrAdmissionTypes) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(continueCta, "continueCta");
        Intrinsics.checkNotNullParameter(dlrAdmissionTypes, "dlrAdmissionTypes");
        return new DasPrimarySelectionScreenContent(screenTitle, loader, title, message, continueCta, dlrAdmissionTypes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasPrimarySelectionScreenContent)) {
            return false;
        }
        DasPrimarySelectionScreenContent dasPrimarySelectionScreenContent = (DasPrimarySelectionScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, dasPrimarySelectionScreenContent.screenTitle) && Intrinsics.areEqual(this.loader, dasPrimarySelectionScreenContent.loader) && Intrinsics.areEqual(this.title, dasPrimarySelectionScreenContent.title) && Intrinsics.areEqual(this.message, dasPrimarySelectionScreenContent.message) && Intrinsics.areEqual(this.continueCta, dasPrimarySelectionScreenContent.continueCta) && Intrinsics.areEqual(this.dlrAdmissionTypes, dasPrimarySelectionScreenContent.dlrAdmissionTypes);
    }

    @NotNull
    public final TextWithAccessibility getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    public final Map<String, DasCommonScreenContent.DasAdmissionType> getDlrAdmissionTypes() {
        return this.dlrAdmissionTypes;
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
        return (((((((((this.screenTitle.hashCode() * 31) + this.loader.hashCode()) * 31) + this.title.hashCode()) * 31) + this.message.hashCode()) * 31) + this.continueCta.hashCode()) * 31) + this.dlrAdmissionTypes.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasPrimarySelectionScreenContent(screenTitle=" + this.screenTitle + ", loader=" + this.loader + ", title=" + this.title + ", message=" + this.message + ", continueCta=" + this.continueCta + ", dlrAdmissionTypes=" + this.dlrAdmissionTypes + ")";
    }
}
