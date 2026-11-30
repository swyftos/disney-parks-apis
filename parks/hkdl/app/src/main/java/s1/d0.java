package s1;

import androidx.collection.g1;
import androidx.collection.h1;
import androidx.collection.i1;
import androidx.collection.t0;
import androidx.collection.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.m3;
import p008k1.w2;
import p008k1.x2;
import p008k1.y2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0013\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010$J\r\u0010'\u001a\u00020\u0007¢\u0006\u0004\b'\u0010\u0003J\u0015\u0010(\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u001d¢\u0006\u0004\b(\u0010\u001fJ\u001b\u0010+\u001a\u00020\u00072\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050)¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010)¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0007¢\u0006\u0004\b/\u0010\u0003J\r\u00100\u001a\u00020\u0007¢\u0006\u0004\b0\u0010\u0003R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00101R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00103R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\u0005058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00106R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00103R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00103R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00190\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00103R\u001e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00106R$\u0010?\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020=\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010>R$\u0010B\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010AR\u001e\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010C¨\u0006E"}, d2 = {"Ls1/d0;", "Lk1/w2;", "<init>", "()V", "Lm1/c;", "Lk1/y2;", "list", "", "l", "(Lm1/c;)V", "", "instance", "s", "(Ljava/lang/Object;)V", "", "Lk1/x2;", "abandoning", "Lx1/f;", "traceContext", "r", "(Ljava/util/Set;Lx1/f;)V", "i", "f", "(Lk1/y2;)V", "e", "Lkotlin/Function0;", "effect", "a", "(Lkotlin/jvm/functions/Function0;)V", "Lk1/h;", "b", "(Lk1/h;)V", "d", "Landroidx/compose/runtime/p;", "scope", "g", "(Landroidx/compose/runtime/p;)V", "c", "h", "m", "k", "Landroidx/collection/h1;", "ignoreSet", "q", "(Landroidx/collection/h1;)V", "o", "()Landroidx/collection/h1;", "n", "j", "Ljava/util/Set;", "Lx1/f;", "Lm1/c;", "remembering", "Landroidx/collection/u0;", "Landroidx/collection/u0;", "rememberSet", "currentRememberingList", "leaving", "sideEffects", "releasing", "Landroidx/collection/t0;", "Ls1/y;", "Landroidx/collection/t0;", "pausedPlaceholders", "Lk1/m3;", "Ljava/util/ArrayList;", "nestedRemembersLists", "Landroidx/collection/h1;", "ignoreLeavingSet", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRememberEventDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/RememberEventDispatcher\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n*L\n1#1,293:1\n287#1,4:315\n291#1:320\n287#1,4:333\n291#1:338\n1107#2:294\n1085#2,2:295\n1107#2:297\n1085#2,2:298\n1107#2:300\n1085#2,2:301\n4802#3,4:303\n643#4,2:307\n519#4:310\n472#4:314\n519#4:322\n424#4,5:328\n429#4,3:339\n519#4:342\n424#4,8:346\n424#4,8:360\n1#5:309\n1#5:319\n1#5:337\n45#6,3:311\n49#6:321\n45#6,5:323\n45#6,3:343\n49#6:354\n45#6,5:355\n*S KotlinDebug\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/RememberEventDispatcher\n*L\n204#1:315,4\n204#1:320\n253#1:333,4\n253#1:338\n64#1:294\n64#1:295,2\n67#1:297\n67#1:298,2\n68#1:300\n68#1:301,2\n131#1:303,4\n146#1:307,2\n199#1:310\n203#1:314\n224#1:322\n250#1:328,5\n250#1:339,3\n258#1:342\n260#1:346,8\n120#1:360,8\n204#1:319\n253#1:337\n200#1:311,3\n200#1:321\n225#1:323,5\n259#1:343,3\n259#1:354\n269#1:355,5\n*E\n"})
public final class d0 implements w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Set<x2> abandoning;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private x1.f traceContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m1.c<y2> remembering;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private u0<y2> rememberSet;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private m1.c<y2> currentRememberingList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final m1.c<Object> leaving;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final m1.c<Function0<Unit>> sideEffects;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private u0<p008k1.h> releasing;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private t0<androidx.compose.runtime.p, y> pausedPlaceholders;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private ArrayList nestedRemembersLists;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private h1<y2> ignoreLeavingSet;

    public d0() {
        m1.c<y2> cVar = new m1.c<>(new y2[16], 0);
        this.remembering = cVar;
        this.rememberSet = i1.b();
        this.currentRememberingList = cVar;
        this.leaving = new m1.c<>(new Object[16], 0);
        this.sideEffects = new m1.c<>(new Function0[16], 0);
    }

    private final void l(m1.c<y2> list) {
        Set<x2> set = this.abandoning;
        if (set == null) {
            return;
        }
        y2[] y2VarArr = list.content;
        int size = list.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            y2 y2Var = y2VarArr[i6];
            x2 wrapped = y2Var.getWrapped();
            set.remove(wrapped);
            try {
                wrapped.c();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                x1.f fVar = this.traceContext;
                if (fVar != null) {
                    fVar.c(th, y2Var);
                }
                throw th;
            }
        }
    }

    private static final boolean p(y2 y2Var, m1.c<y2> cVar) {
        y2[] y2VarArr = cVar.content;
        int size = cVar.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            x2 wrapped = y2VarArr[i6].getWrapped();
            if (wrapped instanceof y) {
                m1.c<y2> cVarA = ((y) wrapped).a();
                if (cVarA.s(y2Var) || p(y2Var, cVarA)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void s(Object instance) {
        this.leaving.c(instance);
    }

    @Override // p008k1.w2
    public void a(Function0<Unit> effect) {
        this.sideEffects.c(effect);
    }

    @Override // p008k1.w2
    public void b(p008k1.h instance) {
        s(instance);
    }

    @Override // p008k1.w2
    public void c(androidx.compose.runtime.p scope) {
        t0<androidx.compose.runtime.p, y> t0Var = this.pausedPlaceholders;
        y yVarE = t0Var != null ? t0Var.e(scope) : null;
        if (yVarE != null) {
            ArrayList arrayListC = this.nestedRemembersLists;
            if (arrayListC == null) {
                arrayListC = m3.c(null, 1, null);
                this.nestedRemembersLists = arrayListC;
            }
            m3.j(arrayListC, this.currentRememberingList);
            this.currentRememberingList = yVarE.a();
        }
    }

    @Override // p008k1.w2
    public void d(p008k1.h instance) {
        u0<p008k1.h> u0VarB = this.releasing;
        if (u0VarB == null) {
            u0VarB = i1.b();
            this.releasing = u0VarB;
        }
        u0VarB.x(instance);
        s(instance);
    }

    @Override // p008k1.w2
    public void e(y2 instance) {
        if (this.rememberSet.a(instance)) {
            this.rememberSet.y(instance);
            if (!this.currentRememberingList.s(instance) && !this.remembering.s(instance)) {
                p(instance, this.remembering);
            }
            Set<x2> set = this.abandoning;
            if (set == null) {
                return;
            } else {
                set.add(instance.getWrapped());
            }
        }
        h1<y2> h1Var = this.ignoreLeavingSet;
        if (h1Var == null || !h1Var.a(instance)) {
            s(instance);
        }
    }

    @Override // p008k1.w2
    public void f(y2 instance) {
        this.currentRememberingList.c(instance);
        this.rememberSet.h(instance);
    }

    @Override // p008k1.w2
    public void g(androidx.compose.runtime.p scope) {
        Set<x2> set = this.abandoning;
        if (set == null) {
            return;
        }
        y yVar = new y(set);
        t0<androidx.compose.runtime.p, y> t0VarC = this.pausedPlaceholders;
        if (t0VarC == null) {
            t0VarC = g1.c();
            this.pausedPlaceholders = t0VarC;
        }
        t0VarC.x(scope, yVar);
        this.currentRememberingList.c(new y2(yVar, null));
    }

    @Override // p008k1.w2
    public void h(androidx.compose.runtime.p scope) {
        m1.c<y2> cVar;
        t0<androidx.compose.runtime.p, y> t0Var = this.pausedPlaceholders;
        if (t0Var == null || t0Var.e(scope) == null) {
            return;
        }
        ArrayList arrayList = this.nestedRemembersLists;
        if (arrayList != null && (cVar = (m1.c) m3.i(arrayList)) != null) {
            this.currentRememberingList = cVar;
        }
        t0Var.u(scope);
    }

    public final void i() {
        this.abandoning = null;
        this.traceContext = null;
        this.remembering.i();
        this.rememberSet.m();
        this.currentRememberingList = this.remembering;
        this.leaving.i();
        this.sideEffects.i();
        this.releasing = null;
        this.pausedPlaceholders = null;
        this.nestedRemembersLists = null;
    }

    public final void j() {
        Set<x2> set = this.abandoning;
        if (set == null || set.isEmpty()) {
            return;
        }
        Object objA = k0.f21697a.a("Compose:abandons");
        try {
            Iterator<x2> it = set.iterator();
            while (it.hasNext()) {
                x2 next = it.next();
                it.remove();
                next.d();
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            k0.f21697a.b(objA);
        }
    }

    public final void k(p008k1.h instance) {
        if (this.leaving.s(instance)) {
            instance.f();
        }
    }

    public final void m() {
        Set<x2> set = this.abandoning;
        if (set == null) {
            return;
        }
        this.ignoreLeavingSet = null;
        if (this.leaving.getSize() != 0) {
            Object objA = k0.f21697a.a("Compose:onForgotten");
            try {
                u0<p008k1.h> u0Var = this.releasing;
                int size = this.leaving.getSize();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = this.leaving.content[size];
                    try {
                        if (obj instanceof y2) {
                            x2 wrapped = ((y2) obj).getWrapped();
                            set.remove(wrapped);
                            wrapped.e();
                        }
                        if (obj instanceof p008k1.h) {
                            if (u0Var == null || !u0Var.a((p008k1.h) obj)) {
                                ((p008k1.h) obj).f();
                            } else {
                                ((p008k1.h) obj).a();
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        x1.f fVar = this.traceContext;
                        if (fVar != null) {
                            fVar.c(th, obj);
                        }
                        throw th;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                k0.f21697a.b(objA);
            } catch (Throwable th2) {
                k0.f21697a.b(objA);
                throw th2;
            }
        }
        if (this.remembering.getSize() != 0) {
            Object objA2 = k0.f21697a.a("Compose:onRemembered");
            try {
                l(this.remembering);
                Unit unit3 = Unit.INSTANCE;
            } finally {
                k0.f21697a.b(objA2);
            }
        }
    }

    public final void n() {
        if (this.sideEffects.getSize() != 0) {
            Object objA = k0.f21697a.a("Compose:sideeffects");
            try {
                m1.c<Function0<Unit>> cVar = this.sideEffects;
                Function0<Unit>[] function0Arr = cVar.content;
                int size = cVar.getSize();
                for (int i6 = 0; i6 < size; i6++) {
                    function0Arr[i6].invoke();
                }
                this.sideEffects.i();
                Unit unit = Unit.INSTANCE;
            } finally {
                k0.f21697a.b(objA);
            }
        }
    }

    public final h1<y2> o() {
        if (!this.rememberSet.e()) {
            return null;
        }
        u0<y2> u0Var = this.rememberSet;
        this.rememberSet = i1.b();
        this.remembering.i();
        return u0Var;
    }

    public final void q(h1<y2> ignoreSet) {
        this.ignoreLeavingSet = ignoreSet;
    }

    public final void r(Set<x2> abandoning, x1.f traceContext) {
        i();
        this.abandoning = abandoning;
        this.traceContext = traceContext;
    }
}
