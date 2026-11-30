package hk0;

import com.snap.camerakit.internal.n36;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g8 extends Lambda implements Function0 {
    public final /* synthetic */ g9 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(g9 g9Var) {
        super(0);
        this.l = g9Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.l.e ? new df(n36.CANVAS_API_DISCOVERABLE_API_QUERY_FIELD_NUMBER) : new df(10);
    }
}
