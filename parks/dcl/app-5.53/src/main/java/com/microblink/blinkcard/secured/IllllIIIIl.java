package com.microblink.blinkcard.secured;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.microblink.blinkcard.geometry.Point;
import com.microblink.blinkcard.geometry.Quadrilateral;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IllllIIIIl implements lIllIlIlII {
    public final Paint IlIllIlIIl;
    public final Paint llIIlIlIIl;

    public IllllIIIIl() {
        Paint paint = new Paint();
        this.llIIlIlIIl = paint;
        Paint paint2 = new Paint();
        this.IlIllIlIIl = paint2;
        paint.setStrokeWidth(5.0f);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setStyle(Paint.Style.FILL);
    }

    @Override // com.microblink.blinkcard.secured.lIllIlIlII
    public final Paint llIIlIlIIl() {
        return null;
    }

    @Override // com.microblink.blinkcard.secured.lIllIlIlII
    public final void llIIlIlIIl(Quadrilateral quadrilateral, Canvas canvas) {
        if (quadrilateral.isDefaultQuad()) {
            return;
        }
        int color = quadrilateral.getColor();
        this.llIIlIlIIl.setColor(color);
        this.IlIllIlIIl.setColor(color);
        this.IlIllIlIIl.setAlpha(Math.min(Color.alpha(color), 75));
        Point upperLeft = quadrilateral.getUpperLeft();
        Point upperRight = quadrilateral.getUpperRight();
        Point lowerLeft = quadrilateral.getLowerLeft();
        Point lowerRight = quadrilateral.getLowerRight();
        Path path = new Path();
        path.moveTo(upperLeft.getX(), upperLeft.getY());
        path.lineTo(upperRight.getX(), upperRight.getY());
        path.lineTo(lowerRight.getX(), lowerRight.getY());
        path.lineTo(lowerLeft.getX(), lowerLeft.getY());
        path.close();
        canvas.drawPath(path, this.llIIlIlIIl);
        canvas.drawPath(path, this.IlIllIlIIl);
    }
}
