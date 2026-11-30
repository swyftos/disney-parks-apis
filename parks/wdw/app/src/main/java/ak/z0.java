package ak;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class z0 implements ka.a {
    public final /* synthetic */ w3<View> a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public z0(w3<View> w3Var, int i, int i2) {
        this.a = w3Var;
        this.b = i;
        this.c = i2;
    }

    @Override // ak.ka.a
    public final void a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getVisibility() == 0) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int width = view.getWidth();
            int height = view.getHeight();
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = this.b;
            int i4 = this.c;
            if (i3 < i || i3 > i + width || i4 < i2 || i4 > i2 + height || !androidx.core.view.r0.S(view) || gj.z.a.b(view)) {
                return;
            }
            w3<View> w3Var = this.a;
            w3.a aVar = w3Var.b;
            w3.a aVar2 = new w3.a(view);
            w3Var.b = aVar2;
            if (aVar == null) {
                w3Var.a = aVar2;
            } else {
                aVar2.c = aVar;
                aVar.b = aVar2;
            }
        }
    }
}
