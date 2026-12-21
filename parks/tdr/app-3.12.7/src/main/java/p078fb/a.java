package p078fb;

import Ca.i;
import Ka.q;
import Xa.InterfaceC2046e0;
import Xa.InterfaceC2061m;
import Xa.InterfaceC2063n;
import Xa.a1;
import androidx.concurrent.futures.b;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p039cb.y;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0010J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u000e\u0018\u00010\tR\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b!\u0010\"R(\u0010&\u001a\u0014\u0012\u000e\u0012\f0\tR\b\u0012\u0004\u0012\u00028\u00000\u0000\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010'R\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010)R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010'R\u0011\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030+8\u0002X\u0082\u0004¨\u0006-"}, d2 = {"Lfb/a;", "R", "LXa/m;", "", "clauseObject", "internalResult", "", "h", "(Ljava/lang/Object;Ljava/lang/Object;)I", "Lfb/a$a;", "e", "(Ljava/lang/Object;)Lfb/a$a;", "Lcb/y;", "segment", "index", "Lza/G;", "a", "(Lcb/y;I)V", "c", "(Ljava/lang/Object;)V", "result", "", "d", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Lfb/d;", "g", "(Ljava/lang/Object;Ljava/lang/Object;)Lfb/d;", "", "cause", "b", "(Ljava/lang/Throwable;)V", "LCa/i;", "LCa/i;", "getContext", "()LCa/i;", "context", "", "Ljava/util/List;", "clauses", "Ljava/lang/Object;", "disposableHandleOrSegment", "I", "indexInSegment", "Lkotlinx/atomicfu/AtomicRef;", "state", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class a<R> implements InterfaceC2061m, b, a1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f33412f = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<a<R>.C0333a> clauses;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Object disposableHandleOrSegment;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int indexInSegment;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Object internalResult;
    private volatile /* synthetic */ Object state$volatile;

    /* JADX INFO: renamed from: fb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Select.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J?\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rRV\u0010\u0013\u001aD\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00020\b\u0018\u00010\bj\u0004\u0018\u0001`\u00108\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0016\u0010\u0019\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lfb/a$a;", "", "Lza/G;", "b", "()V", "Lfb/b;", "select", "internalResult", "Lkotlin/Function3;", "", "LCa/i;", "a", "(Lfb/b;Ljava/lang/Object;)LKa/q;", "Ljava/lang/Object;", "clauseObject", "param", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "c", "LKa/q;", "onCancellationConstructor", "d", "disposableHandleOrSegment", "", "e", "I", "indexInSegment", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class C0333a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final Object clauseObject;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Object param;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final q<b<?>, Object, Object, q<Throwable, Object, i, G>> onCancellationConstructor;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public Object disposableHandleOrSegment;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public int indexInSegment;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ a<R> f33423f;

        public final q<Throwable, Object, i, G> a(b<?> select, Object internalResult) {
            q<b<?>, Object, Object, q<Throwable, Object, i, G>> qVar = this.onCancellationConstructor;
            if (qVar != null) {
                return qVar.invoke(select, this.param, internalResult);
            }
            return null;
        }

        public final void b() {
            Object obj = this.disposableHandleOrSegment;
            a<R> aVar = this.f33423f;
            if (obj instanceof y) {
                ((y) obj).s(this.indexInSegment, null, aVar.getContext());
                return;
            }
            InterfaceC2046e0 interfaceC2046e0 = obj instanceof InterfaceC2046e0 ? (InterfaceC2046e0) obj : null;
            if (interfaceC2046e0 != null) {
                interfaceC2046e0.g();
            }
        }
    }

    private final a<R>.C0333a e(Object clauseObject) {
        List<a<R>.C0333a> list = this.clauses;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (((C0333a) obj2).clauseObject == clauseObject) {
                obj = obj2;
                break;
            }
        }
        a<R>.C0333a c0333a = (C0333a) obj;
        if (c0333a != null) {
            return c0333a;
        }
        throw new IllegalStateException(("Clause with object " + clauseObject + " is not found").toString());
    }

    private final int h(Object clauseObject, Object internalResult) {
        while (true) {
            Object obj = f33412f.get(this);
            if (obj instanceof InterfaceC2063n) {
                a<R>.C0333a c0333aE = e(clauseObject);
                if (c0333aE == null) {
                    continue;
                } else {
                    q<Throwable, Object, i, G> qVarA = c0333aE.a(this, internalResult);
                    if (b.a(f33412f, this, obj, c0333aE)) {
                        this.internalResult = internalResult;
                        if (c.h((InterfaceC2063n) obj, qVarA)) {
                            return 0;
                        }
                        this.internalResult = c.f33428e;
                        return 2;
                    }
                }
            } else {
                if (C4448t.a(obj, c.f33426c) || (obj instanceof C0333a)) {
                    return 3;
                }
                if (C4448t.a(obj, c.f33427d)) {
                    return 2;
                }
                if (C4448t.a(obj, c.f33425b)) {
                    if (b.a(f33412f, this, obj, C4423q.e(clauseObject))) {
                        return 1;
                    }
                } else {
                    if (!(obj instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj).toString());
                    }
                    if (b.a(f33412f, this, obj, C4423q.K0((Collection) obj, clauseObject))) {
                        return 1;
                    }
                }
            }
        }
    }

    @Override // Xa.a1
    public void a(y<?> segment, int index) {
        this.disposableHandleOrSegment = segment;
        this.indexInSegment = index;
    }

    @Override // Xa.InterfaceC2061m
    public void b(Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33412f;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == c.f33426c) {
                return;
            }
        } while (!b.a(atomicReferenceFieldUpdater, this, obj, c.f33427d));
        List<a<R>.C0333a> list = this.clauses;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((C0333a) it.next()).b();
        }
        this.internalResult = c.f33428e;
        this.clauses = null;
    }

    @Override // p078fb.b
    public void c(Object internalResult) {
        this.internalResult = internalResult;
    }

    @Override // p078fb.b
    public boolean d(Object clauseObject, Object result) {
        return h(clauseObject, result) == 0;
    }

    public final d g(Object clauseObject, Object result) {
        return c.a(h(clauseObject, result));
    }

    @Override // p078fb.b
    public i getContext() {
        return this.context;
    }
}
