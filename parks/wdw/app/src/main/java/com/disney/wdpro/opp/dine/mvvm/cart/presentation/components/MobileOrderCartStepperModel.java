package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003JN\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartStepperModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "minValue", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "maxValue", "currentValue", "onRemoveIcon", "itemName", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "increaseStepperEnabled", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(IIILjava/lang/Integer;Ljava/lang/String;Z)V", "getMinValue", "()I", "getMaxValue", "getCurrentValue", "getOnRemoveIcon", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getItemName", "()Ljava/lang/String;", "getIncreaseStepperEnabled", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(IIILjava/lang/Integer;Ljava/lang/String;Z)Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartStepperModel;", "equals", "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderCartStepperModel {
    public static final int $stable = 0;
    private final int currentValue;
    private final boolean increaseStepperEnabled;

    @Nullable
    private final String itemName;
    private final int maxValue;
    private final int minValue;

    @Nullable
    private final Integer onRemoveIcon;

    public MobileOrderCartStepperModel(int i, int i2, int i3, @Nullable Integer num, @Nullable String str, boolean z) {
        this.minValue = i;
        this.maxValue = i2;
        this.currentValue = i3;
        this.onRemoveIcon = num;
        this.itemName = str;
        this.increaseStepperEnabled = z;
    }

    public static /* synthetic */ MobileOrderCartStepperModel copy$default(MobileOrderCartStepperModel mobileOrderCartStepperModel, int i, int i2, int i3, Integer num, String str, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = mobileOrderCartStepperModel.minValue;
        }
        if ((i4 & 2) != 0) {
            i2 = mobileOrderCartStepperModel.maxValue;
        }
        if ((i4 & 4) != 0) {
            i3 = mobileOrderCartStepperModel.currentValue;
        }
        if ((i4 & 8) != 0) {
            num = mobileOrderCartStepperModel.onRemoveIcon;
        }
        if ((i4 & 16) != 0) {
            str = mobileOrderCartStepperModel.itemName;
        }
        if ((i4 & 32) != 0) {
            z = mobileOrderCartStepperModel.increaseStepperEnabled;
        }
        String str2 = str;
        boolean z2 = z;
        return mobileOrderCartStepperModel.copy(i, i2, i3, num, str2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMinValue() {
        return this.minValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxValue() {
        return this.maxValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCurrentValue() {
        return this.currentValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getOnRemoveIcon() {
        return this.onRemoveIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIncreaseStepperEnabled() {
        return this.increaseStepperEnabled;
    }

    @NotNull
    public final MobileOrderCartStepperModel copy(int minValue, int maxValue, int currentValue, @Nullable Integer onRemoveIcon, @Nullable String itemName, boolean increaseStepperEnabled) {
        return new MobileOrderCartStepperModel(minValue, maxValue, currentValue, onRemoveIcon, itemName, increaseStepperEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderCartStepperModel)) {
            return false;
        }
        MobileOrderCartStepperModel mobileOrderCartStepperModel = (MobileOrderCartStepperModel) other;
        return this.minValue == mobileOrderCartStepperModel.minValue && this.maxValue == mobileOrderCartStepperModel.maxValue && this.currentValue == mobileOrderCartStepperModel.currentValue && Intrinsics.areEqual(this.onRemoveIcon, mobileOrderCartStepperModel.onRemoveIcon) && Intrinsics.areEqual(this.itemName, mobileOrderCartStepperModel.itemName) && this.increaseStepperEnabled == mobileOrderCartStepperModel.increaseStepperEnabled;
    }

    public final int getCurrentValue() {
        return this.currentValue;
    }

    public final boolean getIncreaseStepperEnabled() {
        return this.increaseStepperEnabled;
    }

    @Nullable
    public final String getItemName() {
        return this.itemName;
    }

    public final int getMaxValue() {
        return this.maxValue;
    }

    public final int getMinValue() {
        return this.minValue;
    }

    @Nullable
    public final Integer getOnRemoveIcon() {
        return this.onRemoveIcon;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.minValue) * 31) + Integer.hashCode(this.maxValue)) * 31) + Integer.hashCode(this.currentValue)) * 31;
        Integer num = this.onRemoveIcon;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.itemName;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.increaseStepperEnabled);
    }

    @NotNull
    public String toString() {
        return "MobileOrderCartStepperModel(minValue=" + this.minValue + ", maxValue=" + this.maxValue + ", currentValue=" + this.currentValue + ", onRemoveIcon=" + this.onRemoveIcon + ", itemName=" + this.itemName + ", increaseStepperEnabled=" + this.increaseStepperEnabled + ")";
    }

    public /* synthetic */ MobileOrderCartStepperModel(int i, int i2, int i3, Integer num, String str, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? Integer.MIN_VALUE : i, (i4 & 2) != 0 ? Integer.MAX_VALUE : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? null : num, str, (i4 & 32) != 0 ? true : z);
    }
}
