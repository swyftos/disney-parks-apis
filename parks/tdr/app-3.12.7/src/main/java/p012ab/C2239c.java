package p012ab;

import Ca.e;
import Ca.i;
import Da.b;
import Ka.p;
import Za.a;
import Za.s;
import p026bb.d;
import p144kotlin.Metadata;
import p337za.G;

/* JADX INFO: renamed from: ab.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BO\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0094@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R6\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lab/c;", "T", "Lbb/d;", "Lkotlin/Function2;", "LZa/s;", "LCa/e;", "Lza/G;", "", "block", "LCa/i;", "context", "", "capacity", "LZa/a;", "onBufferOverflow", "<init>", "(LKa/p;LCa/i;ILZa/a;)V", "scope", "f", "(LZa/s;LCa/e;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "d", "LKa/p;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
class C2239c<T> extends d<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p<s<? super T>, e<? super G>, Object> block;

    /* JADX WARN: Multi-variable type inference failed */
    public C2239c(p<? super s<? super T>, ? super e<? super G>, ? extends Object> pVar, i iVar, int i10, a aVar) {
        super(iVar, i10, aVar);
        this.block = pVar;
    }

    static /* synthetic */ <T> Object k(C2239c<T> c2239c, s<? super T> sVar, e<? super G> eVar) {
        Object objInvoke = ((C2239c) c2239c).block.invoke(sVar, eVar);
        return objInvoke == b.f() ? objInvoke : G.f62060a;
    }

    @Override // p026bb.d
    protected Object f(s<? super T> sVar, e<? super G> eVar) {
        return k(this, sVar, eVar);
    }

    @Override // p026bb.d
    public String toString() {
        return "block[" + this.block + "] -> " + super.toString();
    }
}
