package p008n1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class s1 implements Function1<Long, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Function1<Long, Object> f19803a;

    /* JADX WARN: Multi-variable type inference failed */
    public s1(Function1<? super Long, Object> function1) {
        this.f19803a = function1;
    }

    public final Object a(long j6) {
        return this.f19803a.invoke(Long.valueOf(j6 / 1000000));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return a(((Number) obj).longValue());
    }
}
