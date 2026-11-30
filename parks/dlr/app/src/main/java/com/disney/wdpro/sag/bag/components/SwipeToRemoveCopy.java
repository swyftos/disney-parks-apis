package com.disney.wdpro.sag.bag.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/sag/bag/components/SwipeToRemoveCopy;", "", "removeIcon", "", "removeText", "", "<init>", "(ILjava/lang/String;)V", "getRemoveIcon", "()I", "getRemoveText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class SwipeToRemoveCopy {
    public static final int $stable = 0;
    private final int removeIcon;

    @NotNull
    private final String removeText;

    public SwipeToRemoveCopy(int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "removeText");
        this.removeIcon = i;
        this.removeText = str;
    }

    public static /* synthetic */ SwipeToRemoveCopy copy$default(SwipeToRemoveCopy swipeToRemoveCopy, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = swipeToRemoveCopy.removeIcon;
        }
        if ((i2 & 2) != 0) {
            str = swipeToRemoveCopy.removeText;
        }
        return swipeToRemoveCopy.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRemoveIcon() {
        return this.removeIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRemoveText() {
        return this.removeText;
    }

    @NotNull
    public final SwipeToRemoveCopy copy(int removeIcon, @NotNull String removeText) {
        Intrinsics.checkNotNullParameter(removeText, "removeText");
        return new SwipeToRemoveCopy(removeIcon, removeText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwipeToRemoveCopy)) {
            return false;
        }
        SwipeToRemoveCopy swipeToRemoveCopy = (SwipeToRemoveCopy) other;
        return this.removeIcon == swipeToRemoveCopy.removeIcon && Intrinsics.areEqual(this.removeText, swipeToRemoveCopy.removeText);
    }

    public final int getRemoveIcon() {
        return this.removeIcon;
    }

    @NotNull
    public final String getRemoveText() {
        return this.removeText;
    }

    public int hashCode() {
        return (Integer.hashCode(this.removeIcon) * 31) + this.removeText.hashCode();
    }

    @NotNull
    public String toString() {
        return "SwipeToRemoveCopy(removeIcon=" + this.removeIcon + ", removeText=" + this.removeText + ")";
    }
}
