package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.commons.utils.q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\n\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000f\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u000b\u001a\u001d\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\b\u001a/\u0010\u0015\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0017\u001a\u00020\u00018\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/commons/utils/q;", OppStringUtils.EMPTY_STRING, "getArea", "(Lcom/disney/wdpro/commons/utils/q;)D", "Lcom/disney/wdpro/commons/utils/p;", "from", "to", "computeDistanceBetween", "(Lcom/disney/wdpro/commons/utils/p;Lcom/disney/wdpro/commons/utils/p;)D", "x", "arcHav", "(D)D", "lat1", "lat2", "dLng", "havDistance", "(DDD)D", "hav", "computeAngleBetween", "lng1", "lng2", "distanceRadians", "(DDDD)D", "EARTH_RADIUS", "D", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LatitudeLongitudeUtilKt {
    public static final double EARTH_RADIUS = 6371009.0d;

    public static final double arcHav(double d) {
        return ((double) 2) * Math.asin(Math.sqrt(d));
    }

    public static final double computeAngleBetween(@NotNull p pVar, @NotNull p pVar2) {
        Intrinsics.checkNotNullParameter(pVar, "from");
        Intrinsics.checkNotNullParameter(pVar2, "to");
        return distanceRadians(Math.toRadians(pVar.getLatitude()), Math.toRadians(pVar.getLongitude()), Math.toRadians(pVar2.getLatitude()), Math.toRadians(pVar2.getLongitude()));
    }

    public static final double computeDistanceBetween(@NotNull p pVar, @NotNull p pVar2) {
        Intrinsics.checkNotNullParameter(pVar, "from");
        Intrinsics.checkNotNullParameter(pVar2, "to");
        return computeAngleBetween(pVar, pVar2) * 6371009.0d;
    }

    private static final double distanceRadians(double d, double d2, double d3, double d4) {
        return arcHav(havDistance(d, d3, d2 - d4));
    }

    public static final double getArea(@NotNull q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "<this>");
        if (qVar.d() == null || qVar.c() == null) {
            return 0.0d;
        }
        return computeDistanceBetween(new p(qVar.d().getLatitude(), 0.0d), new p(qVar.c().getLatitude(), 0.0d)) * computeDistanceBetween(new p(0.0d, qVar.d().getLongitude()), new p(0.0d, qVar.c().getLongitude()));
    }

    public static final double hav(double d) {
        double dSin = Math.sin(d * 0.5d);
        return dSin * dSin;
    }

    public static final double havDistance(double d, double d2, double d3) {
        return hav(d - d2) + (hav(d3) * Math.cos(d) * Math.cos(d2));
    }
}
