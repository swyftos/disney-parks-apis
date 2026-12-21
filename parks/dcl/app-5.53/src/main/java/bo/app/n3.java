package bo.app;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.braze.support.DateTimeUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class n3 extends n5 {
    public /* synthetic */ n3(p5 p5Var, double d, Double d2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? p5.d.a() : p5Var, (i & 2) != 0 ? DateTimeUtils.nowInSecondsPrecise() : d, (i & 4) != 0 ? null : d2, (i & 8) != 0 ? false : z);
    }

    public final void A() {
        a(true);
        a(Double.valueOf(DateTimeUtils.nowInSecondsPrecise()));
    }

    @Override // bo.app.n5
    public void a(Double d) {
        super.a(d);
    }

    @Override // bo.app.n5
    public String toString() {
        return "\nMutableSession(sessionId=" + s() + ", startTime=" + x() + ", endTime=" + w() + ", isSealed=" + y() + ", duration=" + v() + ')';
    }

    @Override // bo.app.n5
    public Double w() {
        return super.w();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(p5 p5Var, double d, Double d2, boolean z) {
        super(p5Var, d, d2, z);
        Intrinsics.checkNotNullParameter(p5Var, AssuranceConstants.SocketURLKeys.SESSION_ID);
    }
}
