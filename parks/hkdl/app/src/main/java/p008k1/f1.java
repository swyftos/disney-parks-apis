package p008k1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class f1 implements Function1<Long, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Function1<Long, Object> f19053a;

    /* JADX WARN: Multi-variable type inference failed */
    public f1(Function1<? super Long, Object> function1) {
        this.f19053a = function1;
    }

    public final Object a(long j6) {
        return this.f19053a.invoke(Long.valueOf(j6 / 1000000));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return a(((Number) obj).longValue());
    }
}
