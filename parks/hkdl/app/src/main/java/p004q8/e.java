package p004q8;

import androidx.compose.animation.h;
import androidx.compose.animation.j;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.view.f0;
import androidx.view.k1;
import androidx.view.m2;
import androidx.view.y1;
import com.baidu.mapsdkplatform.comapi.d;
import java.util.Iterator;
import java.util.List;
import k1.l3;
import k1.o1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import y.u;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002$\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\u00020\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0018R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lq8/e;", "Landroidx/navigation/m2;", "Lq8/e$b;", "<init>", "()V", "", "Landroidx/navigation/f0;", "entries", "Landroidx/navigation/y1;", "navOptions", "Landroidx/navigation/m2$a;", "navigatorExtras", "", "navigate", "(Ljava/util/List;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)V", "c", "()Lq8/e$b;", "popUpTo", "", "savedState", "popBackStack", "(Landroidx/navigation/f0;Z)V", "entry", "g", "(Landroidx/navigation/f0;)V", "f", "Lk1/o1;", "a", "Lk1/o1;", "e", "()Lk1/o1;", "isPop", "Lkotlinx/coroutines/flow/StateFlow;", d.a, "()Lkotlinx/coroutines/flow/StateFlow;", "backStack", "b", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@m2.b("composable")
@SourceDebugExtension({"SMAP\nComposeNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeNavigator.kt\nandroidx/navigation/compose/ComposeNavigator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,142:1\n1863#2,2:143\n*S KotlinDebug\n*F\n+ 1 ComposeNavigator.kt\nandroidx/navigation/compose/ComposeNavigator\n*L\n57#1:143,2\n*E\n"})
public final class e extends m2<b> {
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final o1<Boolean> isPop;

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fR6\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0002\b\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010RB\u0010\u001a\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0011¢\u0006\u0002\b\u0007¢\u0006\u0002\b\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019RB\u0010\u001f\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0011¢\u0006\u0002\b\u0007¢\u0006\u0002\b\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0019RB\u0010#\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0011¢\u0006\u0002\b\u0007¢\u0006\u0002\b\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019RB\u0010'\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0011¢\u0006\u0002\b\u0007¢\u0006\u0002\b\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010\u0019RB\u0010,\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010\u0011¢\u0006\u0002\b\u0007¢\u0006\u0002\b\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0015\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\u0019¨\u0006-"}, d2 = {"Lq8/e$b;", "Landroidx/navigation/k1;", "Lq8/e;", "navigator", "Lkotlin/Function2;", "Ly/b;", "Landroidx/navigation/f0;", "Lkotlin/jvm/JvmSuppressWildcards;", "", "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Lq8/e;Lkotlin/jvm/functions/Function4;)V", "h", "Lkotlin/jvm/functions/Function4;", "G", "()Lkotlin/jvm/functions/Function4;", "Lkotlin/Function1;", "Landroidx/compose/animation/d;", "Landroidx/compose/animation/h;", "i", "Lkotlin/jvm/functions/Function1;", "H", "()Lkotlin/jvm/functions/Function1;", "N", "(Lkotlin/jvm/functions/Function1;)V", "enterTransition", "Landroidx/compose/animation/j;", "j", "I", "O", "exitTransition", "k", "J", "P", "popEnterTransition", "l", "K", "Q", "popExitTransition", "Ly/u;", "m", "L", "R", "sizeTransform", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends k1 {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final Function4<y.b, f0, Composer, Integer, Unit> content;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private Function1<androidx.compose.animation.d<f0>, h> enterTransition;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private Function1<androidx.compose.animation.d<f0>, j> exitTransition;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private Function1<androidx.compose.animation.d<f0>, h> popEnterTransition;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private Function1<androidx.compose.animation.d<f0>, j> popExitTransition;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private Function1<androidx.compose.animation.d<f0>, u> sizeTransform;

        public b(e eVar, Function4<? super y.b, f0, ? super Composer, ? super Integer, Unit> function4) {
            super(eVar);
            this.content = function4;
        }

        public final Function4<y.b, f0, Composer, Integer, Unit> G() {
            return this.content;
        }

        public final Function1<androidx.compose.animation.d<f0>, h> H() {
            return this.enterTransition;
        }

        public final Function1<androidx.compose.animation.d<f0>, j> I() {
            return this.exitTransition;
        }

        public final Function1<androidx.compose.animation.d<f0>, h> J() {
            return this.popEnterTransition;
        }

        public final Function1<androidx.compose.animation.d<f0>, j> K() {
            return this.popExitTransition;
        }

        public final Function1<androidx.compose.animation.d<f0>, u> L() {
            return this.sizeTransform;
        }

        public final void N(Function1<androidx.compose.animation.d<f0>, h> function1) {
            this.enterTransition = function1;
        }

        public final void O(Function1<androidx.compose.animation.d<f0>, j> function1) {
            this.exitTransition = function1;
        }

        public final void P(Function1<androidx.compose.animation.d<f0>, h> function1) {
            this.popEnterTransition = function1;
        }

        public final void Q(Function1<androidx.compose.animation.d<f0>, j> function1) {
            this.popExitTransition = function1;
        }

        public final void R(Function1<androidx.compose.animation.d<f0>, u> function1) {
            this.sizeTransform = function1;
        }
    }

    public e() {
        super("composable");
        this.isPop = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
    }

    @Override // androidx.view.m2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b createDestination() {
        return new b(this, p004q8.b.a.a());
    }

    public final StateFlow<List<f0>> d() {
        return getState().c();
    }

    public final o1<Boolean> e() {
        return this.isPop;
    }

    public final void f(f0 entry) {
        getState().f(entry);
    }

    public final void g(f0 entry) {
        getState().k(entry);
    }

    @Override // androidx.view.m2
    public void navigate(List<f0> entries, y1 navOptions, m2.a navigatorExtras) {
        Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            getState().m((f0) it.next());
        }
        this.isPop.setValue(Boolean.FALSE);
    }

    @Override // androidx.view.m2
    public void popBackStack(f0 popUpTo, boolean savedState) {
        getState().j(popUpTo, savedState);
        this.isPop.setValue(Boolean.TRUE);
    }
}
