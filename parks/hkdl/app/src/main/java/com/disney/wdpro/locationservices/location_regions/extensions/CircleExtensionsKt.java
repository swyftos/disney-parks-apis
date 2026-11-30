package com.disney.wdpro.locationservices.location_regions.extensions;

import android.location.Location;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.commons.models.Circle;
import com.disney.wdpro.locationservices.location_regions.commons.models.Coordinates;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002\u001a\u0012\u0010\u0007\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002\u001a\u0012\u0010\u0007\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\b\u001a\u00020\t\u001a\u0012\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"diameter", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Circle;", "circumference", "isOverlapping", C4Constants.LogDomain.DEFAULT, "circle", "contains", "location", "Landroid/location/Location;", "distanceFromEdge", "coordinates", "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Coordinates;", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class CircleExtensionsKt {
    public static final double circumference(Circle circle) {
        Intrinsics.checkNotNullParameter(circle, "<this>");
        return circle.getRadius() * 6.283185307179586d;
    }

    public static final boolean contains(Circle circle, Circle circle2) {
        Intrinsics.checkNotNullParameter(circle, "<this>");
        Intrinsics.checkNotNullParameter(circle2, "circle");
        return circle.getRadius() >= circle2.getRadius() && LocationPointExtensionsKt.distance(circle.getCenterPoint(), circle2.getCenterPoint()) <= Math.abs(circle.getRadius() - circle2.getRadius());
    }

    public static final double diameter(Circle circle) {
        Intrinsics.checkNotNullParameter(circle, "<this>");
        return Math.pow(circle.getRadius(), 2);
    }

    public static final double distanceFromEdge(Circle circle, Coordinates coordinates) {
        Intrinsics.checkNotNullParameter(circle, "<this>");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        return Math.max(LocationPointExtensionsKt.distance(circle.getCenterPoint(), coordinates) - circle.getRadius(), 0.0d);
    }

    public static final boolean isOverlapping(Circle circle, Circle circle2) {
        Intrinsics.checkNotNullParameter(circle, "<this>");
        Intrinsics.checkNotNullParameter(circle2, "circle");
        return LocationPointExtensionsKt.distance(circle.getCenterPoint(), circle2.getCenterPoint()) <= circle.getRadius() + circle2.getRadius();
    }

    public static final boolean contains(Circle circle, Location location) {
        Intrinsics.checkNotNullParameter(circle, "<this>");
        Intrinsics.checkNotNullParameter(location, "location");
        Location location2 = new Location(location.getProvider());
        location2.setLatitude(circle.getCenterPoint().getLatitude());
        location2.setLongitude(circle.getCenterPoint().getLongitude());
        float fDistanceTo = location2.distanceTo(location);
        LogInstrumentation.d("DLEvent", "Lat: " + circle.getCenterPoint().getLatitude() + ", Long: " + circle.getCenterPoint().getLongitude() + ", Distance: " + fDistanceTo + ", Radius: " + circle.getRadius());
        return ((double) fDistanceTo) < circle.getRadius();
    }
}
