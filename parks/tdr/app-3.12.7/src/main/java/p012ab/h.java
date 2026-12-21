package p012ab;

import Ca.e;
import Da.b;
import Za.i;
import Za.n;
import Za.u;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.f;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a.\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a6\u0010\t\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lab/e;", "LZa/u;", "channel", "Lza/G;", "b", "(Lab/e;LZa/u;LCa/e;)Ljava/lang/Object;", "", "consume", "c", "(Lab/e;LZa/u;ZLCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class h {

    /* JADX INFO: compiled from: Channels.kt */
    @f(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", l = {32, 33}, m = "emitAllImpl$FlowKt__ChannelsKt")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a<T> extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f14852j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f14853k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f14854l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f14855m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f14856n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14857o;

        a(e<? super a> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f14856n = obj;
            this.f14857o |= Integer.MIN_VALUE;
            return h.c(null, null, false, this);
        }
    }

    public static final <T> Object b(e<? super T> eVar, u<? extends T> uVar, e<? super G> eVar2) {
        Object objC = c(eVar, uVar, true, eVar2);
        return objC == b.f() ? objC : G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r2.emit(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object c(e<? super T> eVar, u<? extends T> uVar, boolean z10, e<? super G> eVar2) {
        a aVar;
        i<? extends T> it;
        i<? extends T> iVar;
        e<? super T> eVar3;
        Object objB;
        if (eVar2 instanceof a) {
            aVar = (a) eVar2;
            int i10 = aVar.f14857o;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f14857o = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar2);
            }
        } else {
            aVar = new a(eVar2);
        }
        Object obj = aVar.f14856n;
        Object objF = b.f();
        int i11 = aVar.f14857o;
        try {
            if (i11 == 0) {
                s.b(obj);
                f.j(eVar);
                it = uVar.iterator();
                aVar.f14852j = eVar;
                aVar.f14853k = uVar;
                aVar.f14854l = it;
                aVar.f14855m = z10;
                aVar.f14857o = 1;
                objB = it.b(aVar);
                if (objB == objF) {
                    eVar3 = eVar;
                    iVar = it;
                    obj = objB;
                    if (!((Boolean) obj).booleanValue()) {
                        if (z10) {
                            n.a(uVar, null);
                        }
                        return G.f62060a;
                    }
                    T next = iVar.next();
                    aVar.f14852j = eVar3;
                    aVar.f14853k = uVar;
                    aVar.f14854l = iVar;
                    aVar.f14855m = z10;
                    aVar.f14857o = 2;
                }
                return objF;
            }
            if (i11 == 1) {
                z10 = aVar.f14855m;
                iVar = (i) aVar.f14854l;
                uVar = (u) aVar.f14853k;
                eVar3 = (e) aVar.f14852j;
                s.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    if (z10) {
                        n.a(uVar, null);
                    }
                    return G.f62060a;
                }
                T next2 = iVar.next();
                aVar.f14852j = eVar3;
                aVar.f14853k = uVar;
                aVar.f14854l = iVar;
                aVar.f14855m = z10;
                aVar.f14857o = 2;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = aVar.f14855m;
                iVar = (i) aVar.f14854l;
                uVar = (u) aVar.f14853k;
                eVar3 = (e) aVar.f14852j;
                s.b(obj);
            }
            it = iVar;
            eVar = eVar3;
            aVar.f14852j = eVar;
            aVar.f14853k = uVar;
            aVar.f14854l = it;
            aVar.f14855m = z10;
            aVar.f14857o = 1;
            objB = it.b(aVar);
            if (objB == objF) {
                eVar3 = eVar;
                iVar = it;
                obj = objB;
                if (!((Boolean) obj).booleanValue()) {
                    if (z10) {
                        n.a(uVar, null);
                    }
                    return G.f62060a;
                }
                T next3 = iVar.next();
                aVar.f14852j = eVar3;
                aVar.f14853k = uVar;
                aVar.f14854l = iVar;
                aVar.f14855m = z10;
                aVar.f14857o = 2;
            }
            return objF;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z10) {
                    n.a(uVar, th);
                }
                throw th2;
            }
        }
    }
}
