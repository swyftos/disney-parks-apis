package l2;

import android.view.View;
import android.view.Window;
import androidx.compose.ui.window.k;
import androidx.core.view.f1;
import androidx.core.view.l1;
import androidx.core.view.n1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\b\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\t\" \u0010\u000f\u001a\u0004\u0018\u00010\n*\u00020\u00008@X\u0081\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Landroid/view/View;", "", "dimAmount", "Landroidx/core/view/n1;", "b", "(Landroid/view/View;F)Landroidx/core/view/n1;", "", "isVisible", "d", "(Landroid/view/View;ZF)Landroidx/core/view/n1;", "Landroidx/compose/ui/window/k;", "a", "(Landroid/view/View;)Landroidx/compose/ui/window/k;", "getDialogWindowProvider$annotations", "(Landroid/view/View;)V", "dialogWindowProvider", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f0 {
    @Nullable
    public static final k a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        k parent = view.getParent();
        if (parent instanceof k) {
            return parent;
        }
        return null;
    }

    @Nullable
    public static final n1 b(@NotNull View view, float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return d(view, false, f);
    }

    public static /* synthetic */ n1 c(View view, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return b(view, f);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final n1 d(View view, boolean z, float f) throws NoWhenBranchMatchedException {
        Window window;
        k kVarA = a(view);
        if (kVarA == null || (window = kVarA.getWindow()) == null) {
            return null;
        }
        window.setDimAmount(f);
        n1 n1VarB = f1.b(window, window.getDecorView());
        int i = 1;
        if (z) {
            n1VarB.f(l1.r.h());
            n1VarB.f(l1.r.g());
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            n1VarB.a(l1.r.h());
            n1VarB.a(l1.r.g());
            i = 2;
        }
        n1VarB.e(i);
        return n1VarB;
    }
}
