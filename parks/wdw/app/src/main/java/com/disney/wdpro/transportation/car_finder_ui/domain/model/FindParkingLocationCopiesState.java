package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/FindParkingLocationCopiesState;", "", "title", "", "description", "primaryButtonTitle", "secondaryButtonTitle", "secondaryButtonHighlightedTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getPrimaryButtonTitle", "getSecondaryButtonTitle", "getSecondaryButtonHighlightedTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class FindParkingLocationCopiesState {

    @Nullable
    private final String description;

    @Nullable
    private final String primaryButtonTitle;

    @Nullable
    private final String secondaryButtonHighlightedTitle;

    @Nullable
    private final String secondaryButtonTitle;

    @Nullable
    private final String title;

    public FindParkingLocationCopiesState() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ FindParkingLocationCopiesState copy$default(FindParkingLocationCopiesState findParkingLocationCopiesState, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = findParkingLocationCopiesState.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = findParkingLocationCopiesState.getDescription();
        }
        if ((i & 4) != 0) {
            str3 = findParkingLocationCopiesState.getPrimaryButtonTitle();
        }
        if ((i & 8) != 0) {
            str4 = findParkingLocationCopiesState.getSecondaryButtonTitle();
        }
        if ((i & 16) != 0) {
            str5 = findParkingLocationCopiesState.getSecondaryButtonHighlightedTitle();
        }
        String str6 = str5;
        String str7 = str3;
        return findParkingLocationCopiesState.copy(str, str2, str7, str4, str6);
    }

    @Nullable
    public final String component1() {
        return getTitle();
    }

    @Nullable
    public final String component2() {
        return getDescription();
    }

    @Nullable
    public final String component3() {
        return getPrimaryButtonTitle();
    }

    @Nullable
    public final String component4() {
        return getSecondaryButtonTitle();
    }

    @Nullable
    public final String component5() {
        return getSecondaryButtonHighlightedTitle();
    }

    @NotNull
    public final FindParkingLocationCopiesState copy(@Nullable String title, @Nullable String description, @Nullable String primaryButtonTitle, @Nullable String secondaryButtonTitle, @Nullable String secondaryButtonHighlightedTitle) {
        return new FindParkingLocationCopiesState(title, description, primaryButtonTitle, secondaryButtonTitle, secondaryButtonHighlightedTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FindParkingLocationCopiesState)) {
            return false;
        }
        FindParkingLocationCopiesState findParkingLocationCopiesState = (FindParkingLocationCopiesState) other;
        return Intrinsics.areEqual(getTitle(), findParkingLocationCopiesState.getTitle()) && Intrinsics.areEqual(getDescription(), findParkingLocationCopiesState.getDescription()) && Intrinsics.areEqual(getPrimaryButtonTitle(), findParkingLocationCopiesState.getPrimaryButtonTitle()) && Intrinsics.areEqual(getSecondaryButtonTitle(), findParkingLocationCopiesState.getSecondaryButtonTitle()) && Intrinsics.areEqual(getSecondaryButtonHighlightedTitle(), findParkingLocationCopiesState.getSecondaryButtonHighlightedTitle());
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    @Nullable
    public String getSecondaryButtonHighlightedTitle() {
        return this.secondaryButtonHighlightedTitle;
    }

    @Nullable
    public String getSecondaryButtonTitle() {
        return this.secondaryButtonTitle;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return ((((((((getTitle() == null ? 0 : getTitle().hashCode()) * 31) + (getDescription() == null ? 0 : getDescription().hashCode())) * 31) + (getPrimaryButtonTitle() == null ? 0 : getPrimaryButtonTitle().hashCode())) * 31) + (getSecondaryButtonTitle() == null ? 0 : getSecondaryButtonTitle().hashCode())) * 31) + (getSecondaryButtonHighlightedTitle() != null ? getSecondaryButtonHighlightedTitle().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FindParkingLocationCopiesState(title=" + getTitle() + ", description=" + getDescription() + ", primaryButtonTitle=" + getPrimaryButtonTitle() + ", secondaryButtonTitle=" + getSecondaryButtonTitle() + ", secondaryButtonHighlightedTitle=" + getSecondaryButtonHighlightedTitle() + ")";
    }

    public FindParkingLocationCopiesState(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.title = str;
        this.description = str2;
        this.primaryButtonTitle = str3;
        this.secondaryButtonTitle = str4;
        this.secondaryButtonHighlightedTitle = str5;
    }

    public /* synthetic */ FindParkingLocationCopiesState(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
    }
}
