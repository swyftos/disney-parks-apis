package kotlin;

import android.os.Bundle;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.k;
import po0.s0;
import z8.c0;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0018\u0010\bJ\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\bJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u001b\u0010\bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\"R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040$0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\"R*\u0010.\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R#\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040!0/8\u0006¢\u0006\f\n\u0004\b*\u00100\u001a\u0004\b%\u00101R#\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040$0/8\u0006¢\u0006\f\n\u0004\b\u001a\u00100\u001a\u0004\b(\u00101¨\u00064"}, d2 = {"Lu8/n2;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lu8/f0;", "backStackEntry", ResidentOffersDataFactory.EMPTY_STRING, "l", "(Lu8/f0;)V", "m", "Lu8/k1;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "b", "(Lu8/k1;Landroid/os/Bundle;)Lu8/f0;", "popUpTo", ResidentOffersDataFactory.EMPTY_STRING, "saveState", "i", "(Lu8/f0;Z)V", "j", "g", "h", "entry", "f", "k", "Lz8/c0;", "a", "Lz8/c0;", "backStackLock", "Lpo0/d0;", ResidentOffersDataFactory.EMPTY_STRING, "Lpo0/d0;", "_backStack", ResidentOffersDataFactory.EMPTY_STRING, "c", "_transitionsInProgress", "value", "d", "Z", "e", "()Z", "n", "(Z)V", "isNavigating", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "backStack", "transitionsInProgress", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigatorState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigatorState.kt\nandroidx/navigation/NavigatorState\n+ 2 SynchronizedObject.kt\nandroidx/navigation/internal/SynchronizedObjectKt\n+ 3 SynchronizedObject.jvmCommon.kt\nandroidx/navigation/internal/SynchronizedObject_jvmCommonKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n38#2:220\n38#2:228\n38#2:249\n24#3:221\n24#3:229\n24#3:250\n1755#4,3:222\n1755#4,3:225\n967#4,7:230\n1755#4,3:237\n2632#4,3:240\n543#4,6:243\n388#4,7:251\n461#4,6:259\n1#5:258\n*S KotlinDebug\n*F\n+ 1 NavigatorState.kt\nandroidx/navigation/NavigatorState\n*L\n59#1:220\n102#1:228\n157#1:249\n59#1:221\n102#1:229\n157#1:250\n76#1:222,3\n77#1:225,3\n103#1:230,7\n125#1:237,3\n126#1:240,3\n132#1:243,6\n160#1:251,7\n183#1:259,6\n*E\n"})
public abstract class n2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final c0 backStackLock = new c0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final d0<List<f0>> _backStack;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final d0<Set<f0>> _transitionsInProgress;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isNavigating;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<List<f0>> backStack;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<Set<f0>> transitionsInProgress;

    public n2() {
        d0<List<f0>> d0VarA = s0.a(CollectionsKt.emptyList());
        this._backStack = d0VarA;
        d0<Set<f0>> d0VarA2 = s0.a(SetsKt.emptySet());
        this._transitionsInProgress = d0VarA2;
        this.backStack = k.c(d0VarA);
        this.transitionsInProgress = k.c(d0VarA2);
    }

    @NotNull
    public abstract f0 b(@NotNull k1 destination, @Nullable Bundle arguments);

    @NotNull
    public final StateFlow<List<f0>> c() {
        return this.backStack;
    }

    @NotNull
    public final StateFlow<Set<f0>> d() {
        return this.transitionsInProgress;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsNavigating() {
        return this.isNavigating;
    }

    public void f(@NotNull f0 entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        d0<Set<f0>> d0Var = this._transitionsInProgress;
        d0Var.setValue(SetsKt.minus((Set) d0Var.getValue(), entry));
    }

    public void g(@NotNull f0 backStackEntry) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        synchronized (this.backStackLock) {
            try {
                List mutableList = CollectionsKt.toMutableList((Collection) c().getValue());
                ListIterator listIterator = mutableList.listIterator(mutableList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    } else if (Intrinsics.areEqual(((f0) listIterator.previous()).getId(), backStackEntry.getId())) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                mutableList.set(iNextIndex, backStackEntry);
                this._backStack.setValue(mutableList);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void h(@NotNull f0 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        List list = (List) this.backStack.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            f0 f0Var = (f0) listIterator.previous();
            if (Intrinsics.areEqual(f0Var.getId(), backStackEntry.getId())) {
                d0<Set<f0>> d0Var = this._transitionsInProgress;
                d0Var.setValue(SetsKt.plus(SetsKt.plus((Set) d0Var.getValue(), f0Var), backStackEntry));
                g(backStackEntry);
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public void i(@NotNull f0 popUpTo, boolean saveState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        synchronized (this.backStackLock) {
            try {
                d0 d0Var = this._backStack;
                Iterable iterable = (Iterable) this._backStack.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (Intrinsics.areEqual((f0) obj, popUpTo)) {
                        break;
                    } else {
                        arrayList.add(obj);
                    }
                }
                d0Var.setValue(arrayList);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void j(@NotNull f0 popUpTo, boolean saveState) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Iterable iterable = (Iterable) this._transitionsInProgress.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((f0) it.next()) == popUpTo) {
                    Iterable iterable2 = (Iterable) this.backStack.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((f0) it2.next()) == popUpTo) {
                            break;
                        }
                    }
                    return;
                }
            }
        }
        d0<Set<f0>> d0Var = this._transitionsInProgress;
        d0Var.setValue(SetsKt.plus((Set) d0Var.getValue(), popUpTo));
        List list = (List) this.backStack.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            f0 f0Var = (f0) objPrevious;
            if (!Intrinsics.areEqual(f0Var, popUpTo) && ((List) this.backStack.getValue()).lastIndexOf(f0Var) < ((List) this.backStack.getValue()).lastIndexOf(popUpTo)) {
                break;
            }
        }
        f0 f0Var2 = (f0) objPrevious;
        if (f0Var2 != null) {
            d0<Set<f0>> d0Var2 = this._transitionsInProgress;
            d0Var2.setValue(SetsKt.plus((Set) d0Var2.getValue(), f0Var2));
        }
        i(popUpTo, saveState);
    }

    public void k(@NotNull f0 entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        d0<Set<f0>> d0Var = this._transitionsInProgress;
        d0Var.setValue(SetsKt.plus((Set) d0Var.getValue(), entry));
    }

    public void l(@NotNull f0 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        synchronized (this.backStackLock) {
            this._backStack.setValue(CollectionsKt.plus((Collection) this._backStack.getValue(), backStackEntry));
            Unit unit = Unit.INSTANCE;
        }
    }

    public void m(@NotNull f0 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        Iterable iterable = (Iterable) this._transitionsInProgress.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((f0) it.next()) == backStackEntry) {
                    Iterable iterable2 = (Iterable) this.backStack.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (((f0) it2.next()) == backStackEntry) {
                                return;
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
        f0 f0Var = (f0) CollectionsKt.lastOrNull((List) this.backStack.getValue());
        if (f0Var != null) {
            d0<Set<f0>> d0Var = this._transitionsInProgress;
            d0Var.setValue(SetsKt.plus((Set) d0Var.getValue(), f0Var));
        }
        d0<Set<f0>> d0Var2 = this._transitionsInProgress;
        d0Var2.setValue(SetsKt.plus((Set) d0Var2.getValue(), backStackEntry));
        l(backStackEntry);
    }

    public final void n(boolean z) {
        this.isNavigating = z;
    }
}
