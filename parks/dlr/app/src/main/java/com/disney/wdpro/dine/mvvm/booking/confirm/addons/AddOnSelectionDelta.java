package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import com.disney.wdpro.dine.mvvm.common.model.ParcelExtKt;
import com.disney.wdpro.service.utils.Currency;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB5\u0012,\b\u0002\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00030\u0003¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\u0006\u0010\u0013\u001a\u00020\u0010J\u001e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0007J\u001e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0007J(\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0004R5\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionDelta;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "addOnDeltaMap", "", "", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/service/utils/Currency;", "<init>", "(Ljava/util/Map;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getAddOnDeltaMap", "()Ljava/util/Map;", "writeToParcel", "", "flags", "describeContents", "clear", "decreaseQuantity", "groupId", hy.c.PRODUCT_ID, AnalyticsContextData.KEY_PRICE, "increaseQuantity", "modifyQuantity", "amount", "isNotEmpty", "", "getNumberCurrentlyAddedAddOnsForGroup", "CREATOR", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddOnSelectionDelta.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnSelectionDelta.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionDelta\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,94:1\n1#2:95\n221#3,2:96\n*S KotlinDebug\n*F\n+ 1 AddOnSelectionDelta.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionDelta\n*L\n75#1:96,2\n*E\n"})
public final class AddOnSelectionDelta implements KParcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Map<String, Map<String, Pair<Integer, Currency>>> addOnDeltaMap;

    /* JADX INFO: renamed from: com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnSelectionDelta$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionDelta$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionDelta;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionDelta;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<AddOnSelectionDelta> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AddOnSelectionDelta createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AddOnSelectionDelta(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AddOnSelectionDelta[] newArray(int size) {
            return new AddOnSelectionDelta[size];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AddOnSelectionDelta() {
        Map map = null;
        this(map, 1, map);
    }

    private final void modifyQuantity(String groupId, String productId, int amount, Currency price) {
        if (!this.addOnDeltaMap.containsKey(groupId)) {
            Map<String, Map<String, Pair<Integer, Currency>>> map = this.addOnDeltaMap;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(productId, new Pair<>(Integer.valueOf(amount), price));
            map.put(groupId, linkedHashMap);
            return;
        }
        Map<String, Pair<Integer, Currency>> map2 = this.addOnDeltaMap.get(groupId);
        if (map2 != null) {
            if (!map2.containsKey(productId)) {
                map2.put(productId, new Pair<>(Integer.valueOf(amount), price));
                return;
            }
            Pair<Integer, Currency> pair = map2.get(productId);
            if (pair != null) {
                int iIntValue = ((Number) pair.getFirst()).intValue() + amount;
                int cents = ((Currency) pair.getSecond()).getCents() + price.getCents();
                if (iIntValue != 0) {
                    map2.put(productId, new Pair<>(Integer.valueOf(iIntValue), new Currency(cents)));
                    return;
                }
                map2.remove(productId);
                if (map2.isEmpty()) {
                    this.addOnDeltaMap.remove(groupId);
                }
            }
        }
    }

    public final void clear() {
        this.addOnDeltaMap.clear();
    }

    public final void decreaseQuantity(@NotNull String groupId, @NotNull String productId, @NotNull Currency price) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(productId, hy.c.PRODUCT_ID);
        Intrinsics.checkNotNullParameter(price, AnalyticsContextData.KEY_PRICE);
        modifyQuantity(groupId, productId, -1, new Currency(-price.getCents()));
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    public final Map<String, Map<String, Pair<Integer, Currency>>> getAddOnDeltaMap() {
        return this.addOnDeltaMap;
    }

    public final int getNumberCurrentlyAddedAddOnsForGroup(@NotNull String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Map<String, Pair<Integer, Currency>> map = this.addOnDeltaMap.get(groupId);
        int i = 0;
        if (map != null) {
            Iterator<Map.Entry<String, Pair<Integer, Currency>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next().getValue().getFirst()).intValue();
                if (iIntValue > 0) {
                    i += iIntValue;
                }
            }
        }
        return i;
    }

    public final void increaseQuantity(@NotNull String groupId, @NotNull String productId, @NotNull Currency price) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(productId, hy.c.PRODUCT_ID);
        Intrinsics.checkNotNullParameter(price, AnalyticsContextData.KEY_PRICE);
        modifyQuantity(groupId, productId, 1, price);
    }

    public final boolean isNotEmpty() {
        return !this.addOnDeltaMap.isEmpty();
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        ParcelExtKt.writeMutableMap(parcel, this.addOnDeltaMap);
    }

    public AddOnSelectionDelta(@NotNull Map<String, Map<String, Pair<Integer, Currency>>> map) {
        Intrinsics.checkNotNullParameter(map, "addOnDeltaMap");
        this.addOnDeltaMap = map;
    }

    public /* synthetic */ AddOnSelectionDelta(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((Map<String, Map<String, Pair<Integer, Currency>>>) ((i & 1) != 0 ? new LinkedHashMap() : map));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AddOnSelectionDelta(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Map map = null;
        this(map, 1, map);
        ParcelExtKt.readMap(parcel, this.addOnDeltaMap);
    }
}
