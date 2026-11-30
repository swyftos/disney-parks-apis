package com.disney.wdpro.sag.data.datasource.database.orders;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/orders/OrderFee;", "", ServicesConstants.NAME, "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;F)V", "getName", "()Ljava/lang/String;", "getValue", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class OrderFee {
    public static final int $stable = 0;

    @NotNull
    private final String name;
    private final float value;

    public OrderFee(@NotNull String str, float f) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.NAME);
        this.name = str;
        this.value = f;
    }

    public static /* synthetic */ OrderFee copy$default(OrderFee orderFee, String str, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orderFee.name;
        }
        if ((i & 2) != 0) {
            f = orderFee.value;
        }
        return orderFee.copy(str, f);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getValue() {
        return this.value;
    }

    @NotNull
    public final OrderFee copy(@NotNull String name, float value) {
        Intrinsics.checkNotNullParameter(name, ServicesConstants.NAME);
        return new OrderFee(name, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderFee)) {
            return false;
        }
        OrderFee orderFee = (OrderFee) other;
        return Intrinsics.areEqual(this.name, orderFee.name) && Float.compare(this.value, orderFee.value) == 0;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final float getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + Float.hashCode(this.value);
    }

    @NotNull
    public String toString() {
        return "OrderFee(name=" + this.name + ", value=" + this.value + ")";
    }
}
