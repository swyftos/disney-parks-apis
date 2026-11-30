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

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class CropCircleTransformation implements Transformation {
    @Override // com.squareup.picasso.Transformation
    public String key() {
        return "circle()";
    }

    @Override // com.squareup.picasso.Transformation
    public Bitmap transform(Bitmap originalBitmap) {
        Bitmap bitmapExtractThumbnail;
        int width = originalBitmap.getWidth();
        int height = originalBitmap.getHeight();
        if (width != height) {
            int iMin = Math.min(width, height);
            bitmapExtractThumbnail = ThumbnailUtils.extractThumbnail(originalBitmap, iMin, iMin);
        } else {
            bitmapExtractThumbnail = originalBitmap;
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
        if (bitmapCreateBitmap != originalBitmap) {
            originalBitmap.recycle();
        }
        return bitmapCreateBitmap;
    }
}
