package yj;

import android.view.View;
import android.webkit.WebView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class bd extends Lambda implements Function1<ri.b, Boolean> {
    public final /* synthetic */ lc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(lc lcVar) {
        super(1);
        this.a = lcVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    public final Object invoke(Object obj) {
        ri.b bVar = (ri.b) obj;
        Intrinsics.checkNotNullParameter(bVar, "it");
        boolean z = false;
        if (bVar instanceof k2) {
            lc lcVar = this.a;
            k2 k2Var = (k2) bVar;
            View view = k2Var.b;
            lcVar.getClass();
            if (lc.c(view)) {
                lc lcVar2 = this.a;
                View view2 = k2Var.b;
                lcVar2.getClass();
                Intrinsics.checkNotNullParameter(view2, "view");
                if (!(view2 instanceof WebView) && !ej.g.h(view2, "NavigationMenuView") && !StringsKt.startsWith$default("javaClass", "androidx.viewpager2.widget.ViewPager2", false, 2, (Object) null)) {
                    z = true;
                }
            }
        } else if (bVar.c() != null) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
