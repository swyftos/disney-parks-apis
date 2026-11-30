package ak;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class dm extends Lambda implements Function1<View, Boolean> {
    public static final dm l = new dm();

    public dm() {
        super(1);
    }

    public final Object invoke(Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "it");
        return Boolean.valueOf(gj.g.h(view, "AppBarLayout"));
    }
}
