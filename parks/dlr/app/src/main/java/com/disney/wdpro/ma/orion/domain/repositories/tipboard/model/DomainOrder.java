package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003JC\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0001J\u0006\u0010\u0016\u001a\u00020\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainOrder;", "Landroid/os/Parcelable;", EADetailsManagerImpl.ORDER_ID, "", EADetailsManagerImpl.ORDER_ITEM_ID, "modifiableGuestIds", "", "jamModifiableGuests", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/JamModifiableGuests;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getModifiableGuestIds", "()Ljava/util/List;", "getJamModifiableGuests", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DomainOrder implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DomainOrder> CREATOR = new Creator();

    @Nullable
    private final List<JamModifiableGuests> jamModifiableGuests;

    @NotNull
    private final List<String> modifiableGuestIds;

    @Nullable
    private final String orderId;

    @Nullable
    private final String orderItemId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DomainOrder> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DomainOrder createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(JamModifiableGuests.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new DomainOrder(string, string2, arrayListCreateStringArrayList, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DomainOrder[] newArray(int i) {
            return new DomainOrder[i];
        }
    }

    public DomainOrder(@Nullable String str, @Nullable String str2, @NotNull List<String> list, @Nullable List<JamModifiableGuests> list2) {
        Intrinsics.checkNotNullParameter(list, "modifiableGuestIds");
        this.orderId = str;
        this.orderItemId = str2;
        this.modifiableGuestIds = list;
        this.jamModifiableGuests = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DomainOrder copy$default(DomainOrder domainOrder, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = domainOrder.orderId;
        }
        if ((i & 2) != 0) {
            str2 = domainOrder.orderItemId;
        }
        if ((i & 4) != 0) {
            list = domainOrder.modifiableGuestIds;
        }
        if ((i & 8) != 0) {
            list2 = domainOrder.jamModifiableGuests;
        }
        return domainOrder.copy(str, str2, list, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @NotNull
    public final List<String> component3() {
        return this.modifiableGuestIds;
    }

    @Nullable
    public final List<JamModifiableGuests> component4() {
        return this.jamModifiableGuests;
    }

    @NotNull
    public final DomainOrder copy(@Nullable String orderId, @Nullable String orderItemId, @NotNull List<String> modifiableGuestIds, @Nullable List<JamModifiableGuests> jamModifiableGuests) {
        Intrinsics.checkNotNullParameter(modifiableGuestIds, "modifiableGuestIds");
        return new DomainOrder(orderId, orderItemId, modifiableGuestIds, jamModifiableGuests);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainOrder)) {
            return false;
        }
        DomainOrder domainOrder = (DomainOrder) other;
        return Intrinsics.areEqual(this.orderId, domainOrder.orderId) && Intrinsics.areEqual(this.orderItemId, domainOrder.orderItemId) && Intrinsics.areEqual(this.modifiableGuestIds, domainOrder.modifiableGuestIds) && Intrinsics.areEqual(this.jamModifiableGuests, domainOrder.jamModifiableGuests);
    }

    @Nullable
    public final List<JamModifiableGuests> getJamModifiableGuests() {
        return this.jamModifiableGuests;
    }

    @NotNull
    public final List<String> getModifiableGuestIds() {
        return this.modifiableGuestIds;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderItemId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.modifiableGuestIds.hashCode()) * 31;
        List<JamModifiableGuests> list = this.jamModifiableGuests;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DomainOrder(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", modifiableGuestIds=" + this.modifiableGuestIds + ", jamModifiableGuests=" + this.jamModifiableGuests + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.orderId);
        dest.writeString(this.orderItemId);
        dest.writeStringList(this.modifiableGuestIds);
        List<JamModifiableGuests> list = this.jamModifiableGuests;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<JamModifiableGuests> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
