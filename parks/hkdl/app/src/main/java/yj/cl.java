package yj;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class cl {
    public final ok a = new ok();

    public final boolean a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ok okVar = this.a;
        if (okVar == null) {
            return true;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        return okVar.a(applicationContext);
    }
}
