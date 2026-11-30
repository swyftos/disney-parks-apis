package yj;

import android.graphics.Rect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class kc extends Lambda implements Function1<ma.a, Boolean> {
    public final /* synthetic */ Rect a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc(Rect rect) {
        super(1);
        this.a = rect;
    }

    public final Object invoke(Object obj) {
        ma.a aVar = (ma.a) obj;
        Intrinsics.checkNotNullParameter(aVar, "itemView");
        return Boolean.valueOf(aVar.c.bottom <= this.a.bottom);
    }
}
