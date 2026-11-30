package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u001fHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ORDER_ID_KEY, "", OrionDeepLinkConstants.ORDER_ITEM_ID_KEY, "modifiableGuestIds", "", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "jamModifiableGuests", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/JamModifiableGuests;", "facilityId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;Ljava/util/List;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getModifiableGuestIds", "()Ljava/util/List;", "getModifyState", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "getJamModifiableGuests", "getFacilityId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderDetails implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrderDetails> CREATOR = new Creator();

    @Nullable
    private final String facilityId;

    @Nullable
    private final List<JamModifiableGuests> jamModifiableGuests;

    @NotNull
    private final List<String> modifiableGuestIds;

    @NotNull
    private final ModifyState modifyState;

    @Nullable
    private final String orderId;

    @Nullable
    private final String orderItemId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrderDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderDetails createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ModifyState modifyStateValueOf = ModifyState.valueOf(parcel.readString());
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
            return new OrderDetails(string, string2, arrayListCreateStringArrayList, modifyStateValueOf, arrayList, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderDetails[] newArray(int i) {
            return new OrderDetails[i];
        }
    }

    public OrderDetails(@Nullable String str, @Nullable String str2, @NotNull List<String> list, @NotNull ModifyState modifyState, @Nullable List<JamModifiableGuests> list2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(list, "modifiableGuestIds");
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        this.orderId = str;
        this.orderItemId = str2;
        this.modifiableGuestIds = list;
        this.modifyState = modifyState;
        this.jamModifiableGuests = list2;
        this.facilityId = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderDetails copy$default(OrderDetails orderDetails, String str, String str2, List list, ModifyState modifyState, List list2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderDetails.orderId;
        }
        if ((i & 2) != 0) {
            str2 = orderDetails.orderItemId;
        }
        if ((i & 4) != 0) {
            list = orderDetails.modifiableGuestIds;
        }
        if ((i & 8) != 0) {
            modifyState = orderDetails.modifyState;
        }
        if ((i & 16) != 0) {
            list2 = orderDetails.jamModifiableGuests;
        }
        if ((i & 32) != 0) {
            str3 = orderDetails.facilityId;
        }
        List list3 = list2;
        String str4 = str3;
        return orderDetails.copy(str, str2, list, modifyState, list3, str4);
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

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ModifyState getModifyState() {
        return this.modifyState;
    }

    @Nullable
    public final List<JamModifiableGuests> component5() {
        return this.jamModifiableGuests;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final OrderDetails copy(@Nullable String orderId, @Nullable String orderItemId, @NotNull List<String> modifiableGuestIds, @NotNull ModifyState modifyState, @Nullable List<JamModifiableGuests> jamModifiableGuests, @Nullable String facilityId) {
        Intrinsics.checkNotNullParameter(modifiableGuestIds, "modifiableGuestIds");
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        return new OrderDetails(orderId, orderItemId, modifiableGuestIds, modifyState, jamModifiableGuests, facilityId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderDetails)) {
            return false;
        }
        OrderDetails orderDetails = (OrderDetails) other;
        return Intrinsics.areEqual(this.orderId, orderDetails.orderId) && Intrinsics.areEqual(this.orderItemId, orderDetails.orderItemId) && Intrinsics.areEqual(this.modifiableGuestIds, orderDetails.modifiableGuestIds) && this.modifyState == orderDetails.modifyState && Intrinsics.areEqual(this.jamModifiableGuests, orderDetails.jamModifiableGuests) && Intrinsics.areEqual(this.facilityId, orderDetails.facilityId);
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final List<JamModifiableGuests> getJamModifiableGuests() {
        return this.jamModifiableGuests;
    }

    @NotNull
    public final List<String> getModifiableGuestIds() {
        return this.modifiableGuestIds;
    }

    @NotNull
    public final ModifyState getModifyState() {
        return this.modifyState;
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
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.modifiableGuestIds.hashCode()) * 31) + this.modifyState.hashCode()) * 31;
        List<JamModifiableGuests> list = this.jamModifiableGuests;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.facilityId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrderDetails(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", modifiableGuestIds=" + this.modifiableGuestIds + ", modifyState=" + this.modifyState + ", jamModifiableGuests=" + this.jamModifiableGuests + ", facilityId=" + this.facilityId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.orderId);
        dest.writeString(this.orderItemId);
        dest.writeStringList(this.modifiableGuestIds);
        dest.writeString(this.modifyState.name());
        List<JamModifiableGuests> list = this.jamModifiableGuests;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<JamModifiableGuests> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.facilityId);
    }

    public /* synthetic */ OrderDetails(String str, String str2, List list, ModifyState modifyState, List list2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, modifyState, list2, (i & 32) != 0 ? null : str3);
    }
}
