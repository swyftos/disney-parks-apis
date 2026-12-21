package Ta;

import java.util.Iterator;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LTa/c;", "T", "K", "LTa/j;", "source", "Lkotlin/Function1;", "keySelector", "<init>", "(LTa/j;LKa/l;)V", "", "iterator", "()Ljava/util/Iterator;", "a", "LTa/j;", "b", "LKa/l;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c<T, K> implements j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j<T> source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Ka.l<T, K> keySelector;

    /* JADX WARN: Multi-variable type inference failed */
    public c(j<? extends T> source, Ka.l<? super T, ? extends K> keySelector) {
        C4448t.f(source, "source");
        C4448t.f(keySelector, "keySelector");
        this.source = source;
        this.keySelector = keySelector;
    }

    @Override // Ta.j
    public Iterator<T> iterator() {
        return new b(this.source.iterator(), this.keySelector);
    }
}
