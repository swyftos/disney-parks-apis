package xt;

import bp.p;
import bp.q;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0013\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lxt/n;", "", "<init>", "()V", "Lbp/q;", "bd09Bounds", "a", "(Lbp/q;)Lbp/q;", "", "bdLatitude", "bdLongitude", "Lbp/p;", "c", "(DD)Lbp/p;", "wgsLatitude", "wgsLongitude", "h", "", "b", "(DD)[D", "latitude", "longitude", "e", "i", "d", "x", "y", "f", "(DD)D", "g", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n {
    public static final n INSTANCE = new n();

    private n() {
    }

    @JvmStatic
    public static final q a(q bd09Bounds) {
        Intrinsics.checkNotNullParameter(bd09Bounds, "bd09Bounds");
        p pVarC = c(bd09Bounds.d().getLatitude(), bd09Bounds.d().getLongitude());
        p pVarC2 = c(bd09Bounds.c().getLatitude(), bd09Bounds.c().getLongitude());
        return new q(new p(Math.min(pVarC.getLatitude(), pVarC2.getLatitude()), Math.min(pVarC.getLongitude(), pVarC2.getLongitude())), new p(Math.max(pVarC.getLatitude(), pVarC2.getLatitude()), Math.max(pVarC.getLongitude(), pVarC2.getLongitude())));
    }

    private final double[] b(double bdLatitude, double bdLongitude) {
        double d = bdLongitude - 0.0065d;
        double d2 = bdLatitude - 0.006d;
        double dSqrt = Math.sqrt((d * d) + (d2 * d2)) - (Math.sin(d2 * 52.35987755982988d) * 2.0E-5d);
        double dAtan2 = Math.atan2(d2, d) - (Math.cos(d * 52.35987755982988d) * 3.0E-6d);
        return new double[]{Math.sin(dAtan2) * dSqrt, dSqrt * Math.cos(dAtan2)};
    }

    @JvmStatic
    public static final p c(double bdLatitude, double bdLongitude) {
        n nVar = INSTANCE;
        double[] dArrB = nVar.b(bdLatitude, bdLongitude);
        double[] dArrE = nVar.e(dArrB[0], dArrB[1]);
        return new p(dArrE[0], dArrE[1]);
    }

    private final p d(double latitude, double longitude) {
        double dSqrt = Math.sqrt((longitude * longitude) + (latitude * latitude)) + (Math.sin(latitude * 52.35987755982988d) * 2.0E-5d);
        double dAtan2 = Math.atan2(latitude, longitude) + (Math.cos(longitude * 52.35987755982988d) * 3.0E-6d);
        return new p((dSqrt * Math.sin(dAtan2)) + 0.006d, (Math.cos(dAtan2) * dSqrt) + 0.0065d);
    }

    private final double[] e(double latitude, double longitude) {
        double d = latitude;
        double d2 = longitude;
        for (int i = 0; i < 6; i++) {
            double[] dArrI = INSTANCE.i(d, d2);
            d += latitude - dArrI[0];
            d2 += longitude - dArrI[1];
        }
        return new double[]{d, d2};
    }

    private final double f(double x, double y) {
        double d = x * 2.0d;
        double dSqrt = (-100.0d) + d + (y * 3.0d) + (y * 0.2d * y) + (0.1d * x * y) + (Math.sqrt(Math.abs(x)) * 0.2d) + ((((Math.sin((6.0d * x) * 3.141592653589793d) * 20.0d) + (Math.sin(d * 3.141592653589793d) * 20.0d)) * 2.0d) / 3.0d);
        double d2 = y * 3.141592653589793d;
        return dSqrt + ((((Math.sin(d2) * 20.0d) + (Math.sin((y / 3.0d) * 3.141592653589793d) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((y / 12.0d) * 3.141592653589793d) * 160.0d) + (((double) 320) * Math.sin(d2 / 30.0d))) * 2.0d) / 3.0d);
    }

    private final double g(double x, double y) {
        double d = x * 0.1d;
        return x + 300.0d + (y * 2.0d) + (d * x) + (d * y) + (Math.sqrt(Math.abs(x)) * 0.1d) + ((((Math.sin((6.0d * x) * 3.141592653589793d) * 20.0d) + (Math.sin((x * 2.0d) * 3.141592653589793d) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(x * 3.141592653589793d) * 20.0d) + (Math.sin((x / 3.0d) * 3.141592653589793d) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((x / 12.0d) * 3.141592653589793d) * 150.0d) + (Math.sin((x / 30.0d) * 3.141592653589793d) * 300.0d)) * 2.0d) / 3.0d);
    }

    @JvmStatic
    public static final p h(double wgsLatitude, double wgsLongitude) {
        n nVar = INSTANCE;
        double[] dArrI = nVar.i(wgsLatitude, wgsLongitude);
        return nVar.d(dArrI[0], dArrI[1]);
    }

    private final double[] i(double latitude, double longitude) {
        if (longitude < 72.004d || longitude > 137.8347d || latitude < 0.8293d || latitude > 55.8271d) {
            return new double[]{latitude, longitude};
        }
        double d = longitude - 105.0d;
        double d2 = latitude - 35.0d;
        double dF = f(d, d2);
        double dG = g(d, d2);
        double d3 = (latitude / 180.0d) * 3.141592653589793d;
        double dSin = Math.sin(d3);
        double d4 = ((double) 1) - ((0.006693421622965943d * dSin) * dSin);
        double dSqrt = Math.sqrt(d4);
        return new double[]{latitude + ((dF * 180.0d) / ((6335552.717000426d / (d4 * dSqrt)) * 3.141592653589793d)), longitude + ((dG * 180.0d) / (((6378245.0d / dSqrt) * Math.cos(d3)) * 3.141592653589793d))};
    }
}
