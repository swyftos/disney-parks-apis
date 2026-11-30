package e00;

import android.util.DisplayMetrics;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.google.zxing.qrcode.decoder.f;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import vd0.g;
import vd0.l;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Le00/a;", "", "<init>", "()V", "", "moduleCount", "", "widthRatio", "deviceLogicalWidthDp", "milPerPoint", "Le00/a$a;", "d", "(IDDD)Le00/a$a;", "", "content", "c", "(Ljava/lang/String;)Ljava/lang/Integer;", "Landroid/util/DisplayMetrics;", "displayMetrics", "a", "(Landroid/util/DisplayMetrics;)D", "b", "(Ljava/lang/String;DD)D", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final a INSTANCE = new a();

    /* JADX INFO: renamed from: e00.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001c\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001e\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"Le00/a$a;", "", "", "moduleCount", "", "widthRatio", "modulePt", "moduleMil", "<init>", "(IDDD)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getModuleCount", "D", "c", "()D", "getModulePt", "getModuleMil", "b", "()Z", "meetsProductionTarget", "a", "breachesDensityFloor", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Result {
        private final int moduleCount;
        private final double moduleMil;
        private final double modulePt;
        private final double widthRatio;

        public Result(int i, double d, double d2, double d3) {
            this.moduleCount = i;
            this.widthRatio = d;
            this.modulePt = d2;
            this.moduleMil = d3;
        }

        public final boolean a() {
            return !b();
        }

        public final boolean b() {
            return this.moduleMil >= 12.7d;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final double getWidthRatio() {
            return this.widthRatio;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.moduleCount == result.moduleCount && Double.compare(this.widthRatio, result.widthRatio) == 0 && Double.compare(this.modulePt, result.modulePt) == 0 && Double.compare(this.moduleMil, result.moduleMil) == 0;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.moduleCount) * 31) + Double.hashCode(this.widthRatio)) * 31) + Double.hashCode(this.modulePt)) * 31) + Double.hashCode(this.moduleMil);
        }

        public String toString() {
            return "Result(moduleCount=" + this.moduleCount + ", widthRatio=" + this.widthRatio + ", modulePt=" + this.modulePt + ", moduleMil=" + this.moduleMil + ")";
        }
    }

    private a() {
    }

    public final double a(DisplayMetrics displayMetrics) {
        Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
        float f = displayMetrics.xdpi;
        float f2 = displayMetrics.density;
        if (f <= 0.0f || f2 <= 0.0f) {
            return 6.15d;
        }
        return (((double) f2) * 1000.0d) / ((double) f);
    }

    public final double b(String content, double deviceLogicalWidthDp, double milPerPoint) {
        Intrinsics.checkNotNullParameter(content, "content");
        Integer numC = c(content);
        if (numC == null) {
            return 0.75d;
        }
        int iIntValue = numC.intValue();
        if (!d(iIntValue, 0.75d, deviceLogicalWidthDp, milPerPoint).a()) {
            return RangesKt.coerceIn(0.75d, 0.65d, 0.9d);
        }
        Result resultD = d(iIntValue, 0.9d, deviceLogicalWidthDp, milPerPoint);
        return resultD.b() ? RangesKt.coerceIn(resultD.getWidthRatio(), 0.65d, 0.9d) : RangesKt.coerceIn(0.9d, 0.65d, 0.9d);
    }

    public final Integer c(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            return Integer.valueOf(new l().a(content, vd0.a.QR_CODE, 1, 1, MapsKt.mapOf(new Pair[]{TuplesKt.to(g.ERROR_CORRECTION, f.H), TuplesKt.to(g.MARGIN, 0)})).n());
        } catch (Exception unused) {
            return null;
        }
    }

    public final Result d(int moduleCount, double widthRatio, double deviceLogicalWidthDp, double milPerPoint) {
        int i = moduleCount + 8;
        double d = i > 0 ? (deviceLogicalWidthDp * widthRatio) / ((double) i) : 0.0d;
        return new Result(moduleCount, widthRatio, d, d * milPerPoint);
    }
}
