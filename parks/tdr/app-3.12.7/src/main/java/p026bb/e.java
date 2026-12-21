package p026bb;

import Ca.i;
import Da.b;
import Ka.p;
import p039cb.I;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.a;
import p144kotlin.coroutines.jvm.internal.h;
import p144kotlin.jvm.internal.V;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001aZ\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00028\u00012\b\b\u0002\u0010\n\u001a\u00020\t2\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000bH\u0080@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"T", "Lab/e;", "LCa/i;", "emitContext", "d", "(Lab/e;LCa/i;)Lab/e;", "V", "newContext", "value", "", "countOrElement", "Lkotlin/Function2;", "LCa/e;", "block", "b", "(LCa/i;Ljava/lang/Object;Ljava/lang/Object;LKa/p;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e {
    public static final <T, V> Object b(i iVar, V v10, Object obj, p<? super V, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super T> eVar) {
        Object objI = I.i(iVar, obj);
        try {
            s sVar = new s(eVar, iVar);
            Object objD = !(pVar instanceof a) ? b.d(pVar, v10, sVar) : ((p) V.f(pVar, 2)).invoke(v10, sVar);
            I.f(iVar, objI);
            if (objD == b.f()) {
                h.c(eVar);
            }
            return objD;
        } catch (Throwable th) {
            I.f(iVar, objI);
            throw th;
        }
    }

    public static /* synthetic */ Object c(i iVar, Object obj, Object obj2, p pVar, Ca.e eVar, int i10, Object obj3) {
        if ((i10 & 4) != 0) {
            obj2 = I.g(iVar);
        }
        return b(iVar, obj, obj2, pVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> p012ab.e<T> d(p012ab.e<? super T> eVar, i iVar) {
        return !(eVar instanceof r) ? new t(eVar, iVar) : eVar;
    }
}
