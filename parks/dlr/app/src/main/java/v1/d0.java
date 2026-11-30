package v1;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.a3;
import p008n1.p3;
import p008n1.q3;
import p008n1.r3;
import p008n1.u4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0013\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010$J\r\u0010'\u001a\u00020\u0007¢\u0006\u0004\b'\u0010\u0003J\u0015\u0010(\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u001d¢\u0006\u0004\b(\u0010\u001fJ\u001b\u0010+\u001a\u00020\u00072\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050)¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010)¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0007¢\u0006\u0004\b/\u0010\u0003J\r\u00100\u001a\u00020\u0007¢\u0006\u0004\b0\u0010\u0003R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00101R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00103R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\u0005058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00106R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00103R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00103R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00190\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00103R\u001e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00106R$\u0010?\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020=\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010>R$\u0010B\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010AR\u001e\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010C¨\u0006E"}, d2 = {"Lv1/d0;", "Ln1/p3;", "<init>", "()V", "Lp1/c;", "Ln1/r3;", "list", "", "l", "(Lp1/c;)V", "", "instance", "s", "(Ljava/lang/Object;)V", "", "Ln1/q3;", "abandoning", "La2/f;", "traceContext", "r", "(Ljava/util/Set;La2/f;)V", "i", "f", "(Ln1/r3;)V", "h", "Lkotlin/Function0;", "effect", "b", "(Lkotlin/jvm/functions/Function0;)V", "Ln1/i;", "e", "(Ln1/i;)V", "a", "Ln1/a3;", "scope", "g", "(Ln1/a3;)V", "d", "c", "m", "k", "Landroidx/collection/h1;", "ignoreSet", "q", "(Landroidx/collection/h1;)V", "o", "()Landroidx/collection/h1;", "n", "j", "Ljava/util/Set;", "La2/f;", "Lp1/c;", "remembering", "Landroidx/collection/u0;", "Landroidx/collection/u0;", "rememberSet", "currentRememberingList", "leaving", "sideEffects", "releasing", "Landroidx/collection/t0;", "Lv1/y;", "Landroidx/collection/t0;", "pausedPlaceholders", "Ln1/u4;", "Ljava/util/ArrayList;", "nestedRemembersLists", "Landroidx/collection/h1;", "ignoreLeavingSet", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRememberEventDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/RememberEventDispatcher\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n*L\n1#1,293:1\n287#1,4:315\n291#1:320\n287#1,4:333\n291#1:338\n1107#2:294\n1085#2,2:295\n1107#2:297\n1085#2,2:298\n1107#2:300\n1085#2,2:301\n4802#3,4:303\n643#4,2:307\n519#4:310\n472#4:314\n519#4:322\n424#4,5:328\n429#4,3:339\n519#4:342\n424#4,8:346\n424#4,8:360\n1#5:309\n1#5:319\n1#5:337\n45#6,3:311\n49#6:321\n45#6,5:323\n45#6,3:343\n49#6:354\n45#6,5:355\n*S KotlinDebug\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/RememberEventDispatcher\n*L\n204#1:315,4\n204#1:320\n253#1:333,4\n253#1:338\n64#1:294\n64#1:295,2\n67#1:297\n67#1:298,2\n68#1:300\n68#1:301,2\n131#1:303,4\n146#1:307,2\n199#1:310\n203#1:314\n224#1:322\n250#1:328,5\n250#1:339,3\n258#1:342\n260#1:346,8\n120#1:360,8\n204#1:319\n253#1:337\n200#1:311,3\n200#1:321\n225#1:323,5\n259#1:343,3\n259#1:354\n269#1:355,5\n*E\n"})
public final class d0 implements p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Set<q3> abandoning;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private a2.f traceContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<r3> remembering;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private u0<r3> rememberSet;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private p1.c<r3> currentRememberingList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<Object> leaving;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<Function0<Unit>> sideEffects;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private u0<p008n1.i> releasing;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private t0<a3, y> pausedPlaceholders;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ArrayList nestedRemembersLists;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private h1<r3> ignoreLeavingSet;

    public d0() {
        p1.c<r3> cVar = new p1.c<>(new r3[16], 0);
        this.remembering = cVar;
        this.rememberSet = i1.b();
        this.currentRememberingList = cVar;
        this.leaving = new p1.c<>(new Object[16], 0);
        this.sideEffects = new p1.c<>(new Function0[16], 0);
    }

    private final void l(p1.c<r3> list) {
        Set<q3> set = this.abandoning;
        if (set == null) {
            return;
        }
        r3[] r3VarArr = list.content;
        int size = list.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            r3 r3Var = r3VarArr[i6];
            q3 wrapped = r3Var.getWrapped();
            set.remove(wrapped);
            try {
                wrapped.d();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                a2.f fVar = this.traceContext;
                if (fVar != null) {
                    fVar.d(th, r3Var);
                }
                throw th;
            }
        }
    }

    private static final boolean p(r3 r3Var, p1.c<r3> cVar) {
        r3[] r3VarArr = cVar.content;
        int size = cVar.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            q3 wrapped = r3VarArr[i6].getWrapped();
            if (wrapped instanceof y) {
                p1.c<r3> cVarA = ((y) wrapped).a();
                if (cVarA.s(r3Var) || p(r3Var, cVarA)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void s(Object instance) {
        this.leaving.d(instance);
    }

    @Override // p008n1.p3
    public void a(@NotNull p008n1.i instance) {
        u0<p008n1.i> u0VarB = this.releasing;
        if (u0VarB == null) {
            u0VarB = i1.b();
            this.releasing = u0VarB;
        }
        u0VarB.x(instance);
        s(instance);
    }

    @Override // p008n1.p3
    public void b(@NotNull Function0<Unit> effect) {
        this.sideEffects.d(effect);
    }

    @Override // p008n1.p3
    public void c(@NotNull a3 scope) {
        p1.c<r3> cVar;
        t0<a3, y> t0Var = this.pausedPlaceholders;
        if (t0Var == null || t0Var.e(scope) == null) {
            return;
        }
        ArrayList arrayList = this.nestedRemembersLists;
        if (arrayList != null && (cVar = (p1.c) u4.i(arrayList)) != null) {
            this.currentRememberingList = cVar;
        }
        t0Var.u(scope);
    }

    @Override // p008n1.p3
    public void d(@NotNull a3 scope) {
        t0<a3, y> t0Var = this.pausedPlaceholders;
        y yVarE = t0Var != null ? t0Var.e(scope) : null;
        if (yVarE != null) {
            ArrayList arrayListC = this.nestedRemembersLists;
            if (arrayListC == null) {
                arrayListC = u4.c(null, 1, null);
                this.nestedRemembersLists = arrayListC;
            }
            u4.j(arrayListC, this.currentRememberingList);
            this.currentRememberingList = yVarE.a();
        }
    }

    @Override // p008n1.p3
    public void e(@NotNull p008n1.i instance) {
        s(instance);
    }

    @Override // p008n1.p3
    public void f(@NotNull r3 instance) {
        this.currentRememberingList.d(instance);
        this.rememberSet.h(instance);
    }

    @Override // p008n1.p3
    public void g(@NotNull a3 scope) {
        Set<q3> set = this.abandoning;
        if (set == null) {
            return;
        }
        y yVar = new y(set);
        t0<a3, y> t0VarC = this.pausedPlaceholders;
        if (t0VarC == null) {
            t0VarC = g1.c();
            this.pausedPlaceholders = t0VarC;
        }
        t0VarC.x(scope, yVar);
        this.currentRememberingList.d(new r3(yVar, null));
    }

    @Override // p008n1.p3
    public void h(@NotNull r3 instance) {
        if (this.rememberSet.a(instance)) {
            this.rememberSet.y(instance);
            if (!this.currentRememberingList.s(instance) && !this.remembering.s(instance)) {
                p(instance, this.remembering);
            }
            Set<q3> set = this.abandoning;
            if (set == null) {
                return;
            } else {
                set.add(instance.getWrapped());
            }
        }
        h1<r3> h1Var = this.ignoreLeavingSet;
        if (h1Var == null || !h1Var.a(instance)) {
            s(instance);
        }
    }

    public final void i() {
        this.abandoning = null;
        this.traceContext = null;
        this.remembering.j();
        this.rememberSet.m();
        this.currentRememberingList = this.remembering;
        this.leaving.j();
        this.sideEffects.j();
        this.releasing = null;
        this.pausedPlaceholders = null;
        this.nestedRemembersLists = null;
    }

    public final void j() {
        Set<q3> set = this.abandoning;
        if (set == null || set.isEmpty()) {
            return;
        }
        Object objA = k0.f22439a.a("Compose:abandons");
        try {
            Iterator<q3> it = set.iterator();
            while (it.hasNext()) {
                q3 next = it.next();
                it.remove();
                next.e();
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            k0.f22439a.b(objA);
        }
    }

    public final void k(@NotNull p008n1.i instance) {
        if (this.leaving.s(instance)) {
            instance.g();
        }
    }

    public final void m() {
        Set<q3> set = this.abandoning;
        if (set == null) {
            return;
        }
        this.ignoreLeavingSet = null;
        if (this.leaving.getSize() != 0) {
            Object objA = k0.f22439a.a("Compose:onForgotten");
            try {
                u0<p008n1.i> u0Var = this.releasing;
                int size = this.leaving.getSize();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = this.leaving.content[size];
                    try {
                        if (obj instanceof r3) {
                            q3 wrapped = ((r3) obj).getWrapped();
                            set.remove(wrapped);
                            wrapped.f();
                        }
                        if (obj instanceof p008n1.i) {
                            if (u0Var == null || !u0Var.a((p008n1.i) obj)) {
                                ((p008n1.i) obj).g();
                            } else {
                                ((p008n1.i) obj).b();
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        a2.f fVar = this.traceContext;
                        if (fVar != null) {
                            fVar.d(th, obj);
                        }
                        throw th;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                k0.f22439a.b(objA);
            } catch (Throwable th2) {
                k0.f22439a.b(objA);
                throw th2;
            }
        }
        if (this.remembering.getSize() != 0) {
            Object objA2 = k0.f22439a.a("Compose:onRemembered");
            try {
                l(this.remembering);
                Unit unit3 = Unit.INSTANCE;
            } finally {
                k0.f22439a.b(objA2);
            }
        }
    }

    public final void n() {
        if (this.sideEffects.getSize() != 0) {
            Object objA = k0.f22439a.a("Compose:sideeffects");
            try {
                p1.c<Function0<Unit>> cVar = this.sideEffects;
                Function0<Unit>[] function0Arr = cVar.content;
                int size = cVar.getSize();
                for (int i6 = 0; i6 < size; i6++) {
                    function0Arr[i6].invoke();
                }
                this.sideEffects.j();
                Unit unit = Unit.INSTANCE;
            } finally {
                k0.f22439a.b(objA);
            }
        }
    }

    @Nullable
    public final h1<r3> o() {
        if (!this.rememberSet.e()) {
            return null;
        }
        u0<r3> u0Var = this.rememberSet;
        this.rememberSet = i1.b();
        this.remembering.j();
        return u0Var;
    }

    public final void q(@NotNull h1<r3> ignoreSet) {
        this.ignoreLeavingSet = ignoreSet;
    }

    public final void r(@NotNull Set<q3> abandoning, @Nullable a2.f traceContext) {
        i();
        this.abandoning = abandoning;
        this.traceContext = traceContext;
    }
}
