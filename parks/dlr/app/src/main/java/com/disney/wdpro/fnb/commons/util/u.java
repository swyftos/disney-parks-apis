package com.disney.wdpro.fnb.commons.util;

import android.location.Location;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.math.MathKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u001a-\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\u000e\u001a\u00020\r*\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0010\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0013\u001a\u00020\u0000*\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0015\u001a\u00020\u000b*\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u0018\u001a\u00020\u000b*\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001a\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001c\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, d2 = {StringUtils.EMPTY, "startLatitude", "startLongitude", "endLatitude", "endLongitude", StringUtils.EMPTY, "a", "(DDDD)F", "Landroid/location/Location;", "latitude", "longitude", StringUtils.EMPTY, "distanceInMeters", StringUtils.EMPTY, "f", "(Landroid/location/Location;DDLjava/lang/Integer;)Z", "c", "(Landroid/location/Location;DD)Ljava/lang/Integer;", "decimals", "d", "(Landroid/location/Location;DDI)D", "b", "(Landroid/location/Location;DD)I", "nextMultipleToRound", "e", "(Landroid/location/Location;DDI)I", "MILE", "D", "FOOT", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "LocationUtils")
public final class u {
    private static final double FOOT = 3.281d;
    private static final double MILE = 1609.0d;

    public static final float a(double d, double d2, double d3, double d4) {
        float[] fArr = new float[3];
        Location.distanceBetween(d, d2, d3, d4, fArr);
        return fArr[0];
    }

    public static final int b(@Nullable Location location, double d, double d2) {
        if (location == null) {
            return 0;
        }
        return MathKt.roundToInt(((double) ((int) a(location.getLatitude(), location.getLongitude(), d, d2))) * FOOT);
    }

    @Nullable
    public static final Integer c(@Nullable Location location, double d, double d2) {
        if (location == null) {
            return null;
        }
        return Integer.valueOf((int) a(location.getLatitude(), location.getLongitude(), d, d2));
    }

    public static final double d(@Nullable Location location, double d, double d2, int i) {
        if (location == null) {
            return 0.0d;
        }
        double dA = ((double) ((int) a(location.getLatitude(), location.getLongitude(), d, d2))) / MILE;
        return i <= 0 ? dA : o.b(dA, i);
    }

    public static final int e(@Nullable Location location, double d, double d2, int i) {
        return s.a(b(location, d, d2), i);
    }

    public static final boolean f(@Nullable Location location, double d, double d2, @Nullable Integer num) {
        return (location == null || num == null || a(location.getLatitude(), location.getLongitude(), d, d2) > ((float) num.intValue())) ? false : true;
    }
}
