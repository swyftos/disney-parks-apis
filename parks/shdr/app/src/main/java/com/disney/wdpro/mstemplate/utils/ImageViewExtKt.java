package com.disney.wdpro.mstemplate.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.disney.wdpro.mstemplate.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\b*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\n\u001a9\u0010\t\u001a\u00020\b*\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\r¨\u0006\u000e"}, d2 = {"Landroid/widget/ImageView;", "Landroid/graphics/Bitmap;", "bitmap", "", "isCenterCrop", "", "placeholderRes", "errorRes", "", "loadImage", "(Landroid/widget/ImageView;Landroid/graphics/Bitmap;ZII)V", "", "url", "(Landroid/widget/ImageView;Ljava/lang/String;ZII)V", "msTemplate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ImageViewExtKt {
    public static final void loadImage(ImageView imageView, Bitmap bitmap, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (bitmap == null) {
            return;
        }
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with(imageView).load(bitmap);
        Intrinsics.checkNotNullExpressionValue(requestBuilderLoad, "load(...)");
        if (z) {
            requestBuilderLoad = (RequestBuilder) requestBuilderLoad.centerCrop();
        }
        requestBuilderLoad.placeholder(i).error(i2).into(imageView);
    }

    public static final void loadImage(ImageView imageView, String str, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str == null) {
            return;
        }
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with(imageView).load(str);
        Intrinsics.checkNotNullExpressionValue(requestBuilderLoad, "load(...)");
        if (z) {
            requestBuilderLoad = (RequestBuilder) requestBuilderLoad.centerCrop();
        }
        requestBuilderLoad.placeholder(i).error(i2).into(imageView);
    }

    public static /* synthetic */ void loadImage$default(ImageView imageView, Bitmap bitmap, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = true;
        }
        if ((i3 & 4) != 0) {
            i = R.color.color_D3D3D3;
        }
        if ((i3 & 8) != 0) {
            i2 = R.color.color_D3D3D3;
        }
        loadImage(imageView, bitmap, z, i, i2);
    }

    public static /* synthetic */ void loadImage$default(ImageView imageView, String str, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = true;
        }
        if ((i3 & 4) != 0) {
            i = R.color.color_D3D3D3;
        }
        if ((i3 & 8) != 0) {
            i2 = R.color.color_D3D3D3;
        }
        loadImage(imageView, str, z, i, i2);
    }
}
