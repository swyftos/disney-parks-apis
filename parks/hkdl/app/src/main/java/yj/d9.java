package yj;

import android.graphics.Paint;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d9 {
    public final lj a;
    public final ArrayList b;
    public int c;
    public final Paint d;

    public d9() {
        lj ljVar = new lj();
        Intrinsics.checkNotNullParameter(ljVar, "reusableBitmapProvider");
        this.a = ljVar;
        this.b = new ArrayList();
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        this.d = paint;
    }
}
