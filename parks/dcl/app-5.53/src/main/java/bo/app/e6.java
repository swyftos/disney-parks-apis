package bo.app;

import com.braze.enums.BrazeDateFormat;
import com.braze.support.DateTimeUtils;
import java.util.TimeZone;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class e6 {
    public static final a e = new a(null);
    private final double a;
    private final double b;
    private long c = DateTimeUtils.nowInMilliseconds();
    private double d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public e6(int i, int i2) {
        this.a = RangesKt.coerceAtLeast(i, 1);
        this.b = RangesKt.coerceAtLeast(i2, 1);
        this.d = i;
    }

    public final boolean a() {
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        double dA = a(jNowInMilliseconds);
        this.d = dA;
        this.c = jNowInMilliseconds;
        if (dA < 1.0d) {
            return false;
        }
        this.d = dA - ((double) 1);
        return true;
    }

    public final long b() {
        double dA = a(DateTimeUtils.nowInMilliseconds());
        this.d = dA;
        if (dA >= 1.0d) {
            return 0L;
        }
        return Math.max(0L, (long) ((((double) 1) - dA) * this.b * ((double) 1000)));
    }

    public String toString() {
        return "(capacity=" + this.a + ", refillRate=" + this.b + ", lastCallAt='" + DateTimeUtils.formatDateFromMillis$default(this.c, (BrazeDateFormat) null, (TimeZone) null, 3, (Object) null) + "', currentTokenCount=" + a(DateTimeUtils.nowInMilliseconds()) + ')';
    }

    public final double a(long j) {
        return Math.min(this.d + (((j - this.c) / this.b) / ((double) 1000)), this.a);
    }
}
