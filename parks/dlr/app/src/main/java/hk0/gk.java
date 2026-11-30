package hk0;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gk extends Lambda implements Function2 {
    public static final gk l = new gk();

    public gk() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        ((Number) obj2).longValue();
        return Long.valueOf(jLongValue);
    }
}
