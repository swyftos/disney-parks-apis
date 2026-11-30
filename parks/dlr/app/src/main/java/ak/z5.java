package ak;

import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;

/* JADX INFO: loaded from: classes13.dex */
public final class z5 extends Lambda implements Function1<q8, Unit> {
    public final /* synthetic */ int l;
    public final /* synthetic */ y6 p;
    public final /* synthetic */ Bitmap q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(int i, y6 y6Var, Bitmap bitmap) {
        super(1);
        this.l = i;
        this.p = y6Var;
        this.q = bitmap;
    }

    public final Object invoke(Object obj) throws JSONException {
        q8 q8Var = (q8) obj;
        Intrinsics.checkNotNullParameter(q8Var, "jsonView");
        int i = q8Var.g.getInt("y");
        if (i > this.l) {
            q8Var.g.remove("bmp");
        } else if (q8Var.g.getInt("height") + i > this.l) {
            int i2 = q8Var.g.getInt("x");
            Rect rect = new Rect(i2, i, q8Var.g.getInt("width") + i2, this.l);
            q8Var.g.put("height", rect.height());
            if (!rect.isEmpty() && q8Var.g.has("bmp")) {
                q8Var.g.put("bmp", y6.a(this.p, rect, this.q));
            }
        }
        return Unit.INSTANCE;
    }
}
