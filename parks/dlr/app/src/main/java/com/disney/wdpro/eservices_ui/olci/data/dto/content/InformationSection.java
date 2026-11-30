package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/InformationSection;", "", "title", "", "titleAccessibility", "detail", "review", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDetail", "getReview", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class InformationSection {
    public static final int $stable = 0;

    @NotNull
    private final String detail;

    @NotNull
    private final String review;

    @NotNull
    private final String title;

    @NotNull
    private final String titleAccessibility;

    public InformationSection() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ InformationSection copy$default(InformationSection informationSection, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = informationSection.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = informationSection.getTitleAccessibility();
        }
        if ((i & 4) != 0) {
            str3 = informationSection.getDetail();
        }
        if ((i & 8) != 0) {
            str4 = informationSection.getReview();
        }
        return informationSection.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return getTitle();
    }

    @NotNull
    public final String component2() {
        return getTitleAccessibility();
    }

    @NotNull
    public final String component3() {
        return getDetail();
    }

    @NotNull
    public final String component4() {
        return getReview();
    }

    @NotNull
    public final InformationSection copy(@NotNull String title, @NotNull String titleAccessibility, @NotNull String detail, @NotNull String review) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(review, "review");
        return new InformationSection(title, titleAccessibility, detail, review);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InformationSection)) {
            return false;
        }
        InformationSection informationSection = (InformationSection) other;
        return Intrinsics.areEqual(getTitle(), informationSection.getTitle()) && Intrinsics.areEqual(getTitleAccessibility(), informationSection.getTitleAccessibility()) && Intrinsics.areEqual(getDetail(), informationSection.getDetail()) && Intrinsics.areEqual(getReview(), informationSection.getReview());
    }

    @NotNull
    public String getDetail() {
        return this.detail;
    }

    @NotNull
    public String getReview() {
        return this.review;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    @NotNull
    public String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public int hashCode() {
        return (((((getTitle().hashCode() * 31) + getTitleAccessibility().hashCode()) * 31) + getDetail().hashCode()) * 31) + getReview().hashCode();
    }

    @NotNull
    public String toString() {
        return "InformationSection(title=" + getTitle() + ", titleAccessibility=" + getTitleAccessibility() + ", detail=" + getDetail() + ", review=" + getReview() + ")";
    }

    public InformationSection(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        Intrinsics.checkNotNullParameter(str3, "detail");
        Intrinsics.checkNotNullParameter(str4, "review");
        this.title = str;
        this.titleAccessibility = str2;
        this.detail = str3;
        this.review = str4;
    }

    public /* synthetic */ InformationSection(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }
}
