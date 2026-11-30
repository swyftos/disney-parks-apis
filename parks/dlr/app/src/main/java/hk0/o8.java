package hk0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class o8 implements x1 {
    public final /* synthetic */ Function1 a;

    public o8(le function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // hk0.x1
    public final /* synthetic */ boolean a(Object obj) {
        return ((Boolean) this.a.invoke(obj)).booleanValue();
    }
}
