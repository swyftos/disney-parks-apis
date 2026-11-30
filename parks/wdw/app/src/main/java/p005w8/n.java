package p005w8;

import androidx.compose.ui.window.j;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.f0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k1;
import kotlin.l2;
import kotlin.y1;
import kotlinx.coroutines.flow.StateFlow;
import n1.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\b\u0007\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u001a\u0010\tR \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001f0\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001d¨\u0006%"}, d2 = {"Lw8/n;", "Lu8/l2;", "Lw8/n$b;", "<init>", "()V", "Lu8/f0;", "backStackEntry", ResidentOffersDataFactory.EMPTY_STRING, "q", "(Lu8/f0;)V", ResidentOffersDataFactory.EMPTY_STRING, "entries", "Lu8/y1;", "navOptions", "Lu8/l2$a;", "navigatorExtras", "g", "(Ljava/util/List;Lu8/y1;Lu8/l2$a;)V", "p", "()Lw8/n$b;", "popUpTo", ResidentOffersDataFactory.EMPTY_STRING, "savedState", "n", "(Lu8/f0;Z)V", "entry", "t", "Lkotlinx/coroutines/flow/StateFlow;", "r", "()Lkotlinx/coroutines/flow/StateFlow;", "backStack", ResidentOffersDataFactory.EMPTY_STRING, "s", "transitionInProgress", "d", "b", "a", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@l2.b("dialog")
@SourceDebugExtension({"SMAP\nDialogNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogNavigator.kt\nandroidx/navigation/compose/DialogNavigator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,89:1\n1863#2,2:90\n1872#2,3:92\n*S KotlinDebug\n*F\n+ 1 DialogNavigator.kt\nandroidx/navigation/compose/DialogNavigator\n*L\n55#1:90,2\n68#1:92,3\n*E\n"})
public final class n extends l2<b> {
    public static final int e = 8;

    public n() {
        super("dialog");
    }

    @Override // kotlin.l2
    public void g(@NotNull List<f0> entries, @Nullable y1 navOptions, @Nullable l2.a navigatorExtras) {
        Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            d().l((f0) it.next());
        }
    }

    @Override // kotlin.l2
    public void n(@NotNull f0 popUpTo, boolean savedState) {
        d().j(popUpTo, savedState);
        int iIndexOf = CollectionsKt.indexOf((Iterable) d().d().getValue(), popUpTo);
        int i = 0;
        for (Object obj : (Iterable) d().d().getValue()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            f0 f0Var = (f0) obj;
            if (i > iIndexOf) {
                t(f0Var);
            }
            i = i2;
        }
    }

    @Override // kotlin.l2
    @NotNull
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public b c() {
        return new b(this, null, c.a.a(), 2, null);
    }

    public final void q(@NotNull f0 backStackEntry) {
        n(backStackEntry, false);
    }

    @NotNull
    public final StateFlow<List<f0>> r() {
        return d().c();
    }

    @NotNull
    public final StateFlow<Set<f0>> s() {
        return d().d();
    }

    public final void t(@NotNull f0 entry) {
        d().f(entry);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lw8/n$b;", "Lu8/k1;", "Lu8/n;", "Lw8/n;", "navigator", "Landroidx/compose/ui/window/j;", "dialogProperties", "Lkotlin/Function1;", "Lu8/f0;", ResidentOffersDataFactory.EMPTY_STRING, "content", "<init>", "(Lw8/n;Landroidx/compose/ui/window/j;Lkotlin/jvm/functions/Function3;)V", "h", "Landroidx/compose/ui/window/j;", "G", "()Landroidx/compose/ui/window/j;", "i", "Lkotlin/jvm/functions/Function3;", "F", "()Lkotlin/jvm/functions/Function3;", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends k1 implements kotlin.n {

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        private final j dialogProperties;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        private final Function3<f0, m, Integer, Unit> content;

        public /* synthetic */ b(n nVar, j jVar, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(nVar, (i & 2) != 0 ? new j(false, false, false, 7, (DefaultConstructorMarker) null) : jVar, function3);
        }

        @NotNull
        public final Function3<f0, m, Integer, Unit> F() {
            return this.content;
        }

        @NotNull
        /* JADX INFO: renamed from: G, reason: from getter */
        public final j getDialogProperties() {
            return this.dialogProperties;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull n nVar, @NotNull j jVar, @NotNull Function3<? super f0, ? super m, ? super Integer, Unit> function3) {
            super(nVar);
            this.dialogProperties = jVar;
            this.content = function3;
        }
    }
}
