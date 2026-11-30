package ak;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class f0 extends FunctionReferenceImpl implements Function0<Long> {
    public static final f0 l = new f0();

    public f0() {
        super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
    }

    public final Object invoke() {
        return Long.valueOf(System.currentTimeMillis());
    }
}
