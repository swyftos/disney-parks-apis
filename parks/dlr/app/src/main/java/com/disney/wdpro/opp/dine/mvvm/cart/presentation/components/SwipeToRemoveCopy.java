package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/SwipeToRemoveCopy;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "modifyIcon", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "modifyText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "removeIcon", "removeText", "deleteIcon", "<init>", "(ILjava/lang/String;ILjava/lang/String;I)V", "getModifyIcon", "()I", "getModifyText", "()Ljava/lang/String;", "getRemoveIcon", "getRemoveText", "getDeleteIcon", "component1", "component2", "component3", "component4", "component5", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SwipeToRemoveCopy {
    public static final int $stable = 0;
    private final int deleteIcon;
    private final int modifyIcon;

    @NotNull
    private final String modifyText;
    private final int removeIcon;

    @NotNull
    private final String removeText;

    public SwipeToRemoveCopy(int i, @NotNull String str, int i2, @NotNull String str2, int i3) {
        Intrinsics.checkNotNullParameter(str, "modifyText");
        Intrinsics.checkNotNullParameter(str2, "removeText");
        this.modifyIcon = i;
        this.modifyText = str;
        this.removeIcon = i2;
        this.removeText = str2;
        this.deleteIcon = i3;
    }

    public static /* synthetic */ SwipeToRemoveCopy copy$default(SwipeToRemoveCopy swipeToRemoveCopy, int i, String str, int i2, String str2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = swipeToRemoveCopy.modifyIcon;
        }
        if ((i4 & 2) != 0) {
            str = swipeToRemoveCopy.modifyText;
        }
        if ((i4 & 4) != 0) {
            i2 = swipeToRemoveCopy.removeIcon;
        }
        if ((i4 & 8) != 0) {
            str2 = swipeToRemoveCopy.removeText;
        }
        if ((i4 & 16) != 0) {
            i3 = swipeToRemoveCopy.deleteIcon;
        }
        int i5 = i3;
        int i6 = i2;
        return swipeToRemoveCopy.copy(i, str, i6, str2, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getModifyIcon() {
        return this.modifyIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModifyText() {
        return this.modifyText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRemoveIcon() {
        return this.removeIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRemoveText() {
        return this.removeText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDeleteIcon() {
        return this.deleteIcon;
    }

    @NotNull
    public final SwipeToRemoveCopy copy(int modifyIcon, @NotNull String modifyText, int removeIcon, @NotNull String removeText, int deleteIcon) {
        Intrinsics.checkNotNullParameter(modifyText, "modifyText");
        Intrinsics.checkNotNullParameter(removeText, "removeText");
        return new SwipeToRemoveCopy(modifyIcon, modifyText, removeIcon, removeText, deleteIcon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwipeToRemoveCopy)) {
            return false;
        }
        SwipeToRemoveCopy swipeToRemoveCopy = (SwipeToRemoveCopy) other;
        return this.modifyIcon == swipeToRemoveCopy.modifyIcon && Intrinsics.areEqual(this.modifyText, swipeToRemoveCopy.modifyText) && this.removeIcon == swipeToRemoveCopy.removeIcon && Intrinsics.areEqual(this.removeText, swipeToRemoveCopy.removeText) && this.deleteIcon == swipeToRemoveCopy.deleteIcon;
    }

    public final int getDeleteIcon() {
        return this.deleteIcon;
    }

    public final int getModifyIcon() {
        return this.modifyIcon;
    }

    @NotNull
    public final String getModifyText() {
        return this.modifyText;
    }

    public final int getRemoveIcon() {
        return this.removeIcon;
    }

    @NotNull
    public final String getRemoveText() {
        return this.removeText;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.modifyIcon) * 31) + this.modifyText.hashCode()) * 31) + Integer.hashCode(this.removeIcon)) * 31) + this.removeText.hashCode()) * 31) + Integer.hashCode(this.deleteIcon);
    }

    @NotNull
    public String toString() {
        return "SwipeToRemoveCopy(modifyIcon=" + this.modifyIcon + ", modifyText=" + this.modifyText + ", removeIcon=" + this.removeIcon + ", removeText=" + this.removeText + ", deleteIcon=" + this.deleteIcon + ")";
    }
}
