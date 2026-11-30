package com.disney.wdpro.sag.bag.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/sag/bag/components/MobileCheckoutSwipeableBagItemCopy;", "", "dialogIconDismiss", "", "dialogTitle", "dialogCancel", "dialogRemove", "itemRemove", "accessibilityForRemoveButton", "accessibilityForDismissButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDialogIconDismiss", "()Ljava/lang/String;", "getDialogTitle", "getDialogCancel", "getDialogRemove", "getItemRemove", "getAccessibilityForRemoveButton", "getAccessibilityForDismissButton", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class MobileCheckoutSwipeableBagItemCopy {
    public static final int $stable = 0;

    @NotNull
    private final String accessibilityForDismissButton;

    @NotNull
    private final String accessibilityForRemoveButton;

    @NotNull
    private final String dialogCancel;

    @NotNull
    private final String dialogIconDismiss;

    @NotNull
    private final String dialogRemove;

    @NotNull
    private final String dialogTitle;

    @NotNull
    private final String itemRemove;

    public MobileCheckoutSwipeableBagItemCopy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7) {
        Intrinsics.checkNotNullParameter(str, "dialogIconDismiss");
        Intrinsics.checkNotNullParameter(str2, "dialogTitle");
        Intrinsics.checkNotNullParameter(str3, "dialogCancel");
        Intrinsics.checkNotNullParameter(str4, "dialogRemove");
        Intrinsics.checkNotNullParameter(str5, "itemRemove");
        Intrinsics.checkNotNullParameter(str6, "accessibilityForRemoveButton");
        Intrinsics.checkNotNullParameter(str7, "accessibilityForDismissButton");
        this.dialogIconDismiss = str;
        this.dialogTitle = str2;
        this.dialogCancel = str3;
        this.dialogRemove = str4;
        this.itemRemove = str5;
        this.accessibilityForRemoveButton = str6;
        this.accessibilityForDismissButton = str7;
    }

    public static /* synthetic */ MobileCheckoutSwipeableBagItemCopy copy$default(MobileCheckoutSwipeableBagItemCopy mobileCheckoutSwipeableBagItemCopy, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileCheckoutSwipeableBagItemCopy.dialogIconDismiss;
        }
        if ((i & 2) != 0) {
            str2 = mobileCheckoutSwipeableBagItemCopy.dialogTitle;
        }
        if ((i & 4) != 0) {
            str3 = mobileCheckoutSwipeableBagItemCopy.dialogCancel;
        }
        if ((i & 8) != 0) {
            str4 = mobileCheckoutSwipeableBagItemCopy.dialogRemove;
        }
        if ((i & 16) != 0) {
            str5 = mobileCheckoutSwipeableBagItemCopy.itemRemove;
        }
        if ((i & 32) != 0) {
            str6 = mobileCheckoutSwipeableBagItemCopy.accessibilityForRemoveButton;
        }
        if ((i & 64) != 0) {
            str7 = mobileCheckoutSwipeableBagItemCopy.accessibilityForDismissButton;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return mobileCheckoutSwipeableBagItemCopy.copy(str, str2, str11, str4, str10, str8, str9);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDialogIconDismiss() {
        return this.dialogIconDismiss;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDialogTitle() {
        return this.dialogTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDialogCancel() {
        return this.dialogCancel;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDialogRemove() {
        return this.dialogRemove;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getItemRemove() {
        return this.itemRemove;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccessibilityForRemoveButton() {
        return this.accessibilityForRemoveButton;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAccessibilityForDismissButton() {
        return this.accessibilityForDismissButton;
    }

    @NotNull
    public final MobileCheckoutSwipeableBagItemCopy copy(@NotNull String dialogIconDismiss, @NotNull String dialogTitle, @NotNull String dialogCancel, @NotNull String dialogRemove, @NotNull String itemRemove, @NotNull String accessibilityForRemoveButton, @NotNull String accessibilityForDismissButton) {
        Intrinsics.checkNotNullParameter(dialogIconDismiss, "dialogIconDismiss");
        Intrinsics.checkNotNullParameter(dialogTitle, "dialogTitle");
        Intrinsics.checkNotNullParameter(dialogCancel, "dialogCancel");
        Intrinsics.checkNotNullParameter(dialogRemove, "dialogRemove");
        Intrinsics.checkNotNullParameter(itemRemove, "itemRemove");
        Intrinsics.checkNotNullParameter(accessibilityForRemoveButton, "accessibilityForRemoveButton");
        Intrinsics.checkNotNullParameter(accessibilityForDismissButton, "accessibilityForDismissButton");
        return new MobileCheckoutSwipeableBagItemCopy(dialogIconDismiss, dialogTitle, dialogCancel, dialogRemove, itemRemove, accessibilityForRemoveButton, accessibilityForDismissButton);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileCheckoutSwipeableBagItemCopy)) {
            return false;
        }
        MobileCheckoutSwipeableBagItemCopy mobileCheckoutSwipeableBagItemCopy = (MobileCheckoutSwipeableBagItemCopy) other;
        return Intrinsics.areEqual(this.dialogIconDismiss, mobileCheckoutSwipeableBagItemCopy.dialogIconDismiss) && Intrinsics.areEqual(this.dialogTitle, mobileCheckoutSwipeableBagItemCopy.dialogTitle) && Intrinsics.areEqual(this.dialogCancel, mobileCheckoutSwipeableBagItemCopy.dialogCancel) && Intrinsics.areEqual(this.dialogRemove, mobileCheckoutSwipeableBagItemCopy.dialogRemove) && Intrinsics.areEqual(this.itemRemove, mobileCheckoutSwipeableBagItemCopy.itemRemove) && Intrinsics.areEqual(this.accessibilityForRemoveButton, mobileCheckoutSwipeableBagItemCopy.accessibilityForRemoveButton) && Intrinsics.areEqual(this.accessibilityForDismissButton, mobileCheckoutSwipeableBagItemCopy.accessibilityForDismissButton);
    }

    @NotNull
    public final String getAccessibilityForDismissButton() {
        return this.accessibilityForDismissButton;
    }

    @NotNull
    public final String getAccessibilityForRemoveButton() {
        return this.accessibilityForRemoveButton;
    }

    @NotNull
    public final String getDialogCancel() {
        return this.dialogCancel;
    }

    @NotNull
    public final String getDialogIconDismiss() {
        return this.dialogIconDismiss;
    }

    @NotNull
    public final String getDialogRemove() {
        return this.dialogRemove;
    }

    @NotNull
    public final String getDialogTitle() {
        return this.dialogTitle;
    }

    @NotNull
    public final String getItemRemove() {
        return this.itemRemove;
    }

    public int hashCode() {
        return (((((((((((this.dialogIconDismiss.hashCode() * 31) + this.dialogTitle.hashCode()) * 31) + this.dialogCancel.hashCode()) * 31) + this.dialogRemove.hashCode()) * 31) + this.itemRemove.hashCode()) * 31) + this.accessibilityForRemoveButton.hashCode()) * 31) + this.accessibilityForDismissButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileCheckoutSwipeableBagItemCopy(dialogIconDismiss=" + this.dialogIconDismiss + ", dialogTitle=" + this.dialogTitle + ", dialogCancel=" + this.dialogCancel + ", dialogRemove=" + this.dialogRemove + ", itemRemove=" + this.itemRemove + ", accessibilityForRemoveButton=" + this.accessibilityForRemoveButton + ", accessibilityForDismissButton=" + this.accessibilityForDismissButton + ")";
    }
}
