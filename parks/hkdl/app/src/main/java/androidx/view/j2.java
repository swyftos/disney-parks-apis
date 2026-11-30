package androidx.view;

import android.app.Activity;
import android.view.View;
import androidx.core.app.a;
import com.baidu.mapsdkplatform.comapi.d;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, d2 = {"Landroidx/navigation/j2;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "viewId", "Landroidx/navigation/n0;", "c", "(Landroid/app/Activity;I)Landroidx/navigation/n0;", "Landroid/view/View;", "view", d.a, "(Landroid/view/View;)Landroidx/navigation/n0;", "controller", "", "i", "(Landroid/view/View;Landroidx/navigation/n0;)V", "e", "h", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j2 {
    public static final j2 a = new j2();

    private j2() {
    }

    @JvmStatic
    public static final n0 c(Activity activity, int viewId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewG = a.g(activity, viewId);
        Intrinsics.checkNotNullExpressionValue(viewG, "requireViewById(...)");
        n0 n0VarE = a.e(viewG);
        if (n0VarE != null) {
            return n0VarE;
        }
        throw new IllegalStateException("Activity " + activity + " does not have a NavController set on " + viewId);
    }

    @JvmStatic
    public static final n0 d(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        n0 n0VarE = a.e(view);
        if (n0VarE != null) {
            return n0VarE;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    private final n0 e(View view) {
        return (n0) SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.generateSequence(view, new Function1() { // from class: androidx.navigation.h2
            public final Object invoke(Object obj) {
                return j2.f((View) obj);
            }
        }), new Function1() { // from class: androidx.navigation.i2
            public final Object invoke(Object obj) {
                return j2.g((View) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View f(View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 g(View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        return a.h(view);
    }

    private final n0 h(View view) {
        Object tag = view.getTag(q2.a);
        if (tag instanceof WeakReference) {
            return (n0) ((WeakReference) tag).get();
        }
        if (tag instanceof n0) {
            return (n0) tag;
        }
        return null;
    }

    @JvmStatic
    public static final void i(View view, n0 controller) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTag(q2.a, controller);
    }
}
