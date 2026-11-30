package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JY\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SavedParkInformationModel;", "", "parkName", "", "garageName", "description", "levelNumber", "rowNumber", "image", "gradientColor", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/Gradient;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/Gradient;)V", "getParkName", "()Ljava/lang/String;", "getGarageName", "getDescription", "getLevelNumber", "getRowNumber", "getImage", "getGradientColor", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/Gradient;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class SavedParkInformationModel {

    @Nullable
    private final String description;

    @Nullable
    private final String garageName;

    @NotNull
    private final Gradient gradientColor;

    @NotNull
    private final String image;

    @Nullable
    private final String levelNumber;

    @Nullable
    private final String parkName;

    @Nullable
    private final String rowNumber;

    public SavedParkInformationModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull String str6, @NotNull Gradient gradient) {
        Intrinsics.checkNotNullParameter(str6, "image");
        Intrinsics.checkNotNullParameter(gradient, "gradientColor");
        this.parkName = str;
        this.garageName = str2;
        this.description = str3;
        this.levelNumber = str4;
        this.rowNumber = str5;
        this.image = str6;
        this.gradientColor = gradient;
    }

    public static /* synthetic */ SavedParkInformationModel copy$default(SavedParkInformationModel savedParkInformationModel, String str, String str2, String str3, String str4, String str5, String str6, Gradient gradient, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = savedParkInformationModel.getParkName();
        }
        if ((i & 2) != 0) {
            str2 = savedParkInformationModel.getGarageName();
        }
        if ((i & 4) != 0) {
            str3 = savedParkInformationModel.getDescription();
        }
        if ((i & 8) != 0) {
            str4 = savedParkInformationModel.getLevelNumber();
        }
        if ((i & 16) != 0) {
            str5 = savedParkInformationModel.getRowNumber();
        }
        if ((i & 32) != 0) {
            str6 = savedParkInformationModel.getImage();
        }
        if ((i & 64) != 0) {
            gradient = savedParkInformationModel.getGradientColor();
        }
        String str7 = str6;
        Gradient gradient2 = gradient;
        String str8 = str5;
        String str9 = str3;
        return savedParkInformationModel.copy(str, str2, str9, str4, str8, str7, gradient2);
    }

    @Nullable
    public final String component1() {
        return getParkName();
    }

    @Nullable
    public final String component2() {
        return getGarageName();
    }

    @Nullable
    public final String component3() {
        return getDescription();
    }

    @Nullable
    public final String component4() {
        return getLevelNumber();
    }

    @Nullable
    public final String component5() {
        return getRowNumber();
    }

    @NotNull
    public final String component6() {
        return getImage();
    }

    @NotNull
    public final Gradient component7() {
        return getGradientColor();
    }

    @NotNull
    public final SavedParkInformationModel copy(@Nullable String parkName, @Nullable String garageName, @Nullable String description, @Nullable String levelNumber, @Nullable String rowNumber, @NotNull String image, @NotNull Gradient gradientColor) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(gradientColor, "gradientColor");
        return new SavedParkInformationModel(parkName, garageName, description, levelNumber, rowNumber, image, gradientColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedParkInformationModel)) {
            return false;
        }
        SavedParkInformationModel savedParkInformationModel = (SavedParkInformationModel) other;
        return Intrinsics.areEqual(getParkName(), savedParkInformationModel.getParkName()) && Intrinsics.areEqual(getGarageName(), savedParkInformationModel.getGarageName()) && Intrinsics.areEqual(getDescription(), savedParkInformationModel.getDescription()) && Intrinsics.areEqual(getLevelNumber(), savedParkInformationModel.getLevelNumber()) && Intrinsics.areEqual(getRowNumber(), savedParkInformationModel.getRowNumber()) && Intrinsics.areEqual(getImage(), savedParkInformationModel.getImage()) && Intrinsics.areEqual(getGradientColor(), savedParkInformationModel.getGradientColor());
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public String getGarageName() {
        return this.garageName;
    }

    @NotNull
    public Gradient getGradientColor() {
        return this.gradientColor;
    }

    @NotNull
    public String getImage() {
        return this.image;
    }

    @Nullable
    public String getLevelNumber() {
        return this.levelNumber;
    }

    @Nullable
    public String getParkName() {
        return this.parkName;
    }

    @Nullable
    public String getRowNumber() {
        return this.rowNumber;
    }

    public int hashCode() {
        return ((((((((((((getParkName() == null ? 0 : getParkName().hashCode()) * 31) + (getGarageName() == null ? 0 : getGarageName().hashCode())) * 31) + (getDescription() == null ? 0 : getDescription().hashCode())) * 31) + (getLevelNumber() == null ? 0 : getLevelNumber().hashCode())) * 31) + (getRowNumber() != null ? getRowNumber().hashCode() : 0)) * 31) + getImage().hashCode()) * 31) + getGradientColor().hashCode();
    }

    @NotNull
    public String toString() {
        return "SavedParkInformationModel(parkName=" + getParkName() + ", garageName=" + getGarageName() + ", description=" + getDescription() + ", levelNumber=" + getLevelNumber() + ", rowNumber=" + getRowNumber() + ", image=" + getImage() + ", gradientColor=" + getGradientColor() + ")";
    }
}
