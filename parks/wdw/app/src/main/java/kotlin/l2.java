package kotlin;

import android.os.Bundle;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k1;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0016\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u00020-B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00028\u0000H&¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ=\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001c\u001a\u00028\u00002\u000e\u0010\u001f\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020#H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001eH\u0016¢\u0006\u0004\b)\u0010*J\u001b\u0010+\u001a\u00020\u000b2\n\u0010$\u001a\u00060\u001dj\u0002`\u001eH\u0016¢\u0006\u0004\b+\u0010,R\u0016\u0010/\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R$\u00106\u001a\u00020#2\u0006\u00103\u001a\u00020#8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b5\u0010(R\u0014\u0010\n\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Lu8/l2;", "Lu8/k1;", "D", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "name", "(Ljava/lang/String;)V", "Lu8/n2;", f.KEY_TRACK_STATE, ResidentOffersDataFactory.EMPTY_STRING, "i", "(Lu8/n2;)V", "c", "()Lu8/k1;", ResidentOffersDataFactory.EMPTY_STRING, "Lu8/f0;", "entries", "Lu8/y1;", "navOptions", "Lu8/l2$a;", "navigatorExtras", "g", "(Ljava/util/List;Lu8/y1;Lu8/l2$a;)V", "backStackEntry", "j", "(Lu8/f0;)V", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "f", "(Lu8/k1;Landroid/os/Bundle;Lu8/y1;Lu8/l2$a;)Lu8/k1;", "popUpTo", ResidentOffersDataFactory.EMPTY_STRING, "savedState", "n", "(Lu8/f0;Z)V", "o", "()Z", "m", "()Landroid/os/Bundle;", "l", "(Landroid/os/Bundle;)V", "a", "Ljava/lang/String;", "_name", "b", "Lu8/n2;", "_state", "value", "Z", "e", "isAttached", "d", "()Lu8/n2;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Navigator.kt\nandroidx/navigation/Navigator\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,260:1\n1317#2,2:261\n*S KotlinDebug\n*F\n+ 1 Navigator.kt\nandroidx/navigation/Navigator\n*L\n154#1:261,2\n*E\n"})
public abstract class l2<D extends k1> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final String _name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private n2 _state;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isAttached;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lu8/l2$a;", ResidentOffersDataFactory.EMPTY_STRING, "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
    }

    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, d2 = {"Lu8/l2$b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "value", "<init>", "(Ljava/lang/String;)V", "()Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(RetentionPolicy.RUNTIME)
    @kotlin.annotation.Retention(AnnotationRetention.RUNTIME)
    public @interface b {
        String value();
    }

    public l2() {
        this._name = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final f0 h(l2 l2Var, y1 y1Var, a aVar, f0 f0Var) {
        k1 k1VarF;
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        k1 destination = f0Var.getDestination();
        if (destination == null) {
            destination = null;
        }
        if (destination == null || (k1VarF = l2Var.f(destination, f0Var.b(), y1Var, aVar)) == null) {
            return null;
        }
        return Intrinsics.areEqual(k1VarF, destination) ? f0Var : l2Var.d().b(k1VarF, k1VarF.g(f0Var.b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(z1 z1Var) {
        Intrinsics.checkNotNullParameter(z1Var, "$this$navOptions");
        z1Var.d(true);
        return Unit.INSTANCE;
    }

    @NotNull
    public abstract D c();

    @NotNull
    protected final n2 d() {
        n2 n2Var = this._state;
        if (n2Var != null) {
            return n2Var;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsAttached() {
        return this.isAttached;
    }

    @Nullable
    public k1 f(@NotNull D destination, @Nullable Bundle args, @Nullable y1 navOptions, @Nullable a navigatorExtras) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        return destination;
    }

    public void g(@NotNull List<f0> entries, @Nullable final y1 navOptions, @Nullable final a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Iterator it = SequencesKt.filterNotNull(SequencesKt.map(CollectionsKt.asSequence(entries), new Function1() { // from class: u8.j2
            public final Object invoke(Object obj) {
                return l2.h(this.a, navOptions, navigatorExtras, (f0) obj);
            }
        })).iterator();
        while (it.hasNext()) {
            d().l((f0) it.next());
        }
    }

    public void i(@NotNull n2 state) {
        Intrinsics.checkNotNullParameter(state, f.KEY_TRACK_STATE);
        this._state = state;
        this.isAttached = true;
    }

    public void j(@NotNull f0 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        k1 destination = backStackEntry.getDestination();
        if (destination == null) {
            destination = null;
        }
        if (destination == null) {
            return;
        }
        f(destination, null, Function1.a(new Function1() { // from class: u8.k2
            public final Object invoke(Object obj) {
                return l2.k((z1) obj);
            }
        }), null);
        d().g(backStackEntry);
    }

    public void l(@NotNull Bundle savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
    }

    @Nullable
    public Bundle m() {
        return null;
    }

    public void n(@NotNull f0 popUpTo, boolean savedState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        List list = (List) d().c().getValue();
        if (!list.contains(popUpTo)) {
            throw new IllegalStateException(("popBackStack was called with " + popUpTo + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        f0 f0Var = null;
        while (o()) {
            f0Var = (f0) listIterator.previous();
            if (Intrinsics.areEqual(f0Var, popUpTo)) {
                break;
            }
        }
        if (f0Var != null) {
            d().i(f0Var, savedState);
        }
    }

    public boolean o() {
        return true;
    }

    public l2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this._name = str;
    }
}
