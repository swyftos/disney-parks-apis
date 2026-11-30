package com.disney.wdpro.eservices_ui.commons.utils.adapters;

import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyRoom;", "Ljava/io/Serializable;", CommonNewRelicUtils.ROOM_NUMBER_KEY, "", "roomTitle", "roomTypeCode", "roomDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRoomNumber", "()Ljava/lang/String;", "getRoomTitle", "getRoomTypeCode", "getRoomDescription", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class DisneyRoom implements Serializable {

    @Nullable
    private final String roomDescription;

    @Nullable
    private final String roomNumber;

    @Nullable
    private final String roomTitle;

    @Nullable
    private final String roomTypeCode;

    public DisneyRoom(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.roomNumber = str;
        this.roomTitle = str2;
        this.roomTypeCode = str3;
        this.roomDescription = str4;
    }

    public static /* synthetic */ DisneyRoom copy$default(DisneyRoom disneyRoom, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = disneyRoom.getRoomNumber();
        }
        if ((i & 2) != 0) {
            str2 = disneyRoom.getRoomTitle();
        }
        if ((i & 4) != 0) {
            str3 = disneyRoom.getRoomTypeCode();
        }
        if ((i & 8) != 0) {
            str4 = disneyRoom.getRoomDescription();
        }
        return disneyRoom.copy(str, str2, str3, str4);
    }

    @Nullable
    public final String component1() {
        return getRoomNumber();
    }

    @Nullable
    public final String component2() {
        return getRoomTitle();
    }

    @Nullable
    public final String component3() {
        return getRoomTypeCode();
    }

    @Nullable
    public final String component4() {
        return getRoomDescription();
    }

    @NotNull
    public final DisneyRoom copy(@Nullable String roomNumber, @Nullable String roomTitle, @Nullable String roomTypeCode, @Nullable String roomDescription) {
        return new DisneyRoom(roomNumber, roomTitle, roomTypeCode, roomDescription);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisneyRoom)) {
            return false;
        }
        DisneyRoom disneyRoom = (DisneyRoom) other;
        return Intrinsics.areEqual(getRoomNumber(), disneyRoom.getRoomNumber()) && Intrinsics.areEqual(getRoomTitle(), disneyRoom.getRoomTitle()) && Intrinsics.areEqual(getRoomTypeCode(), disneyRoom.getRoomTypeCode()) && Intrinsics.areEqual(getRoomDescription(), disneyRoom.getRoomDescription());
    }

    @Nullable
    public String getRoomDescription() {
        return this.roomDescription;
    }

    @Nullable
    public String getRoomNumber() {
        return this.roomNumber;
    }

    @Nullable
    public String getRoomTitle() {
        return this.roomTitle;
    }

    @Nullable
    public String getRoomTypeCode() {
        return this.roomTypeCode;
    }

    public int hashCode() {
        return ((((((getRoomNumber() == null ? 0 : getRoomNumber().hashCode()) * 31) + (getRoomTitle() == null ? 0 : getRoomTitle().hashCode())) * 31) + (getRoomTypeCode() == null ? 0 : getRoomTypeCode().hashCode())) * 31) + (getRoomDescription() != null ? getRoomDescription().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DisneyRoom(roomNumber=" + getRoomNumber() + ", roomTitle=" + getRoomTitle() + ", roomTypeCode=" + getRoomTypeCode() + ", roomDescription=" + getRoomDescription() + ")";
    }

    public /* synthetic */ DisneyRoom(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4);
    }
}
