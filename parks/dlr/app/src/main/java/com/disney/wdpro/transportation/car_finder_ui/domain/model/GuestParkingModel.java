package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0005H\u0016J\u0010\u0010,\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0005H\u0016J\u0012\u0010-\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010.\u001a\u00020*2\u0006\u0010%\u001a\u00020\u0005H\u0016J\b\u0010/\u001a\u00020*H\u0016J\b\u00100\u001a\u00020*H\u0016J\b\u00101\u001a\u00020*H\u0016J\b\u00102\u001a\u00020*H\u0016J\u0010\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jz\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010=J\u0013\u0010>\u001a\u00020\u00032\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0002\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R$\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016¨\u0006C"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "", "isDLR", "", "propertyId", "", "locationId", "lotId", "garageId", "levelId", "aisleVal", "sectionVal", "rowVal", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "setDLR", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getPropertyId", "()Ljava/lang/String;", "setPropertyId", "(Ljava/lang/String;)V", "getLocationId", "setLocationId", "getLotId", "setLotId", "getGarageId", "setGarageId", "getLevelId", "setLevelId", "getAisleVal", "setAisleVal", "getSectionVal", "setSectionVal", "getRowVal", "setRowVal", "value", VirtualQueueConstants.PARK_ID_PARAM, "getParkId", "setParkId", "setLot", "", "id", "setGarage", "setLevel", "setRow", "clearGarage", "clearLevel", "clearAisle", "clear", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "equals", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class GuestParkingModel {

    @Nullable
    private String aisleVal;

    @Nullable
    private String garageId;

    @Nullable
    private Boolean isDLR;

    @Nullable
    private String levelId;

    @Nullable
    private String locationId;

    @Nullable
    private String lotId;

    @Nullable
    private String propertyId;

    @Nullable
    private String rowVal;

    @Nullable
    private String sectionVal;

    public GuestParkingModel() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ GuestParkingModel copy$default(GuestParkingModel guestParkingModel, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            bool = guestParkingModel.getIsDLR();
        }
        if ((i & 2) != 0) {
            str = guestParkingModel.getPropertyId();
        }
        if ((i & 4) != 0) {
            str2 = guestParkingModel.getLocationId();
        }
        if ((i & 8) != 0) {
            str3 = guestParkingModel.getLotId();
        }
        if ((i & 16) != 0) {
            str4 = guestParkingModel.getGarageId();
        }
        if ((i & 32) != 0) {
            str5 = guestParkingModel.getLevelId();
        }
        if ((i & 64) != 0) {
            str6 = guestParkingModel.getAisleVal();
        }
        if ((i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0) {
            str7 = guestParkingModel.getSectionVal();
        }
        if ((i & 256) != 0) {
            str8 = guestParkingModel.getRowVal();
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str4;
        String str14 = str2;
        return guestParkingModel.copy(bool, str, str14, str3, str13, str11, str12, str9, str10);
    }

    public void clear() {
        setPropertyId(null);
        setLocationId(null);
        setLotId(null);
        setGarageId(null);
        setLevelId(null);
        setRowVal(null);
        setAisleVal(null);
        setSectionVal(null);
    }

    public void clearAisle() {
        setSectionVal(null);
        setAisleVal(null);
    }

    public void clearGarage() {
        setLotId(null);
        setGarageId(null);
        setLevelId(null);
        setRowVal(null);
        clearAisle();
    }

    public void clearLevel() {
        setLevelId(null);
        setRowVal(null);
    }

    @Nullable
    public final Boolean component1() {
        return getIsDLR();
    }

    @Nullable
    public final String component2() {
        return getPropertyId();
    }

    @Nullable
    public final String component3() {
        return getLocationId();
    }

    @Nullable
    public final String component4() {
        return getLotId();
    }

    @Nullable
    public final String component5() {
        return getGarageId();
    }

    @Nullable
    public final String component6() {
        return getLevelId();
    }

    @Nullable
    public final String component7() {
        return getAisleVal();
    }

    @Nullable
    public final String component8() {
        return getSectionVal();
    }

    @Nullable
    public final String component9() {
        return getRowVal();
    }

    @NotNull
    public final GuestParkingModel copy(@Nullable Boolean isDLR, @Nullable String propertyId, @Nullable String locationId, @Nullable String lotId, @Nullable String garageId, @Nullable String levelId, @Nullable String aisleVal, @Nullable String sectionVal, @Nullable String rowVal) {
        return new GuestParkingModel(isDLR, propertyId, locationId, lotId, garageId, levelId, aisleVal, sectionVal, rowVal);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestParkingModel)) {
            return false;
        }
        GuestParkingModel guestParkingModel = (GuestParkingModel) other;
        return Intrinsics.areEqual(getIsDLR(), guestParkingModel.getIsDLR()) && Intrinsics.areEqual(getPropertyId(), guestParkingModel.getPropertyId()) && Intrinsics.areEqual(getLocationId(), guestParkingModel.getLocationId()) && Intrinsics.areEqual(getLotId(), guestParkingModel.getLotId()) && Intrinsics.areEqual(getGarageId(), guestParkingModel.getGarageId()) && Intrinsics.areEqual(getLevelId(), guestParkingModel.getLevelId()) && Intrinsics.areEqual(getAisleVal(), guestParkingModel.getAisleVal()) && Intrinsics.areEqual(getSectionVal(), guestParkingModel.getSectionVal()) && Intrinsics.areEqual(getRowVal(), guestParkingModel.getRowVal());
    }

    @Nullable
    public String getAisleVal() {
        return this.aisleVal;
    }

    @Nullable
    public String getGarageId() {
        return this.garageId;
    }

    @Nullable
    public String getLevelId() {
        return this.levelId;
    }

    @Nullable
    public String getLocationId() {
        return this.locationId;
    }

    @Nullable
    public String getLotId() {
        return this.lotId;
    }

    @NotNull
    public String getParkId() {
        String locationId = getLocationId();
        if (locationId != null) {
            return locationId;
        }
        String propertyId = getPropertyId();
        return propertyId == null ? "" : propertyId;
    }

    @Nullable
    public String getPropertyId() {
        return this.propertyId;
    }

    @Nullable
    public String getRowVal() {
        return this.rowVal;
    }

    @Nullable
    public String getSectionVal() {
        return this.sectionVal;
    }

    public int hashCode() {
        return ((((((((((((((((getIsDLR() == null ? 0 : getIsDLR().hashCode()) * 31) + (getPropertyId() == null ? 0 : getPropertyId().hashCode())) * 31) + (getLocationId() == null ? 0 : getLocationId().hashCode())) * 31) + (getLotId() == null ? 0 : getLotId().hashCode())) * 31) + (getGarageId() == null ? 0 : getGarageId().hashCode())) * 31) + (getLevelId() == null ? 0 : getLevelId().hashCode())) * 31) + (getAisleVal() == null ? 0 : getAisleVal().hashCode())) * 31) + (getSectionVal() == null ? 0 : getSectionVal().hashCode())) * 31) + (getRowVal() != null ? getRowVal().hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: isDLR, reason: from getter */
    public Boolean getIsDLR() {
        return this.isDLR;
    }

    public void setAisleVal(@Nullable String str) {
        this.aisleVal = str;
    }

    public void setDLR(@Nullable Boolean bool) {
        this.isDLR = bool;
    }

    public void setGarage(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        clearGarage();
        if (Intrinsics.areEqual(getIsDLR(), Boolean.TRUE)) {
            setLevelId(id);
        } else {
            setGarageId(id);
        }
    }

    public void setGarageId(@Nullable String str) {
        this.garageId = str;
    }

    public void setLevel(@Nullable String id) {
        if (Intrinsics.areEqual(getIsDLR(), Boolean.TRUE)) {
            clearAisle();
            setAisleVal(id);
        } else {
            clearLevel();
            setLevelId(id);
        }
    }

    public void setLevelId(@Nullable String str) {
        this.levelId = str;
    }

    public void setLocationId(@Nullable String str) {
        this.locationId = str;
    }

    public void setLot(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        clearGarage();
        setLotId(id);
    }

    public void setLotId(@Nullable String str) {
        this.lotId = str;
    }

    public void setParkId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        clear();
        if (Intrinsics.areEqual(getIsDLR(), Boolean.TRUE)) {
            setLocationId(str);
        } else {
            setPropertyId(str);
        }
    }

    public void setPropertyId(@Nullable String str) {
        this.propertyId = str;
    }

    public void setRow(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(getIsDLR(), Boolean.TRUE)) {
            setSectionVal(value);
        } else {
            setRowVal(value);
        }
    }

    public void setRowVal(@Nullable String str) {
        this.rowVal = str;
    }

    public void setSectionVal(@Nullable String str) {
        this.sectionVal = str;
    }

    @NotNull
    public String toString() {
        return "GuestParkingModel(isDLR=" + getIsDLR() + ", propertyId=" + getPropertyId() + ", locationId=" + getLocationId() + ", lotId=" + getLotId() + ", garageId=" + getGarageId() + ", levelId=" + getLevelId() + ", aisleVal=" + getAisleVal() + ", sectionVal=" + getSectionVal() + ", rowVal=" + getRowVal() + ")";
    }

    public GuestParkingModel(@Nullable Boolean bool, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.isDLR = bool;
        this.propertyId = str;
        this.locationId = str2;
        this.lotId = str3;
        this.garageId = str4;
        this.levelId = str5;
        this.aisleVal = str6;
        this.sectionVal = str7;
        this.rowVal = str8;
    }

    public /* synthetic */ GuestParkingModel(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0 ? null : str7, (i & 256) != 0 ? null : str8);
    }
}
