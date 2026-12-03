package p002ab;

import Ca.e;
import Da.b;
import Za.i;
import Za.n;
import Za.u;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.d;
import p032kotlin.coroutines.jvm.internal.f;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a.\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a6\u0010\t\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lab/e;", "LZa/u;", "channel", "Lza/G;", "b", "(Lab/e;LZa/u;LCa/e;)Ljava/lang/Object;", "", "consume", "c", "(Lab/e;LZa/u;ZLCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class h {

    /* JADX INFO: compiled from: Channels.kt */
    @f(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", l = {32, 33}, m = "emitAllImpl$FlowKt__ChannelsKt")
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class a<T> extends d {
        Object j;
        Object k;
        Object l;
        boolean m;
        /* synthetic */ Object n;
        int o;

        a(e<? super a> eVar) {
            super(eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.o |= Integer.MIN_VALUE;
            return h.c(null, null, false, this);
        }
    }

    public static final <T> Object b(e<? super T> eVar, u<? extends T> uVar, e<? super G> eVar2) {
        Object objC = c(eVar, uVar, true, eVar2);
        return objC == b.f() ? objC : G.a;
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
    public static final <T> Object c(e<? super T> eVar, u<? extends T> uVar, boolean z, e<? super G> eVar2) {
        a aVar;
        i<? extends T> it;
        i<? extends T> iVar;
        e<? super T> eVar3;
        Object objB;
        if (eVar2 instanceof a) {
            aVar = (a) eVar2;
            int i = aVar.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.o = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar2);
            }
        } else {
            aVar = new a(eVar2);
        }
        Object obj = aVar.n;
        Object objF = b.f();
        int i2 = aVar.o;
        try {
            if (i2 == 0) {
                s.b(obj);
                f.j(eVar);
                it = uVar.iterator();
                aVar.j = eVar;
                aVar.k = uVar;
                aVar.l = it;
                aVar.m = z;
                aVar.o = 1;
                objB = it.b(aVar);
                if (objB == objF) {
                    eVar3 = eVar;
                    iVar = it;
                    obj = objB;
                    if (!((Boolean) obj).booleanValue()) {
                        if (z) {
                            n.a(uVar, null);
                        }
                        return G.a;
                    }
                    T next = iVar.next();
                    aVar.j = eVar3;
                    aVar.k = uVar;
                    aVar.l = iVar;
                    aVar.m = z;
                    aVar.o = 2;
                }
                return objF;
            }
            if (i2 == 1) {
                z = aVar.m;
                iVar = (i) aVar.l;
                uVar = (u) aVar.k;
                eVar3 = (e) aVar.j;
                s.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    if (z) {
                        n.a(uVar, null);
                    }
                    return G.a;
                }
                T next2 = iVar.next();
                aVar.j = eVar3;
                aVar.k = uVar;
                aVar.l = iVar;
                aVar.m = z;
                aVar.o = 2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = aVar.m;
                iVar = (i) aVar.l;
                uVar = (u) aVar.k;
                eVar3 = (e) aVar.j;
                s.b(obj);
            }
            it = iVar;
            eVar = eVar3;
            aVar.j = eVar;
            aVar.k = uVar;
            aVar.l = it;
            aVar.m = z;
            aVar.o = 1;
            objB = it.b(aVar);
            if (objB == objF) {
                eVar3 = eVar;
                iVar = it;
                obj = objB;
                if (!((Boolean) obj).booleanValue()) {
                    if (z) {
                        n.a(uVar, null);
                    }
                    return G.a;
                }
                T next3 = iVar.next();
                aVar.j = eVar3;
                aVar.k = uVar;
                aVar.l = iVar;
                aVar.m = z;
                aVar.o = 2;
            }
            return objF;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z) {
                    n.a(uVar, th);
                }
                throw th2;
            }
        }
    }
}
