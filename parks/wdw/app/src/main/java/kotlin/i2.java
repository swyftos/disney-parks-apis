package kotlin;

import android.app.Activity;
import android.view.View;
import androidx.core.app.ActivityCompat;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, d2 = {"Lu8/i2;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroid/app/Activity;", "activity", ResidentOffersDataFactory.EMPTY_STRING, "viewId", "Lu8/n0;", "c", "(Landroid/app/Activity;I)Lu8/n0;", "Landroid/view/View;", "view", "d", "(Landroid/view/View;)Lu8/n0;", "controller", ResidentOffersDataFactory.EMPTY_STRING, "i", "(Landroid/view/View;Lu8/n0;)V", "e", "h", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i2 {

    @NotNull
    public static final i2 a = new i2();

    private i2() {
    }

    @JvmStatic
    @NotNull
    public static final n0 c(@NotNull Activity activity, int viewId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewRequireViewById = ActivityCompat.requireViewById(activity, viewId);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        n0 n0VarE = a.e(viewRequireViewById);
        if (n0VarE != null) {
            return n0VarE;
        }
        throw new IllegalStateException("Activity " + activity + " does not have a NavController set on " + viewId);
    }

    @JvmStatic
    @NotNull
    public static final n0 d(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        n0 n0VarE = a.e(view);
        if (n0VarE != null) {
            return n0VarE;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    private final n0 e(View view) {
        return (n0) SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.generateSequence(view, new Function1() { // from class: u8.g2
            public final Object invoke(Object obj) {
                return i2.f((View) obj);
            }
        }), new Function1() { // from class: u8.h2
            public final Object invoke(Object obj) {
                return i2.g((View) obj);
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
        Object tag = view.getTag(p2.nav_controller_view_tag);
        if (tag instanceof WeakReference) {
            return (n0) ((WeakReference) tag).get();
        }
        if (tag instanceof n0) {
            return (n0) tag;
        }
        return null;
    }

    @JvmStatic
    public static final void i(@NotNull View view, @Nullable n0 controller) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTag(p2.nav_controller_view_tag, controller);
    }
}
