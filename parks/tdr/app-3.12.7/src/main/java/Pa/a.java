package Pa;

import java.lang.Comparable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Range.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, d2 = {"LPa/a;", "", "T", "", "value", "", "d", "(Ljava/lang/Comparable;)Z", "a", "()Ljava/lang/Comparable;", "start", "g", "endInclusive", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a<T extends Comparable<? super T>> {

    /* JADX INFO: renamed from: Pa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Range.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0105a {
        public static <T extends Comparable<? super T>> boolean a(a<T> aVar, T value) {
            C4448t.f(value, "value");
            return value.compareTo(aVar.a()) >= 0 && value.compareTo(aVar.g()) <= 0;
        }

        public static <T extends Comparable<? super T>> boolean b(a<T> aVar) {
            return aVar.a().compareTo(aVar.g()) > 0;
        }
    }

    T a();

    boolean d(T value);

    T g();
}
