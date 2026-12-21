package Ca;

import Ka.p;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001:\u0002\u0013\u0014J*\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H¦\u0002¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00028\u00002\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\nH&¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u00002\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"LCa/i;", "", "LCa/i$b;", "E", "LCa/i$c;", "key", "get", "(LCa/i$c;)LCa/i$b;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;LKa/p;)Ljava/lang/Object;", "context", "plus", "(LCa/i;)LCa/i;", "minusKey", "(LCa/i$c;)LCa/i;", "c", "b", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface i {

    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static i b(i iVar, i context) {
            C4448t.f(context, "context");
            return context == j.f1408a ? iVar : (i) context.fold(iVar, new p() { // from class: Ca.h
                @Override // Ka.p
                public final Object invoke(Object obj, Object obj2) {
                    return i.a.c((i) obj, (i.b) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static i c(i acc, b element) {
            C4448t.f(acc, "acc");
            C4448t.f(element, "element");
            i iVarMinusKey = acc.minusKey(element.getKey());
            j jVar = j.f1408a;
            if (iVarMinusKey == jVar) {
                return element;
            }
            f.Companion bVar = f.INSTANCE;
            f fVar = (f) iVarMinusKey.get(bVar);
            if (fVar == null) {
                return new d(iVarMinusKey, element);
            }
            i iVarMinusKey2 = iVarMinusKey.minusKey(bVar);
            return iVarMinusKey2 == jVar ? new d(element, fVar) : new d(new d(iVarMinusKey2, element), fVar);
        }
    }

    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J*\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LCa/i$b;", "LCa/i;", "E", "LCa/i$c;", "key", "get", "(LCa/i$c;)LCa/i$b;", "getKey", "()LCa/i$c;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b extends i {

        /* JADX INFO: compiled from: CoroutineContext.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            public static <R> R a(b bVar, R r10, p<? super R, ? super b, ? extends R> operation) {
                C4448t.f(operation, "operation");
                return operation.invoke(r10, bVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends b> E b(b bVar, c<E> key) {
                C4448t.f(key, "key");
                if (!C4448t.a(bVar.getKey(), key)) {
                    return null;
                }
                C4448t.d(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static i c(b bVar, c<?> key) {
                C4448t.f(key, "key");
                return C4448t.a(bVar.getKey(), key) ? j.f1408a : bVar;
            }

            public static i d(b bVar, i context) {
                C4448t.f(context, "context");
                return a.b(bVar, context);
            }
        }

        @Override // Ca.i
        <E extends b> E get(c<E> key);

        c<?> getKey();
    }

    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"LCa/i$c;", "LCa/i$b;", "E", "", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface c<E extends b> {
    }

    <R> R fold(R initial, p<? super R, ? super b, ? extends R> operation);

    <E extends b> E get(c<E> key);

    i minusKey(c<?> key);

    i plus(i context);
}
