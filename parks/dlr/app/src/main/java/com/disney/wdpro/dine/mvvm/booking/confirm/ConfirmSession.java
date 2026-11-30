package com.disney.wdpro.dine.mvvm.booking.confirm;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnSelectionState;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AvailableAddOnGroup;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AvailableAddOnGroupKt;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.DiningOrderItem;
import com.disney.wdpro.service.utils.Currency;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0001&B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020 H\u0016J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0013J\u0006\u0010%\u001a\u00020\u001eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R&\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001a0\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018¨\u0006'"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "dineConfirmModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "addOnSelectionState", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionState;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionState;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getDineConfirmModel", "()Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "setDineConfirmModel", "(Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;)V", "getAddOnSelectionState", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionState;", "availableAddOns", "", "", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AvailableAddOnGroup;", "getAvailableAddOns", "()Ljava/util/Map;", "setAvailableAddOns", "(Ljava/util/Map;)V", "productPriceMap", "Lcom/disney/wdpro/service/utils/Currency;", "getProductPriceMap", "setProductPriceMap", "writeToParcel", "", "flags", "", "describeContents", "isGroupInCart", "", "groupId", "initAvailableAddOnMapAndProductPriceMap", "CREATOR", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConfirmSession implements KParcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final AddOnSelectionState addOnSelectionState;

    @NotNull
    private Map<String, AvailableAddOnGroup> availableAddOns;

    @NotNull
    private DineConfirmModel dineConfirmModel;

    @NotNull
    private Map<String, ? extends Currency> productPriceMap;

    /* JADX INFO: renamed from: com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSession$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSession;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ConfirmSession> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ConfirmSession createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ConfirmSession(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ConfirmSession[] newArray(int size) {
            return new ConfirmSession[size];
        }
    }

    public ConfirmSession(@NotNull DineConfirmModel dineConfirmModel, @NotNull AddOnSelectionState addOnSelectionState) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
        Intrinsics.checkNotNullParameter(addOnSelectionState, "addOnSelectionState");
        this.dineConfirmModel = dineConfirmModel;
        this.addOnSelectionState = addOnSelectionState;
        this.availableAddOns = MapsKt.emptyMap();
        this.productPriceMap = MapsKt.emptyMap();
        initAvailableAddOnMapAndProductPriceMap();
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    public final AddOnSelectionState getAddOnSelectionState() {
        return this.addOnSelectionState;
    }

    @NotNull
    public final Map<String, AvailableAddOnGroup> getAvailableAddOns() {
        return this.availableAddOns;
    }

    @NotNull
    public final DineConfirmModel getDineConfirmModel() {
        return this.dineConfirmModel;
    }

    @NotNull
    public final Map<String, Currency> getProductPriceMap() {
        return this.productPriceMap;
    }

    public final void initAvailableAddOnMapAndProductPriceMap() {
        DiningOrderItem item;
        List diningAddOnGroups;
        DiningOrder diningOrder = this.dineConfirmModel.getDiningOrder();
        if (diningOrder == null || (item = diningOrder.getItem()) == null || (diningAddOnGroups = item.getDiningAddOnGroups()) == null) {
            return;
        }
        Pair<Map<String, AvailableAddOnGroup>, Map<String, Currency>> pairInitAvailableAddOnMapAndProductPriceMap = AvailableAddOnGroupKt.initAvailableAddOnMapAndProductPriceMap(diningAddOnGroups);
        Map<String, AvailableAddOnGroup> map = (Map) pairInitAvailableAddOnMapAndProductPriceMap.component1();
        Map<String, ? extends Currency> map2 = (Map) pairInitAvailableAddOnMapAndProductPriceMap.component2();
        this.availableAddOns = map;
        this.productPriceMap = map2;
    }

    public final boolean isGroupInCart(@NotNull String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        return this.addOnSelectionState.isGroupInSelection(groupId);
    }

    public final void setAvailableAddOns(@NotNull Map<String, AvailableAddOnGroup> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.availableAddOns = map;
    }

    public final void setDineConfirmModel(@NotNull DineConfirmModel dineConfirmModel) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "<set-?>");
        this.dineConfirmModel = dineConfirmModel;
    }

    public final void setProductPriceMap(@NotNull Map<String, ? extends Currency> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.productPriceMap = map;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.dineConfirmModel, flags);
        parcel.writeParcelable(this.addOnSelectionState, flags);
    }

    public /* synthetic */ ConfirmSession(DineConfirmModel dineConfirmModel, AddOnSelectionState addOnSelectionState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dineConfirmModel, (i & 2) != 0 ? new AddOnSelectionState(null, 0, null, 7, null) : addOnSelectionState);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ConfirmSession(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(DineConfirmModel.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable);
        Parcelable parcelable2 = parcel.readParcelable(AddOnSelectionState.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable2);
        this((DineConfirmModel) parcelable, (AddOnSelectionState) parcelable2);
    }
}
