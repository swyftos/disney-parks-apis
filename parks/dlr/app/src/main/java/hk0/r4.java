package hk0;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r4 {
    public final Function0 a;
    public final j3 b;
    public final ConcurrentHashMap c;

    public r4(Function0 initialValueSupplier) {
        Intrinsics.checkNotNullParameter(initialValueSupplier, "initialValueSupplier");
        this.a = initialValueSupplier;
        this.b = new j3(this);
        this.c = new ConcurrentHashMap();
    }
}
