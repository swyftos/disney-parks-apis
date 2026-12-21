package p012ab;

import Ca.e;
import Ca.i;
import Ca.j;
import Da.b;
import Ka.p;
import Za.s;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.jvm.internal.C4440k;
import p337za.G;

/* JADX INFO: renamed from: ab.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BO\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0094@¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R6\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lab/b;", "T", "Lab/c;", "Lkotlin/Function2;", "LZa/s;", "LCa/e;", "Lza/G;", "", "block", "LCa/i;", "context", "", "capacity", "LZa/a;", "onBufferOverflow", "<init>", "(LKa/p;LCa/i;ILZa/a;)V", "scope", "f", "(LZa/s;LCa/e;)Ljava/lang/Object;", "Lbb/d;", "g", "(LCa/i;ILZa/a;)Lbb/d;", "e", "LKa/p;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class C2238b<T> extends C2239c<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p<s<? super T>, e<? super G>, Object> block;

    /* JADX INFO: renamed from: ab.b$a */
    /* JADX INFO: compiled from: Builders.kt */
    @f(c = "kotlinx.coroutines.flow.CallbackFlowBuilder", f = "Builders.kt", l = {330}, m = "collectTo")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f14847j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f14848k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C2238b<T> f14849l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f14850m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C2238b<T> c2238b, e<? super a> eVar) {
            super(eVar);
            this.f14849l = c2238b;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f14848k = obj;
            this.f14850m |= Integer.MIN_VALUE;
            return this.f14849l.f(null, this);
        }
    }

    public /* synthetic */ C2238b(p pVar, i iVar, int i10, Za.a aVar, int i11, C4440k c4440k) {
        this(pVar, (i11 & 2) != 0 ? j.f1408a : iVar, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? Za.a.SUSPEND : aVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p012ab.C2239c, p026bb.d
    protected Object f(s<? super T> sVar, e<? super G> eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f14850m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f14850m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object obj = aVar.f14848k;
        Object objF = b.f();
        int i11 = aVar.f14850m;
        if (i11 == 0) {
            p337za.s.b(obj);
            aVar.f14847j = sVar;
            aVar.f14850m = 1;
            if (super.f(sVar, aVar) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar = (s) aVar.f14847j;
            p337za.s.b(obj);
        }
        if (sVar.n()) {
            return G.f62060a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // p026bb.d
    protected p026bb.d<T> g(i context, int capacity, Za.a onBufferOverflow) {
        return new C2238b(this.block, context, capacity, onBufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2238b(p<? super s<? super T>, ? super e<? super G>, ? extends Object> pVar, i iVar, int i10, Za.a aVar) {
        super(pVar, iVar, i10, aVar);
        this.block = pVar;
    }
}
