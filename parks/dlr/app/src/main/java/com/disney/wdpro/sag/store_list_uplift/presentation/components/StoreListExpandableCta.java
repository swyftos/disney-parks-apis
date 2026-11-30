package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListExpandableCta;", "", "text", "", "arrow", "", "<init>", "(Ljava/lang/String;I)V", "getText", "()Ljava/lang/String;", "getArrow", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class StoreListExpandableCta {
    public static final int $stable = 0;
    private final int arrow;

    @NotNull
    private final String text;

    public StoreListExpandableCta(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "text");
        this.text = str;
        this.arrow = i;
    }

    public static /* synthetic */ StoreListExpandableCta copy$default(StoreListExpandableCta storeListExpandableCta, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = storeListExpandableCta.text;
        }
        if ((i2 & 2) != 0) {
            i = storeListExpandableCta.arrow;
        }
        return storeListExpandableCta.copy(str, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getArrow() {
        return this.arrow;
    }

    @NotNull
    public final StoreListExpandableCta copy(@NotNull String text, int arrow) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new StoreListExpandableCta(text, arrow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreListExpandableCta)) {
            return false;
        }
        StoreListExpandableCta storeListExpandableCta = (StoreListExpandableCta) other;
        return Intrinsics.areEqual(this.text, storeListExpandableCta.text) && this.arrow == storeListExpandableCta.arrow;
    }

    public final int getArrow() {
        return this.arrow;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + Integer.hashCode(this.arrow);
    }

    @NotNull
    public String toString() {
        return "StoreListExpandableCta(text=" + this.text + ", arrow=" + this.arrow + ")";
    }
}
