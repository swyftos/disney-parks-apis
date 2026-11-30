package com.snap.camerakit.internal;

import android.graphics.Rect;
import com.looksery.sdk.LSCoreManagerWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k54 extends ec2 implements hc {
    public final /* synthetic */ lh4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k54(lh4 lh4Var) {
        super(0);
        this.b = lh4Var;
    }

    public static final void c(jd1 jd1Var, lh4 lh4Var, LSCoreManagerWrapper lSCoreManagerWrapper, Set set, i06 i06Var) {
        Rect[] rectArr;
        int i = 0;
        fu0.a.a("DefaultPresetProcessor", "setExternalImage " + jd1Var, new Object[0]);
        cj0 cj0Var = (cj0) jd1Var;
        lh4Var.getClass();
        if (cj0Var instanceof c90) {
            c90 c90Var = (c90) cj0Var;
            List<sj> list = c90Var.e;
            ArrayList arrayList = new ArrayList(t26.e(list, 10));
            for (sj sjVar : list) {
                float f = sjVar.c;
                int i2 = (int) (0.7f * f);
                float f2 = sjVar.d;
                int i3 = (int) (0.56f * f2);
                int i4 = (int) ((f2 * 0.1f) + ((c90Var.b - sjVar.b) - f2));
                int i5 = (int) (((f - i2) * 0.5f) + sjVar.a);
                arrayList.add(new Rect(i5, i4, i3 + i5, i2 + i4));
            }
            rectArr = (Rect[]) arrayList.toArray(new Rect[0]);
        } else {
            if (!(cj0Var instanceof vy)) {
                throw new vh3();
            }
            rectArr = new Rect[0];
        }
        String strA = i06Var.a();
        int i6 = kr4.a[cj0Var.a().ordinal()];
        int i7 = 1;
        if (i6 != 1) {
            i = 2;
            if (i6 != 2) {
                i7 = 3;
                if (i6 != 3) {
                    if (i6 != 4) {
                        throw new vh3();
                    }
                    i = i7;
                }
            } else {
                i = i7;
            }
        }
        lSCoreManagerWrapper.setExternalImage(strA, rectArr, i);
        lh4Var.c.c(i06Var.a(), set);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        lh4 lh4Var = this.b;
        gb2 gb2Var = lh4Var.a;
        jp2 jp2Var = new jp2(gb2Var, lh4Var);
        fu0.a.a("DefaultLensCore", "Created: " + jp2Var, new Object[0]);
        return new ju3(jp2Var, gb2Var, lh4Var);
    }
}
