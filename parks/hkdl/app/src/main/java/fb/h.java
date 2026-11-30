package fb;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import okio.k;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"\u001b\u0010\u0006\u001a\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0002¨\u0006\u0007"}, d2 = {"Lfb/a;", "d", "()Lfb/a;", "a", "Lkotlin/Lazy;", "b", "instance", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class h {
    private static final Lazy a = LazyKt.lazy(new Function0() { // from class: fb.g
        public final Object invoke() {
            return h.c();
        }
    });

    private static final a b() {
        return (a) a.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a c() {
        return new a.C0041a().b(k.SYSTEM_TEMPORARY_DIRECTORY.l("coil3_disk_cache")).a();
    }

    public static final a d() {
        return b();
    }
}
