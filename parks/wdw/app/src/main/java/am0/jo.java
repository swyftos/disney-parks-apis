package am0;

import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes31.dex */
public final class jo extends Lambda implements Function0 {
    public static final jo l = new jo();

    public jo() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return com.google.common.collect.a1.b().g(1, 1).g(2, 2).g(Integer.valueOf(ConstantsKt.DEFAULT_BLOCK_SIZE), 2).g(Integer.valueOf(ConstantsKt.DEFAULT_BUFFER_SIZE), 2).a();
    }
}
