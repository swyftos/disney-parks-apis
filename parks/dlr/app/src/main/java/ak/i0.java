package ak;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class i0 implements m6 {

    @NotNull
    public static final le c = new le(new ze());

    @Nullable
    public final String a;

    @NotNull
    public final String b;

    public i0(@NotNull View view) {
        String strA;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() != 0) {
            strA = wi.a(view, "null");
        } else {
            Object parent = view.getParent();
            View view2 = parent instanceof View ? (View) parent : null;
            strA = view2 != null ? wi.a(view2, null) : null;
        }
        this.a = strA;
        this.b = c.a(view);
    }

    @Override // ak.m6
    @NotNull
    public final String a() {
        return this.b;
    }
}
