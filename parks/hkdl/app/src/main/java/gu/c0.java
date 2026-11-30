package gu;

import com.disney.wdpro.facility.model.ExperienceInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lgu/c0;", "", "<init>", "()V", "Lcom/disney/wdpro/facility/model/ExperienceInfo$DefaultLocation;", "location", "", "f", "(Lcom/disney/wdpro/facility/model/ExperienceInfo$DefaultLocation;)Z", "Lbp/q;", "bounds", "", "width", "height", "", "defaultZoom", "c", "(Lbp/q;IIF)F", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c0 {
    public static final c0 INSTANCE = new c0();

    private c0() {
    }

    @JvmStatic
    public static final float c(bp.q bounds, int width, int height, float defaultZoom) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Function1 function1 = new Function1() { // from class: gu.a0
            public final Object invoke(Object obj) {
                return Double.valueOf(c0.d(((Double) obj).doubleValue()));
            }
        };
        double dDoubleValue = (((Number) function1.invoke(Double.valueOf(bounds.c().getLatitude()))).doubleValue() - ((Number) function1.invoke(Double.valueOf(bounds.d().getLatitude()))).doubleValue()) / 3.141592653589793d;
        double longitude = bounds.c().getLongitude() - bounds.d().getLongitude();
        if (longitude < 0.0d) {
            longitude += 360.0d;
        }
        Function2 function2 = new Function2() { // from class: gu.b0
            public final Object invoke(Object obj, Object obj2) {
                return Double.valueOf(c0.e(((Double) obj).doubleValue(), ((Double) obj2).doubleValue()));
            }
        };
        return (float) Math.min(((Number) function2.invoke(Double.valueOf(height), Double.valueOf(dDoubleValue))).doubleValue(), Math.min(((Number) function2.invoke(Double.valueOf(width), Double.valueOf(longitude / 360.0d))).doubleValue(), defaultZoom));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double d(double d) {
        double dSin = Math.sin((d * 3.141592653589793d) / ((double) 180));
        return Math.max(Math.min(Math.log((dSin + 1.0d) / (1.0d - dSin)) / 2.0d, 3.141592653589793d), -3.141592653589793d) / ((double) 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double e(double d, double d2) {
        return Math.floor(Math.log((d / 256.0d) / d2) / Math.log(2.0d));
    }

    @JvmStatic
    public static final boolean f(ExperienceInfo.DefaultLocation location) {
        if (location == null || location.getLatitude() == null) {
            return false;
        }
        String latitude = location.getLatitude();
        Intrinsics.checkNotNull(latitude);
        if (latitude.length() <= 0 || location.getLongitude() == null) {
            return false;
        }
        String longitude = location.getLongitude();
        Intrinsics.checkNotNull(longitude);
        return longitude.length() > 0;
    }
}
