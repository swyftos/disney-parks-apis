package com.disney.wdpro.support.dashboard;

import android.graphics.Bitmap;
import android.util.Base64;
import com.couchbase.lite.internal.core.C4Constants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\b\u0007\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\u000e\u001a\u00020\u0007\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b$\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b(\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b)\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b*\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b+\u0010\u0017R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b,\u0010\u0017R\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010-\u001a\u0004\b.\u0010\u0019R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010/\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u00102R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Ljava/io/Serializable;", "", "imageRef", "Lcom/disney/wdpro/support/dashboard/ImageType;", "imageType", "placeHolderPeptasia", "", "placeHolderPeptasiaColor", "placeHolderPeptasiaColorHex", "placeHolderPeptasiaBackgroundColorHex", "placeHolderDrawable", "accessibilityText", "imageFallback", "loops", "Landroid/graphics/Bitmap;", "imageBitmap", "imageBitmapBase64", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageType;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILandroid/graphics/Bitmap;Ljava/lang/String;)V", "imageBitmapData", "()Landroid/graphics/Bitmap;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getImageRef", "Lcom/disney/wdpro/support/dashboard/ImageType;", "getImageType", "()Lcom/disney/wdpro/support/dashboard/ImageType;", "getPlaceHolderPeptasia", "Ljava/lang/Integer;", "getPlaceHolderPeptasiaColor", "()Ljava/lang/Integer;", "getPlaceHolderPeptasiaColorHex", "getPlaceHolderPeptasiaBackgroundColorHex", "getPlaceHolderDrawable", "getAccessibilityText", "getImageFallback", "I", "getLoops", "Landroid/graphics/Bitmap;", "getImageBitmap", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "getImageBitmapBase64", "setImageBitmapBase64", "(Ljava/lang/String;)V", "", "imageBit", "Lkotlin/Unit;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final /* data */ class ImageDefinition implements Serializable {
    private final String accessibilityText;
    private Unit imageBit;

    @JsonIgnoreProperties
    private Bitmap imageBitmap;
    private String imageBitmapBase64;
    private final String imageFallback;
    private final String imageRef;
    private final ImageType imageType;
    private final int loops;
    private final Integer placeHolderDrawable;
    private final String placeHolderPeptasia;
    private final String placeHolderPeptasiaBackgroundColorHex;
    private final Integer placeHolderPeptasiaColor;
    private final String placeHolderPeptasiaColorHex;

    @JsonCreator
    public ImageDefinition() {
        this(null, null, null, null, null, null, null, null, null, 0, null, null, 4095, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageDefinition)) {
            return false;
        }
        ImageDefinition imageDefinition = (ImageDefinition) other;
        return Intrinsics.areEqual(this.imageRef, imageDefinition.imageRef) && this.imageType == imageDefinition.imageType && Intrinsics.areEqual(this.placeHolderPeptasia, imageDefinition.placeHolderPeptasia) && Intrinsics.areEqual(this.placeHolderPeptasiaColor, imageDefinition.placeHolderPeptasiaColor) && Intrinsics.areEqual(this.placeHolderPeptasiaColorHex, imageDefinition.placeHolderPeptasiaColorHex) && Intrinsics.areEqual(this.placeHolderPeptasiaBackgroundColorHex, imageDefinition.placeHolderPeptasiaBackgroundColorHex) && Intrinsics.areEqual(this.placeHolderDrawable, imageDefinition.placeHolderDrawable) && Intrinsics.areEqual(this.accessibilityText, imageDefinition.accessibilityText) && Intrinsics.areEqual(this.imageFallback, imageDefinition.imageFallback) && this.loops == imageDefinition.loops && Intrinsics.areEqual(this.imageBitmap, imageDefinition.imageBitmap) && Intrinsics.areEqual(this.imageBitmapBase64, imageDefinition.imageBitmapBase64);
    }

    public int hashCode() {
        String str = this.imageRef;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.imageType.hashCode()) * 31;
        String str2 = this.placeHolderPeptasia;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.placeHolderPeptasiaColor;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.placeHolderPeptasiaColorHex;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.placeHolderPeptasiaBackgroundColorHex;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.placeHolderDrawable;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.accessibilityText;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.imageFallback;
        int iHashCode8 = (((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + Integer.hashCode(this.loops)) * 31;
        Bitmap bitmap = this.imageBitmap;
        int iHashCode9 = (iHashCode8 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str7 = this.imageBitmapBase64;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "ImageDefinition(imageRef=" + this.imageRef + ", imageType=" + this.imageType + ", placeHolderPeptasia=" + this.placeHolderPeptasia + ", placeHolderPeptasiaColor=" + this.placeHolderPeptasiaColor + ", placeHolderPeptasiaColorHex=" + this.placeHolderPeptasiaColorHex + ", placeHolderPeptasiaBackgroundColorHex=" + this.placeHolderPeptasiaBackgroundColorHex + ", placeHolderDrawable=" + this.placeHolderDrawable + ", accessibilityText=" + this.accessibilityText + ", imageFallback=" + this.imageFallback + ", loops=" + this.loops + ", imageBitmap=" + this.imageBitmap + ", imageBitmapBase64=" + this.imageBitmapBase64 + ")";
    }

    @JsonCreator
    public ImageDefinition(@JsonProperty("imageRef") String str, @JsonProperty("imageType") ImageType imageType, @JsonProperty("placeHolderPeptasia") String str2, @JsonProperty("placeHolderPeptasiaColor") Integer num, @JsonProperty("placeHolderPeptasiaColorHex") String str3, @JsonProperty("placeHolderPeptasiaBackgroundColorHex") String str4, @JsonProperty("placeHolderDrawable") Integer num2, @JsonProperty("accessibilityText") String str5, @JsonProperty("imageFallback") String str6, @JsonProperty("loops") int i, @JsonProperty("imageBitmap") Bitmap bitmap, @JsonProperty("imageBitmapBase64") String str7) {
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        this.imageRef = str;
        this.imageType = imageType;
        this.placeHolderPeptasia = str2;
        this.placeHolderPeptasiaColor = num;
        this.placeHolderPeptasiaColorHex = str3;
        this.placeHolderPeptasiaBackgroundColorHex = str4;
        this.placeHolderDrawable = num2;
        this.accessibilityText = str5;
        this.imageFallback = str6;
        this.loops = i;
        this.imageBitmap = bitmap;
        this.imageBitmapBase64 = str7;
        Unit unit = null;
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Bitmap bitmap2 = this.imageBitmap;
            Intrinsics.checkNotNull(bitmap2);
            bitmap2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            this.imageBitmapBase64 = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
            this.imageBitmap = null;
            unit = Unit.INSTANCE;
        }
        this.imageBit = unit;
    }

    public final String getImageRef() {
        return this.imageRef;
    }

    public /* synthetic */ ImageDefinition(String str, ImageType imageType, String str2, Integer num, String str3, String str4, Integer num2, String str5, String str6, int i, Bitmap bitmap, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? ImageType.STATIC : imageType, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : num2, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? 0 : i, (i2 & 1024) != 0 ? null : bitmap, (i2 & 2048) != 0 ? null : str7);
    }

    public final ImageType getImageType() {
        return this.imageType;
    }

    public final String getPlaceHolderPeptasia() {
        return this.placeHolderPeptasia;
    }

    public final String getPlaceHolderPeptasiaColorHex() {
        return this.placeHolderPeptasiaColorHex;
    }

    public final String getPlaceHolderPeptasiaBackgroundColorHex() {
        return this.placeHolderPeptasiaBackgroundColorHex;
    }

    public final Integer getPlaceHolderDrawable() {
        return this.placeHolderDrawable;
    }

    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    public final String getImageFallback() {
        return this.imageFallback;
    }

    public final int getLoops() {
        return this.loops;
    }

    public final Bitmap getImageBitmap() {
        return this.imageBitmap;
    }

    public final Bitmap imageBitmapData() {
        Bitmap bitmap = this.imageBitmap;
        if (bitmap != null) {
            return bitmap;
        }
        String str = this.imageBitmapBase64;
        if (str == null) {
            return null;
        }
        String strSubstring = str.substring(StringsKt.indexOf$default(str, ",", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        byte[] bArrDecode = Base64.decode(strSubstring, 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(imageData.substri…,\") + 1), Base64.DEFAULT)");
        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        this.imageBitmap = bitmapDecodeByteArray;
        return bitmapDecodeByteArray;
    }
}
