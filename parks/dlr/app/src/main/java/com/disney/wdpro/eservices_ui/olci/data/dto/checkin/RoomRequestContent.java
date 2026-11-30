package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestDetailView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomRequestContent;", "", "roomRequestSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestDetailView;", "generalErrorScreen", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;", "listAccommodationPreferences", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestDetailView;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;Ljava/util/List;)V", "getRoomRequestSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestDetailView;", "getGeneralErrorScreen", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ErrorScreen;", "getListAccommodationPreferences", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RoomRequestContent {
    public static final int $stable = 8;

    @Nullable
    private final ErrorScreen generalErrorScreen;

    @Nullable
    private final List<AccommodationProfile> listAccommodationPreferences;

    @Nullable
    private final RoomRequestDetailView roomRequestSection;

    /* JADX WARN: Multi-variable type inference failed */
    public RoomRequestContent(@Nullable RoomRequestDetailView roomRequestDetailView, @Nullable ErrorScreen errorScreen, @Nullable List<? extends AccommodationProfile> list) {
        this.roomRequestSection = roomRequestDetailView;
        this.generalErrorScreen = errorScreen;
        this.listAccommodationPreferences = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RoomRequestContent copy$default(RoomRequestContent roomRequestContent, RoomRequestDetailView roomRequestDetailView, ErrorScreen errorScreen, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            roomRequestDetailView = roomRequestContent.roomRequestSection;
        }
        if ((i & 2) != 0) {
            errorScreen = roomRequestContent.generalErrorScreen;
        }
        if ((i & 4) != 0) {
            list = roomRequestContent.listAccommodationPreferences;
        }
        return roomRequestContent.copy(roomRequestDetailView, errorScreen, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RoomRequestDetailView getRoomRequestSection() {
        return this.roomRequestSection;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ErrorScreen getGeneralErrorScreen() {
        return this.generalErrorScreen;
    }

    @Nullable
    public final List<AccommodationProfile> component3() {
        return this.listAccommodationPreferences;
    }

    @NotNull
    public final RoomRequestContent copy(@Nullable RoomRequestDetailView roomRequestSection, @Nullable ErrorScreen generalErrorScreen, @Nullable List<? extends AccommodationProfile> listAccommodationPreferences) {
        return new RoomRequestContent(roomRequestSection, generalErrorScreen, listAccommodationPreferences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomRequestContent)) {
            return false;
        }
        RoomRequestContent roomRequestContent = (RoomRequestContent) other;
        return Intrinsics.areEqual(this.roomRequestSection, roomRequestContent.roomRequestSection) && Intrinsics.areEqual(this.generalErrorScreen, roomRequestContent.generalErrorScreen) && Intrinsics.areEqual(this.listAccommodationPreferences, roomRequestContent.listAccommodationPreferences);
    }

    @Nullable
    public final ErrorScreen getGeneralErrorScreen() {
        return this.generalErrorScreen;
    }

    @Nullable
    public final List<AccommodationProfile> getListAccommodationPreferences() {
        return this.listAccommodationPreferences;
    }

    @Nullable
    public final RoomRequestDetailView getRoomRequestSection() {
        return this.roomRequestSection;
    }

    public int hashCode() {
        RoomRequestDetailView roomRequestDetailView = this.roomRequestSection;
        int iHashCode = (roomRequestDetailView == null ? 0 : roomRequestDetailView.hashCode()) * 31;
        ErrorScreen errorScreen = this.generalErrorScreen;
        int iHashCode2 = (iHashCode + (errorScreen == null ? 0 : errorScreen.hashCode())) * 31;
        List<AccommodationProfile> list = this.listAccommodationPreferences;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RoomRequestContent(roomRequestSection=" + this.roomRequestSection + ", generalErrorScreen=" + this.generalErrorScreen + ", listAccommodationPreferences=" + this.listAccommodationPreferences + ")";
    }
}
