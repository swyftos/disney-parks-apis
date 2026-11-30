package ak;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ni extends rh.a {
    public final int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni(@NotNull Bitmap bitmap, int i) {
        super(bitmap, true);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.e = i;
    }

    @Override // ak.rh.a, ak.sg
    @NotNull
    public final String c(int i, int i2, int i3, int i4) {
        return super.c(i, i2 + this.e, i3, i4);
    }
}
