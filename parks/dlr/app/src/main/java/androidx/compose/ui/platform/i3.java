package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/AbstractComposeView;", "view", "Landroidx/lifecycle/u;", "lifecycle", "Lkotlin/Function0;", "", "c", "(Landroidx/compose/ui/platform/AbstractComposeView;Landroidx/lifecycle/u;)Lkotlin/jvm/functions/Function0;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class i3 {

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.u f5837l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.b0 f5838p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.lifecycle.u uVar, androidx.lifecycle.b0 b0Var) {
            super(0);
            this.f5837l = uVar;
            this.f5838p = b0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m34invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m34invoke() {
            this.f5837l.d(this.f5838p);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> c(final AbstractComposeView abstractComposeView, androidx.lifecycle.u uVar) {
        if (uVar.b().compareTo(androidx.lifecycle.u.b.DESTROYED) > 0) {
            androidx.lifecycle.b0 b0Var = new androidx.lifecycle.b0() { // from class: androidx.compose.ui.platform.h3
                public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                    i3.d(abstractComposeView, e0Var, aVar);
                }
            };
            uVar.a(b0Var);
            return new a(uVar, b0Var);
        }
        throw new IllegalStateException(("Cannot configure " + abstractComposeView + " to disposeComposition at Lifecycle ON_DESTROY: " + uVar + "is already destroyed").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(AbstractComposeView abstractComposeView, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        if (aVar == androidx.lifecycle.u.a.ON_DESTROY) {
            abstractComposeView.disposeComposition();
        }
    }
}
