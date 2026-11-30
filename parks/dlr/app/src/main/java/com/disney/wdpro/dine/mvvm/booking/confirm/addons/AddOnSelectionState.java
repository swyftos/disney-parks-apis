package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import com.disney.wdpro.dine.mvvm.common.model.CurrencyExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.model.ParcelExtKt;
import com.disney.wdpro.service.model.dining.AddOnProduct;
import com.disney.wdpro.service.utils.Currency;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 -2\u00020\u0001:\u0001-BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012,\b\u0002\u0010\u0006\u001a&\u0012\u0004\u0012\u00020\b\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\t0\u00070\u0007¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0005H\u0016J&\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0005J\u0018\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0002J&\u0010$\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0005J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&J*\u0010(\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030)0&2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\bJ\u0006\u0010*\u001a\u00020\u001aJ\u000e\u0010+\u001a\u00020,2\u0006\u0010\u001d\u001a\u00020\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R5\u0010\u0006\u001a&\u0012\u0004\u0012\u00020\b\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\t0\u00070\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006."}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionState;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "totalPrice", "Lcom/disney/wdpro/service/utils/Currency;", "totalQuantity", "", "selectedAddOnMap", "", "", "Lkotlin/Pair;", "<init>", "(Lcom/disney/wdpro/service/utils/Currency;ILjava/util/Map;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getTotalPrice", "()Lcom/disney/wdpro/service/utils/Currency;", "setTotalPrice", "(Lcom/disney/wdpro/service/utils/Currency;)V", "getTotalQuantity", "()I", "setTotalQuantity", "(I)V", "getSelectedAddOnMap", "()Ljava/util/Map;", "writeToParcel", "", "flags", "add", "groupId", hy.c.PRODUCT_ID, AnalyticsContextData.KEY_PRICE, "quantity", "updatePriceAndQuantity", "priceChange", "quantityChange", "remove", "toAddOnProductList", "", "Lcom/disney/wdpro/service/model/dining/AddOnProduct;", "toAnalyticsProductList", "Lkotlin/Triple;", "reset", "isGroupInSelection", "", "CREATOR", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddOnSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnSelectionState.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,145:1\n1#2:146\n221#3:147\n221#3,2:148\n222#3:150\n221#3:151\n221#3,2:152\n222#3:154\n*S KotlinDebug\n*F\n+ 1 AddOnSelectionState.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionState\n*L\n97#1:147\n98#1:148,2\n97#1:150\n117#1:151\n119#1:152,2\n117#1:154\n*E\n"})
public final class AddOnSelectionState implements KParcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Map<String, Map<String, Pair<Integer, Currency>>> selectedAddOnMap;

    @NotNull
    private Currency totalPrice;
    private int totalQuantity;

    /* JADX INFO: renamed from: com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnSelectionState$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionState$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionState;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnSelectionState;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<AddOnSelectionState> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AddOnSelectionState createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AddOnSelectionState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AddOnSelectionState[] newArray(int size) {
            return new AddOnSelectionState[size];
        }
    }

    public AddOnSelectionState() {
        this(null, 0, null, 7, null);
    }

    public static /* synthetic */ List toAnalyticsProductList$default(AddOnSelectionState addOnSelectionState, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return addOnSelectionState.toAnalyticsProductList(str);
    }

    private final void updatePriceAndQuantity(int priceChange, int quantityChange) {
        CurrencyExtensionsKt.plusAssign(this.totalPrice, priceChange);
        this.totalQuantity += quantityChange;
    }

    public final void add(@NotNull String groupId, @NotNull String productId, @NotNull Currency price, int quantity) {
        Map<String, Pair<Integer, Currency>> map;
        Pair<Integer, Currency> pair;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(productId, hy.c.PRODUCT_ID);
        Intrinsics.checkNotNullParameter(price, AnalyticsContextData.KEY_PRICE);
        if (quantity < 0) {
            throw new IllegalStateException("Only call add with 0 or more quantity values");
        }
        if (this.selectedAddOnMap.containsKey(groupId) && (map = this.selectedAddOnMap.get(groupId)) != null && map.containsKey(productId)) {
            Map<String, Pair<Integer, Currency>> map2 = this.selectedAddOnMap.get(groupId);
            if (map2 == null || (pair = map2.get(productId)) == null) {
                return;
            }
            int iIntValue = ((Number) pair.getFirst()).intValue();
            map2.put(productId, new Pair<>(Integer.valueOf(iIntValue + quantity), new Currency(price.getCents())));
            updatePriceAndQuantity(price.getCents() * quantity, quantity);
            return;
        }
        if (this.selectedAddOnMap.containsKey(groupId)) {
            Map<String, Pair<Integer, Currency>> map3 = this.selectedAddOnMap.get(groupId);
            if (map3 != null) {
                map3.put(productId, new Pair<>(Integer.valueOf(quantity), price));
            }
            updatePriceAndQuantity(price.getCents() * quantity, quantity);
            return;
        }
        this.selectedAddOnMap.put(groupId, new LinkedHashMap());
        Map<String, Pair<Integer, Currency>> map4 = this.selectedAddOnMap.get(groupId);
        if (map4 != null) {
            map4.put(productId, new Pair<>(Integer.valueOf(quantity), price));
        }
        updatePriceAndQuantity(price.getCents() * quantity, quantity);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    @NotNull
    public final Map<String, Map<String, Pair<Integer, Currency>>> getSelectedAddOnMap() {
        return this.selectedAddOnMap;
    }

    @NotNull
    public final Currency getTotalPrice() {
        return this.totalPrice;
    }

    public final int getTotalQuantity() {
        return this.totalQuantity;
    }

    public final boolean isGroupInSelection(@NotNull String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        return this.selectedAddOnMap.containsKey(groupId);
    }

    public final void remove(@NotNull String groupId, @NotNull String productId, @NotNull Currency price, int quantity) {
        Pair<Integer, Currency> pair;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(productId, hy.c.PRODUCT_ID);
        Intrinsics.checkNotNullParameter(price, AnalyticsContextData.KEY_PRICE);
        if (quantity <= 0) {
            throw new IllegalStateException("Only call remove with positive quantity values");
        }
        Map<String, Pair<Integer, Currency>> map = this.selectedAddOnMap.get(groupId);
        Integer numValueOf = (map == null || (pair = map.get(productId)) == null) ? null : Integer.valueOf(((Number) pair.getFirst()).intValue() - quantity);
        if (numValueOf != null) {
            if (numValueOf.intValue() > 0) {
                Map<String, Pair<Integer, Currency>> map2 = this.selectedAddOnMap.get(groupId);
                if (map2 != null) {
                    map2.put(productId, new Pair<>(numValueOf, new Currency(price.getCents())));
                }
                updatePriceAndQuantity(price.getCents() * quantity * (-1), quantity * (-1));
                return;
            }
            int iIntValue = quantity + numValueOf.intValue();
            Map<String, Pair<Integer, Currency>> map3 = this.selectedAddOnMap.get(groupId);
            if (map3 != null) {
                map3.remove(productId);
            }
            updatePriceAndQuantity(price.getCents() * iIntValue * (-1), iIntValue * (-1));
            Map<String, Pair<Integer, Currency>> map4 = this.selectedAddOnMap.get(groupId);
            if (map4 == null || !map4.isEmpty()) {
                return;
            }
            this.selectedAddOnMap.remove(groupId);
        }
    }

    public final void reset() {
        this.totalPrice.reset();
        this.totalQuantity = 0;
        this.selectedAddOnMap.clear();
    }

    public final void setTotalPrice(@NotNull Currency currency) {
        Intrinsics.checkNotNullParameter(currency, "<set-?>");
        this.totalPrice = currency;
    }

    public final void setTotalQuantity(int i) {
        this.totalQuantity = i;
    }

    @NotNull
    public final List<AddOnProduct> toAddOnProductList() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, Map<String, Pair<Integer, Currency>>>> it = this.selectedAddOnMap.entrySet().iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, Pair<Integer, Currency>> entry : it.next().getValue().entrySet()) {
                AddOnProduct addOnProductBuild = new AddOnProduct.Builder().setId(entry.getKey()).setQuantity(((Number) entry.getValue().getFirst()).intValue()).build();
                Intrinsics.checkNotNullExpressionValue(addOnProductBuild, "build(...)");
                arrayList.add(addOnProductBuild);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Triple<String, Integer, Currency>> toAnalyticsProductList(@Nullable String groupId) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Map<String, Pair<Integer, Currency>>> entry : this.selectedAddOnMap.entrySet()) {
            String key = entry.getKey();
            Map<String, Pair<Integer, Currency>> value = entry.getValue();
            if (groupId == null || Intrinsics.areEqual(key, groupId)) {
                for (Map.Entry<String, Pair<Integer, Currency>> entry2 : value.entrySet()) {
                    String key2 = entry2.getKey();
                    Pair<Integer, Currency> value2 = entry2.getValue();
                    int iIntValue = ((Number) value2.getFirst()).intValue();
                    arrayList.add(new Triple(key2, Integer.valueOf(iIntValue), new Currency(((Currency) value2.getSecond()).getCents() * iIntValue)));
                }
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.totalPrice.getCents());
        parcel.writeInt(this.totalQuantity);
        ParcelExtKt.writeMutableMap(parcel, this.selectedAddOnMap);
    }

    public AddOnSelectionState(@NotNull Currency currency, int i, @NotNull Map<String, Map<String, Pair<Integer, Currency>>> map) {
        Intrinsics.checkNotNullParameter(currency, "totalPrice");
        Intrinsics.checkNotNullParameter(map, "selectedAddOnMap");
        this.totalPrice = currency;
        this.totalQuantity = i;
        this.selectedAddOnMap = map;
    }

    public /* synthetic */ AddOnSelectionState(Currency currency, int i, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new Currency(0) : currency, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? new LinkedHashMap() : map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddOnSelectionState(@NotNull Parcel parcel) {
        this(new Currency(parcel.readInt()), parcel.readInt(), new LinkedHashMap());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        ParcelExtKt.readMap(parcel, this.selectedAddOnMap);
    }
}
