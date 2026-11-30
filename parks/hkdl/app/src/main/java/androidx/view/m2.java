package androidx.view;

import android.os.Bundle;
import androidx.view.k1;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u000267B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00028\u0000H&¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ=\u0010\u0017\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001c\u001a\u00028\u00002\u000e\u0010\u001f\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010 J\u001f\u0010$\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010$\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010&J\u0017\u0010'\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001eH\u0016¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020\u000b2\n\u0010#\u001a\u00060\u001dj\u0002`\u001eH\u0016¢\u0006\u0004\b)\u0010*R\u0016\u0010+\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R$\u00100\u001a\u00020\"2\u0006\u0010/\u001a\u00020\"8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u0010\n\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00068"}, d2 = {"Landroidx/navigation/m2;", "Landroidx/navigation/k1;", "D", "", "<init>", "()V", "", MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "(Ljava/lang/String;)V", "Landroidx/navigation/o2;", "state", "", "onAttach", "(Landroidx/navigation/o2;)V", "createDestination", "()Landroidx/navigation/k1;", "", "Landroidx/navigation/f0;", "entries", "Landroidx/navigation/y1;", "navOptions", "Landroidx/navigation/m2$a;", "navigatorExtras", "navigate", "(Ljava/util/List;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)V", "backStackEntry", "onLaunchSingleTop", "(Landroidx/navigation/f0;)V", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "(Landroidx/navigation/k1;Landroid/os/Bundle;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)Landroidx/navigation/k1;", "popUpTo", "", "savedState", "popBackStack", "(Landroidx/navigation/f0;Z)V", "()Z", "onSaveState", "()Landroid/os/Bundle;", "onRestoreState", "(Landroid/os/Bundle;)V", "_name", "Ljava/lang/String;", "_state", "Landroidx/navigation/o2;", "value", "isAttached", "Z", "getName$navigation_common_release", "()Ljava/lang/String;", "getState", "()Landroidx/navigation/o2;", "b", "a", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Navigator.kt\nandroidx/navigation/Navigator\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,260:1\n1317#2,2:261\n*S KotlinDebug\n*F\n+ 1 Navigator.kt\nandroidx/navigation/Navigator\n*L\n154#1:261,2\n*E\n"})
public abstract class m2<D extends k1> {
    private final String _name;
    private o2 _state;
    private boolean isAttached;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/navigation/m2$a;", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
    }

    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/navigation/m2$b;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "()Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(RetentionPolicy.RUNTIME)
    @kotlin.annotation.Retention(AnnotationRetention.RUNTIME)
    public @interface b {
        String value();
    }

    public m2() {
        this._name = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final f0 navigate$lambda$1(m2 m2Var, y1 y1Var, a aVar, f0 f0Var) {
        k1 k1VarNavigate;
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        k1 destination = f0Var.getDestination();
        if (destination == null) {
            destination = null;
        }
        if (destination == null || (k1VarNavigate = m2Var.navigate(destination, f0Var.b(), y1Var, aVar)) == null) {
            return null;
        }
        return Intrinsics.areEqual(k1VarNavigate, destination) ? f0Var : m2Var.getState().b(k1VarNavigate, k1VarNavigate.f(f0Var.b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onLaunchSingleTop$lambda$3(a2 a2Var) {
        Intrinsics.checkNotNullParameter(a2Var, "$this$navOptions");
        a2Var.g(true);
        return Unit.INSTANCE;
    }

    public abstract D createDestination();

    public final String getName$navigation_common_release() {
        String str = this._name;
        if (str != null) {
            return str;
        }
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        return StringsKt.removeSuffix(simpleName, "Navigator");
    }

    protected final o2 getState() {
        o2 o2Var = this._state;
        if (o2Var != null) {
            return o2Var;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    /* JADX INFO: renamed from: isAttached, reason: from getter */
    public final boolean getIsAttached() {
        return this.isAttached;
    }

    public k1 navigate(D destination, Bundle args, y1 navOptions, a navigatorExtras) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        return destination;
    }

    public void onAttach(o2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this._state = state;
        this.isAttached = true;
    }

    public void onLaunchSingleTop(f0 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        k1 destination = backStackEntry.getDestination();
        if (destination == null) {
            destination = null;
        }
        if (destination == null) {
            return;
        }
        navigate(destination, null, b2.a(new Function1() { // from class: androidx.navigation.k2
            public final Object invoke(Object obj) {
                return m2.onLaunchSingleTop$lambda$3((a2) obj);
            }
        }), null);
        getState().g(backStackEntry);
    }

    public void onRestoreState(Bundle savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
    }

    public Bundle onSaveState() {
        return null;
    }

    public boolean popBackStack() {
        return true;
    }

    public void navigate(List<f0> entries, final y1 navOptions, final a navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Iterator it = SequencesKt.filterNotNull(SequencesKt.map(CollectionsKt.asSequence(entries), new Function1() { // from class: androidx.navigation.l2
            public final Object invoke(Object obj) {
                return m2.navigate$lambda$1(this.a, navOptions, navigatorExtras, (f0) obj);
            }
        })).iterator();
        while (it.hasNext()) {
            getState().l((f0) it.next());
        }
    }

    public void popBackStack(f0 popUpTo, boolean savedState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        List list = (List) getState().c().getValue();
        if (!list.contains(popUpTo)) {
            throw new IllegalStateException(("popBackStack was called with " + popUpTo + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        f0 f0Var = null;
        while (popBackStack()) {
            f0Var = (f0) listIterator.previous();
            if (Intrinsics.areEqual(f0Var, popUpTo)) {
                break;
            }
        }
        if (f0Var != null) {
            getState().i(f0Var, savedState);
        }
    }

    public m2(String str) {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME);
        this._name = str;
    }
}
