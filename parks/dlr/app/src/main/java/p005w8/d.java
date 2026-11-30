package p005w8;

import androidx.compose.animation.h;
import androidx.compose.animation.j;
import kotlin.Metadata;
import kotlin.f0;
import kotlin.jvm.functions.Function1;
import kotlin.l2;
import kotlin.m2;
import kotlin.o1;
import kotlin.u1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z.u;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lw8/d;", "Lu8/u1;", "Lu8/m2;", "navigatorProvider", "<init>", "(Lu8/m2;)V", "Lu8/o1;", "q", "()Lu8/o1;", "a", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@l2.b("navigation")
public final class d extends u1 {

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005RB\u0010\u0012\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011RB\u0010\u0017\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0011RB\u0010\u001b\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011RB\u0010\u001f\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0011RB\u0010$\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u0006¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\r\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011¨\u0006%"}, d2 = {"Lw8/d$a;", "Lu8/o1;", "Lu8/l2;", "navGraphNavigator", "<init>", "(Lu8/l2;)V", "Lkotlin/Function1;", "Landroidx/compose/animation/d;", "Lu8/f0;", "Landroidx/compose/animation/h;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lkotlin/ExtensionFunctionType;", "j", "Lkotlin/jvm/functions/Function1;", "Z", "()Lkotlin/jvm/functions/Function1;", "setEnterTransition$navigation_compose_release", "(Lkotlin/jvm/functions/Function1;)V", "enterTransition", "Landroidx/compose/animation/j;", "k", "a0", "setExitTransition$navigation_compose_release", "exitTransition", "l", "c0", "setPopEnterTransition$navigation_compose_release", "popEnterTransition", "m", "d0", "setPopExitTransition$navigation_compose_release", "popExitTransition", "Lz/u;", "n", "e0", "setSizeTransform$navigation_compose_release", "sizeTransform", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends o1 {

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @Nullable
        private Function1<androidx.compose.animation.d<f0>, h> enterTransition;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @Nullable
        private Function1<androidx.compose.animation.d<f0>, j> exitTransition;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @Nullable
        private Function1<androidx.compose.animation.d<f0>, h> popEnterTransition;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @Nullable
        private Function1<androidx.compose.animation.d<f0>, j> popExitTransition;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @Nullable
        private Function1<androidx.compose.animation.d<f0>, u> sizeTransform;

        public a(@NotNull l2<? extends o1> l2Var) {
            super(l2Var);
        }

        @Nullable
        public final Function1<androidx.compose.animation.d<f0>, h> Z() {
            return this.enterTransition;
        }

        @Nullable
        public final Function1<androidx.compose.animation.d<f0>, j> a0() {
            return this.exitTransition;
        }

        @Nullable
        public final Function1<androidx.compose.animation.d<f0>, h> c0() {
            return this.popEnterTransition;
        }

        @Nullable
        public final Function1<androidx.compose.animation.d<f0>, j> d0() {
            return this.popExitTransition;
        }

        @Nullable
        public final Function1<androidx.compose.animation.d<f0>, u> e0() {
            return this.sizeTransform;
        }
    }

    public d(@NotNull m2 m2Var) {
        super(m2Var);
    }

    @Override // kotlin.u1, kotlin.l2
    @NotNull
    /* JADX INFO: renamed from: q */
    public o1 c() {
        return new a(this);
    }
}
