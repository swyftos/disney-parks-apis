package ak;

import android.graphics.Paint;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class d9 {

    @NotNull
    public final lj a;

    @NotNull
    public final ArrayList b;
    public int c;

    @NotNull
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
