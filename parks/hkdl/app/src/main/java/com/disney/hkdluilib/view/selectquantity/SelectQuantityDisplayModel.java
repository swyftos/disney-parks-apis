package com.disney.hkdluilib.view.selectquantity;

import com.disney.hkdluilib.R;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003Js\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\bHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016¨\u0006,"}, d2 = {"Lcom/disney/hkdluilib/view/selectquantity/SelectQuantityDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "plusButtonContentDescriptionValue", "minusButtonContentDescriptionValue", "quantityContentDescriptionValue", "defaultQuantity", "", "minQuantity", "maxQuantity", "containerWidthRes", "buttonSizeRes", "fontSizeRes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIII)V", "getId", "()Ljava/lang/String;", "getPlusButtonContentDescriptionValue", "getMinusButtonContentDescriptionValue", "getQuantityContentDescriptionValue", "getDefaultQuantity", "()I", "getMinQuantity", "getMaxQuantity", "getContainerWidthRes", "getButtonSizeRes", "getFontSizeRes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SelectQuantityDisplayModel {
    public static final int $stable = 0;
    private final int buttonSizeRes;
    private final int containerWidthRes;
    private final int defaultQuantity;
    private final int fontSizeRes;
    private final String id;
    private final int maxQuantity;
    private final int minQuantity;
    private final String minusButtonContentDescriptionValue;
    private final String plusButtonContentDescriptionValue;
    private final String quantityContentDescriptionValue;

    public SelectQuantityDisplayModel(String str, String str2, String str3, String str4, int i, int i2, int i3, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        this.id = str;
        this.plusButtonContentDescriptionValue = str2;
        this.minusButtonContentDescriptionValue = str3;
        this.quantityContentDescriptionValue = str4;
        this.defaultQuantity = i;
        this.minQuantity = i2;
        this.maxQuantity = i3;
        this.containerWidthRes = i4;
        this.buttonSizeRes = i5;
        this.fontSizeRes = i6;
    }

    public static /* synthetic */ SelectQuantityDisplayModel copy$default(SelectQuantityDisplayModel selectQuantityDisplayModel, String str, String str2, String str3, String str4, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = selectQuantityDisplayModel.id;
        }
        if ((i7 & 2) != 0) {
            str2 = selectQuantityDisplayModel.plusButtonContentDescriptionValue;
        }
        if ((i7 & 4) != 0) {
            str3 = selectQuantityDisplayModel.minusButtonContentDescriptionValue;
        }
        if ((i7 & 8) != 0) {
            str4 = selectQuantityDisplayModel.quantityContentDescriptionValue;
        }
        if ((i7 & 16) != 0) {
            i = selectQuantityDisplayModel.defaultQuantity;
        }
        if ((i7 & 32) != 0) {
            i2 = selectQuantityDisplayModel.minQuantity;
        }
        if ((i7 & 64) != 0) {
            i3 = selectQuantityDisplayModel.maxQuantity;
        }
        if ((i7 & Barcode.ITF) != 0) {
            i4 = selectQuantityDisplayModel.containerWidthRes;
        }
        if ((i7 & 256) != 0) {
            i5 = selectQuantityDisplayModel.buttonSizeRes;
        }
        if ((i7 & Barcode.UPC_A) != 0) {
            i6 = selectQuantityDisplayModel.fontSizeRes;
        }
        int i8 = i5;
        int i9 = i6;
        int i10 = i3;
        int i11 = i4;
        int i12 = i;
        int i13 = i2;
        return selectQuantityDisplayModel.copy(str, str2, str3, str4, i12, i13, i10, i11, i8, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getFontSizeRes() {
        return this.fontSizeRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlusButtonContentDescriptionValue() {
        return this.plusButtonContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMinusButtonContentDescriptionValue() {
        return this.minusButtonContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQuantityContentDescriptionValue() {
        return this.quantityContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDefaultQuantity() {
        return this.defaultQuantity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMinQuantity() {
        return this.minQuantity;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMaxQuantity() {
        return this.maxQuantity;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getContainerWidthRes() {
        return this.containerWidthRes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getButtonSizeRes() {
        return this.buttonSizeRes;
    }

    public final SelectQuantityDisplayModel copy(String id, String plusButtonContentDescriptionValue, String minusButtonContentDescriptionValue, String quantityContentDescriptionValue, int defaultQuantity, int minQuantity, int maxQuantity, int containerWidthRes, int buttonSizeRes, int fontSizeRes) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        return new SelectQuantityDisplayModel(id, plusButtonContentDescriptionValue, minusButtonContentDescriptionValue, quantityContentDescriptionValue, defaultQuantity, minQuantity, maxQuantity, containerWidthRes, buttonSizeRes, fontSizeRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectQuantityDisplayModel)) {
            return false;
        }
        SelectQuantityDisplayModel selectQuantityDisplayModel = (SelectQuantityDisplayModel) other;
        return Intrinsics.areEqual(this.id, selectQuantityDisplayModel.id) && Intrinsics.areEqual(this.plusButtonContentDescriptionValue, selectQuantityDisplayModel.plusButtonContentDescriptionValue) && Intrinsics.areEqual(this.minusButtonContentDescriptionValue, selectQuantityDisplayModel.minusButtonContentDescriptionValue) && Intrinsics.areEqual(this.quantityContentDescriptionValue, selectQuantityDisplayModel.quantityContentDescriptionValue) && this.defaultQuantity == selectQuantityDisplayModel.defaultQuantity && this.minQuantity == selectQuantityDisplayModel.minQuantity && this.maxQuantity == selectQuantityDisplayModel.maxQuantity && this.containerWidthRes == selectQuantityDisplayModel.containerWidthRes && this.buttonSizeRes == selectQuantityDisplayModel.buttonSizeRes && this.fontSizeRes == selectQuantityDisplayModel.fontSizeRes;
    }

    public final int getButtonSizeRes() {
        return this.buttonSizeRes;
    }

    public final int getContainerWidthRes() {
        return this.containerWidthRes;
    }

    public final int getDefaultQuantity() {
        return this.defaultQuantity;
    }

    public final int getFontSizeRes() {
        return this.fontSizeRes;
    }

    public final String getId() {
        return this.id;
    }

    public final int getMaxQuantity() {
        return this.maxQuantity;
    }

    public final int getMinQuantity() {
        return this.minQuantity;
    }

    public final String getMinusButtonContentDescriptionValue() {
        return this.minusButtonContentDescriptionValue;
    }

    public final String getPlusButtonContentDescriptionValue() {
        return this.plusButtonContentDescriptionValue;
    }

    public final String getQuantityContentDescriptionValue() {
        return this.quantityContentDescriptionValue;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.plusButtonContentDescriptionValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.minusButtonContentDescriptionValue;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.quantityContentDescriptionValue;
        return ((((((((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.defaultQuantity)) * 31) + Integer.hashCode(this.minQuantity)) * 31) + Integer.hashCode(this.maxQuantity)) * 31) + Integer.hashCode(this.containerWidthRes)) * 31) + Integer.hashCode(this.buttonSizeRes)) * 31) + Integer.hashCode(this.fontSizeRes);
    }

    public String toString() {
        return "SelectQuantityDisplayModel(id=" + this.id + ", plusButtonContentDescriptionValue=" + this.plusButtonContentDescriptionValue + ", minusButtonContentDescriptionValue=" + this.minusButtonContentDescriptionValue + ", quantityContentDescriptionValue=" + this.quantityContentDescriptionValue + ", defaultQuantity=" + this.defaultQuantity + ", minQuantity=" + this.minQuantity + ", maxQuantity=" + this.maxQuantity + ", containerWidthRes=" + this.containerWidthRes + ", buttonSizeRes=" + this.buttonSizeRes + ", fontSizeRes=" + this.fontSizeRes + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SelectQuantityDisplayModel(String str, String str2, String str3, String str4, int i, int i2, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i7 & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this(str, (i7 & 2) != 0 ? null : str2, (i7 & 4) != 0 ? null : str3, (i7 & 8) != 0 ? null : str4, (i7 & 16) != 0 ? 0 : i, i2, i3, (i7 & Barcode.ITF) != 0 ? R.dimen.select_quantity_container_small : i4, (i7 & 256) != 0 ? R.dimen.select_quantity_button_small : i5, (i7 & Barcode.UPC_A) != 0 ? R.dimen.select_quantity_font_small : i6);
    }
}
