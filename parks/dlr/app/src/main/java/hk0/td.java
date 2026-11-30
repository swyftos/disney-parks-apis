package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class td extends Lambda implements Function0 {
    public final /* synthetic */ int l;
    public final /* synthetic */ int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td(int i, int i2) {
        super(0);
        this.l = i;
        this.p = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "Thread count: " + this.l + ", priority: " + this.p;
    }
}
