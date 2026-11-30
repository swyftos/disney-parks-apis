package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Header;", "", "title", "", "titleAccessibility", "titleVacation", "titleVacationAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getTitleVacation", "getTitleVacationAccessibility", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Header {
    public static final int $stable = 0;

    @NotNull
    private final String title;

    @NotNull
    private final String titleAccessibility;

    @NotNull
    private final String titleVacation;

    @NotNull
    private final String titleVacationAccessibility;

    public Header() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ Header copy$default(Header header, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = header.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = header.getTitleAccessibility();
        }
        if ((i & 4) != 0) {
            str3 = header.getTitleVacation();
        }
        if ((i & 8) != 0) {
            str4 = header.getTitleVacationAccessibility();
        }
        return header.copy(str, str2, str3, str4);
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
        return getTitleVacation();
    }

    @NotNull
    public final String component4() {
        return getTitleVacationAccessibility();
    }

    @NotNull
    public final Header copy(@NotNull String title, @NotNull String titleAccessibility, @NotNull String titleVacation, @NotNull String titleVacationAccessibility) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        Intrinsics.checkNotNullParameter(titleVacation, "titleVacation");
        Intrinsics.checkNotNullParameter(titleVacationAccessibility, "titleVacationAccessibility");
        return new Header(title, titleAccessibility, titleVacation, titleVacationAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Header)) {
            return false;
        }
        Header header = (Header) other;
        return Intrinsics.areEqual(getTitle(), header.getTitle()) && Intrinsics.areEqual(getTitleAccessibility(), header.getTitleAccessibility()) && Intrinsics.areEqual(getTitleVacation(), header.getTitleVacation()) && Intrinsics.areEqual(getTitleVacationAccessibility(), header.getTitleVacationAccessibility());
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    @NotNull
    public String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @NotNull
    public String getTitleVacation() {
        return this.titleVacation;
    }

    @NotNull
    public String getTitleVacationAccessibility() {
        return this.titleVacationAccessibility;
    }

    public int hashCode() {
        return (((((getTitle().hashCode() * 31) + getTitleAccessibility().hashCode()) * 31) + getTitleVacation().hashCode()) * 31) + getTitleVacationAccessibility().hashCode();
    }

    @NotNull
    public String toString() {
        return "Header(title=" + getTitle() + ", titleAccessibility=" + getTitleAccessibility() + ", titleVacation=" + getTitleVacation() + ", titleVacationAccessibility=" + getTitleVacationAccessibility() + ")";
    }

    public Header(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        Intrinsics.checkNotNullParameter(str3, "titleVacation");
        Intrinsics.checkNotNullParameter(str4, "titleVacationAccessibility");
        this.title = str;
        this.titleAccessibility = str2;
        this.titleVacation = str3;
        this.titleVacationAccessibility = str4;
    }

    public /* synthetic */ Header(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }
}
