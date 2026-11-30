package com.disney.wdpro.ma.support.legal.ui;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsScreenContent;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "legalDetailItems", "", "Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsScreenContent$MALegalItem;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLegalDetailItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "MALegalItem", "ma-legal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MALegalDetailsScreenContent {

    @NotNull
    private final List<MALegalItem> legalDetailItems;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsScreenContent$MALegalItem;", "", "header", "", "paragraph", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "getParagraph", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-legal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MALegalItem {

        @Nullable
        private final String header;

        @NotNull
        private final String paragraph;

        public MALegalItem(@Nullable String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str2, "paragraph");
            this.header = str;
            this.paragraph = str2;
        }

        public static /* synthetic */ MALegalItem copy$default(MALegalItem mALegalItem, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mALegalItem.header;
            }
            if ((i & 2) != 0) {
                str2 = mALegalItem.paragraph;
            }
            return mALegalItem.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParagraph() {
            return this.paragraph;
        }

        @NotNull
        public final MALegalItem copy(@Nullable String header, @NotNull String paragraph) {
            Intrinsics.checkNotNullParameter(paragraph, "paragraph");
            return new MALegalItem(header, paragraph);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MALegalItem)) {
                return false;
            }
            MALegalItem mALegalItem = (MALegalItem) other;
            return Intrinsics.areEqual(this.header, mALegalItem.header) && Intrinsics.areEqual(this.paragraph, mALegalItem.paragraph);
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @NotNull
        public final String getParagraph() {
            return this.paragraph;
        }

        public int hashCode() {
            String str = this.header;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.paragraph.hashCode();
        }

        @NotNull
        public String toString() {
            return "MALegalItem(header=" + this.header + ", paragraph=" + this.paragraph + ")";
        }
    }

    public MALegalDetailsScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<MALegalItem> list) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(list, "legalDetailItems");
        this.screenTitle = textWithAccessibility;
        this.legalDetailItems = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MALegalDetailsScreenContent copy$default(MALegalDetailsScreenContent mALegalDetailsScreenContent, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mALegalDetailsScreenContent.screenTitle;
        }
        if ((i & 2) != 0) {
            list = mALegalDetailsScreenContent.legalDetailItems;
        }
        return mALegalDetailsScreenContent.copy(textWithAccessibility, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final List<MALegalItem> component2() {
        return this.legalDetailItems;
    }

    @NotNull
    public final MALegalDetailsScreenContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull List<MALegalItem> legalDetailItems) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(legalDetailItems, "legalDetailItems");
        return new MALegalDetailsScreenContent(screenTitle, legalDetailItems);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MALegalDetailsScreenContent)) {
            return false;
        }
        MALegalDetailsScreenContent mALegalDetailsScreenContent = (MALegalDetailsScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, mALegalDetailsScreenContent.screenTitle) && Intrinsics.areEqual(this.legalDetailItems, mALegalDetailsScreenContent.legalDetailItems);
    }

    @NotNull
    public final List<MALegalItem> getLegalDetailItems() {
        return this.legalDetailItems;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        return (this.screenTitle.hashCode() * 31) + this.legalDetailItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "MALegalDetailsScreenContent(screenTitle=" + this.screenTitle + ", legalDetailItems=" + this.legalDetailItems + ")";
    }
}
