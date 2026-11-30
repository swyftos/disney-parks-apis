package ak;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ka {

    @NotNull
    public final a a;

    @NotNull
    public final x4.k<View> b;

    public interface a {
        void a(@NotNull View view);
    }

    public ka(a aVar, x4.k kVar) {
        this.a = aVar;
        this.b = kVar;
    }

    public final void a(@NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (this.b.test(viewGroup)) {
            return;
        }
        this.a.a(viewGroup);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                if (childAt instanceof ViewGroup) {
                    a((ViewGroup) childAt);
                } else if (!this.b.test(childAt)) {
                    a aVar = this.a;
                    Intrinsics.checkNotNullExpressionValue(childAt, "child");
                    aVar.a(childAt);
                }
            }
        }
    }
}
