package com.disney.hkdluilib.view.column;

import com.google.android.gms.vision.barcode.Barcode;
import j70.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BÙ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010\"\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001cJ\u0012\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b)\u0010(J\u0012\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b,\u0010&J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001cJ\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001cJ\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\u001cJ\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010\u001cJ\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010\u001cJ\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010\u001cJ\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010\u001cJè\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b4\u00105J\u0010\u00107\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b7\u0010\u001cJ\u0010\u00108\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b8\u0010(J\u001a\u0010;\u001a\u00020:2\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b;\u0010<R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010=\u001a\u0004\b>\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010=\u001a\u0004\b?\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010=\u001a\u0004\b@\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010=\u001a\u0004\bA\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010B\u001a\u0004\bC\u0010!R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010=\u001a\u0004\bD\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010=\u001a\u0004\bE\u0010\u001cR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010F\u001a\u0004\bG\u0010&R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010H\u001a\u0004\bI\u0010(R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010H\u001a\u0004\bJ\u0010(R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010K\u001a\u0004\bL\u0010+R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010F\u001a\u0004\bM\u0010&R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010=\u001a\u0004\bN\u0010\u001cR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010=\u001a\u0004\bO\u0010\u001cR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010=\u001a\u0004\bP\u0010\u001cR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010=\u001a\u0004\bQ\u0010\u001cR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010=\u001a\u0004\bR\u0010\u001cR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010=\u001a\u0004\bS\u0010\u001cR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010=\u001a\u0004\bT\u0010\u001c¨\u0006U"}, d2 = {"Lcom/disney/hkdluilib/view/column/OrderItemRowDisplayModel;", "", "", "name", "description1", "description2", "thumbnailUrl", "Lu3/h;", "thumbnailImageSizeDp", "quantity", "price", "", "styleImageRes", "styleImageWidthRes", "styleImageHeightRes", "", "styleLabel", "styleFontColorRes", "nameContentDescriptionValue", "description1ContentDescriptionValue", "description2ContentDescriptionValue", "thumbnailContentDescriptionValue", "quantityContentDescriptionValue", "priceContentDescriptionValue", "styleLabelContentDescriptionValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IILjava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5-D9Ej5fM", "()F", "component5", "component6", "component7", "component8", "()Ljava/lang/Integer;", "component9", "()I", "component10", "component11", "()Ljava/lang/CharSequence;", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy-GVfq81o", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IILjava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/hkdluilib/view/column/OrderItemRowDisplayModel;", "copy", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "getDescription1", "getDescription2", "getThumbnailUrl", "F", "getThumbnailImageSizeDp-D9Ej5fM", "getQuantity", "getPrice", "Ljava/lang/Integer;", "getStyleImageRes", "I", "getStyleImageWidthRes", "getStyleImageHeightRes", "Ljava/lang/CharSequence;", "getStyleLabel", "getStyleFontColorRes", "getNameContentDescriptionValue", "getDescription1ContentDescriptionValue", "getDescription2ContentDescriptionValue", "getThumbnailContentDescriptionValue", "getQuantityContentDescriptionValue", "getPriceContentDescriptionValue", "getStyleLabelContentDescriptionValue", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderItemRowDisplayModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderItemRowDisplayModel.kt\ncom/disney/hkdluilib/view/column/OrderItemRowDisplayModel\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,27:1\n113#2:28\n*S KotlinDebug\n*F\n+ 1 OrderItemRowDisplayModel.kt\ncom/disney/hkdluilib/view/column/OrderItemRowDisplayModel\n*L\n11#1:28\n*E\n"})
public final /* data */ class OrderItemRowDisplayModel {
    public static final int $stable = 8;
    private final String description1;
    private final String description1ContentDescriptionValue;
    private final String description2;
    private final String description2ContentDescriptionValue;
    private final String name;
    private final String nameContentDescriptionValue;
    private final String price;
    private final String priceContentDescriptionValue;
    private final String quantity;
    private final String quantityContentDescriptionValue;
    private final Integer styleFontColorRes;
    private final int styleImageHeightRes;
    private final Integer styleImageRes;
    private final int styleImageWidthRes;
    private final CharSequence styleLabel;
    private final String styleLabelContentDescriptionValue;
    private final String thumbnailContentDescriptionValue;
    private final float thumbnailImageSizeDp;
    private final String thumbnailUrl;

    public /* synthetic */ OrderItemRowDisplayModel(String str, String str2, String str3, String str4, float f, String str5, String str6, Integer num, int i, int i2, CharSequence charSequence, Integer num2, String str7, String str8, String str9, String str10, String str11, String str12, String str13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, f, str5, str6, num, i, i2, charSequence, num2, str7, str8, str9, str10, str11, str12, str13);
    }

    /* JADX INFO: renamed from: copy-GVfq81o$default, reason: not valid java name */
    public static /* synthetic */ OrderItemRowDisplayModel m95copyGVfq81o$default(OrderItemRowDisplayModel orderItemRowDisplayModel, String str, String str2, String str3, String str4, float f, String str5, String str6, Integer num, int i, int i2, CharSequence charSequence, Integer num2, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i3, Object obj) {
        String str14;
        String str15;
        String str16 = (i3 & 1) != 0 ? orderItemRowDisplayModel.name : str;
        String str17 = (i3 & 2) != 0 ? orderItemRowDisplayModel.description1 : str2;
        String str18 = (i3 & 4) != 0 ? orderItemRowDisplayModel.description2 : str3;
        String str19 = (i3 & 8) != 0 ? orderItemRowDisplayModel.thumbnailUrl : str4;
        float f2 = (i3 & 16) != 0 ? orderItemRowDisplayModel.thumbnailImageSizeDp : f;
        String str20 = (i3 & 32) != 0 ? orderItemRowDisplayModel.quantity : str5;
        String str21 = (i3 & 64) != 0 ? orderItemRowDisplayModel.price : str6;
        Integer num3 = (i3 & Barcode.ITF) != 0 ? orderItemRowDisplayModel.styleImageRes : num;
        int i4 = (i3 & 256) != 0 ? orderItemRowDisplayModel.styleImageWidthRes : i;
        int i5 = (i3 & Barcode.UPC_A) != 0 ? orderItemRowDisplayModel.styleImageHeightRes : i2;
        CharSequence charSequence2 = (i3 & Barcode.UPC_E) != 0 ? orderItemRowDisplayModel.styleLabel : charSequence;
        Integer num4 = (i3 & Barcode.PDF417) != 0 ? orderItemRowDisplayModel.styleFontColorRes : num2;
        String str22 = (i3 & Barcode.AZTEC) != 0 ? orderItemRowDisplayModel.nameContentDescriptionValue : str7;
        String str23 = (i3 & 8192) != 0 ? orderItemRowDisplayModel.description1ContentDescriptionValue : str8;
        String str24 = str16;
        String str25 = (i3 & 16384) != 0 ? orderItemRowDisplayModel.description2ContentDescriptionValue : str9;
        String str26 = (i3 & 32768) != 0 ? orderItemRowDisplayModel.thumbnailContentDescriptionValue : str10;
        String str27 = (i3 & 65536) != 0 ? orderItemRowDisplayModel.quantityContentDescriptionValue : str11;
        String str28 = (i3 & 131072) != 0 ? orderItemRowDisplayModel.priceContentDescriptionValue : str12;
        if ((i3 & 262144) != 0) {
            str15 = str28;
            str14 = orderItemRowDisplayModel.styleLabelContentDescriptionValue;
        } else {
            str14 = str13;
            str15 = str28;
        }
        return orderItemRowDisplayModel.m97copyGVfq81o(str24, str17, str18, str19, f2, str20, str21, num3, i4, i5, charSequence2, num4, str22, str23, str25, str26, str27, str15, str14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getStyleImageHeightRes() {
        return this.styleImageHeightRes;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CharSequence getStyleLabel() {
        return this.styleLabel;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getStyleFontColorRes() {
        return this.styleFontColorRes;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNameContentDescriptionValue() {
        return this.nameContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDescription1ContentDescriptionValue() {
        return this.description1ContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDescription2ContentDescriptionValue() {
        return this.description2ContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getThumbnailContentDescriptionValue() {
        return this.thumbnailContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getQuantityContentDescriptionValue() {
        return this.quantityContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPriceContentDescriptionValue() {
        return this.priceContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getStyleLabelContentDescriptionValue() {
        return this.styleLabelContentDescriptionValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription1() {
        return this.description1;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription2() {
        return this.description2;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: component5-D9Ej5fM, reason: not valid java name and from getter */
    public final float getThumbnailImageSizeDp() {
        return this.thumbnailImageSizeDp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getStyleImageRes() {
        return this.styleImageRes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getStyleImageWidthRes() {
        return this.styleImageWidthRes;
    }

    /* JADX INFO: renamed from: copy-GVfq81o, reason: not valid java name */
    public final OrderItemRowDisplayModel m97copyGVfq81o(String name, String description1, String description2, String thumbnailUrl, float thumbnailImageSizeDp, String quantity, String price, Integer styleImageRes, int styleImageWidthRes, int styleImageHeightRes, CharSequence styleLabel, Integer styleFontColorRes, String nameContentDescriptionValue, String description1ContentDescriptionValue, String description2ContentDescriptionValue, String thumbnailContentDescriptionValue, String quantityContentDescriptionValue, String priceContentDescriptionValue, String styleLabelContentDescriptionValue) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(quantity, "quantity");
        return new OrderItemRowDisplayModel(name, description1, description2, thumbnailUrl, thumbnailImageSizeDp, quantity, price, styleImageRes, styleImageWidthRes, styleImageHeightRes, styleLabel, styleFontColorRes, nameContentDescriptionValue, description1ContentDescriptionValue, description2ContentDescriptionValue, thumbnailContentDescriptionValue, quantityContentDescriptionValue, priceContentDescriptionValue, styleLabelContentDescriptionValue, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderItemRowDisplayModel)) {
            return false;
        }
        OrderItemRowDisplayModel orderItemRowDisplayModel = (OrderItemRowDisplayModel) other;
        return Intrinsics.areEqual(this.name, orderItemRowDisplayModel.name) && Intrinsics.areEqual(this.description1, orderItemRowDisplayModel.description1) && Intrinsics.areEqual(this.description2, orderItemRowDisplayModel.description2) && Intrinsics.areEqual(this.thumbnailUrl, orderItemRowDisplayModel.thumbnailUrl) && h.l(this.thumbnailImageSizeDp, orderItemRowDisplayModel.thumbnailImageSizeDp) && Intrinsics.areEqual(this.quantity, orderItemRowDisplayModel.quantity) && Intrinsics.areEqual(this.price, orderItemRowDisplayModel.price) && Intrinsics.areEqual(this.styleImageRes, orderItemRowDisplayModel.styleImageRes) && this.styleImageWidthRes == orderItemRowDisplayModel.styleImageWidthRes && this.styleImageHeightRes == orderItemRowDisplayModel.styleImageHeightRes && Intrinsics.areEqual(this.styleLabel, orderItemRowDisplayModel.styleLabel) && Intrinsics.areEqual(this.styleFontColorRes, orderItemRowDisplayModel.styleFontColorRes) && Intrinsics.areEqual(this.nameContentDescriptionValue, orderItemRowDisplayModel.nameContentDescriptionValue) && Intrinsics.areEqual(this.description1ContentDescriptionValue, orderItemRowDisplayModel.description1ContentDescriptionValue) && Intrinsics.areEqual(this.description2ContentDescriptionValue, orderItemRowDisplayModel.description2ContentDescriptionValue) && Intrinsics.areEqual(this.thumbnailContentDescriptionValue, orderItemRowDisplayModel.thumbnailContentDescriptionValue) && Intrinsics.areEqual(this.quantityContentDescriptionValue, orderItemRowDisplayModel.quantityContentDescriptionValue) && Intrinsics.areEqual(this.priceContentDescriptionValue, orderItemRowDisplayModel.priceContentDescriptionValue) && Intrinsics.areEqual(this.styleLabelContentDescriptionValue, orderItemRowDisplayModel.styleLabelContentDescriptionValue);
    }

    public final String getDescription1() {
        return this.description1;
    }

    public final String getDescription1ContentDescriptionValue() {
        return this.description1ContentDescriptionValue;
    }

    public final String getDescription2() {
        return this.description2;
    }

    public final String getDescription2ContentDescriptionValue() {
        return this.description2ContentDescriptionValue;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameContentDescriptionValue() {
        return this.nameContentDescriptionValue;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getPriceContentDescriptionValue() {
        return this.priceContentDescriptionValue;
    }

    public final String getQuantity() {
        return this.quantity;
    }

    public final String getQuantityContentDescriptionValue() {
        return this.quantityContentDescriptionValue;
    }

    public final Integer getStyleFontColorRes() {
        return this.styleFontColorRes;
    }

    public final int getStyleImageHeightRes() {
        return this.styleImageHeightRes;
    }

    public final Integer getStyleImageRes() {
        return this.styleImageRes;
    }

    public final int getStyleImageWidthRes() {
        return this.styleImageWidthRes;
    }

    public final CharSequence getStyleLabel() {
        return this.styleLabel;
    }

    public final String getStyleLabelContentDescriptionValue() {
        return this.styleLabelContentDescriptionValue;
    }

    public final String getThumbnailContentDescriptionValue() {
        return this.thumbnailContentDescriptionValue;
    }

    /* JADX INFO: renamed from: getThumbnailImageSizeDp-D9Ej5fM, reason: not valid java name */
    public final float m98getThumbnailImageSizeDpD9Ej5fM() {
        return this.thumbnailImageSizeDp;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.description1;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description2;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.thumbnailUrl.hashCode()) * 31) + h.m(this.thumbnailImageSizeDp)) * 31) + this.quantity.hashCode()) * 31;
        String str3 = this.price;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.styleImageRes;
        int iHashCode5 = (((((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.styleImageWidthRes)) * 31) + Integer.hashCode(this.styleImageHeightRes)) * 31;
        CharSequence charSequence = this.styleLabel;
        int iHashCode6 = (iHashCode5 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Integer num2 = this.styleFontColorRes;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.nameContentDescriptionValue;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.description1ContentDescriptionValue;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.description2ContentDescriptionValue;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.thumbnailContentDescriptionValue;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.quantityContentDescriptionValue;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.priceContentDescriptionValue;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.styleLabelContentDescriptionValue;
        return iHashCode13 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.description1;
        String str3 = this.description2;
        String str4 = this.thumbnailUrl;
        String strN = h.n(this.thumbnailImageSizeDp);
        String str5 = this.quantity;
        String str6 = this.price;
        Integer num = this.styleImageRes;
        int i = this.styleImageWidthRes;
        int i2 = this.styleImageHeightRes;
        CharSequence charSequence = this.styleLabel;
        return "OrderItemRowDisplayModel(name=" + str + ", description1=" + str2 + ", description2=" + str3 + ", thumbnailUrl=" + str4 + ", thumbnailImageSizeDp=" + strN + ", quantity=" + str5 + ", price=" + str6 + ", styleImageRes=" + num + ", styleImageWidthRes=" + i + ", styleImageHeightRes=" + i2 + ", styleLabel=" + ((Object) charSequence) + ", styleFontColorRes=" + this.styleFontColorRes + ", nameContentDescriptionValue=" + this.nameContentDescriptionValue + ", description1ContentDescriptionValue=" + this.description1ContentDescriptionValue + ", description2ContentDescriptionValue=" + this.description2ContentDescriptionValue + ", thumbnailContentDescriptionValue=" + this.thumbnailContentDescriptionValue + ", quantityContentDescriptionValue=" + this.quantityContentDescriptionValue + ", priceContentDescriptionValue=" + this.priceContentDescriptionValue + ", styleLabelContentDescriptionValue=" + this.styleLabelContentDescriptionValue + ")";
    }

    private OrderItemRowDisplayModel(String str, String str2, String str3, String str4, float f, String str5, String str6, Integer num, int i, int i2, CharSequence charSequence, Integer num2, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str4, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(str5, "quantity");
        this.name = str;
        this.description1 = str2;
        this.description2 = str3;
        this.thumbnailUrl = str4;
        this.thumbnailImageSizeDp = f;
        this.quantity = str5;
        this.price = str6;
        this.styleImageRes = num;
        this.styleImageWidthRes = i;
        this.styleImageHeightRes = i2;
        this.styleLabel = charSequence;
        this.styleFontColorRes = num2;
        this.nameContentDescriptionValue = str7;
        this.description1ContentDescriptionValue = str8;
        this.description2ContentDescriptionValue = str9;
        this.thumbnailContentDescriptionValue = str10;
        this.quantityContentDescriptionValue = str11;
        this.priceContentDescriptionValue = str12;
        this.styleLabelContentDescriptionValue = str13;
    }

    public /* synthetic */ OrderItemRowDisplayModel(String str, String str2, String str3, String str4, float f, String str5, String str6, Integer num, int i, int i2, CharSequence charSequence, Integer num2, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, str4, (i3 & 16) != 0 ? h.h(40) : f, str5, (i3 & 64) != 0 ? null : str6, (i3 & Barcode.ITF) != 0 ? null : num, (i3 & 256) != 0 ? d.margin_normal : i, (i3 & Barcode.UPC_A) != 0 ? d.margin_normal : i2, (i3 & Barcode.UPC_E) != 0 ? null : charSequence, (i3 & Barcode.PDF417) != 0 ? null : num2, (i3 & Barcode.AZTEC) != 0 ? null : str7, (i3 & 8192) != 0 ? null : str8, (i3 & 16384) != 0 ? null : str9, (32768 & i3) != 0 ? null : str10, (65536 & i3) != 0 ? null : str11, (131072 & i3) != 0 ? null : str12, (i3 & 262144) != 0 ? null : str13, null);
    }
}
