package yj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class gk extends Lambda implements Function0<Boolean> {
    public static final gk a = new gk();

    public gk() {
        super(0);
    }

    public final Object invoke() {
        return Boolean.valueOf(xi.c.a(ni.a.INSTANCE.a(), "enable_heap_triplet"));
    }
}
