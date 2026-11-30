package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckedInContent;", "", "headerText", "", "ctaButtonText", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "getCtaButtonText", "getImageUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class CheckedInContent {
    public static final int $stable = 0;

    @NotNull
    private final String ctaButtonText;

    @NotNull
    private final String headerText;

    @NotNull
    private final String imageUrl;

    public CheckedInContent() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CheckedInContent copy$default(CheckedInContent checkedInContent, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = checkedInContent.getHeaderText();
        }
        if ((i & 2) != 0) {
            str2 = checkedInContent.getCtaButtonText();
        }
        if ((i & 4) != 0) {
            str3 = checkedInContent.getImageUrl();
        }
        return checkedInContent.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return getHeaderText();
    }

    @NotNull
    public final String component2() {
        return getCtaButtonText();
    }

    @NotNull
    public final String component3() {
        return getImageUrl();
    }

    @NotNull
    public final CheckedInContent copy(@NotNull String headerText, @NotNull String ctaButtonText, @NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(ctaButtonText, "ctaButtonText");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        return new CheckedInContent(headerText, ctaButtonText, imageUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckedInContent)) {
            return false;
        }
        CheckedInContent checkedInContent = (CheckedInContent) other;
        return Intrinsics.areEqual(getHeaderText(), checkedInContent.getHeaderText()) && Intrinsics.areEqual(getCtaButtonText(), checkedInContent.getCtaButtonText()) && Intrinsics.areEqual(getImageUrl(), checkedInContent.getImageUrl());
    }

    @NotNull
    public String getCtaButtonText() {
        return this.ctaButtonText;
    }

    @NotNull
    public String getHeaderText() {
        return this.headerText;
    }

    @NotNull
    public String getImageUrl() {
        return this.imageUrl;
    }

    public int hashCode() {
        return (((getHeaderText().hashCode() * 31) + getCtaButtonText().hashCode()) * 31) + getImageUrl().hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckedInContent(headerText=" + getHeaderText() + ", ctaButtonText=" + getCtaButtonText() + ", imageUrl=" + getImageUrl() + ")";
    }

    public CheckedInContent(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "headerText");
        Intrinsics.checkNotNullParameter(str2, "ctaButtonText");
        Intrinsics.checkNotNullParameter(str3, "imageUrl");
        this.headerText = str;
        this.ctaButtonText = str2;
        this.imageUrl = str3;
    }

    public /* synthetic */ CheckedInContent(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }
}
