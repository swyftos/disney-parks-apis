package hk0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m0 {
    public final vn a;
    public final s9 b;
    public final kh c;

    public m0(vn attributedCallsite, s9 defaultScheduler) {
        Intrinsics.checkNotNullParameter(attributedCallsite, "attributedCallsite");
        Intrinsics.checkNotNullParameter(defaultScheduler, "defaultScheduler");
        this.a = attributedCallsite;
        this.b = defaultScheduler;
        this.c = new kh();
    }

    public static final void c(m0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object[] args = new Object[0];
        Intrinsics.checkNotNullParameter(args, "args");
    }

    public static final void d(m0 this$0, j2 compositeDisposable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(compositeDisposable, "$compositeDisposable");
        Object[] args = new Object[0];
        Intrinsics.checkNotNullParameter(args, "args");
        kh khVar = this$0.c;
        gm gmVar = new gm(compositeDisposable);
        synchronized (khVar) {
            try {
                Iterator it = khVar.a.keySet().iterator();
                while (it.hasNext()) {
                    ((hi) it.next()).d.set(fj.WAITING);
                }
                gmVar.invoke();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void e(m0 this$0, j2 compositeDisposable, q9 emitter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(compositeDisposable, "$compositeDisposable");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        this$0.g(emitter, compositeDisposable);
    }

    public static final void f(m0 this$0, hi vertex, q9 this_kickOff, j2 compositeDisposable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(vertex, "$vertex");
        Intrinsics.checkNotNullParameter(this_kickOff, "$this_kickOff");
        Intrinsics.checkNotNullParameter(compositeDisposable, "$compositeDisposable");
        fj fjVar = fj.FINISHED;
        fo foVar = new fo(this$0, vertex, this_kickOff, compositeDisposable);
        synchronized (this$0.c) {
            try {
                if (a0.d1.a(vertex.d, fj.PENDING, fjVar)) {
                    foVar.invoke();
                } else {
                    Objects.toString(vertex.d.get());
                    Object[] args = new Object[0];
                    Intrinsics.checkNotNullParameter(args, "args");
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final m0 a(hi vertex, hi... dependentVertices) {
        Intrinsics.checkNotNullParameter(vertex, "vertex");
        Intrinsics.checkNotNullParameter(dependentVertices, "dependentVertices");
        synchronized (this.c) {
            try {
                LinkedHashMap linkedHashMap = this.c.a;
                if (((Set) linkedHashMap.get(vertex)) == null) {
                    linkedHashMap.put(vertex, new LinkedHashSet());
                }
                for (hi hiVar : dependentVertices) {
                    kh khVar = this.c;
                    if (khVar.a(vertex, hiVar)) {
                        throw new IllegalArgumentException("failed to add step from " + hiVar + " to " + vertex);
                    }
                    LinkedHashMap linkedHashMap2 = khVar.a;
                    if (((Set) linkedHashMap2.get(hiVar)) == null) {
                        linkedHashMap2.put(hiVar, new LinkedHashSet());
                    }
                    LinkedHashMap linkedHashMap3 = khVar.a;
                    Set linkedHashSet = (Set) linkedHashMap3.get(vertex);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet();
                        linkedHashMap3.put(vertex, linkedHashSet);
                    }
                    linkedHashSet.add(hiVar);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    public final q7 b() {
        final j2 j2Var = new j2();
        v2 v2VarC = qo.c(new rk() { // from class: hk0.i0
            @Override // hk0.rk
            public final void a(q9 q9Var) {
                m0.e(this.a, j2Var, q9Var);
            }
        });
        dl dlVar = new dl(this, j2Var);
        q5 q5Var = ec.c;
        s4 s4Var = ec.b;
        q7 q7VarF = v2VarC.f(q5Var, dlVar, s4Var).o(new p5() { // from class: hk0.j0
            @Override // hk0.p5
            public final void run() {
                m0.d(this.a, j2Var);
            }
        }).l(new p5() { // from class: hk0.k0
            @Override // hk0.p5
            public final void run() {
                m0.c(this.a);
            }
        }).f(new dn(this), q5Var, s4Var);
        Intrinsics.checkNotNullExpressionValue(q7VarF, "override fun build(): Ob…t.name}\")\n        }\n    }");
        return q7VarF;
    }

    public final void g(final q9 q9Var, final j2 container) {
        boolean z;
        kh khVar = this.c;
        synchronized (khVar) {
            try {
                Set setKeySet = khVar.a.keySet();
                if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                    Iterator it = setKeySet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((hi) it.next()).d.get() != fj.FINISHED) {
                                z = false;
                                break;
                            }
                        }
                    }
                }
                z = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            w1 w1Var = (w1) q9Var;
            if (w1Var.c()) {
                return;
            }
            try {
                w1Var.a.onComplete();
                return;
            } finally {
                d9.a((AtomicReference) w1Var);
            }
        }
        ArrayList<hi> arrayListA = l1.a(this.c);
        arrayListA.toString();
        Object[] args = new Object[0];
        Intrinsics.checkNotNullParameter(args, "args");
        for (final hi hiVar : arrayListA) {
            g gVarA = vk.a(hiVar.b, "DagMachineImpl#" + hiVar.a);
            s9 s9Var = hiVar.c;
            if (s9Var == null) {
                s9Var = this.b;
            }
            h0 h0VarA = gVarA.a(s9Var);
            Intrinsics.checkNotNullExpressionValue(h0VarA, "vertex.task.asyncTraceUp…uler ?: defaultScheduler)");
            p5 actionOnComplete = new p5() { // from class: hk0.l0
                @Override // hk0.p5
                public final void run() {
                    m0.f(this.a, hiVar, q9Var, container);
                }
            };
            i onError = new i(this, hiVar, q9Var);
            Intrinsics.checkNotNullParameter(h0VarA, "<this>");
            Intrinsics.checkNotNullParameter(actionOnComplete, "actionOnComplete");
            Intrinsics.checkNotNullParameter(onError, "onError");
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullExpressionValue(h0VarA.d(container, actionOnComplete, onError), "subscribe(actionOnComplete, onError, container)");
        }
    }
}
