package com.disney.wdpro.eservices_ui.commons.dto;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ListUtils;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0012J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0012J\u001a\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0016H\u0016R \u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "Landroid/os/Parcelable;", "roomAttributes", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomAttributes;", "<init>", "(Ljava/util/List;)V", "getRoomAttributes", "()Ljava/util/List;", "getRoomForTravelComponentId", "travelComponentId", "", "getRoomForRoomNumber", CommonNewRelicUtils.ROOM_NUMBER_KEY, "getMatchingRoomAttributesForAccommodation", "accommodation", "Lcom/disney/wdpro/service/model/resort/Accommodation;", "equals", "", "other", "", "hashCode", "", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoomDetails.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDetails.kt\ncom/disney/wdpro/eservices_ui/commons/dto/RoomDetails\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1803#2,3:85\n*S KotlinDebug\n*F\n+ 1 RoomDetails.kt\ncom/disney/wdpro/eservices_ui/commons/dto/RoomDetails\n*L\n36#1:85,3\n*E\n"})
public class RoomDetails implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RoomDetails> CREATOR = new Creator();

    @SerializedName("roomDetails")
    @Nullable
    private final List<RoomAttributes> roomAttributes;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RoomDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RoomDetails createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(parcel.readParcelable(RoomDetails.class.getClassLoader()));
                }
                arrayList = arrayList2;
            }
            return new RoomDetails(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RoomDetails[] newArray(int i) {
            return new RoomDetails[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoomDetails(@Nullable List<? extends RoomAttributes> list) {
        this.roomAttributes = list;
    }

    private List<RoomAttributes> getRoomForRoomNumber(String roomNumber) {
        List<RoomAttributes> roomAttributes = getRoomAttributes();
        if (roomAttributes != null) {
            List<RoomAttributes> listEmptyList = CollectionsKt.emptyList();
            for (RoomAttributes roomAttributes2 : roomAttributes) {
                if (roomAttributes2 != null) {
                    List<RoomAttributes> listPlus = (roomNumber == null || !StringsKt.equals(roomNumber, roomAttributes2.getNumber(), true)) ? listEmptyList : CollectionsKt.plus(listEmptyList, CollectionsKt.listOf(roomAttributes2));
                    if (listPlus != null) {
                        listEmptyList = listPlus;
                    }
                }
            }
            if (listEmptyList != null) {
                return listEmptyList;
            }
        }
        return CollectionsKt.emptyList();
    }

    private List<RoomAttributes> getRoomForTravelComponentId(String travelComponentId) {
        ArrayList arrayList = new ArrayList();
        List<RoomAttributes> roomAttributes = getRoomAttributes();
        if (roomAttributes != null) {
            for (RoomAttributes roomAttributes2 : roomAttributes) {
                if (roomAttributes2 != null && travelComponentId != null && StringsKt.equals(travelComponentId, roomAttributes2.getTravelComponentId(), true)) {
                    arrayList.add(roomAttributes2);
                }
            }
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && Intrinsics.areEqual(getClass(), other.getClass())) {
            RoomDetails roomDetails = (RoomDetails) other;
            if (getRoomAttributes() != null) {
                return Intrinsics.areEqual(getRoomAttributes(), roomDetails.getRoomAttributes());
            }
            if (roomDetails.getRoomAttributes() == null) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public List<RoomAttributes> getMatchingRoomAttributesForAccommodation(@Nullable Accommodation accommodation) {
        if (getRoomAttributes() == null || accommodation == null) {
            return null;
        }
        List<RoomAttributes> roomForTravelComponentId = getRoomForTravelComponentId(accommodation.getId());
        return (!ListUtils.isEmpty(roomForTravelComponentId) || accommodation.getRoom() == null) ? roomForTravelComponentId : getRoomForRoomNumber(accommodation.getRoom().getRoomNumber());
    }

    @Nullable
    public List<RoomAttributes> getRoomAttributes() {
        return this.roomAttributes;
    }

    public int hashCode() {
        List<RoomAttributes> roomAttributes = getRoomAttributes();
        return (roomAttributes != null ? roomAttributes.hashCode() : 0) * 31;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<RoomAttributes> list = this.roomAttributes;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<RoomAttributes> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), flags);
        }
    }
}
