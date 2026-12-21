package com.microblink.blinkcard.secured;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.microblink.blinkcard.geometry.Quadrilateral;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIlIlllIl implements lIllIlIlII {
    public final Paint llIIlIlIIl;

    public IlIlIlllIl() {
        this.llIIlIlIIl = null;
        Paint paint = new Paint();
        this.llIIlIlIIl = paint;
        paint.setAlpha(100);
    }

    @Override // com.microblink.blinkcard.secured.lIllIlIlII
    public final void llIIlIlIIl(Quadrilateral quadrilateral, Canvas canvas) {
        Paint paint = this.llIIlIlIIl;
        Path path = new Path();
        path.moveTo(quadrilateral.getUpperLeft().getX(), quadrilateral.getUpperLeft().getY());
        path.lineTo(canvas.getWidth(), 0.0f);
        path.lineTo(0.0f, 0.0f);
        path.lineTo(quadrilateral.getUpperRight().getX(), quadrilateral.getUpperRight().getY());
        canvas.drawPath(path, paint);
        Path path2 = new Path();
        path2.moveTo(quadrilateral.getUpperRight().getX(), quadrilateral.getUpperRight().getY());
        path2.lineTo(0.0f, 0.0f);
        path2.lineTo(0.0f, canvas.getHeight());
        path2.lineTo(quadrilateral.getLowerRight().getX(), quadrilateral.getLowerRight().getY());
        canvas.drawPath(path2, paint);
        Path path3 = new Path();
        path3.moveTo(quadrilateral.getLowerRight().getX(), quadrilateral.getLowerRight().getY());
        path3.lineTo(0.0f, canvas.getHeight());
        path3.lineTo(canvas.getWidth(), canvas.getHeight());
        path3.lineTo(quadrilateral.getLowerLeft().getX(), quadrilateral.getLowerLeft().getY());
        canvas.drawPath(path3, paint);
        Path path4 = new Path();
        path4.moveTo(quadrilateral.getLowerLeft().getX(), quadrilateral.getLowerLeft().getY());
        path4.lineTo(canvas.getWidth(), canvas.getHeight());
        path4.lineTo(canvas.getWidth(), 0.0f);
        path4.lineTo(quadrilateral.getUpperLeft().getX(), quadrilateral.getUpperLeft().getY());
        canvas.drawPath(path4, paint);
    }

    @Override // com.microblink.blinkcard.secured.lIllIlIlII
    public final Paint llIIlIlIIl() {
        return this.llIIlIlIIl;
    }
}
