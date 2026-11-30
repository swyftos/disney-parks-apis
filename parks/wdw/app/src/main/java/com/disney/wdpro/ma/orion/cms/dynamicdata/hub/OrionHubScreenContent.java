package com.disney.wdpro.ma.orion.cms.dynamicdata.hub;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/OrionHubScreenContent;", "", MessageBundle.TITLE_ENTRY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "tipBoardTabLabel", "myScheduleTabLabel", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTipBoardTabLabel", "getMyScheduleTabLabel", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionHubScreenContent {

    @NotNull
    private final TextWithAccessibility myScheduleTabLabel;

    @NotNull
    private final TextWithAccessibility tipBoardTabLabel;

    @NotNull
    private final TextWithAccessibility title;

    public OrionHubScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, MessageBundle.TITLE_ENTRY);
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "tipBoardTabLabel");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "myScheduleTabLabel");
        this.title = textWithAccessibility;
        this.tipBoardTabLabel = textWithAccessibility2;
        this.myScheduleTabLabel = textWithAccessibility3;
    }

    public static /* synthetic */ OrionHubScreenContent copy$default(OrionHubScreenContent orionHubScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionHubScreenContent.title;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionHubScreenContent.tipBoardTabLabel;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = orionHubScreenContent.myScheduleTabLabel;
        }
        return orionHubScreenContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getTipBoardTabLabel() {
        return this.tipBoardTabLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getMyScheduleTabLabel() {
        return this.myScheduleTabLabel;
    }

    @NotNull
    public final OrionHubScreenContent copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility tipBoardTabLabel, @NotNull TextWithAccessibility myScheduleTabLabel) {
        Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
        Intrinsics.checkNotNullParameter(tipBoardTabLabel, "tipBoardTabLabel");
        Intrinsics.checkNotNullParameter(myScheduleTabLabel, "myScheduleTabLabel");
        return new OrionHubScreenContent(title, tipBoardTabLabel, myScheduleTabLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionHubScreenContent)) {
            return false;
        }
        OrionHubScreenContent orionHubScreenContent = (OrionHubScreenContent) other;
        return Intrinsics.areEqual(this.title, orionHubScreenContent.title) && Intrinsics.areEqual(this.tipBoardTabLabel, orionHubScreenContent.tipBoardTabLabel) && Intrinsics.areEqual(this.myScheduleTabLabel, orionHubScreenContent.myScheduleTabLabel);
    }

    @NotNull
    public final TextWithAccessibility getMyScheduleTabLabel() {
        return this.myScheduleTabLabel;
    }

    @NotNull
    public final TextWithAccessibility getTipBoardTabLabel() {
        return this.tipBoardTabLabel;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.tipBoardTabLabel.hashCode()) * 31) + this.myScheduleTabLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionHubScreenContent(title=" + this.title + ", tipBoardTabLabel=" + this.tipBoardTabLabel + ", myScheduleTabLabel=" + this.myScheduleTabLabel + ")";
    }
}
