package Ta;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0015\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00060\u001bj\u0002`\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\"R*\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"LTa/k;", "T", "LTa/l;", "", "LCa/e;", "Lza/G;", "<init>", "()V", "e", "()Ljava/lang/Object;", "", "d", "()Ljava/lang/Throwable;", "", "hasNext", "()Z", "next", "value", "a", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "iterator", "c", "(Ljava/util/Iterator;LCa/e;)Ljava/lang/Object;", "Lza/r;", "result", "resumeWith", "(Ljava/lang/Object;)V", "", "Lkotlin/sequences/State;", "I", "state", "b", "Ljava/lang/Object;", "nextValue", "Ljava/util/Iterator;", "nextIterator", "LCa/e;", "getNextStep", "()LCa/e;", "f", "(LCa/e;)V", "nextStep", "LCa/i;", "getContext", "()LCa/i;", "context", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class k<T> extends l<T> implements Iterator<T>, Ca.e<G>, La.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private T nextValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Iterator<? extends T> nextIterator;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Ca.e<? super G> nextStep;

    private final Throwable d() {
        int i10 = this.state;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.state);
    }

    private final T e() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // Ta.l
    public Object a(T t10, Ca.e<? super G> eVar) {
        this.nextValue = t10;
        this.state = 3;
        this.nextStep = eVar;
        Object objF = Da.b.f();
        if (objF == Da.b.f()) {
            p144kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objF == Da.b.f() ? objF : G.f62060a;
    }

    @Override // Ta.l
    public Object c(Iterator<? extends T> it, Ca.e<? super G> eVar) {
        if (!it.hasNext()) {
            return G.f62060a;
        }
        this.nextIterator = it;
        this.state = 2;
        this.nextStep = eVar;
        Object objF = Da.b.f();
        if (objF == Da.b.f()) {
            p144kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objF == Da.b.f() ? objF : G.f62060a;
    }

    public final void f(Ca.e<? super G> eVar) {
        this.nextStep = eVar;
    }

    @Override // Ca.e
    public Ca.i getContext() {
        return Ca.j.f1408a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i10 = this.state;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw d();
                }
                Iterator<? extends T> it = this.nextIterator;
                C4448t.c(it);
                if (it.hasNext()) {
                    this.state = 2;
                    return true;
                }
                this.nextIterator = null;
            }
            this.state = 5;
            Ca.e<? super G> eVar = this.nextStep;
            C4448t.c(eVar);
            this.nextStep = null;
            p337za.r.Companion companion = p337za.r.INSTANCE;
            eVar.resumeWith(p337za.r.b(G.f62060a));
        }
    }

    @Override // java.util.Iterator
    public T next() throws Throwable {
        int i10 = this.state;
        if (i10 == 0 || i10 == 1) {
            return e();
        }
        if (i10 == 2) {
            this.state = 1;
            Iterator<? extends T> it = this.nextIterator;
            C4448t.c(it);
            return it.next();
        }
        if (i10 != 3) {
            throw d();
        }
        this.state = 0;
        T t10 = this.nextValue;
        this.nextValue = null;
        return t10;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // Ca.e
    public void resumeWith(Object result) {
        p337za.s.b(result);
        this.state = 4;
    }
}
