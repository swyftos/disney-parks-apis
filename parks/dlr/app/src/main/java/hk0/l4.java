package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l4 extends Lambda implements Function0 {
    public final /* synthetic */ Ref.BooleanRef l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(Ref.BooleanRef booleanRef) {
        super(0);
        this.l = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "NoiseSuppressor enabled with result " + this.l.element;
    }
}
