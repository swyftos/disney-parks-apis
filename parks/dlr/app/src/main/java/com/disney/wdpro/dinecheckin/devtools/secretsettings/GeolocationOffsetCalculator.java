package com.disney.wdpro.dinecheckin.devtools.secretsettings;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J&\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/devtools/secretsettings/GeolocationOffsetCalculator;", "", "<init>", "()V", "EARTH_RADIUS_METERS", "", "offsetFromAnchor", "Lkotlin/Pair;", "anchorLatitudeDegrees", "anchorLongitudeDegrees", "distanceMeters", "bearingDegreesClockwiseFromNorth", "lat1Deg", "lon1Deg", "lat2Deg", "lon2Deg", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeolocationOffsetCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeolocationOffsetCalculator.kt\ncom/disney/wdpro/dinecheckin/devtools/secretsettings/GeolocationOffsetCalculator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
public final class GeolocationOffsetCalculator {
    public static final int $stable = 0;
    private static final double EARTH_RADIUS_METERS = 6371000.0d;

    @NotNull
    public static final GeolocationOffsetCalculator INSTANCE = new GeolocationOffsetCalculator();

    private GeolocationOffsetCalculator() {
    }

    public final double distanceMeters(double lat1Deg, double lon1Deg, double lat2Deg, double lon2Deg) {
        double radians = Math.toRadians(lat1Deg);
        double radians2 = Math.toRadians(lat2Deg);
        double d = 2;
        double radians3 = Math.toRadians(lat2Deg - lat1Deg) / d;
        double radians4 = Math.toRadians(lon2Deg - lon1Deg) / d;
        double dSin = (Math.sin(radians3) * Math.sin(radians3)) + (Math.cos(radians) * Math.cos(radians2) * Math.sin(radians4) * Math.sin(radians4));
        return d * Math.atan2(Math.sqrt(dSin), Math.sqrt(((double) 1) - dSin)) * EARTH_RADIUS_METERS;
    }

    @NotNull
    public final Pair<Double, Double> offsetFromAnchor(double anchorLatitudeDegrees, double anchorLongitudeDegrees, double distanceMeters, double bearingDegreesClockwiseFromNorth) {
        if (distanceMeters < 0.0d) {
            throw new IllegalArgumentException("distanceMeters must be non-negative");
        }
        if (distanceMeters == 0.0d) {
            return TuplesKt.to(Double.valueOf(anchorLatitudeDegrees), Double.valueOf(anchorLongitudeDegrees));
        }
        double radians = Math.toRadians(anchorLatitudeDegrees);
        double radians2 = Math.toRadians(anchorLongitudeDegrees);
        double radians3 = Math.toRadians(bearingDegreesClockwiseFromNorth);
        double d = distanceMeters / EARTH_RADIUS_METERS;
        double dAsin = Math.asin((Math.sin(radians) * Math.cos(d)) + (Math.cos(radians) * Math.sin(d) * Math.cos(radians3)));
        return TuplesKt.to(Double.valueOf(Math.toDegrees(dAsin)), Double.valueOf(Math.toDegrees(radians2 + Math.atan2(Math.sin(radians3) * Math.sin(d) * Math.cos(radians), Math.cos(d) - (Math.sin(radians) * Math.sin(dAsin))))));
    }
}
