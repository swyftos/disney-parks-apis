package p004q8;

import androidx.compose.animation.h;
import androidx.compose.animation.j;
import androidx.view.f0;
import androidx.view.m2;
import androidx.view.n2;
import androidx.view.o1;
import androidx.view.u1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import y.u;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@m2.b("navigation")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lq8/d;", "Landroidx/navigation/u1;", "Landroidx/navigation/n2;", "navigatorProvider", "<init>", "(Landroidx/navigation/n2;)V", "Landroidx/navigation/o1;", com.baidu.mapsdkplatform.comapi.d.a, "()Landroidx/navigation/o1;", "a", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d extends u1 {

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005RB\u0010\u0012\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011RB\u0010\u0017\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0011RB\u0010\u001b\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011RB\u0010\u001f\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0011RB\u0010$\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\r\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011¨\u0006%"}, d2 = {"Lq8/d$a;", "Landroidx/navigation/o1;", "Landroidx/navigation/m2;", "navGraphNavigator", "<init>", "(Landroidx/navigation/m2;)V", "Lkotlin/Function1;", "Landroidx/compose/animation/d;", "Landroidx/navigation/f0;", "Landroidx/compose/animation/h;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lkotlin/ExtensionFunctionType;", "j", "Lkotlin/jvm/functions/Function1;", "c0", "()Lkotlin/jvm/functions/Function1;", "setEnterTransition$navigation_compose_release", "(Lkotlin/jvm/functions/Function1;)V", "enterTransition", "Landroidx/compose/animation/j;", "k", "d0", "setExitTransition$navigation_compose_release", "exitTransition", "l", "e0", "setPopEnterTransition$navigation_compose_release", "popEnterTransition", "m", "f0", "setPopExitTransition$navigation_compose_release", "popExitTransition", "Ly/u;", "n", "g0", "setSizeTransform$navigation_compose_release", "sizeTransform", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends o1 {

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private Function1<androidx.compose.animation.d<f0>, h> enterTransition;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private Function1<androidx.compose.animation.d<f0>, j> exitTransition;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private Function1<androidx.compose.animation.d<f0>, h> popEnterTransition;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private Function1<androidx.compose.animation.d<f0>, j> popExitTransition;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private Function1<androidx.compose.animation.d<f0>, u> sizeTransform;

        public a(m2<? extends o1> m2Var) {
            super(m2Var);
        }

        public final Function1<androidx.compose.animation.d<f0>, h> c0() {
            return this.enterTransition;
        }

        public final Function1<androidx.compose.animation.d<f0>, j> d0() {
            return this.exitTransition;
        }

        public final Function1<androidx.compose.animation.d<f0>, h> e0() {
            return this.popEnterTransition;
        }

        public final Function1<androidx.compose.animation.d<f0>, j> f0() {
            return this.popExitTransition;
        }

        public final Function1<androidx.compose.animation.d<f0>, u> g0() {
            return this.sizeTransform;
        }
    }

    public d(n2 n2Var) {
        super(n2Var);
    }

    @Override // androidx.view.u1, androidx.view.m2
    /* JADX INFO: renamed from: d */
    public o1 createDestination() {
        return new a(this);
    }
}
