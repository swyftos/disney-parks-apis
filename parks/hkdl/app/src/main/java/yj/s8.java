package yj;

import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class s8 {
    public final a a = new a();
    public final Point b = new Point();

    public static class a {
        public final Rect a = new Rect();
        public float b;
    }

    public final a a(int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12) {
        boolean z;
        float f;
        a aVar = this.a;
        Rect rect = aVar.a;
        rect.left = i;
        rect.top = i2;
        int i13 = i + i3;
        rect.right = i13;
        int i14 = i2 + i4;
        rect.bottom = i14;
        boolean z2 = true;
        if (i < i5) {
            rect.left = i5;
            z = true;
        } else {
            z = false;
        }
        if (i2 < i10) {
            rect.top = i10;
            z = true;
        }
        int i15 = i5 + i11;
        if (i13 > i15) {
            rect.right = i15;
            z = true;
        }
        int i16 = i10 + i12;
        if (i14 > i16) {
            rect.bottom = i16;
        } else {
            z2 = z;
        }
        if (z2) {
            int i17 = i3 * i4;
            int iHeight = this.a.a.height() * rect.width();
            f = (i17 == 0 || iHeight == 0) ? 1.0f : iHeight / i17;
        } else {
            f = 0.0f;
        }
        aVar.b = f;
        return this.a;
    }
}
