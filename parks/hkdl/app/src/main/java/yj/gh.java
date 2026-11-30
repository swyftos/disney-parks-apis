package yj;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class gh {
    public static gh e;
    public final uj a;
    public String b;
    public i0 c;
    public final aj.c d;

    public gh() {
        l1 l1Var = new l1(xc.f);
        Intrinsics.checkNotNullParameter(l1Var, "touchTargetDetector");
        uj ujVar = new uj(l1Var, 126);
        this.d = new aj.c("BridgeEventProcessor");
        this.a = ujVar;
    }

    public final void a(Activity activity, final String str) {
        this.d.f("findView: " + str);
        this.c = null;
        Window window = activity.getWindow();
        if (window == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        t4.k<View> kVar = xc.f;
        ka.a aVar = new ka.a() { // from class: yj.fh
            @Override // yj.ka.a
            public final void a(View view) {
                this.a.b(str, view);
            }
        };
        Intrinsics.checkNotNullParameter(aVar, "processor");
        Intrinsics.checkNotNullParameter(kVar, "viewFilter");
        new ka(aVar, kVar).a(viewGroup);
    }

    public final /* synthetic */ void b(String str, View view) {
        if (view.getClass().getName().contains(str)) {
            this.c = new i0(view);
        }
    }
}
