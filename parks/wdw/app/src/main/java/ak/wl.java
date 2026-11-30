package ak;

import android.view.WindowManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class wl extends Lambda implements Function0<WindowManager> {
    public final /* synthetic */ ml l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl(ml mlVar) {
        super(0);
        this.l = mlVar;
    }

    public final Object invoke() {
        Object systemService = this.l.a.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        return (WindowManager) systemService;
    }
}
