package Ca;

import Ka.p;
import java.io.Serializable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00028\u00002\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\u00012\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\u000bJ\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"LCa/d;", "LCa/i;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "left", "LCa/i$b;", "element", "<init>", "(LCa/i;LCa/i$b;)V", "", "f", "()I", "", "d", "(LCa/i$b;)Z", "context", "e", "(LCa/d;)Z", "E", "LCa/i$c;", "key", "get", "(LCa/i$c;)LCa/i$b;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;LKa/p;)Ljava/lang/Object;", "minusKey", "(LCa/i$c;)LCa/i;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "a", "LCa/i;", "b", "LCa/i$b;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d implements i, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i left;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i.b element;

    public d(i left, i.b element) {
        C4448t.f(left, "left");
        C4448t.f(element, "element");
        this.left = left;
        this.element = element;
    }

    private final boolean d(i.b element) {
        return C4448t.a(get(element.getKey()), element);
    }

    private final boolean e(d context) {
        while (d(context.element)) {
            i iVar = context.left;
            if (!(iVar instanceof d)) {
                C4448t.d(iVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return d((i.b) iVar);
            }
            context = (d) iVar;
        }
        return false;
    }

    private final int f() {
        int i10 = 2;
        while (true) {
            i iVar = this.left;
            this = iVar instanceof d ? (d) iVar : null;
            if (this == null) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g(String acc, i.b element) {
        C4448t.f(acc, "acc");
        C4448t.f(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + ", " + element;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof d)) {
            return false;
        }
        d dVar = (d) other;
        return dVar.f() == f() && dVar.e(this);
    }

    @Override // Ca.i
    public <R> R fold(R initial, p<? super R, ? super i.b, ? extends R> operation) {
        C4448t.f(operation, "operation");
        return operation.invoke((Object) this.left.fold(initial, operation), this.element);
    }

    @Override // Ca.i
    public <E extends i.b> E get(i.c<E> key) {
        C4448t.f(key, "key");
        while (true) {
            E e10 = (E) this.element.get(key);
            if (e10 != null) {
                return e10;
            }
            i iVar = this.left;
            if (!(iVar instanceof d)) {
                return (E) iVar.get(key);
            }
            this = (d) iVar;
        }
    }

    public int hashCode() {
        return this.left.hashCode() + this.element.hashCode();
    }

    @Override // Ca.i
    public i minusKey(i.c<?> key) {
        C4448t.f(key, "key");
        if (this.element.get(key) != null) {
            return this.left;
        }
        i iVarMinusKey = this.left.minusKey(key);
        if (iVarMinusKey == this.left) {
            return this;
        }
        return iVarMinusKey == j.f1408a ? this.element : new d(iVarMinusKey, this.element);
    }

    @Override // Ca.i
    public i plus(i iVar) {
        return i.a.b(this, iVar);
    }

    public String toString() {
        return '[' + ((String) fold("", new p() { // from class: Ca.c
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return d.g((String) obj, (i.b) obj2);
            }
        })) + ']';
    }
}
