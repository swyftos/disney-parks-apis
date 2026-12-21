package p012ab;

import Ca.e;
import Da.b;
import p026bb.n;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.f;
import p337za.G;
import p337za.s;

/* JADX INFO: renamed from: ab.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Flow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H¦@¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lab/a;", "T", "Lab/d;", "", "<init>", "()V", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "d", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC2237a<T> implements d<T> {

    /* JADX INFO: renamed from: ab.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Flow.kt */
    @f(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {226}, m = "collect")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C0177a extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f14842j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f14843k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ AbstractC2237a<T> f14844l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f14845m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0177a(AbstractC2237a<T> abstractC2237a, e<? super C0177a> eVar) {
            super(eVar);
            this.f14844l = abstractC2237a;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f14843k = obj;
            this.f14845m |= Integer.MIN_VALUE;
            return this.f14844l.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p012ab.d
    public final Object collect(e<? super T> eVar, e<? super G> eVar2) throws Throwable {
        C0177a c0177a;
        n nVar;
        if (eVar2 instanceof C0177a) {
            c0177a = (C0177a) eVar2;
            int i10 = c0177a.f14845m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0177a.f14845m = i10 - Integer.MIN_VALUE;
            } else {
                c0177a = new C0177a(this, eVar2);
            }
        } else {
            c0177a = new C0177a(this, eVar2);
        }
        Object obj = c0177a.f14843k;
        Object objF = b.f();
        int i11 = c0177a.f14845m;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            nVar = (n) c0177a.f14842j;
            try {
                s.b(obj);
                nVar.releaseIntercepted();
                return G.f62060a;
            } catch (Throwable th) {
                th = th;
                nVar.releaseIntercepted();
                throw th;
            }
        }
        s.b(obj);
        n nVar2 = new n(eVar, c0177a.getContext());
        try {
            c0177a.f14842j = nVar2;
            c0177a.f14845m = 1;
            if (d(nVar2, c0177a) == objF) {
                return objF;
            }
            nVar = nVar2;
            nVar.releaseIntercepted();
            return G.f62060a;
        } catch (Throwable th2) {
            th = th2;
            nVar = nVar2;
            nVar.releaseIntercepted();
            throw th;
        }
    }

    public abstract Object d(e<? super T> eVar, e<? super G> eVar2);
}
