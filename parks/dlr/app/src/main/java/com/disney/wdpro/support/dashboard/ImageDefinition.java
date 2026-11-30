package com.disney.wdpro.support.dashboard;

import android.graphics.Bitmap;
import android.util.Base64;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0001\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u000e\u001a\u00020\b\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010-\u001a\u0004\u0018\u00010\u0010J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\bHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009a\u0001\u0010:\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u000e\u001a\u00020\b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020\bHÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0015\"\u0004\b(\u0010)R\u0012\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0004\n\u0002\u0010,¨\u0006B"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Ljava/io/Serializable;", "imageRef", "", "imageType", "Lcom/disney/wdpro/support/dashboard/ImageType;", "placeHolderPeptasia", "placeHolderPeptasiaColor", "", "placeHolderPeptasiaColorHex", "placeHolderPeptasiaBackgroundColorHex", "placeHolderDrawable", "accessibilityText", "imageFallback", "loops", "imageBitmap", "Landroid/graphics/Bitmap;", "imageBitmapBase64", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageType;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILandroid/graphics/Bitmap;Ljava/lang/String;)V", "getImageRef", "()Ljava/lang/String;", "getImageType", "()Lcom/disney/wdpro/support/dashboard/ImageType;", "getPlaceHolderPeptasia", "getPlaceHolderPeptasiaColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPlaceHolderPeptasiaColorHex", "getPlaceHolderPeptasiaBackgroundColorHex", "getPlaceHolderDrawable", "getAccessibilityText", "getImageFallback", "getLoops", "()I", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "getImageBitmapBase64", "setImageBitmapBase64", "(Ljava/lang/String;)V", "imageBit", "", "Lkotlin/Unit;", "imageBitmapData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageType;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILandroid/graphics/Bitmap;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "equals", "", "other", "", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final /* data */ class ImageDefinition implements Serializable {
    public static final int $stable = 8;

    @Nullable
    private final String accessibilityText;

    @Nullable
    private Unit imageBit;

    @JsonIgnoreProperties
    @Nullable
    private Bitmap imageBitmap;

    @Nullable
    private String imageBitmapBase64;

    @Nullable
    private final String imageFallback;

    @Nullable
    private final String imageRef;

    @NotNull
    private final ImageType imageType;
    private final int loops;

    @Nullable
    private final Integer placeHolderDrawable;

    @Nullable
    private final String placeHolderPeptasia;

    @Nullable
    private final String placeHolderPeptasiaBackgroundColorHex;

    @Nullable
    private final Integer placeHolderPeptasiaColor;

    @Nullable
    private final String placeHolderPeptasiaColorHex;

    @JsonCreator
    public ImageDefinition() {
        this(null, null, null, null, null, null, null, null, null, 0, null, null, 4095, null);
    }

    public static /* synthetic */ ImageDefinition copy$default(ImageDefinition imageDefinition, String str, ImageType imageType, String str2, Integer num, String str3, String str4, Integer num2, String str5, String str6, int i, Bitmap bitmap, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = imageDefinition.imageRef;
        }
        if ((i2 & 2) != 0) {
            imageType = imageDefinition.imageType;
        }
        if ((i2 & 4) != 0) {
            str2 = imageDefinition.placeHolderPeptasia;
        }
        if ((i2 & 8) != 0) {
            num = imageDefinition.placeHolderPeptasiaColor;
        }
        if ((i2 & 16) != 0) {
            str3 = imageDefinition.placeHolderPeptasiaColorHex;
        }
        if ((i2 & 32) != 0) {
            str4 = imageDefinition.placeHolderPeptasiaBackgroundColorHex;
        }
        if ((i2 & 64) != 0) {
            num2 = imageDefinition.placeHolderDrawable;
        }
        if ((i2 & 128) != 0) {
            str5 = imageDefinition.accessibilityText;
        }
        if ((i2 & 256) != 0) {
            str6 = imageDefinition.imageFallback;
        }
        if ((i2 & 512) != 0) {
            i = imageDefinition.loops;
        }
        if ((i2 & 1024) != 0) {
            bitmap = imageDefinition.imageBitmap;
        }
        if ((i2 & 2048) != 0) {
            str7 = imageDefinition.imageBitmapBase64;
        }
        Bitmap bitmap2 = bitmap;
        String str8 = str7;
        String str9 = str6;
        int i3 = i;
        Integer num3 = num2;
        String str10 = str5;
        String str11 = str3;
        String str12 = str4;
        return imageDefinition.copy(str, imageType, str2, num, str11, str12, num3, str10, str9, i3, bitmap2, str8);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageRef() {
        return this.imageRef;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getLoops() {
        return this.loops;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Bitmap getImageBitmap() {
        return this.imageBitmap;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getImageBitmapBase64() {
        return this.imageBitmapBase64;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageType getImageType() {
        return this.imageType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlaceHolderPeptasia() {
        return this.placeHolderPeptasia;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getPlaceHolderPeptasiaColor() {
        return this.placeHolderPeptasiaColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlaceHolderPeptasiaColorHex() {
        return this.placeHolderPeptasiaColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPlaceHolderPeptasiaBackgroundColorHex() {
        return this.placeHolderPeptasiaBackgroundColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getPlaceHolderDrawable() {
        return this.placeHolderDrawable;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getImageFallback() {
        return this.imageFallback;
    }

    @NotNull
    public final ImageDefinition copy(@JsonProperty("imageRef") @Nullable String imageRef, @JsonProperty("imageType") @NotNull ImageType imageType, @JsonProperty("placeHolderPeptasia") @Nullable String placeHolderPeptasia, @JsonProperty("placeHolderPeptasiaColor") @Nullable Integer placeHolderPeptasiaColor, @JsonProperty("placeHolderPeptasiaColorHex") @Nullable String placeHolderPeptasiaColorHex, @JsonProperty("placeHolderPeptasiaBackgroundColorHex") @Nullable String placeHolderPeptasiaBackgroundColorHex, @JsonProperty("placeHolderDrawable") @Nullable Integer placeHolderDrawable, @JsonProperty("accessibilityText") @Nullable String accessibilityText, @JsonProperty("imageFallback") @Nullable String imageFallback, @JsonProperty("loops") int loops, @JsonProperty("imageBitmap") @Nullable Bitmap imageBitmap, @JsonProperty("imageBitmapBase64") @Nullable String imageBitmapBase64) {
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        return new ImageDefinition(imageRef, imageType, placeHolderPeptasia, placeHolderPeptasiaColor, placeHolderPeptasiaColorHex, placeHolderPeptasiaBackgroundColorHex, placeHolderDrawable, accessibilityText, imageFallback, loops, imageBitmap, imageBitmapBase64);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageDefinition)) {
            return false;
        }
        ImageDefinition imageDefinition = (ImageDefinition) other;
        return Intrinsics.areEqual(this.imageRef, imageDefinition.imageRef) && this.imageType == imageDefinition.imageType && Intrinsics.areEqual(this.placeHolderPeptasia, imageDefinition.placeHolderPeptasia) && Intrinsics.areEqual(this.placeHolderPeptasiaColor, imageDefinition.placeHolderPeptasiaColor) && Intrinsics.areEqual(this.placeHolderPeptasiaColorHex, imageDefinition.placeHolderPeptasiaColorHex) && Intrinsics.areEqual(this.placeHolderPeptasiaBackgroundColorHex, imageDefinition.placeHolderPeptasiaBackgroundColorHex) && Intrinsics.areEqual(this.placeHolderDrawable, imageDefinition.placeHolderDrawable) && Intrinsics.areEqual(this.accessibilityText, imageDefinition.accessibilityText) && Intrinsics.areEqual(this.imageFallback, imageDefinition.imageFallback) && this.loops == imageDefinition.loops && Intrinsics.areEqual(this.imageBitmap, imageDefinition.imageBitmap) && Intrinsics.areEqual(this.imageBitmapBase64, imageDefinition.imageBitmapBase64);
    }

    @Nullable
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @Nullable
    public final Bitmap getImageBitmap() {
        return this.imageBitmap;
    }

    @Nullable
    public final String getImageBitmapBase64() {
        return this.imageBitmapBase64;
    }

    @Nullable
    public final String getImageFallback() {
        return this.imageFallback;
    }

    @Nullable
    public final String getImageRef() {
        return this.imageRef;
    }

    @NotNull
    public final ImageType getImageType() {
        return this.imageType;
    }

    public final int getLoops() {
        return this.loops;
    }

    @Nullable
    public final Integer getPlaceHolderDrawable() {
        return this.placeHolderDrawable;
    }

    @Nullable
    public final String getPlaceHolderPeptasia() {
        return this.placeHolderPeptasia;
    }

    @Nullable
    public final String getPlaceHolderPeptasiaBackgroundColorHex() {
        return this.placeHolderPeptasiaBackgroundColorHex;
    }

    @Nullable
    public final Integer getPlaceHolderPeptasiaColor() {
        return this.placeHolderPeptasiaColor;
    }

    @Nullable
    public final String getPlaceHolderPeptasiaColorHex() {
        return this.placeHolderPeptasiaColorHex;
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

    @Nullable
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
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        this.imageBitmap = bitmapDecodeByteArray;
        return bitmapDecodeByteArray;
    }

    public final void setImageBitmap(@Nullable Bitmap bitmap) {
        this.imageBitmap = bitmap;
    }

    public final void setImageBitmapBase64(@Nullable String str) {
        this.imageBitmapBase64 = str;
    }

    @NotNull
    public String toString() {
        return "ImageDefinition(imageRef=" + this.imageRef + ", imageType=" + this.imageType + ", placeHolderPeptasia=" + this.placeHolderPeptasia + ", placeHolderPeptasiaColor=" + this.placeHolderPeptasiaColor + ", placeHolderPeptasiaColorHex=" + this.placeHolderPeptasiaColorHex + ", placeHolderPeptasiaBackgroundColorHex=" + this.placeHolderPeptasiaBackgroundColorHex + ", placeHolderDrawable=" + this.placeHolderDrawable + ", accessibilityText=" + this.accessibilityText + ", imageFallback=" + this.imageFallback + ", loops=" + this.loops + ", imageBitmap=" + this.imageBitmap + ", imageBitmapBase64=" + this.imageBitmapBase64 + ")";
    }

    @JsonCreator
    public ImageDefinition(@JsonProperty("imageRef") @Nullable String str, @JsonProperty("imageType") @NotNull ImageType imageType, @JsonProperty("placeHolderPeptasia") @Nullable String str2, @JsonProperty("placeHolderPeptasiaColor") @Nullable Integer num, @JsonProperty("placeHolderPeptasiaColorHex") @Nullable String str3, @JsonProperty("placeHolderPeptasiaBackgroundColorHex") @Nullable String str4, @JsonProperty("placeHolderDrawable") @Nullable Integer num2, @JsonProperty("accessibilityText") @Nullable String str5, @JsonProperty("imageFallback") @Nullable String str6, @JsonProperty("loops") int i, @JsonProperty("imageBitmap") @Nullable Bitmap bitmap, @JsonProperty("imageBitmapBase64") @Nullable String str7) {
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

    public /* synthetic */ ImageDefinition(String str, ImageType imageType, String str2, Integer num, String str3, String str4, Integer num2, String str5, String str6, int i, Bitmap bitmap, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? ImageType.STATIC : imageType, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : num2, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? 0 : i, (i2 & 1024) != 0 ? null : bitmap, (i2 & 2048) != 0 ? null : str7);
    }
}
