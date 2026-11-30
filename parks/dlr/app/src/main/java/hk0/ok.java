package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ok extends Lambda implements Function0 {
    public final /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok(boolean z) {
        super(0);
        this.l = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "start. Using persistent surface: " + this.l;
    }
}
