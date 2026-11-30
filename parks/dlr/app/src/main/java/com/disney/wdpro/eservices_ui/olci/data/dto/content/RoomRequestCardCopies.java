package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestCardCopies;", "", "title", "", "descriptionNoSelected", "descriptionRoomReadySelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescriptionNoSelected", "getDescriptionRoomReadySelected", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RoomRequestCardCopies {
    public static final int $stable = 0;

    @Nullable
    private final String descriptionNoSelected;

    @Nullable
    private final String descriptionRoomReadySelected;

    @Nullable
    private final String title;

    public RoomRequestCardCopies(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.title = str;
        this.descriptionNoSelected = str2;
        this.descriptionRoomReadySelected = str3;
    }

    public static /* synthetic */ RoomRequestCardCopies copy$default(RoomRequestCardCopies roomRequestCardCopies, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = roomRequestCardCopies.title;
        }
        if ((i & 2) != 0) {
            str2 = roomRequestCardCopies.descriptionNoSelected;
        }
        if ((i & 4) != 0) {
            str3 = roomRequestCardCopies.descriptionRoomReadySelected;
        }
        return roomRequestCardCopies.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescriptionNoSelected() {
        return this.descriptionNoSelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescriptionRoomReadySelected() {
        return this.descriptionRoomReadySelected;
    }

    @NotNull
    public final RoomRequestCardCopies copy(@Nullable String title, @Nullable String descriptionNoSelected, @Nullable String descriptionRoomReadySelected) {
        return new RoomRequestCardCopies(title, descriptionNoSelected, descriptionRoomReadySelected);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomRequestCardCopies)) {
            return false;
        }
        RoomRequestCardCopies roomRequestCardCopies = (RoomRequestCardCopies) other;
        return Intrinsics.areEqual(this.title, roomRequestCardCopies.title) && Intrinsics.areEqual(this.descriptionNoSelected, roomRequestCardCopies.descriptionNoSelected) && Intrinsics.areEqual(this.descriptionRoomReadySelected, roomRequestCardCopies.descriptionRoomReadySelected);
    }

    @Nullable
    public final String getDescriptionNoSelected() {
        return this.descriptionNoSelected;
    }

    @Nullable
    public final String getDescriptionRoomReadySelected() {
        return this.descriptionRoomReadySelected;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.descriptionNoSelected;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.descriptionRoomReadySelected;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RoomRequestCardCopies(title=" + this.title + ", descriptionNoSelected=" + this.descriptionNoSelected + ", descriptionRoomReadySelected=" + this.descriptionRoomReadySelected + ")";
    }
}
