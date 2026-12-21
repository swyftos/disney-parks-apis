package p012ab;

import Ca.e;
import Da.b;
import Ka.p;
import p026bb.n;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.f;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0010\u0010\u0004\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR6\u0010\u0010\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f¨\u0006\u0011"}, d2 = {"Lab/B;", "T", "Lab/e;", "Lza/G;", "b", "(LCa/e;)Ljava/lang/Object;", "value", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "a", "Lab/e;", "collector", "Lkotlin/Function2;", "LCa/e;", "", "LKa/p;", "action", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class B<T> implements e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e<T> collector;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p<e<? super T>, e<? super G>, Object> action;

    /* JADX INFO: compiled from: Share.kt */
    @f(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", l = {418, 422}, m = "onSubscription")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f14836j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f14837k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f14838l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ B<T> f14839m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f14840n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(B<T> b10, e<? super a> eVar) {
            super(eVar);
            this.f14839m = b10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f14838l = obj;
            this.f14840n |= Integer.MIN_VALUE;
            return this.f14839m.b(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (((p012ab.B) r7).b(r0) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(e<? super G> eVar) throws Throwable {
        a aVar;
        Throwable th;
        n nVar;
        B<T> b10;
        e<T> eVar2;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f14840n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f14840n = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object obj = aVar.f14838l;
        Object objF = b.f();
        int i11 = aVar.f14840n;
        if (i11 != 0) {
            if (i11 == 1) {
                nVar = (n) aVar.f14837k;
                b10 = (B) aVar.f14836j;
                try {
                    s.b(obj);
                    nVar.releaseIntercepted();
                    eVar2 = b10.collector;
                    if (eVar2 instanceof B) {
                        return G.f62060a;
                    }
                    aVar.f14836j = null;
                    aVar.f14837k = null;
                    aVar.f14840n = 2;
                } catch (Throwable th2) {
                    th = th2;
                    nVar.releaseIntercepted();
                    throw th;
                }
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return G.f62060a;
        }
        s.b(obj);
        n nVar2 = new n(this.collector, aVar.getContext());
        try {
            p<e<? super T>, e<? super G>, Object> pVar = this.action;
            aVar.f14836j = this;
            aVar.f14837k = nVar2;
            aVar.f14840n = 1;
            if (pVar.invoke(nVar2, aVar) != objF) {
                b10 = this;
                nVar = nVar2;
                nVar.releaseIntercepted();
                eVar2 = b10.collector;
                if (eVar2 instanceof B) {
                    return G.f62060a;
                }
                aVar.f14836j = null;
                aVar.f14837k = null;
                aVar.f14840n = 2;
            }
            return objF;
        } catch (Throwable th3) {
            th = th3;
            nVar = nVar2;
            nVar.releaseIntercepted();
            throw th;
        }
    }

    @Override // p012ab.e
    public Object emit(T t10, e<? super G> eVar) {
        return this.collector.emit(t10, eVar);
    }
}
