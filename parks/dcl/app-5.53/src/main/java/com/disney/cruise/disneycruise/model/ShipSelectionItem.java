package com.disney.cruise.disneycruise.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipSelectionItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/cruise/disneycruise/model/ShipSelectionItem;", "", "", "shipName", "", "shipImageRes", "", "shipSSIDList", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getShipName", "setShipName", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "getShipImageRes", "()Ljava/lang/Integer;", "setShipImageRes", "(Ljava/lang/Integer;)V", "Ljava/util/List;", "getShipSSIDList", "()Ljava/util/List;", "setShipSSIDList", "(Ljava/util/List;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ShipSelectionItem {
    private Integer shipImageRes;
    private String shipName;
    private List<String> shipSSIDList;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShipSelectionItem)) {
            return false;
        }
        ShipSelectionItem shipSelectionItem = (ShipSelectionItem) other;
        return Intrinsics.areEqual(this.shipName, shipSelectionItem.shipName) && Intrinsics.areEqual(this.shipImageRes, shipSelectionItem.shipImageRes) && Intrinsics.areEqual(this.shipSSIDList, shipSelectionItem.shipSSIDList);
    }

    public int hashCode() {
        int iHashCode = this.shipName.hashCode() * 31;
        Integer num = this.shipImageRes;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.shipSSIDList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ShipSelectionItem(shipName=" + this.shipName + ", shipImageRes=" + this.shipImageRes + ", shipSSIDList=" + this.shipSSIDList + ")";
    }

    public ShipSelectionItem(String str, Integer num, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "shipName");
        this.shipName = str;
        this.shipImageRes = num;
        this.shipSSIDList = list;
    }

    public final String getShipName() {
        return this.shipName;
    }

    public final Integer getShipImageRes() {
        return this.shipImageRes;
    }

    public /* synthetic */ ShipSelectionItem(String str, Integer num, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<String> getShipSSIDList() {
        return this.shipSSIDList;
    }
}
