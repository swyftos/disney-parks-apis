package p275v0;

import Ka.l;
import Ka.p;
import Xa.C2057k;
import Xa.InterfaceC2085y0;
import Xa.L;
import Xa.M;
import Za.g;
import Za.j;
import Za.k;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: SimpleActor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Be\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\t\u0012\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R0\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lv0/A;", "T", "", "LXa/L;", "scope", "Lkotlin/Function1;", "", "Lza/G;", "onComplete", "Lkotlin/Function2;", "onUndeliveredElement", "LCa/e;", "consumeMessage", "<init>", "(LXa/L;LKa/l;LKa/p;LKa/p;)V", "msg", "e", "(Ljava/lang/Object;)V", "a", "LXa/L;", "b", "LKa/p;", "LZa/g;", "c", "LZa/g;", "messageQueue", "Lv0/b;", "d", "Lv0/b;", "remainingMessages", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final L scope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p<T, Ca.e<? super G>, Object> consumeMessage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final g<T> messageQueue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C5342b remainingMessages;

    /* JADX INFO: compiled from: SimpleActor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "ex", "Lza/G;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class a extends AbstractC4450v implements l<Throwable, G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l<Throwable, G> f56808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ A<T> f56809b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<T, Throwable, G> f56810c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(l<? super Throwable, G> lVar, A<T> a10, p<? super T, ? super Throwable, G> pVar) {
            super(1);
            this.f56808a = lVar;
            this.f56809b = a10;
            this.f56810c = pVar;
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(Throwable th) {
            invoke2(th);
            return G.f62060a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            G g10;
            this.f56808a.invoke(th);
            ((A) this.f56809b).messageQueue.g(th);
            do {
                Object objF = k.f(((A) this.f56809b).messageQueue.f());
                if (objF != null) {
                    this.f56810c.invoke((T) objF, th);
                    g10 = G.f62060a;
                } else {
                    g10 = null;
                }
            } while (g10 != null);
        }
    }

    /* JADX INFO: compiled from: SimpleActor.kt */
    @f(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", l = {121, 121}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class b extends p144kotlin.coroutines.jvm.internal.l implements p<L, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56811j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f56812k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ A<T> f56813l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(A<T> a10, Ca.e<? super b> eVar) {
            super(2, eVar);
            this.f56813l = a10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            return new b(this.f56813l, eVar);
        }

        @Override // Ka.p
        public final Object invoke(L l10, Ca.e<? super G> eVar) {
            return ((b) create(l10, eVar)).invokeSuspend(G.f62060a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0051 A[PHI: r1 r6
  0x0051: PHI (r1v1 Ka.p) = (r1v2 Ka.p), (r1v4 Ka.p) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
  0x0051: PHI (r6v5 java.lang.Object) = (r6v12 java.lang.Object), (r6v0 java.lang.Object) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            if (r1.invoke(r6, r5) == r0) goto L17;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005a -> B:18:0x005d). Please report as a decompilation issue!!! */
        @Override // p144kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            p pVar;
            Object objF = Da.b.f();
            int i10 = this.f56812k;
            if (i10 == 0) {
                s.b(obj);
                if (((A) this.f56813l).remainingMessages.b() <= 0) {
                    throw new IllegalStateException("Check failed.");
                }
                M.c(((A) this.f56813l).scope);
                pVar = ((A) this.f56813l).consumeMessage;
                g gVar = ((A) this.f56813l).messageQueue;
                this.f56811j = pVar;
                this.f56812k = 1;
                obj = gVar.e(this);
                if (obj != objF) {
                    this.f56811j = null;
                    this.f56812k = 2;
                }
                return objF;
            }
            if (i10 == 1) {
                pVar = (p) this.f56811j;
                s.b(obj);
                this.f56811j = null;
                this.f56812k = 2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            if (((A) this.f56813l).remainingMessages.a() == 0) {
                return G.f62060a;
            }
            M.c(((A) this.f56813l).scope);
            pVar = ((A) this.f56813l).consumeMessage;
            g gVar2 = ((A) this.f56813l).messageQueue;
            this.f56811j = pVar;
            this.f56812k = 1;
            obj = gVar2.e(this);
            if (obj != objF) {
                this.f56811j = null;
                this.f56812k = 2;
            }
            return objF;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public A(L scope, l<? super Throwable, G> onComplete, p<? super T, ? super Throwable, G> onUndeliveredElement, p<? super T, ? super Ca.e<? super G>, ? extends Object> consumeMessage) {
        C4448t.f(scope, "scope");
        C4448t.f(onComplete, "onComplete");
        C4448t.f(onUndeliveredElement, "onUndeliveredElement");
        C4448t.f(consumeMessage, "consumeMessage");
        this.scope = scope;
        this.consumeMessage = consumeMessage;
        this.messageQueue = j.b(Integer.MAX_VALUE, null, null, 6, null);
        this.remainingMessages = new C5342b(0);
        InterfaceC2085y0 interfaceC2085y0 = (InterfaceC2085y0) scope.getCoroutineContext().get(InterfaceC2085y0.INSTANCE);
        if (interfaceC2085y0 != null) {
            interfaceC2085y0.K(new a(onComplete, this, onUndeliveredElement));
        }
    }

    public final void e(T msg) throws Throwable {
        Object objD = this.messageQueue.d(msg);
        if (objD instanceof k.Closed) {
            Throwable thE = k.e(objD);
            if (thE != null) {
                throw thE;
            }
            throw new ClosedSendChannelException("Channel was closed normally");
        }
        if (!k.i(objD)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.remainingMessages.c() == 0) {
            C2057k.d(this.scope, null, null, new b(this, null), 3, null);
        }
    }
}
