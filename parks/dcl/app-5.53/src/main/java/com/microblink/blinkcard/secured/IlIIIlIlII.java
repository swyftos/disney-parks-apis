package com.microblink.blinkcard.secured;

import android.animation.ArgbEvaluator;
import android.animation.TypeEvaluator;
import com.microblink.blinkcard.view.viewfinder.points.PointSetView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIIIlIlII implements TypeEvaluator {
    public final ArgbEvaluator llIIlIlIIl = new ArgbEvaluator();

    public IlIIIlIlII(PointSetView pointSetView) {
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        IllIlllIll illIlllIll = (IllIlllIll) obj;
        IllIlllIll illIlllIll2 = (IllIlllIll) obj2;
        return new IllIlllIll(((Integer) this.llIIlIlIIl.evaluate(f, Integer.valueOf(illIlllIll.llIIlIlIIl), Integer.valueOf(illIlllIll2.llIIlIlIIl))).intValue(), ((Integer) this.llIIlIlIIl.evaluate(f, Integer.valueOf(illIlllIll.IlIllIlIIl), Integer.valueOf(illIlllIll2.IlIllIlIIl))).intValue());
    }
}
