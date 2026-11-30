package hk0;

import java.util.ArrayDeque;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b4 extends Lambda implements Function1 {
    public static final b4 l = new b4();

    public b4() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayDeque it = (ArrayDeque) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isEmpty()) {
            it.removeLast();
        }
        return Unit.INSTANCE;
    }
}
