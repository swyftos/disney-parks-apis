package com.disney.wdpro.support.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.RoundedAvatarDrawable;
import com.disney.wdpro.support.views.ViewUtils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Request;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.Transformation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public class PicassoUtils {

    public static class CircleCropTransform implements Transformation {
        @Override // com.squareup.picasso.Transformation
        public String key() {
            return "circle";
        }

        @Override // com.squareup.picasso.Transformation
        public Bitmap transform(Bitmap bitmap) {
            int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin);
            if (bitmapCreateBitmap != bitmap) {
                bitmap.recycle();
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, iMin, bitmap.getConfig());
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            Paint paint = new Paint();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
            paint.setAntiAlias(true);
            float f = iMin / 2.0f;
            canvas.drawCircle(f, f, f, paint);
            bitmapCreateBitmap.recycle();
            return bitmapCreateBitmap2;
        }
    }

    private static void loadImageCache(Context context, String str, Drawable drawable, Transformation transformation, ImageView imageView) {
        Picasso.get().cancelRequest(imageView);
        Picasso.get().load(str).stableKey(str).placeholder(drawable).transform(transformation).into(imageView);
    }

    public static void loadImageExperience(Context context, String str, ImageView imageView) {
        Picasso.get().cancelRequest(imageView);
        loadImageCache(context, str, new RoundedAvatarDrawable(NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), R.drawable.ic_avatar_default_square)), ViewUtils.getCropCenterCircleTransform(), imageView);
    }

    public static void loadLocalDrawable(ImageView imageView, Request request) {
        Picasso.get().cancelRequest(imageView);
        RequestCreator requestCreatorLoad = Picasso.get().load(request.resourceId);
        Bitmap.Config config = request.config;
        if (config != null) {
            requestCreatorLoad.config(config);
        }
        int i = request.targetWidth;
        if (i != 0 || request.targetHeight != 0) {
            requestCreatorLoad.resize(i, request.targetHeight);
        }
        requestCreatorLoad.into(imageView);
    }

    public static void loadLocalDrawableRGB565(ImageView imageView, int i) {
        loadLocalDrawable(imageView, new Request.Builder(i).config(Bitmap.Config.RGB_565).build());
    }

    public static void loadProfileAvatar(Context context, String str, int i, ImageView imageView) {
        Picasso.get().cancelRequest(imageView);
        Picasso.get().load(str).placeholder(i).into(imageView);
    }
}
