package yj;

import android.graphics.Rect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k extends Lambda implements Function1<Rect, String> {
    public final /* synthetic */ sg a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(sg sgVar) {
        super(1);
        this.a = sgVar;
    }

    public final Object invoke(Object obj) {
        Rect rect = (Rect) obj;
        Intrinsics.checkNotNullParameter(rect, "bounds");
        sg sgVar = this.a;
        int i = rect.left;
        int i2 = rect.top;
        return sgVar.c(i, i2, rect.right - i, rect.bottom - i2);
    }
}
