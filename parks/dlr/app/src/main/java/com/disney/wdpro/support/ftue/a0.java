package com.disney.wdpro.support.ftue;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/ftue/a0;", "Lcom/disney/wdpro/support/ftue/c0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "", "startValue", "endValue", "Lkotlin/Function0;", "", "endListener", "Lj4/w;", "i", "(Landroid/view/View;FFLkotlin/jvm/functions/Function0;)Lj4/w;", "g", "(Landroid/view/View;FLkotlin/jvm/functions/Function0;)Lj4/w;", "k", "(Landroid/view/View;)F", "b", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "d", "Landroid/content/Context;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a0 extends c0 {
    public static final int IMAGE_PADDING = 40;
    public static final long START_DELAY = 100;

    @NotNull
    private final Context context;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/ftue/a0$b", "Lj4/e;", "Lj4/d;", "animation", "", "onAnimationEnd", "(Lj4/d;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends j4.e {
        final /* synthetic */ Function0<Unit> $endListener;

        b(Function0<Unit> function0) {
            this.$endListener = function0;
        }

        public void onAnimationEnd(j4.d animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            Function0<Unit> function0 = this.$endListener;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/ftue/a0$c", "Lj4/e;", "Lj4/d;", "animation", "", "onAnimationEnd", "(Lj4/d;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends j4.e {
        final /* synthetic */ Function0<Unit> $endListener;

        c(Function0<Unit> function0) {
            this.$endListener = function0;
        }

        public void onAnimationEnd(j4.d animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            Function0<Unit> function0 = this.$endListener;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/ftue/a0$d", "Lj4/e;", "Lj4/d;", "animation", "", "onAnimationEnd", "(Lj4/d;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends j4.e {
        final /* synthetic */ Function0<Unit> $endListener;

        d(Function0<Unit> function0) {
            this.$endListener = function0;
        }

        public void onAnimationEnd(j4.d animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            Function0<Unit> function0 = this.$endListener;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final j4.w g(View view, float endValue, Function0<Unit> endListener) {
        j4.r rVarH0 = j4.r.h0(view, View.Y, new float[]{endValue});
        Intrinsics.checkNotNullExpressionValue(rVarH0, "ofFloat(...)");
        rVarH0.u(new j4.g());
        rVarH0.c(new c(endListener));
        return rVarH0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ j4.w h(a0 a0Var, View view, float f, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return a0Var.g(view, f, function0);
    }

    private final j4.w i(View view, float startValue, float endValue, Function0<Unit> endListener) {
        view.setY(startValue);
        j4.r rVarH0 = j4.r.h0(view, View.Y, new float[]{endValue});
        Intrinsics.checkNotNullExpressionValue(rVarH0, "ofFloat(...)");
        rVarH0.u(new j4.s());
        rVarH0.c(new d(endListener));
        return rVarH0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ j4.w j(a0 a0Var, View view, float f, float f2, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        return a0Var.i(view, f, f2, function0);
    }

    @Override // com.disney.wdpro.support.ftue.c0
    public void b(@NotNull View view, @Nullable Function0<Unit> endListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        float fK = k(view);
        j4.d dVarJ = j(this, view, fK, 0.0f, null, 8, null);
        float f = this.context.getResources().getDisplayMetrics().density * 40;
        ImageView imageView = (ImageView) view.findViewById(h70.g.image);
        Intrinsics.checkNotNull(imageView);
        j4.d dVarJ2 = j(this, imageView, fK, f, null, 8, null);
        dVarJ2.X(100L);
        j4.f fVar = new j4.f();
        fVar.R(new j4.d[]{dVarJ, dVarJ2});
        fVar.c(new b(endListener));
        fVar.V(1000L);
        fVar.w();
    }

    @Override // com.disney.wdpro.support.ftue.c0
    public void d(@NotNull View view, @Nullable Function0<Unit> endListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        float fK = k(view);
        j4.d dVarH = h(this, view, fK, null, 4, null);
        ImageView imageView = (ImageView) view.findViewById(h70.g.image);
        Intrinsics.checkNotNull(imageView);
        j4.d dVarG = g(imageView, fK, endListener);
        dVarG.X(100L);
        j4.f fVar = new j4.f();
        fVar.R(new j4.d[]{dVarH, dVarG});
        fVar.V(1000L);
        fVar.w();
    }

    protected float k(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.measure(0, 0);
        return view.getMeasuredHeight();
    }
}
