package kd0;

import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lkd0/g;", "", "<init>", "()V", "Lcom/google/android/gms/maps/model/LatLng;", "from", "to", "", "fraction", "c", "(Lcom/google/android/gms/maps/model/LatLng;Lcom/google/android/gms/maps/model/LatLng;D)Lcom/google/android/gms/maps/model/LatLng;", "lat1", "lng1", "lat2", "lng2", "b", "(DDDD)D", "a", "(Lcom/google/android/gms/maps/model/LatLng;Lcom/google/android/gms/maps/model/LatLng;)D", "library_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class g {

    @NotNull
    public static final g a = new g();

    private g() {
    }

    @JvmStatic
    public static final double a(@NotNull LatLng from, @NotNull LatLng to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        return a.b(Math.toRadians(from.latitude), Math.toRadians(from.longitude), Math.toRadians(to.latitude), Math.toRadians(to.longitude));
    }

    private final double b(double lat1, double lng1, double lat2, double lng2) {
        return a.a(a.c(lat1, lat2, lng1 - lng2));
    }

    @JvmStatic
    @NotNull
    public static final LatLng c(@NotNull LatLng from, @NotNull LatLng to, double fraction) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        double radians = Math.toRadians(from.latitude);
        double radians2 = Math.toRadians(from.longitude);
        double radians3 = Math.toRadians(to.latitude);
        double radians4 = Math.toRadians(to.longitude);
        double dCos = Math.cos(radians);
        double dCos2 = Math.cos(radians3);
        double dA = a(from, to);
        double dSin = Math.sin(dA);
        if (dSin < 1.0E-6d) {
            double d = from.latitude;
            double d2 = d + ((to.latitude - d) * fraction);
            double d3 = from.longitude;
            return new LatLng(d2, d3 + ((to.longitude - d3) * fraction));
        }
        double dSin2 = Math.sin((((double) 1) - fraction) * dA) / dSin;
        double dSin3 = Math.sin(dA * fraction) / dSin;
        double d4 = dCos * dSin2;
        double d5 = dCos2 * dSin3;
        double dCos3 = (Math.cos(radians2) * d4) + (Math.cos(radians4) * d5);
        double dSin4 = (d4 * Math.sin(radians2)) + (d5 * Math.sin(radians4));
        return new LatLng(Math.toDegrees(Math.atan2((Math.sin(radians) * dSin2) + (dSin3 * Math.sin(radians3)), Math.sqrt((dCos3 * dCos3) + (dSin4 * dSin4)))), Math.toDegrees(Math.atan2(dSin4, dCos3)));
    }
}
