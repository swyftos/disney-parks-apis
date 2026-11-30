package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z2 extends Lambda implements Function0 {
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(int i) {
        super(0);
        this.l = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "Warm up video encoder with frame count: " + this.l;
    }
}
