package com.disney.wdpro.support.util.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;
import com.disney.wdpro.support.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u001a$\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u001a$\u0010\r\u001a\u00020\u0001*\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¨\u0006\u000e"}, d2 = {"loadUri", "", "Landroid/widget/ImageView;", "uriData", "Lcom/disney/wdpro/support/util/glide/DisneyGlideRequestData;", "placeHolderD", "errorD", "loadUriWithDisneyStyle", "uri", "", "uriType", "Lcom/bumptech/glide/load/Transformation;", "Landroid/graphics/Bitmap;", "loadUriWithDisneySmallStyle", "disney-support-lib_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GlideUtilKt {
    public static final void loadUri(ImageView imageView, DisneyGlideRequestData uriData, DisneyGlideRequestData disneyGlideRequestData, DisneyGlideRequestData disneyGlideRequestData2) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(uriData, "uriData");
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RequestBuilder<Drawable> requestBuilderInitRequestBuilder = uriData.initRequestBuilder(context);
        if (disneyGlideRequestData != null) {
            Context context2 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            requestBuilderInitRequestBuilder = requestBuilderInitRequestBuilder.thumbnail(disneyGlideRequestData.initRequestBuilder(context2));
        }
        if (disneyGlideRequestData2 != null) {
            Context context3 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            requestBuilderInitRequestBuilder = requestBuilderInitRequestBuilder.error(disneyGlideRequestData2.initRequestBuilder(context3));
        }
        requestBuilderInitRequestBuilder.into(imageView);
    }

    public static /* synthetic */ void loadUri$default(ImageView imageView, DisneyGlideRequestData disneyGlideRequestData, DisneyGlideRequestData disneyGlideRequestData2, DisneyGlideRequestData disneyGlideRequestData3, int i, Object obj) {
        if ((i & 2) != 0) {
            disneyGlideRequestData2 = null;
        }
        if ((i & 4) != 0) {
            disneyGlideRequestData3 = null;
        }
        loadUri(imageView, disneyGlideRequestData, disneyGlideRequestData2, disneyGlideRequestData3);
    }

    public static final void loadUriWithDisneySmallStyle(ImageView imageView, Object obj, Transformation<Bitmap> uriType) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(uriType, "uriType");
        loadUri(imageView, new DisneyGlideRequestData(obj, new RequestOptions().transform(uriType)), new DisneyGlideRequestData(Integer.valueOf(R.drawable.image_mulan_placeholder_loading_small), new RequestOptions().dontTransform()), new DisneyGlideRequestData(Integer.valueOf(R.drawable.image_mulan_placeholder_error_small), new RequestOptions().dontTransform()));
    }

    public static /* synthetic */ void loadUriWithDisneySmallStyle$default(ImageView imageView, Object obj, Transformation transformation, int i, Object obj2) {
        if ((i & 2) != 0) {
            transformation = new CenterCrop();
        }
        loadUriWithDisneySmallStyle(imageView, obj, transformation);
    }

    public static final void loadUriWithDisneyStyle(ImageView imageView, Object obj, Transformation<Bitmap> uriType) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(uriType, "uriType");
        loadUri(imageView, new DisneyGlideRequestData(obj, new RequestOptions().transform(uriType)), new DisneyGlideRequestData(Integer.valueOf(R.drawable.image_mulan_placeholder_loading), new RequestOptions().dontTransform()), new DisneyGlideRequestData(Integer.valueOf(R.drawable.image_mulan_placeholder_error), new RequestOptions().dontTransform()));
    }

    public static /* synthetic */ void loadUriWithDisneyStyle$default(ImageView imageView, Object obj, Transformation transformation, int i, Object obj2) {
        if ((i & 2) != 0) {
            transformation = new CenterCrop();
        }
        loadUriWithDisneyStyle(imageView, obj, transformation);
    }
}
