package ak;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class z implements vl {
    public static final boolean b(View view) {
        return view != null && view.isClickable();
    }

    @Override // ak.vl
    @Nullable
    public final dl a(@NotNull vl.a aVar) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(aVar, "request");
        w3<View> w3Var = aVar.a;
        x4.k kVar = new x4.k() { // from class: ak.y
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
