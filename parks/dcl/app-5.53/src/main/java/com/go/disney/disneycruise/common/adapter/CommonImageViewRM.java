package com.go.disney.disneycruise.common.adapter;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CommonImageViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010+\u001a\u00020\u0003H\u0016R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b \u0010\u0017R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010#R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b$\u0010\u0017R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b%\u0010\u0017R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b&\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(¨\u0006,"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonImageViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "backgroundRes", "", "drawableRes", "bitmap", "Landroid/graphics/Bitmap;", "drawable", "Landroid/graphics/drawable/Drawable;", "scaleType", "Landroid/widget/ImageView$ScaleType;", Constants.WIDTH, Constants.HEIGHT, "marginTop", "marginBottom", "elevation", "imageUrl", "", "aspectRatio", "contentDescription", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/Bitmap;Landroid/graphics/drawable/Drawable;Landroid/widget/ImageView$ScaleType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDrawableRes", "getBitmap", "()Landroid/graphics/Bitmap;", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "getScaleType", "()Landroid/widget/ImageView$ScaleType;", "getWidth", "getHeight", "setHeight", "(Ljava/lang/Integer;)V", "getMarginTop", "getMarginBottom", "getElevation", "getImageUrl", "()Ljava/lang/String;", "getAspectRatio", "getContentDescription", "getViewType", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonImageViewRM implements RecyclerViewType {
    private final String aspectRatio;
    private final Integer backgroundRes;
    private final Bitmap bitmap;
    private final String contentDescription;
    private final Drawable drawable;
    private final Integer drawableRes;
    private final Integer elevation;
    private Integer height;
    private final String imageUrl;
    private final Integer marginBottom;
    private final Integer marginTop;
    private final ImageView.ScaleType scaleType;
    private final Integer width;

    public CommonImageViewRM() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public int getViewType() {
        return 125;
    }

    public CommonImageViewRM(Integer num, Integer num2, Bitmap bitmap, Drawable drawable, ImageView.ScaleType scaleType, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, String str, String str2, String str3) {
        this.backgroundRes = num;
        this.drawableRes = num2;
        this.bitmap = bitmap;
        this.drawable = drawable;
        this.scaleType = scaleType;
        this.width = num3;
        this.height = num4;
        this.marginTop = num5;
        this.marginBottom = num6;
        this.elevation = num7;
        this.imageUrl = str;
        this.aspectRatio = str2;
        this.contentDescription = str3;
    }

    public /* synthetic */ CommonImageViewRM(Integer num, Integer num2, Bitmap bitmap, Drawable drawable, ImageView.ScaleType scaleType, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : bitmap, (i & 8) != 0 ? null : drawable, (i & 16) != 0 ? null : scaleType, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : num4, (i & 128) != 0 ? null : num5, (i & 256) != 0 ? null : num6, (i & 512) != 0 ? null : num7, (i & 1024) != 0 ? null : str, (i & 2048) != 0 ? null : str2, (i & 4096) != 0 ? null : str3);
    }

    public final Integer getBackgroundRes() {
        return this.backgroundRes;
    }

    public final Integer getDrawableRes() {
        return this.drawableRes;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final Drawable getDrawable() {
        return this.drawable;
    }

    public final ImageView.ScaleType getScaleType() {
        return this.scaleType;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final Integer getMarginTop() {
        return this.marginTop;
    }

    public final Integer getMarginBottom() {
        return this.marginBottom;
    }

    public final Integer getElevation() {
        return this.elevation;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getAspectRatio() {
        return this.aspectRatio;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }
}
