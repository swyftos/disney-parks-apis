package ak;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nOnDrawObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnDrawObserver.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewtreeobserver/OnDrawObserver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,131:1\n1#2:132\n1855#3,2:133\n*S KotlinDebug\n*F\n+ 1 OnDrawObserver.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewtreeobserver/OnDrawObserver\n*L\n115#1:133,2\n*E\n"})
public final class i6 implements ViewTreeObserver.OnPreDrawListener, di.b {

    @NotNull
    public final cj.c a;
    public bm b;
    public d5 c;

    @NotNull
    public final ArrayList d;

    @NotNull
    public WeakReference<Window> e;

    public i6() {
        cj.c cVar = new cj.c("OnDrawObserver");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.a = cVar;
        this.d = new ArrayList();
        this.e = new WeakReference<>(null);
    }

    public final ViewTreeObserver a() {
        View decorView;
        ViewTreeObserver viewTreeObserver;
        Window window = this.e.get();
        if (window != null) {
            decorView = window.getDecorView();
            if (!(decorView instanceof ViewGroup)) {
                this.a.f("Cannot get decor view from activity.");
                decorView = null;
            }
        } else {
            decorView = null;
        }
        if (decorView == null || (viewTreeObserver = decorView.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            return null;
        }
        return viewTreeObserver;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        try {
            d5 d5Var = this.c;
            d5 d5Var2 = null;
            if (d5Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onDrawListener");
                d5Var = null;
            }
            WeakReference<Window> weakReference = this.e;
            d5Var.getClass();
            Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
            d5Var.a = weakReference;
            bm bmVar = this.b;
            if (bmVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("throttleOperator");
                bmVar = null;
            }
            d5 d5Var3 = this.c;
            if (d5Var3 != null) {
                d5Var2 = d5Var3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("onDrawListener");
            }
            bmVar.getClass();
            Intrinsics.checkNotNullParameter(d5Var2, "runnable");
            bmVar.a(d5Var2, bmVar.c);
            Window window = this.e.get();
            if (window == null) {
                return true;
            }
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((w6) it.next()).a(window);
            }
            return true;
        } catch (Exception e) {
            wd.a(this.a, "Something went wrong with onPreDraw.", e);
            return true;
        }
    }
}
