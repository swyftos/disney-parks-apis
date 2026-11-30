package yj;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ni extends rh.a {
    public final int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni(Bitmap bitmap, int i) {
        super(bitmap, true);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.e = i;
    }

    @Override // yj.rh.a, yj.sg
    public final String c(int i, int i2, int i3, int i4) {
        return super.c(i, i2 + this.e, i3, i4);
    }
}
