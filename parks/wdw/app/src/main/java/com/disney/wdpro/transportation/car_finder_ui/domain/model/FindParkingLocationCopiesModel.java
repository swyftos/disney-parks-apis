package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0012J\b\u0010\u0017\u001a\u00020\u0013H\u0012J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006%"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/FindParkingLocationCopiesModel;", "", "savedLocationPrimaryButtonTitle", "", "noLocationTitle", "noLocationDescription", "noLocationPrimaryButtonTitle", "secondaryButtonTitle", "secondaryButtonHighlightedTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSavedLocationPrimaryButtonTitle", "()Ljava/lang/String;", "getNoLocationTitle", "getNoLocationDescription", "getNoLocationPrimaryButtonTitle", "getSecondaryButtonTitle", "getSecondaryButtonHighlightedTitle", "getCopiesByStatus", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/FindParkingLocationCopiesState;", "status", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkingStatus;", "noLocationState", "savedLocationState", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class FindParkingLocationCopiesModel {

    @Nullable
    private final String noLocationDescription;

    @Nullable
    private final String noLocationPrimaryButtonTitle;

    @Nullable
    private final String noLocationTitle;

    @Nullable
    private final String savedLocationPrimaryButtonTitle;

    @Nullable
    private final String secondaryButtonHighlightedTitle;

    @Nullable
    private final String secondaryButtonTitle;

    @Metadata(k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ParkingStatus.values().length];
            try {
                iArr[ParkingStatus.SAVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FindParkingLocationCopiesModel() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ FindParkingLocationCopiesModel copy$default(FindParkingLocationCopiesModel findParkingLocationCopiesModel, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = findParkingLocationCopiesModel.getSavedLocationPrimaryButtonTitle();
        }
        if ((i & 2) != 0) {
            str2 = findParkingLocationCopiesModel.getNoLocationTitle();
        }
        if ((i & 4) != 0) {
            str3 = findParkingLocationCopiesModel.getNoLocationDescription();
        }
        if ((i & 8) != 0) {
            str4 = findParkingLocationCopiesModel.getNoLocationPrimaryButtonTitle();
        }
        if ((i & 16) != 0) {
            str5 = findParkingLocationCopiesModel.getSecondaryButtonTitle();
        }
        if ((i & 32) != 0) {
            str6 = findParkingLocationCopiesModel.getSecondaryButtonHighlightedTitle();
        }
        String str7 = str5;
        String str8 = str6;
        return findParkingLocationCopiesModel.copy(str, str2, str3, str4, str7, str8);
    }

    private FindParkingLocationCopiesState noLocationState() {
        return new FindParkingLocationCopiesState(getNoLocationTitle(), getNoLocationDescription(), getNoLocationPrimaryButtonTitle(), getSecondaryButtonTitle(), getSecondaryButtonHighlightedTitle());
    }

    private FindParkingLocationCopiesState savedLocationState() {
        return new FindParkingLocationCopiesState(null, null, getSavedLocationPrimaryButtonTitle(), getSecondaryButtonTitle(), getSecondaryButtonHighlightedTitle(), 3, null);
    }

    @Nullable
    public final String component1() {
        return getSavedLocationPrimaryButtonTitle();
    }

    @Nullable
    public final String component2() {
        return getNoLocationTitle();
    }

    @Nullable
    public final String component3() {
        return getNoLocationDescription();
    }

    @Nullable
    public final String component4() {
        return getNoLocationPrimaryButtonTitle();
    }

    @Nullable
    public final String component5() {
        return getSecondaryButtonTitle();
    }

    @Nullable
    public final String component6() {
        return getSecondaryButtonHighlightedTitle();
    }

    @NotNull
    public final FindParkingLocationCopiesModel copy(@Nullable String savedLocationPrimaryButtonTitle, @Nullable String noLocationTitle, @Nullable String noLocationDescription, @Nullable String noLocationPrimaryButtonTitle, @Nullable String secondaryButtonTitle, @Nullable String secondaryButtonHighlightedTitle) {
        return new FindParkingLocationCopiesModel(savedLocationPrimaryButtonTitle, noLocationTitle, noLocationDescription, noLocationPrimaryButtonTitle, secondaryButtonTitle, secondaryButtonHighlightedTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FindParkingLocationCopiesModel)) {
            return false;
        }
        FindParkingLocationCopiesModel findParkingLocationCopiesModel = (FindParkingLocationCopiesModel) other;
        return Intrinsics.areEqual(getSavedLocationPrimaryButtonTitle(), findParkingLocationCopiesModel.getSavedLocationPrimaryButtonTitle()) && Intrinsics.areEqual(getNoLocationTitle(), findParkingLocationCopiesModel.getNoLocationTitle()) && Intrinsics.areEqual(getNoLocationDescription(), findParkingLocationCopiesModel.getNoLocationDescription()) && Intrinsics.areEqual(getNoLocationPrimaryButtonTitle(), findParkingLocationCopiesModel.getNoLocationPrimaryButtonTitle()) && Intrinsics.areEqual(getSecondaryButtonTitle(), findParkingLocationCopiesModel.getSecondaryButtonTitle()) && Intrinsics.areEqual(getSecondaryButtonHighlightedTitle(), findParkingLocationCopiesModel.getSecondaryButtonHighlightedTitle());
    }

    @NotNull
    public FindParkingLocationCopiesState getCopiesByStatus(@NotNull ParkingStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return WhenMappings.$EnumSwitchMapping$0[status.ordinal()] == 1 ? savedLocationState() : noLocationState();
    }

    @Nullable
    public String getNoLocationDescription() {
        return this.noLocationDescription;
    }

    @Nullable
    public String getNoLocationPrimaryButtonTitle() {
        return this.noLocationPrimaryButtonTitle;
    }

    @Nullable
    public String getNoLocationTitle() {
        return this.noLocationTitle;
    }

    @Nullable
    public String getSavedLocationPrimaryButtonTitle() {
        return this.savedLocationPrimaryButtonTitle;
    }

    @Nullable
    public String getSecondaryButtonHighlightedTitle() {
        return this.secondaryButtonHighlightedTitle;
    }

    @Nullable
    public String getSecondaryButtonTitle() {
        return this.secondaryButtonTitle;
    }

    public int hashCode() {
        return ((((((((((getSavedLocationPrimaryButtonTitle() == null ? 0 : getSavedLocationPrimaryButtonTitle().hashCode()) * 31) + (getNoLocationTitle() == null ? 0 : getNoLocationTitle().hashCode())) * 31) + (getNoLocationDescription() == null ? 0 : getNoLocationDescription().hashCode())) * 31) + (getNoLocationPrimaryButtonTitle() == null ? 0 : getNoLocationPrimaryButtonTitle().hashCode())) * 31) + (getSecondaryButtonTitle() == null ? 0 : getSecondaryButtonTitle().hashCode())) * 31) + (getSecondaryButtonHighlightedTitle() != null ? getSecondaryButtonHighlightedTitle().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FindParkingLocationCopiesModel(savedLocationPrimaryButtonTitle=" + getSavedLocationPrimaryButtonTitle() + ", noLocationTitle=" + getNoLocationTitle() + ", noLocationDescription=" + getNoLocationDescription() + ", noLocationPrimaryButtonTitle=" + getNoLocationPrimaryButtonTitle() + ", secondaryButtonTitle=" + getSecondaryButtonTitle() + ", secondaryButtonHighlightedTitle=" + getSecondaryButtonHighlightedTitle() + ")";
    }

    public FindParkingLocationCopiesModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.savedLocationPrimaryButtonTitle = str;
        this.noLocationTitle = str2;
        this.noLocationDescription = str3;
        this.noLocationPrimaryButtonTitle = str4;
        this.secondaryButtonTitle = str5;
        this.secondaryButtonHighlightedTitle = str6;
    }

    public /* synthetic */ FindParkingLocationCopiesModel(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }
}
