package Xa;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: Xa.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Await.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u000f\u000bB\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0086@¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u000b\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¨\u0006\u0010"}, d2 = {"LXa/e;", "T", "", "", "LXa/T;", "deferreds", "<init>", "([LXa/T;)V", "", "c", "(LCa/e;)Ljava/lang/Object;", "a", "[LXa/T;", "Lkotlinx/atomicfu/AtomicInt;", "notCompletedCount", "b", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C2045e<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f13403b = AtomicIntegerFieldUpdater.newUpdater(C2045e.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final T<T>[] deferreds;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* JADX INFO: renamed from: Xa.e$a */
    /* JADX INFO: compiled from: Await.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R<\u0010\u001d\u001a\u000e\u0018\u00010\u0016R\b\u0012\u0004\u0012\u00028\u00000\u00172\u0012\u0010\u0018\u001a\u000e\u0018\u00010\u0016R\b\u0012\u0004\u0012\u00028\u00000\u00178F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001d\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0018\u00010\u0016R\b\u0012\u0004\u0012\u00028\u00000\u00170\"8\u0002X\u0082\u0004¨\u0006$"}, d2 = {"LXa/e$a;", "LXa/C0;", "LXa/n;", "", "continuation", "<init>", "(LXa/e;LXa/n;)V", "", "cause", "Lza/G;", "x", "(Ljava/lang/Throwable;)V", "e", "LXa/n;", "LXa/e0;", "f", "LXa/e0;", "A", "()LXa/e0;", "D", "(LXa/e0;)V", "handle", "LXa/e$b;", "LXa/e;", "value", "z", "()LXa/e$b;", "C", "(LXa/e$b;)V", "disposer", "", "w", "()Z", "onCancelling", "Lkotlinx/atomicfu/AtomicRef;", "_disposer", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class a extends C0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f13405h = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC2063n<List<? extends T>> continuation;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public InterfaceC2046e0 handle;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2063n<? super List<? extends T>> interfaceC2063n) {
            this.continuation = interfaceC2063n;
        }

        public final InterfaceC2046e0 A() {
            InterfaceC2046e0 interfaceC2046e0 = this.handle;
            if (interfaceC2046e0 != null) {
                return interfaceC2046e0;
            }
            C4448t.w("handle");
            return null;
        }

        public final void C(C2045e<T>.b bVar) {
            f13405h.set(this, bVar);
        }

        public final void D(InterfaceC2046e0 interfaceC2046e0) {
            this.handle = interfaceC2046e0;
        }

        @Override // Xa.C0
        public boolean w() {
            return false;
        }

        @Override // Xa.C0
        public void x(Throwable cause) {
            if (cause != null) {
                Object objJ = this.continuation.j(cause);
                if (objJ != null) {
                    this.continuation.p(objJ);
                    C2045e<T>.b bVarZ = z();
                    if (bVarZ != null) {
                        bVarZ.a();
                        return;
                    }
                    return;
                }
                return;
            }
            if (C2045e.d().decrementAndGet(C2045e.this) == 0) {
                InterfaceC2063n<List<? extends T>> interfaceC2063n = this.continuation;
                T[] tArr = ((C2045e) C2045e.this).deferreds;
                ArrayList arrayList = new ArrayList(tArr.length);
                for (T t10 : tArr) {
                    arrayList.add(t10.k());
                }
                interfaceC2063n.resumeWith(p337za.r.b(arrayList));
            }
        }

        public final C2045e<T>.b z() {
            return (b) f13405h.get(this);
        }
    }

    /* JADX INFO: renamed from: Xa.e$b */
    /* JADX INFO: compiled from: Await.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f0\u0003R\b\u0012\u0004\u0012\u00028\u00000\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f0\u0003R\b\u0012\u0004\u0012\u00028\u00000\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012¨\u0006\u0013"}, d2 = {"LXa/e$b;", "LXa/m;", "", "LXa/e$a;", "LXa/e;", "nodes", "<init>", "(LXa/e;[LXa/e$a;)V", "Lza/G;", "a", "()V", "", "cause", "b", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "[LXa/e$a;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class b implements InterfaceC2061m {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final C2045e<T>.a[] nodes;

        public b(C2045e<T>.a[] aVarArr) {
            this.nodes = aVarArr;
        }

        public final void a() {
            for (C2045e<T>.a aVar : this.nodes) {
                aVar.A().g();
            }
        }

        @Override // Xa.InterfaceC2061m
        public void b(Throwable cause) {
            a();
        }

        public String toString() {
            return "DisposeHandlersOnCancel[" + this.nodes + ']';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2045e(T<? extends T>[] tArr) {
        this.deferreds = tArr;
        this.notCompletedCount$volatile = tArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicIntegerFieldUpdater d() {
        return f13403b;
    }

    public final Object c(Ca.e<? super List<? extends T>> eVar) {
        C2067p c2067p = new C2067p(Da.b.c(eVar), 1);
        c2067p.G();
        int length = this.deferreds.length;
        a[] aVarArr = new a[length];
        for (int i10 = 0; i10 < length; i10++) {
            T t10 = this.deferreds[i10];
            t10.start();
            a aVar = new a(c2067p);
            aVar.D(B0.j(t10, false, aVar, 1, null));
            p337za.G g10 = p337za.G.f62060a;
            aVarArr[i10] = aVar;
        }
        C2045e<T>.b bVar = new b(aVarArr);
        for (int i11 = 0; i11 < length; i11++) {
            aVarArr[i11].C(bVar);
        }
        if (c2067p.h()) {
            bVar.a();
        } else {
            r.c(c2067p, bVar);
        }
        Object objA = c2067p.A();
        if (objA == Da.b.f()) {
            p144kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objA;
    }
}
