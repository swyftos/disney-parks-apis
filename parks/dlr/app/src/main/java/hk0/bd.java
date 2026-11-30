package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bd extends Lambda implements Function0 {
    public final /* synthetic */ ym l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(ym ymVar) {
        super(0);
        this.l = ymVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "Setup with the config: " + this.l;
    }
}
