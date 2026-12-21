package com.microblink.blinkcard.secured;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.microblink.blinkcard.geometry.Quadrilateral;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIIIIIllIl implements lIllIlIlII {
    public final Paint IlIllIlIIl;
    public final IlIllIIlIl llIIlIlIIl;

    public IIIIIIllIl(IlIllIIlIl ilIllIIlIl, Context context) {
        this.llIIlIlIIl = ilIllIIlIl;
        Paint paint = new Paint(1);
        this.IlIllIlIIl = paint;
        paint.setColor(-1);
        paint.setStrokeWidth((context.getResources().getDisplayMetrics().densityDpi + 49) / 50);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // com.microblink.blinkcard.secured.lIllIlIlII
    public final void llIIlIlIIl(Quadrilateral quadrilateral, Canvas canvas) {
        Quadrilateral quadrilateral2;
        IlIllIIlIl ilIllIIlIl = this.llIIlIlIIl;
        int i = IlIllllllI.llIIlIlIIl[ilIllIIlIl.llIIlIlIIl.ordinal()];
        if (i == 1) {
            quadrilateral2 = new Quadrilateral(quadrilateral.getUpperLeft(), quadrilateral.getUpperRight(), quadrilateral.getLowerLeft().operatorPlus(quadrilateral.getUpperLeft().operatorMinus(quadrilateral.getLowerLeft()).operatorMultiply(0.0f)), quadrilateral.getLowerRight().operatorPlus(quadrilateral.getUpperRight().operatorMinus(quadrilateral.getLowerRight()).operatorMultiply(0.0f)));
        } else if (i == 2) {
            quadrilateral2 = new Quadrilateral(quadrilateral.getUpperLeft().operatorPlus(quadrilateral.getLowerLeft().operatorMinus(quadrilateral.getUpperLeft()).operatorMultiply(0.0f)), quadrilateral.getUpperRight().operatorPlus(quadrilateral.getLowerRight().operatorMinus(quadrilateral.getUpperRight()).operatorMultiply(0.0f)), quadrilateral.getLowerLeft(), quadrilateral.getLowerRight());
        } else if (i == 3) {
            quadrilateral2 = new Quadrilateral(quadrilateral.getUpperLeft().operatorPlus(quadrilateral.getUpperRight().operatorMinus(quadrilateral.getUpperLeft()).operatorMultiply(0.0f)), quadrilateral.getUpperRight(), quadrilateral.getLowerLeft().operatorPlus(quadrilateral.getLowerRight().operatorMinus(quadrilateral.getLowerLeft()).operatorMultiply(0.0f)), quadrilateral.getLowerRight());
        } else if (i != 4) {
            quadrilateral2 = null;
            if (i == 5) {
                Log.e(ilIllIIlIl, "Illegal orientation set as current orientation!", new Object[0]);
            }
        } else {
            quadrilateral2 = new Quadrilateral(quadrilateral.getUpperLeft(), quadrilateral.getUpperRight().operatorPlus(quadrilateral.getUpperLeft().operatorMinus(quadrilateral.getUpperRight()).operatorMultiply(0.0f)), quadrilateral.getLowerLeft(), quadrilateral.getLowerRight().operatorPlus(quadrilateral.getLowerLeft().operatorMinus(quadrilateral.getLowerRight()).operatorMultiply(0.0f)));
        }
        Quadrilateral sortedQuad = quadrilateral2.getSortedQuad();
        canvas.drawRoundRect(new RectF(sortedQuad.getUpperLeft().getX(), sortedQuad.getUpperLeft().getY(), sortedQuad.getLowerRight().getX(), sortedQuad.getLowerRight().getY()), 30.0f, 30.0f, this.IlIllIlIIl);
    }

    @Override // com.microblink.blinkcard.secured.lIllIlIlII
    public final Paint llIIlIlIIl() {
        return this.IlIllIlIIl;
    }
}
