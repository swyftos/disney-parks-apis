package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomRequestContent;
import com.looksery.sdk.touch.Gestures;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003Ju\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001J\u0013\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006,"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/RoomRequestState;", "", "isLoading", "", "screenError", "isClickEnabled", "primaryOptionSelected", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "secondaryOptionSelected", "roomReadyOverLocationCheck", "roomRequestContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomRequestContent;", "accommodationPrimaryOptions", "", "", "accommodationSecondaryOptions", "<init>", "(ZZZLcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;ZLcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomRequestContent;Ljava/util/List;Ljava/util/List;)V", "()Z", "getScreenError", "getPrimaryOptionSelected", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "getSecondaryOptionSelected", "getRoomReadyOverLocationCheck", "getRoomRequestContent", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomRequestContent;", "getAccommodationPrimaryOptions", "()Ljava/util/List;", "getAccommodationSecondaryOptions", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RoomRequestState {
    public static final int $stable = 8;

    @NotNull
    private final List<String> accommodationPrimaryOptions;

    @NotNull
    private final List<String> accommodationSecondaryOptions;
    private final boolean isClickEnabled;
    private final boolean isLoading;

    @Nullable
    private final AccommodationProfile primaryOptionSelected;
    private final boolean roomReadyOverLocationCheck;

    @Nullable
    private final RoomRequestContent roomRequestContent;
    private final boolean screenError;

    @Nullable
    private final AccommodationProfile secondaryOptionSelected;

    public RoomRequestState() {
        this(false, false, false, null, null, false, null, null, null, 511, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RoomRequestState copy$default(RoomRequestState roomRequestState, boolean z, boolean z2, boolean z3, AccommodationProfile accommodationProfile, AccommodationProfile accommodationProfile2, boolean z4, RoomRequestContent roomRequestContent, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = roomRequestState.isLoading;
        }
        if ((i & 2) != 0) {
            z2 = roomRequestState.screenError;
        }
        if ((i & 4) != 0) {
            z3 = roomRequestState.isClickEnabled;
        }
        if ((i & 8) != 0) {
            accommodationProfile = roomRequestState.primaryOptionSelected;
        }
        if ((i & 16) != 0) {
            accommodationProfile2 = roomRequestState.secondaryOptionSelected;
        }
        if ((i & 32) != 0) {
            z4 = roomRequestState.roomReadyOverLocationCheck;
        }
        if ((i & 64) != 0) {
            roomRequestContent = roomRequestState.roomRequestContent;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            list = roomRequestState.accommodationPrimaryOptions;
        }
        if ((i & 256) != 0) {
            list2 = roomRequestState.accommodationSecondaryOptions;
        }
        List list3 = list;
        List list4 = list2;
        boolean z5 = z4;
        RoomRequestContent roomRequestContent2 = roomRequestContent;
        AccommodationProfile accommodationProfile3 = accommodationProfile2;
        boolean z6 = z3;
        return roomRequestState.copy(z, z2, z6, accommodationProfile, accommodationProfile3, z5, roomRequestContent2, list3, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getScreenError() {
        return this.screenError;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsClickEnabled() {
        return this.isClickEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AccommodationProfile getPrimaryOptionSelected() {
        return this.primaryOptionSelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AccommodationProfile getSecondaryOptionSelected() {
        return this.secondaryOptionSelected;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getRoomReadyOverLocationCheck() {
        return this.roomReadyOverLocationCheck;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RoomRequestContent getRoomRequestContent() {
        return this.roomRequestContent;
    }

    @NotNull
    public final List<String> component8() {
        return this.accommodationPrimaryOptions;
    }

    @NotNull
    public final List<String> component9() {
        return this.accommodationSecondaryOptions;
    }

    @NotNull
    public final RoomRequestState copy(boolean isLoading, boolean screenError, boolean isClickEnabled, @Nullable AccommodationProfile primaryOptionSelected, @Nullable AccommodationProfile secondaryOptionSelected, boolean roomReadyOverLocationCheck, @Nullable RoomRequestContent roomRequestContent, @NotNull List<String> accommodationPrimaryOptions, @NotNull List<String> accommodationSecondaryOptions) {
        Intrinsics.checkNotNullParameter(accommodationPrimaryOptions, "accommodationPrimaryOptions");
        Intrinsics.checkNotNullParameter(accommodationSecondaryOptions, "accommodationSecondaryOptions");
        return new RoomRequestState(isLoading, screenError, isClickEnabled, primaryOptionSelected, secondaryOptionSelected, roomReadyOverLocationCheck, roomRequestContent, accommodationPrimaryOptions, accommodationSecondaryOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomRequestState)) {
            return false;
        }
        RoomRequestState roomRequestState = (RoomRequestState) other;
        return this.isLoading == roomRequestState.isLoading && this.screenError == roomRequestState.screenError && this.isClickEnabled == roomRequestState.isClickEnabled && Intrinsics.areEqual(this.primaryOptionSelected, roomRequestState.primaryOptionSelected) && Intrinsics.areEqual(this.secondaryOptionSelected, roomRequestState.secondaryOptionSelected) && this.roomReadyOverLocationCheck == roomRequestState.roomReadyOverLocationCheck && Intrinsics.areEqual(this.roomRequestContent, roomRequestState.roomRequestContent) && Intrinsics.areEqual(this.accommodationPrimaryOptions, roomRequestState.accommodationPrimaryOptions) && Intrinsics.areEqual(this.accommodationSecondaryOptions, roomRequestState.accommodationSecondaryOptions);
    }

    @NotNull
    public final List<String> getAccommodationPrimaryOptions() {
        return this.accommodationPrimaryOptions;
    }

    @NotNull
    public final List<String> getAccommodationSecondaryOptions() {
        return this.accommodationSecondaryOptions;
    }

    @Nullable
    public final AccommodationProfile getPrimaryOptionSelected() {
        return this.primaryOptionSelected;
    }

    public final boolean getRoomReadyOverLocationCheck() {
        return this.roomReadyOverLocationCheck;
    }

    @Nullable
    public final RoomRequestContent getRoomRequestContent() {
        return this.roomRequestContent;
    }

    public final boolean getScreenError() {
        return this.screenError;
    }

    @Nullable
    public final AccommodationProfile getSecondaryOptionSelected() {
        return this.secondaryOptionSelected;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.isLoading) * 31) + Boolean.hashCode(this.screenError)) * 31) + Boolean.hashCode(this.isClickEnabled)) * 31;
        AccommodationProfile accommodationProfile = this.primaryOptionSelected;
        int iHashCode2 = (iHashCode + (accommodationProfile == null ? 0 : accommodationProfile.hashCode())) * 31;
        AccommodationProfile accommodationProfile2 = this.secondaryOptionSelected;
        int iHashCode3 = (((iHashCode2 + (accommodationProfile2 == null ? 0 : accommodationProfile2.hashCode())) * 31) + Boolean.hashCode(this.roomReadyOverLocationCheck)) * 31;
        RoomRequestContent roomRequestContent = this.roomRequestContent;
        return ((((iHashCode3 + (roomRequestContent != null ? roomRequestContent.hashCode() : 0)) * 31) + this.accommodationPrimaryOptions.hashCode()) * 31) + this.accommodationSecondaryOptions.hashCode();
    }

    public final boolean isClickEnabled() {
        return this.isClickEnabled;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "RoomRequestState(isLoading=" + this.isLoading + ", screenError=" + this.screenError + ", isClickEnabled=" + this.isClickEnabled + ", primaryOptionSelected=" + this.primaryOptionSelected + ", secondaryOptionSelected=" + this.secondaryOptionSelected + ", roomReadyOverLocationCheck=" + this.roomReadyOverLocationCheck + ", roomRequestContent=" + this.roomRequestContent + ", accommodationPrimaryOptions=" + this.accommodationPrimaryOptions + ", accommodationSecondaryOptions=" + this.accommodationSecondaryOptions + ")";
    }

    public RoomRequestState(boolean z, boolean z2, boolean z3, @Nullable AccommodationProfile accommodationProfile, @Nullable AccommodationProfile accommodationProfile2, boolean z4, @Nullable RoomRequestContent roomRequestContent, @NotNull List<String> list, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(list, "accommodationPrimaryOptions");
        Intrinsics.checkNotNullParameter(list2, "accommodationSecondaryOptions");
        this.isLoading = z;
        this.screenError = z2;
        this.isClickEnabled = z3;
        this.primaryOptionSelected = accommodationProfile;
        this.secondaryOptionSelected = accommodationProfile2;
        this.roomReadyOverLocationCheck = z4;
        this.roomRequestContent = roomRequestContent;
        this.accommodationPrimaryOptions = list;
        this.accommodationSecondaryOptions = list2;
    }

    public /* synthetic */ RoomRequestState(boolean z, boolean z2, boolean z3, AccommodationProfile accommodationProfile, AccommodationProfile accommodationProfile2, boolean z4, RoomRequestContent roomRequestContent, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? null : accommodationProfile, (i & 16) != 0 ? null : accommodationProfile2, (i & 32) != 0 ? false : z4, (i & 64) != 0 ? null : roomRequestContent, (i & Gestures.TYPE_LONG_PRESS) != 0 ? CollectionsKt.emptyList() : list, (i & 256) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
