package com.disney.wdpro.eservices_ui.olci.ui.adapters.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestSection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003JO\u0010+\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010,\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0006HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\f\u001a\u00020\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00061"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/EditRequestsViewModel;", "", "roomLocationRequestsList", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "firstRequest", "", "secondRequest", "isRoomReadyOverLocation", "", "roomRequestSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestSection;", "commonContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestSection;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;)V", "getRoomLocationRequestsList", "()Ljava/util/List;", "setRoomLocationRequestsList", "(Ljava/util/List;)V", "getFirstRequest", "()Ljava/lang/String;", "setFirstRequest", "(Ljava/lang/String;)V", "getSecondRequest", "setSecondRequest", "()Z", "setRoomReadyOverLocation", "(Z)V", "getRoomRequestSection", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestSection;", "setRoomRequestSection", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestSection;)V", "getCommonContent", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;", "setCommonContent", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CommonContent;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class EditRequestsViewModel {
    public static final int $stable = 8;

    @NotNull
    private CommonContent commonContent;

    @Nullable
    private String firstRequest;
    private boolean isRoomReadyOverLocation;

    @NotNull
    private List<? extends AccommodationProfile> roomLocationRequestsList;

    @NotNull
    private RoomRequestSection roomRequestSection;

    @Nullable
    private String secondRequest;

    public EditRequestsViewModel(@NotNull List<? extends AccommodationProfile> list, @Nullable String str, @Nullable String str2, boolean z, @NotNull RoomRequestSection roomRequestSection, @NotNull CommonContent commonContent) {
        Intrinsics.checkNotNullParameter(list, "roomLocationRequestsList");
        Intrinsics.checkNotNullParameter(roomRequestSection, "roomRequestSection");
        Intrinsics.checkNotNullParameter(commonContent, "commonContent");
        this.roomLocationRequestsList = list;
        this.firstRequest = str;
        this.secondRequest = str2;
        this.isRoomReadyOverLocation = z;
        this.roomRequestSection = roomRequestSection;
        this.commonContent = commonContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EditRequestsViewModel copy$default(EditRequestsViewModel editRequestsViewModel, List list, String str, String str2, boolean z, RoomRequestSection roomRequestSection, CommonContent commonContent, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            list = editRequestsViewModel.getRoomLocationRequestsList();
        }
        if ((i & 2) != 0) {
            str = editRequestsViewModel.getFirstRequest();
        }
        if ((i & 4) != 0) {
            str2 = editRequestsViewModel.getSecondRequest();
        }
        if ((i & 8) != 0) {
            z = editRequestsViewModel.getIsRoomReadyOverLocation();
        }
        if ((i & 16) != 0) {
            roomRequestSection = editRequestsViewModel.getRoomRequestSection();
        }
        if ((i & 32) != 0) {
            commonContent = editRequestsViewModel.getCommonContent();
        }
        RoomRequestSection roomRequestSection2 = roomRequestSection;
        CommonContent commonContent2 = commonContent;
        return editRequestsViewModel.copy(list, str, str2, z, roomRequestSection2, commonContent2);
    }

    @NotNull
    public final List<AccommodationProfile> component1() {
        return getRoomLocationRequestsList();
    }

    @Nullable
    public final String component2() {
        return getFirstRequest();
    }

    @Nullable
    public final String component3() {
        return getSecondRequest();
    }

    public final boolean component4() {
        return getIsRoomReadyOverLocation();
    }

    @NotNull
    public final RoomRequestSection component5() {
        return getRoomRequestSection();
    }

    @NotNull
    public final CommonContent component6() {
        return getCommonContent();
    }

    @NotNull
    public final EditRequestsViewModel copy(@NotNull List<? extends AccommodationProfile> roomLocationRequestsList, @Nullable String firstRequest, @Nullable String secondRequest, boolean isRoomReadyOverLocation, @NotNull RoomRequestSection roomRequestSection, @NotNull CommonContent commonContent) {
        Intrinsics.checkNotNullParameter(roomLocationRequestsList, "roomLocationRequestsList");
        Intrinsics.checkNotNullParameter(roomRequestSection, "roomRequestSection");
        Intrinsics.checkNotNullParameter(commonContent, "commonContent");
        return new EditRequestsViewModel(roomLocationRequestsList, firstRequest, secondRequest, isRoomReadyOverLocation, roomRequestSection, commonContent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditRequestsViewModel)) {
            return false;
        }
        EditRequestsViewModel editRequestsViewModel = (EditRequestsViewModel) other;
        return Intrinsics.areEqual(getRoomLocationRequestsList(), editRequestsViewModel.getRoomLocationRequestsList()) && Intrinsics.areEqual(getFirstRequest(), editRequestsViewModel.getFirstRequest()) && Intrinsics.areEqual(getSecondRequest(), editRequestsViewModel.getSecondRequest()) && getIsRoomReadyOverLocation() == editRequestsViewModel.getIsRoomReadyOverLocation() && Intrinsics.areEqual(getRoomRequestSection(), editRequestsViewModel.getRoomRequestSection()) && Intrinsics.areEqual(getCommonContent(), editRequestsViewModel.getCommonContent());
    }

    @NotNull
    public CommonContent getCommonContent() {
        return this.commonContent;
    }

    @Nullable
    public String getFirstRequest() {
        return this.firstRequest;
    }

    @NotNull
    public List<AccommodationProfile> getRoomLocationRequestsList() {
        return this.roomLocationRequestsList;
    }

    @NotNull
    public RoomRequestSection getRoomRequestSection() {
        return this.roomRequestSection;
    }

    @Nullable
    public String getSecondRequest() {
        return this.secondRequest;
    }

    public int hashCode() {
        return (((((((((getRoomLocationRequestsList().hashCode() * 31) + (getFirstRequest() == null ? 0 : getFirstRequest().hashCode())) * 31) + (getSecondRequest() != null ? getSecondRequest().hashCode() : 0)) * 31) + Boolean.hashCode(getIsRoomReadyOverLocation())) * 31) + getRoomRequestSection().hashCode()) * 31) + getCommonContent().hashCode();
    }

    /* JADX INFO: renamed from: isRoomReadyOverLocation, reason: from getter */
    public boolean getIsRoomReadyOverLocation() {
        return this.isRoomReadyOverLocation;
    }

    public void setCommonContent(@NotNull CommonContent commonContent) {
        Intrinsics.checkNotNullParameter(commonContent, "<set-?>");
        this.commonContent = commonContent;
    }

    public void setFirstRequest(@Nullable String str) {
        this.firstRequest = str;
    }

    public void setRoomLocationRequestsList(@NotNull List<? extends AccommodationProfile> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.roomLocationRequestsList = list;
    }

    public void setRoomReadyOverLocation(boolean z) {
        this.isRoomReadyOverLocation = z;
    }

    public void setRoomRequestSection(@NotNull RoomRequestSection roomRequestSection) {
        Intrinsics.checkNotNullParameter(roomRequestSection, "<set-?>");
        this.roomRequestSection = roomRequestSection;
    }

    public void setSecondRequest(@Nullable String str) {
        this.secondRequest = str;
    }

    @NotNull
    public String toString() {
        return "EditRequestsViewModel(roomLocationRequestsList=" + getRoomLocationRequestsList() + ", firstRequest=" + getFirstRequest() + ", secondRequest=" + getSecondRequest() + ", isRoomReadyOverLocation=" + getIsRoomReadyOverLocation() + ", roomRequestSection=" + getRoomRequestSection() + ", commonContent=" + getCommonContent() + ")";
    }
}
