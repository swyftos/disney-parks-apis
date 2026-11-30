package androidx.view;

import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aI\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001c\u0010\u0005\u001a\u0018\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u0004\u0012\t\u0012\u00078\u0001¢\u0006\u0002\b\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aQ\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022$\u0010\u0005\u001a \u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u0004\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0002¢\u0006\u0002\b\u00040\u0003H\u0007¢\u0006\u0004\b\b\u0010\u0007\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"X", "Y", "Landroidx/lifecycle/m0;", "Lkotlin/Function1;", "Lkotlin/jvm/JvmSuppressWildcards;", "transform", "g", "(Landroidx/lifecycle/m0;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/m0;", "i", "e", "(Landroidx/lifecycle/m0;)Landroidx/lifecycle/m0;", "lifecycle-livedata"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "Transformations")
public final class q1 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 a;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.a = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.view.s0
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    @JvmName(name = "distinctUntilChanged")
    @NotNull
    public static final <X> m0<X> e(@NotNull m0<X> m0Var) {
        final p0 p0Var;
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (m0Var.isInitialized()) {
            booleanRef.element = false;
            p0Var = new p0(m0Var.getValue());
        } else {
            p0Var = new p0();
        }
        p0Var.addSource(m0Var, new a(new Function1() { // from class: androidx.lifecycle.o1
            public final Object invoke(Object obj) {
                return q1.f(p0Var, booleanRef, obj);
            }
        }));
        return p0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(p0 p0Var, Ref.BooleanRef booleanRef, Object obj) {
        T value = p0Var.getValue();
        if (booleanRef.element || ((value == 0 && obj != null) || (value != 0 && !Intrinsics.areEqual(value, obj)))) {
            booleanRef.element = false;
            p0Var.setValue(obj);
        }
        return Unit.INSTANCE;
    }

    @JvmName(name = "map")
    @NotNull
    public static final <X, Y> m0<Y> g(@NotNull m0<X> m0Var, @NotNull final Function1<X, Y> function1) {
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        Intrinsics.checkNotNullParameter(function1, "transform");
        final p0 p0Var = m0Var.isInitialized() ? new p0(function1.invoke(m0Var.getValue())) : new p0();
        p0Var.addSource(m0Var, new a(new Function1() { // from class: androidx.lifecycle.n1
            public final Object invoke(Object obj) {
                return q1.h(p0Var, function1, obj);
            }
        }));
        return p0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(p0 p0Var, Function1 function1, Object obj) {
        p0Var.setValue(function1.invoke(obj));
        return Unit.INSTANCE;
    }

    @JvmName(name = "switchMap")
    @NotNull
    public static final <X, Y> m0<Y> i(@NotNull m0<X> m0Var, @NotNull final Function1<X, m0<Y>> function1) {
        m0 m0Var2;
        Intrinsics.checkNotNullParameter(m0Var, "<this>");
        Intrinsics.checkNotNullParameter(function1, "transform");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final p0 p0Var = (m0Var.isInitialized() && (m0Var2 = (m0) function1.invoke(m0Var.getValue())) != null && m0Var2.isInitialized()) ? new p0(m0Var2.getValue()) : new p0();
        p0Var.addSource(m0Var, new a(new Function1() { // from class: androidx.lifecycle.m1
            public final Object invoke(Object obj) {
                return q1.j(function1, objectRef, p0Var, obj);
            }
        }));
        return p0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function1 function1, Ref.ObjectRef objectRef, final p0 p0Var, Object obj) {
        m0 m0Var = (m0) function1.invoke(obj);
        Object obj2 = objectRef.element;
        if (obj2 != m0Var) {
            if (obj2 != null) {
                Intrinsics.checkNotNull(obj2);
                p0Var.removeSource((m0) obj2);
            }
            objectRef.element = m0Var;
            if (m0Var != null) {
                Intrinsics.checkNotNull(m0Var);
                p0Var.addSource(m0Var, new a(new Function1() { // from class: androidx.lifecycle.p1
                    public final Object invoke(Object obj3) {
                        return q1.k(p0Var, obj3);
                    }
                }));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(p0 p0Var, Object obj) {
        p0Var.setValue(obj);
        return Unit.INSTANCE;
    }
}
