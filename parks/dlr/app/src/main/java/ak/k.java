package ak;

import android.graphics.Rect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class k extends Lambda implements Function1<Rect, String> {
    public final /* synthetic */ sg l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(sg sgVar) {
        super(1);
        this.l = sgVar;
    }

    public final Object invoke(Object obj) {
        Rect rect = (Rect) obj;
        Intrinsics.checkNotNullParameter(rect, "bounds");
        sg sgVar = this.l;
        int i = rect.left;
        int i2 = rect.top;
        return sgVar.c(i, i2, rect.right - i, rect.bottom - i2);
    }
}
