package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressSection;", "", "title", "", "titleAccessibility", "requiredFieldMissing", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getRequiredFieldMissing", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ReservationAddressSection {
    public static final int $stable = 0;

    @NotNull
    private final String requiredFieldMissing;

    @NotNull
    private final String title;

    @NotNull
    private final String titleAccessibility;

    public ReservationAddressSection() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ReservationAddressSection copy$default(ReservationAddressSection reservationAddressSection, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = reservationAddressSection.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = reservationAddressSection.getTitleAccessibility();
        }
        if ((i & 4) != 0) {
            str3 = reservationAddressSection.getRequiredFieldMissing();
        }
        return reservationAddressSection.copy(str, str2, str3);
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
        return getRequiredFieldMissing();
    }

    @NotNull
    public final ReservationAddressSection copy(@NotNull String title, @NotNull String titleAccessibility, @NotNull String requiredFieldMissing) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        Intrinsics.checkNotNullParameter(requiredFieldMissing, "requiredFieldMissing");
        return new ReservationAddressSection(title, titleAccessibility, requiredFieldMissing);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationAddressSection)) {
            return false;
        }
        ReservationAddressSection reservationAddressSection = (ReservationAddressSection) other;
        return Intrinsics.areEqual(getTitle(), reservationAddressSection.getTitle()) && Intrinsics.areEqual(getTitleAccessibility(), reservationAddressSection.getTitleAccessibility()) && Intrinsics.areEqual(getRequiredFieldMissing(), reservationAddressSection.getRequiredFieldMissing());
    }

    @NotNull
    public String getRequiredFieldMissing() {
        return this.requiredFieldMissing;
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
        return (((getTitle().hashCode() * 31) + getTitleAccessibility().hashCode()) * 31) + getRequiredFieldMissing().hashCode();
    }

    @NotNull
    public String toString() {
        return "ReservationAddressSection(title=" + getTitle() + ", titleAccessibility=" + getTitleAccessibility() + ", requiredFieldMissing=" + getRequiredFieldMissing() + ")";
    }

    public ReservationAddressSection(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        Intrinsics.checkNotNullParameter(str3, "requiredFieldMissing");
        this.title = str;
        this.titleAccessibility = str2;
        this.requiredFieldMissing = str3;
    }

    public /* synthetic */ ReservationAddressSection(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }
}
