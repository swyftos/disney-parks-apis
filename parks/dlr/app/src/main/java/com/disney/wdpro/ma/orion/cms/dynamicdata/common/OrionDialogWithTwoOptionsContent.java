package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsContent;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "continueCTA", "cancelCTA", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getContinueCTA", "getCancelCTA", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDialogWithTwoOptionsContent {

    @NotNull
    private final TextWithAccessibility cancelCTA;

    @NotNull
    private final TextWithAccessibility continueCTA;

    @NotNull
    private final TextWithAccessibility description;

    @NotNull
    private final TextWithAccessibility title;

    public OrionDialogWithTwoOptionsContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "continueCTA");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "cancelCTA");
        this.title = textWithAccessibility;
        this.description = textWithAccessibility2;
        this.continueCTA = textWithAccessibility3;
        this.cancelCTA = textWithAccessibility4;
    }

    public static /* synthetic */ OrionDialogWithTwoOptionsContent copy$default(OrionDialogWithTwoOptionsContent orionDialogWithTwoOptionsContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionDialogWithTwoOptionsContent.title;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionDialogWithTwoOptionsContent.description;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = orionDialogWithTwoOptionsContent.continueCTA;
        }
        if ((i & 8) != 0) {
            textWithAccessibility4 = orionDialogWithTwoOptionsContent.cancelCTA;
        }
        return orionDialogWithTwoOptionsContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getContinueCTA() {
        return this.continueCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getCancelCTA() {
        return this.cancelCTA;
    }

    @NotNull
    public final OrionDialogWithTwoOptionsContent copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility description, @NotNull TextWithAccessibility continueCTA, @NotNull TextWithAccessibility cancelCTA) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(continueCTA, "continueCTA");
        Intrinsics.checkNotNullParameter(cancelCTA, "cancelCTA");
        return new OrionDialogWithTwoOptionsContent(title, description, continueCTA, cancelCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDialogWithTwoOptionsContent)) {
            return false;
        }
        OrionDialogWithTwoOptionsContent orionDialogWithTwoOptionsContent = (OrionDialogWithTwoOptionsContent) other;
        return Intrinsics.areEqual(this.title, orionDialogWithTwoOptionsContent.title) && Intrinsics.areEqual(this.description, orionDialogWithTwoOptionsContent.description) && Intrinsics.areEqual(this.continueCTA, orionDialogWithTwoOptionsContent.continueCTA) && Intrinsics.areEqual(this.cancelCTA, orionDialogWithTwoOptionsContent.cancelCTA);
    }

    @NotNull
    public final TextWithAccessibility getCancelCTA() {
        return this.cancelCTA;
    }

    @NotNull
    public final TextWithAccessibility getContinueCTA() {
        return this.continueCTA;
    }

    @NotNull
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.continueCTA.hashCode()) * 31) + this.cancelCTA.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionDialogWithTwoOptionsContent(title=" + this.title + ", description=" + this.description + ", continueCTA=" + this.continueCTA + ", cancelCTA=" + this.cancelCTA + ")";
    }
}
