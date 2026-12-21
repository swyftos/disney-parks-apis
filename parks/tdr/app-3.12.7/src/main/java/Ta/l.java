package Ta;

import java.util.Iterator;
import p144kotlin.Metadata;
import p337za.G;

/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B\t\b\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH¦@¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LTa/l;", "T", "", "<init>", "()V", "value", "Lza/G;", "a", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "", "iterator", "c", "(Ljava/util/Iterator;LCa/e;)Ljava/lang/Object;", "LTa/j;", "sequence", "b", "(LTa/j;LCa/e;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class l<T> {
    public abstract Object a(T t10, Ca.e<? super G> eVar);

    public final Object b(j<? extends T> jVar, Ca.e<? super G> eVar) {
        Object objC = c(jVar.iterator(), eVar);
        return objC == Da.b.f() ? objC : G.f62060a;
    }

    public abstract Object c(Iterator<? extends T> it, Ca.e<? super G> eVar);
}
