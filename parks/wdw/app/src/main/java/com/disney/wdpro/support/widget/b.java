package com.disney.wdpro.support.widget;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ThumbnailUtils;
import com.squareup.picasso.Transformation;

/* JADX INFO: loaded from: classes12.dex */
public class b implements Transformation {
    public String key() {
        return "circle()";
    }

    public Bitmap transform(Bitmap bitmap) {
        Bitmap bitmapExtractThumbnail;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width != height) {
            int iMin = Math.min(width, height);
            bitmapExtractThumbnail = ThumbnailUtils.extractThumbnail(bitmap, iMin, iMin);
        } else {
            bitmapExtractThumbnail = bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapExtractThumbnail.getWidth(), bitmapExtractThumbnail.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmapExtractThumbnail.getWidth(), bitmapExtractThumbnail.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawOval(rectF, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmapExtractThumbnail, rect, rect, paint);
        if (bitmapCreateBitmap != bitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }
}
