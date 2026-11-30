package ak;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class gk extends Lambda implements Function0<Boolean> {
    public static final gk l = new gk();

    public gk() {
        super(0);
    }

    public final Object invoke() {
        return Boolean.valueOf(zi.c.a(pi.a.INSTANCE.a(), "enable_heap_triplet"));
    }
}
