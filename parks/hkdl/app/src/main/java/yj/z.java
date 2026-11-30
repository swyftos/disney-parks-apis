package yj;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class z implements vl {
    public static final boolean b(View view) {
        return view != null && view.isClickable();
    }

    @Override // yj.vl
    public final dl a(vl.a aVar) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(aVar, "request");
        w3<View> w3Var = aVar.a;
        t4.k kVar = new t4.k() { // from class: yj.y
            public final boolean test(Object obj3) {
                return z.b((View) obj3);
            }
        };
        w3Var.getClass();
        Intrinsics.checkNotNullParameter(kVar, "filter");
        w3.a aVar2 = w3Var.b;
        while (true) {
            if (aVar2 == null) {
                obj = null;
                break;
            }
            obj = aVar2.a.get();
            if (obj != null && kVar.test(obj)) {
                break;
            }
            aVar2 = aVar2.c;
        }
        View view = (View) obj;
        if (view == null) {
            w3.a aVar3 = aVar.a.b;
            while (true) {
                if (aVar3 == null) {
                    obj2 = null;
                    break;
                }
                obj2 = aVar3.a.get();
                if (obj2 != null) {
                    break;
                }
                aVar3 = aVar3.c;
            }
            view = (View) obj2;
        }
        if (view != null) {
            return new dl(view, dl.d, (view.isClickable() && view.hasOnClickListeners()) ? false : true);
        }
        return null;
    }
}
