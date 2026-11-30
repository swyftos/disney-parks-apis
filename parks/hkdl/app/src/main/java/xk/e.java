package xk;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0005\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0012J\u0017\u0010\u0006\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0014¨\u0006\u0015"}, d2 = {"Lxk/e;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "a", "b", C4Constants.LogDomain.DEFAULT, "c", "(DD)Z", C4Constants.LogDomain.DEFAULT, "e", "(FF)Z", "d", C4Constants.LogDomain.DEFAULT, "(D)I", "f", "(F)I", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "value", "(Ljava/lang/Object;)I", "dpep_lifecycle_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
final class e {
    public static final e a = new e();

    private e() {
    }

    public final boolean a(Object a2, Object b) {
        if (a2 == b) {
            return true;
        }
        if (a2 == null || b == null) {
            return false;
        }
        if ((a2 instanceof byte[]) && (b instanceof byte[])) {
            return Arrays.equals((byte[]) a2, (byte[]) b);
        }
        if ((a2 instanceof int[]) && (b instanceof int[])) {
            return Arrays.equals((int[]) a2, (int[]) b);
        }
        if ((a2 instanceof long[]) && (b instanceof long[])) {
            return Arrays.equals((long[]) a2, (long[]) b);
        }
        if ((a2 instanceof double[]) && (b instanceof double[])) {
            double[] dArr = (double[]) a2;
            double[] dArr2 = (double[]) b;
            if (dArr.length != dArr2.length) {
                return false;
            }
            int length = dArr.length;
            for (int i = 0; i < length; i++) {
                if (!c(dArr[i], dArr2[i])) {
                    return false;
                }
            }
            return true;
        }
        if ((a2 instanceof float[]) && (b instanceof float[])) {
            float[] fArr = (float[]) a2;
            float[] fArr2 = (float[]) b;
            if (fArr.length != fArr2.length) {
                return false;
            }
            int length2 = fArr.length;
            for (int i2 = 0; i2 < length2; i2++) {
                if (!e(fArr[i2], fArr2[i2])) {
                    return false;
                }
            }
            return true;
        }
        if ((a2 instanceof Object[]) && (b instanceof Object[])) {
            Object[] objArr = (Object[]) a2;
            Object[] objArr2 = (Object[]) b;
            if (objArr.length != objArr2.length) {
                return false;
            }
            int length3 = objArr.length;
            for (int i3 = 0; i3 < length3; i3++) {
                if (!a(objArr[i3], objArr2[i3])) {
                    return false;
                }
            }
            return true;
        }
        if ((a2 instanceof List) && (b instanceof List)) {
            List list = (List) a2;
            List list2 = (List) b;
            if (list.size() != list2.size()) {
                return false;
            }
            Iterator it = list.iterator();
            Iterator it2 = list2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                if (!a(it.next(), it2.next())) {
                    return false;
                }
            }
            return true;
        }
        if (!(a2 instanceof Map) || !(b instanceof Map)) {
            if ((a2 instanceof Double) && (b instanceof Double)) {
                return c(((Number) a2).doubleValue(), ((Number) b).doubleValue());
            }
            return ((a2 instanceof Float) && (b instanceof Float)) ? e(((Number) a2).floatValue(), ((Number) b).floatValue()) : Intrinsics.areEqual(a2, b);
        }
        Map map = (Map) a2;
        Map map2 = (Map) b;
        if (map.size() != map2.size()) {
            return false;
        }
        loop4: for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            for (Map.Entry entry2 : map2.entrySet()) {
                if (a(key, entry2.getKey())) {
                    if (!a(entry.getValue(), entry2.getValue())) {
                        break loop4;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int b(Object value) {
        int iB = 0;
        if (value == null) {
            return 0;
        }
        if (value instanceof byte[]) {
            return Arrays.hashCode((byte[]) value);
        }
        if (value instanceof int[]) {
            return Arrays.hashCode((int[]) value);
        }
        if (value instanceof long[]) {
            return Arrays.hashCode((long[]) value);
        }
        int iB2 = 1;
        if (value instanceof double[]) {
            double[] dArr = (double[]) value;
            int length = dArr.length;
            while (iB < length) {
                iB2 = (iB2 * 31) + d(dArr[iB]);
                iB++;
            }
            return iB2;
        }
        if (value instanceof float[]) {
            float[] fArr = (float[]) value;
            int length2 = fArr.length;
            while (iB < length2) {
                iB2 = (iB2 * 31) + f(fArr[iB]);
                iB++;
            }
            return iB2;
        }
        if (value instanceof Object[]) {
            Object[] objArr = (Object[]) value;
            int length3 = objArr.length;
            while (iB < length3) {
                iB2 = (iB2 * 31) + b(objArr[iB]);
                iB++;
            }
            return iB2;
        }
        if (value instanceof List) {
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                iB2 = (iB2 * 31) + b(it.next());
            }
            return iB2;
        }
        if (!(value instanceof Map)) {
            if (value instanceof Double) {
                return d(((Number) value).doubleValue());
            }
            return value instanceof Float ? f(((Number) value).floatValue()) : value.hashCode();
        }
        for (Map.Entry entry : ((Map) value).entrySet()) {
            iB += b(entry.getValue()) ^ (b(entry.getKey()) * 31);
        }
        return iB;
    }

    public final boolean c(double a2, double b) {
        if ((a2 == 0.0d ? 0.0d : a2) == (b != 0.0d ? b : 0.0d)) {
            return true;
        }
        return Double.isNaN(a2) && Double.isNaN(b);
    }

    public final int d(double d) {
        if (d == 0.0d) {
            d = 0.0d;
        }
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public final boolean e(float a2, float b) {
        float f = BitmapDescriptorFactory.HUE_RED;
        float f2 = a2 == BitmapDescriptorFactory.HUE_RED ? 0.0f : a2;
        if (b != BitmapDescriptorFactory.HUE_RED) {
            f = b;
        }
        if (f2 == f) {
            return true;
        }
        return Float.isNaN(a2) && Float.isNaN(b);
    }

    public final int f(float f) {
        if (f == BitmapDescriptorFactory.HUE_RED) {
            f = 0.0f;
        }
        return Float.floatToIntBits(f);
    }
}
