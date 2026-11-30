package yj;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class al {
    public static final aj.c b = new aj.c("AppBarHandler");
    public final kotlinx.coroutines.l0 a;

    public static final class a {
        public final WeakReference<View> a;
        public final WeakReference<View> b;
        public final int c;

        public a(WeakReference<View> weakReference, WeakReference<View> weakReference2, int i) {
            Intrinsics.checkNotNullParameter(weakReference, "appBarLayout");
            Intrinsics.checkNotNullParameter(weakReference2, "scrollContainer");
            this.a = weakReference;
            this.b = weakReference2;
            this.c = i;
        }
    }

    public al() {
        kotlinx.coroutines.p2 p2VarC = kotlinx.coroutines.g1.c();
        Intrinsics.checkNotNullParameter(p2VarC, "dispatcherMain");
        this.a = p2VarC;
    }

    public static final void b(al alVar, View view, boolean z) {
        alVar.getClass();
        if (Intrinsics.areEqual(view.getClass().getName(), "com.google.android.material.appbar.AppBarLayout")) {
            try {
                Class<?> cls = view.getClass();
                Class cls2 = Boolean.TYPE;
                cls.getMethod("setExpanded", cls2, cls2).invoke(view, Boolean.valueOf(z), Boolean.FALSE);
            } catch (NoSuchMethodException e) {
                wd.a(b, "Error while expanding/collapsing AppBarLayout", e);
            } catch (SecurityException e2) {
                wd.a(b, "Error while expanding/collapsing AppBarLayout", e2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    public final Object a(zd zdVar, t8 t8Var) {
        View view;
        Sequence sequenceA;
        Sequence sequenceFilter;
        View viewA = zdVar.a();
        ViewParent parent = viewA.getParent();
        Intrinsics.checkNotNullExpressionValue(parent, "view.parent");
        if (ej.g.h(parent, "CoordinatorLayout")) {
            ViewParent parent2 = viewA.getParent();
            ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup == null || (sequenceA = androidx.core.view.w0.a(viewGroup)) == null || (sequenceFilter = SequencesKt.filter(sequenceA, dm.a)) == null) {
                view = null;
            } else {
                view = (View) SequencesKt.firstOrNull(sequenceFilter);
            }
        } else {
            view = null;
        }
        if (view == null) {
            return null;
        }
        Object objG = kotlinx.coroutines.i.g(this.a, new om(view, viewA, this, null), t8Var);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : (a) objG;
    }
}
