package ak;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class yb extends r4<View> implements ViewTreeObserver.OnScrollChangedListener {

    public static final class a extends Lambda implements Function1<View, Unit> {
        public a() {
            super(1);
        }

        public final Object invoke(Object obj) {
            View view = (View) obj;
            Intrinsics.checkNotNullParameter(view, "$this$forView");
            view.getViewTreeObserver().removeOnScrollChangedListener(yb.this);
            return Unit.INSTANCE;
        }
    }

    public static final class b extends Lambda implements Function1<View, Integer> {
        public static final b l = new b();

        public b() {
            super(1);
        }

        public final Object invoke(Object obj) {
            View view = (View) obj;
            Intrinsics.checkNotNullParameter(view, "$this$forView");
            return Integer.valueOf(view.getScrollX());
        }
    }

    public static final class c extends Lambda implements Function1<View, Integer> {
        public static final c l = new c();

        public c() {
            super(1);
        }

        public final Object invoke(Object obj) {
            View view = (View) obj;
            Intrinsics.checkNotNullParameter(view, "$this$forView");
            return Integer.valueOf(view.getScrollY());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(@NotNull final View view, @NotNull gj.f fVar) {
        super(view, fVar);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fVar, "debouncer");
        view.post(new Runnable() { // from class: ak.xb
            @Override // java.lang.Runnable
            public final void run() {
                yb.n(view, this);
            }
        });
    }

    public static final void n(View view, yb ybVar) {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(ybVar, "this$0");
        view.getViewTreeObserver().addOnScrollChangedListener(ybVar);
        ybVar.getClass();
        ybVar.l(new r4.a(ybVar));
    }

    @Override // si.a
    public final void d() {
        l(new a());
    }

    @Override // si.a
    /* JADX INFO: renamed from: e */
    public final int getViewScrollX() {
        Integer num = (Integer) l(b.l);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // si.a
    public final int f() {
        Integer num = (Integer) l(c.l);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        l(new r4.a(this));
    }
}
