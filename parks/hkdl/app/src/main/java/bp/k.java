package bp;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import android.view.Window;
import androidx.activity.EdgeToEdge;
import androidx.activity.y0;
import androidx.core.view.c0;
import androidx.core.view.k1;
import androidx.core.view.q0;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\n\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\"\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Landroid/app/Activity;", "", "g", "(Landroid/app/Activity;)V", "", "applyBottomInset", "d", "(Landroid/app/Activity;Z)V", "", "color", "h", "(Landroid/app/Activity;I)V", "DefaultLightScrim", "I", "getDefaultLightScrim", "()I", "DefaultDarkScrim", "getDefaultDarkScrim", "android-ref-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEdgeToEdgeExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdgeToEdgeExt.kt\ncom/disney/wdpro/commons/utils/EdgeToEdgeExtKt\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,93:1\n167#2,2:94\n*S KotlinDebug\n*F\n+ 1 EdgeToEdgeExt.kt\ncom/disney/wdpro/commons/utils/EdgeToEdgeExtKt\n*L\n35#1:94,2\n*E\n"})
public final class k {
    private static final int DefaultLightScrim = Color.argb(230, 255, 255, 255);
    private static final int DefaultDarkScrim = Color.argb(240, 27, 27, 27);

    @JvmOverloads
    public static final void c(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        e(activity, false, 1, null);
    }

    @JvmOverloads
    public static final void d(Activity activity, final boolean z) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        q0.y0(activity.findViewById(R.id.content), new c0() { // from class: bp.j
            public final k1 b(View view, k1 k1Var) {
                return k.f(z, view, k1Var);
            }
        });
    }

    public static /* synthetic */ void e(Activity activity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        d(activity, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1 f(boolean z, View view, k1 k1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(k1Var, "windowInsets");
        i4.e eVarG = k1Var.g(k1.r.i() | k1.r.c());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        view.setPadding(eVarG.a, eVarG.b, eVarG.c, z ? eVarG.d : 0);
        return k1Var;
    }

    public static final void g(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (activity instanceof androidx.activity.s) {
            EdgeToEdge.d((androidx.activity.s) activity, (y0) null, (y0) null, 3, (Object) null);
        }
    }

    public static final void h(final Activity activity, final int i) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        q0.y0(activity.getWindow().getDecorView(), new c0() { // from class: bp.i
            public final k1 b(View view, k1 k1Var) {
                return k.i(activity, i, view, k1Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1 i(Activity activity, int i, View view, k1 k1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(k1Var, "insets");
        boolean z = (activity.getResources().getConfiguration().uiMode & 48) == 32;
        i4.e eVarG = k1Var.g(k1.r.h());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        i4.e eVarG2 = k1Var.g(k1.r.g());
        Intrinsics.checkNotNullExpressionValue(eVarG2, "getInsets(...)");
        view.setBackground(new mo.a(i, -1, z ? DefaultDarkScrim : DefaultLightScrim, eVarG.b, eVarG2.d));
        Window window = activity.getWindow();
        window.setStatusBarContrastEnforced(true);
        window.setNavigationBarContrastEnforced(true);
        return k1Var;
    }
}
