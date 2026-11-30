package com.disney.wdpro.support.util;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.squareup.picasso.Transformation;

/* JADX INFO: loaded from: classes3.dex */
public class CircleCropTransform implements Transformation {
    @Override // com.squareup.picasso.Transformation
    public Bitmap transform(Bitmap source) {
        int iMin = Math.min(source.getWidth(), source.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source, (source.getWidth() - iMin) / 2, (source.getHeight() - iMin) / 2, iMin, iMin);
        if (bitmapCreateBitmap != source) {
            source.recycle();
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, iMin, source.getConfig());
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

    @Override // com.squareup.picasso.Transformation
    public String key() {
        return MessagingConstants.ContentCard.UIKeys.CIRCLE;
    }
}
