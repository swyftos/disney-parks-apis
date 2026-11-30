package gq;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a9\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroid/animation/LayoutTransition;", "Landroid/view/ViewGroup;", "viewGroup", "Lkotlin/Function0;", "", "onStart", "onFinish", "c", "(Landroid/animation/LayoutTransition;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class h {

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J5\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\r\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"gq/h$a", "Landroid/animation/LayoutTransition$TransitionListener;", "Landroid/animation/LayoutTransition;", "transition", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "view", "", "transitionType", "", "startTransition", "(Landroid/animation/LayoutTransition;Landroid/view/ViewGroup;Landroid/view/View;I)V", "endTransition", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements LayoutTransition.TransitionListener {
        final /* synthetic */ Function0<Unit> $onFinish;
        final /* synthetic */ Function0<Unit> $onStart;
        final /* synthetic */ ViewGroup $viewGroup;

        a(Function0<Unit> function0, Function0<Unit> function1, ViewGroup viewGroup) {
            this.$onStart = function0;
            this.$onFinish = function1;
            this.$viewGroup = viewGroup;
        }

        @Override // android.animation.LayoutTransition.TransitionListener
        public void endTransition(LayoutTransition transition, ViewGroup container, View view, int transitionType) {
            this.$onFinish.invoke();
            ViewGroup viewGroup = this.$viewGroup;
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.enableTransitionType(4);
            viewGroup.setLayoutTransition(layoutTransition);
        }

        @Override // android.animation.LayoutTransition.TransitionListener
        public void startTransition(LayoutTransition transition, ViewGroup container, View view, int transitionType) {
            this.$onStart.invoke();
        }
    }

    public static final void c(LayoutTransition layoutTransition, ViewGroup viewGroup, Function0<Unit> function0, Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(layoutTransition, "<this>");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(function0, "onStart");
        Intrinsics.checkNotNullParameter(function1, "onFinish");
        layoutTransition.addTransitionListener(new a(function0, function1, viewGroup));
    }

    public static /* synthetic */ void d(LayoutTransition layoutTransition, ViewGroup viewGroup, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: gq.f
                public final Object invoke() {
                    return h.e();
                }
            };
        }
        if ((i & 4) != 0) {
            function1 = new Function0() { // from class: gq.g
                public final Object invoke() {
                    return h.f();
                }
            };
        }
        c(layoutTransition, viewGroup, function0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f() {
        return Unit.INSTANCE;
    }
}
