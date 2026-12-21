package p012ab;

import Ca.e;
import Ca.i;
import Xa.InterfaceC2085y0;
import Za.a;
import p026bb.j;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096A¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0014\u0010\u001b\u001a\u00028\u00008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lab/r;", "T", "Lab/x;", "", "Lbb/j;", "flow", "LXa/y0;", "job", "<init>", "(Lab/x;LXa/y0;)V", "LCa/i;", "context", "", "capacity", "LZa/a;", "onBufferOverflow", "Lab/d;", "b", "(LCa/i;ILZa/a;)Lab/d;", "Lab/e;", "collector", "", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "LXa/y0;", "getValue", "()Ljava/lang/Object;", "value", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class r<T> implements x<T>, d, j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ x<T> f14911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2085y0 job;

    /* JADX WARN: Multi-variable type inference failed */
    public r(x<? extends T> xVar, InterfaceC2085y0 interfaceC2085y0) {
        this.f14911a = xVar;
        this.job = interfaceC2085y0;
    }

    @Override // p026bb.j
    public d<T> b(i context, int capacity, a onBufferOverflow) {
        return z.d(this, context, capacity, onBufferOverflow);
    }

    @Override // p012ab.t, p012ab.d
    public Object collect(e<? super T> eVar, e<?> eVar2) {
        return this.f14911a.collect(eVar, eVar2);
    }

    @Override // p012ab.x
    public T getValue() {
        return this.f14911a.getValue();
    }
}
