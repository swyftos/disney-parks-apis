package yj;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class dm extends Lambda implements Function1<View, Boolean> {
    public static final dm a = new dm();

    public dm() {
        super(1);
    }

    public final Object invoke(Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "it");
        return Boolean.valueOf(ej.g.h(view, "AppBarLayout"));
    }
}
