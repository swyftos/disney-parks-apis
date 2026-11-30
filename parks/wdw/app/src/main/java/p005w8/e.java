package p005w8;

import androidx.compose.animation.d;
import androidx.compose.animation.h;
import androidx.compose.animation.j;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.f0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k1;
import kotlin.l2;
import kotlin.y1;
import kotlinx.coroutines.flow.StateFlow;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z.u;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\u00020\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0018R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lw8/e;", "Lu8/l2;", "Lw8/e$b;", "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "Lu8/f0;", "entries", "Lu8/y1;", "navOptions", "Lu8/l2$a;", "navigatorExtras", ResidentOffersDataFactory.EMPTY_STRING, "g", "(Ljava/util/List;Lu8/y1;Lu8/l2$a;)V", "p", "()Lw8/e$b;", "popUpTo", ResidentOffersDataFactory.EMPTY_STRING, "savedState", "n", "(Lu8/f0;Z)V", "entry", "t", "(Lu8/f0;)V", "s", "Ln1/b2;", "d", "Ln1/b2;", "r", "()Ln1/b2;", "isPop", "Lkotlinx/coroutines/flow/StateFlow;", "q", "()Lkotlinx/coroutines/flow/StateFlow;", "backStack", "e", "b", "a", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@l2.b("composable")
@SourceDebugExtension({"SMAP\nComposeNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeNavigator.kt\nandroidx/navigation/compose/ComposeNavigator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,142:1\n1863#2,2:143\n*S KotlinDebug\n*F\n+ 1 ComposeNavigator.kt\nandroidx/navigation/compose/ComposeNavigator\n*L\n57#1:143,2\n*E\n"})
public final class e extends l2<b> {
    public static final int f = 8;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final b2<Boolean> isPop;

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fR6\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0002\b\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010RB\u0010\u001a\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0011¢\u0006\u0002\b\u0007¢\u0006\u0002\b\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019RB\u0010\u001f\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0011¢\u0006\u0002\b\u0007¢\u0006\u0002\b\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0019RB\u0010#\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0011¢\u0006\u0002\b\u0007¢\u0006\u0002\b\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019RB\u0010'\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0011¢\u0006\u0002\b\u0007¢\u0006\u0002\b\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0015\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010\u0019RB\u0010,\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0012\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010\u0011¢\u0006\u0002\b\u0007¢\u0006\u0002\b\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0015\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\u0019¨\u0006-"}, d2 = {"Lw8/e$b;", "Lu8/k1;", "Lw8/e;", "navigator", "Lkotlin/Function2;", "Lz/b;", "Lu8/f0;", "Lkotlin/jvm/JvmSuppressWildcards;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Lw8/e;Lkotlin/jvm/functions/Function4;)V", "h", "Lkotlin/jvm/functions/Function4;", "F", "()Lkotlin/jvm/functions/Function4;", "Lkotlin/Function1;", "Landroidx/compose/animation/d;", "Landroidx/compose/animation/h;", "i", "Lkotlin/jvm/functions/Function1;", "G", "()Lkotlin/jvm/functions/Function1;", "L", "(Lkotlin/jvm/functions/Function1;)V", "enterTransition", "Landroidx/compose/animation/j;", "j", "H", "M", "exitTransition", "k", "I", "N", "popEnterTransition", "l", "J", "O", "popExitTransition", "Lz/u;", "m", "K", "P", "sizeTransform", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends k1 {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        private final Function4<z.b, f0, m, Integer, Unit> content;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @Nullable
        private Function1<d<f0>, h> enterTransition;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @Nullable
        private Function1<d<f0>, j> exitTransition;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @Nullable
        private Function1<d<f0>, h> popEnterTransition;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @Nullable
        private Function1<d<f0>, j> popExitTransition;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @Nullable
        private Function1<d<f0>, u> sizeTransform;

        public b(@NotNull e eVar, @NotNull Function4<? super z.b, f0, ? super m, ? super Integer, Unit> function4) {
            super(eVar);
            this.content = function4;
        }

        @NotNull
        public final Function4<z.b, f0, m, Integer, Unit> F() {
            return this.content;
        }

        @Nullable
        public final Function1<d<f0>, h> G() {
            return this.enterTransition;
        }

        @Nullable
        public final Function1<d<f0>, j> H() {
            return this.exitTransition;
        }

        @Nullable
        public final Function1<d<f0>, h> I() {
            return this.popEnterTransition;
        }

        @Nullable
        public final Function1<d<f0>, j> J() {
            return this.popExitTransition;
        }

        @Nullable
        public final Function1<d<f0>, u> K() {
            return this.sizeTransform;
        }

        public final void L(@Nullable Function1<d<f0>, h> function1) {
            this.enterTransition = function1;
        }

        public final void M(@Nullable Function1<d<f0>, j> function1) {
            this.exitTransition = function1;
        }

        public final void N(@Nullable Function1<d<f0>, h> function1) {
            this.popEnterTransition = function1;
        }

        public final void O(@Nullable Function1<d<f0>, j> function1) {
            this.popExitTransition = function1;
        }

        public final void P(@Nullable Function1<d<f0>, u> function1) {
            this.sizeTransform = function1;
        }
    }

    public e() {
        super("composable");
        this.isPop = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
    }

    @Override // kotlin.l2
    public void g(@NotNull List<f0> entries, @Nullable y1 navOptions, @Nullable l2.a navigatorExtras) {
        Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            d().m((f0) it.next());
        }
        this.isPop.setValue(Boolean.FALSE);
    }

    @Override // kotlin.l2
    public void n(@NotNull f0 popUpTo, boolean savedState) {
        d().j(popUpTo, savedState);
        this.isPop.setValue(Boolean.TRUE);
    }

    @Override // kotlin.l2
    @NotNull
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public b c() {
        return new b(this, p005w8.b.a.a());
    }

    @NotNull
    public final StateFlow<List<f0>> q() {
        return d().c();
    }

    @NotNull
    public final b2<Boolean> r() {
        return this.isPop;
    }

    public final void s(@NotNull f0 entry) {
        d().f(entry);
    }

    public final void t(@NotNull f0 entry) {
        d().k(entry);
    }
}
