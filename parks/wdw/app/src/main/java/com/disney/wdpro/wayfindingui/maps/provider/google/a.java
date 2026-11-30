package com.disney.wdpro.wayfindingui.maps.provider.google;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.disney.wdpro.facilityui.m2;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.Projection;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.common.collect.q1;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.List;
import kd0.g;
import l4.h;

/* JADX INFO: loaded from: classes30.dex */
@Instrumented
public class a {
    private static final float PIN_TEXT_HORIZONTAL_POSITIONING = 8.0f;
    private static final int PIN_TEXT_SIZE = 26;
    private static final float PIN_TEXT_VERTICAL_POSITIONING = 1.5f;

    /* JADX INFO: renamed from: com.disney.wdpro.wayfindingui.maps.provider.google.a$a, reason: collision with other inner class name */
    class RunnableC0005a implements Runnable {
        final /* synthetic */ Handler val$handler;
        final /* synthetic */ Interpolator val$interpolator;
        final /* synthetic */ Marker val$marker;
        final /* synthetic */ long val$start;
        final /* synthetic */ float val$startRotation;
        final /* synthetic */ float val$toRotation;

        RunnableC0005a(long j, Interpolator interpolator, float f, float f2, Marker marker, Handler handler) {
            this.val$start = j;
            this.val$interpolator = interpolator;
            this.val$toRotation = f;
            this.val$startRotation = f2;
            this.val$marker = marker;
            this.val$handler = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            float interpolation = this.val$interpolator.getInterpolation((SystemClock.uptimeMillis() - this.val$start) / 1555.0f);
            float f = (this.val$toRotation * interpolation) + ((1.0f - interpolation) * this.val$startRotation);
            Marker marker = this.val$marker;
            if ((-f) > 180.0f) {
                f /= 2.0f;
            }
            marker.setRotation(f);
            if (interpolation < 1.0d) {
                this.val$handler.postDelayed(this, 16L);
            }
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$wayfinding$model$TransportType;

        static {
            int[] iArr = new int[com.disney.wdpro.wayfinding.model.f.values().length];
            $SwitchMap$com$disney$wdpro$wayfinding$model$TransportType = iArr;
            try {
                iArr[com.disney.wdpro.wayfinding.model.f.SKYLINER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static Marker a(Context context, LatLng latLng, int i, GoogleMap googleMap) {
        return googleMap.addMarker(new MarkerOptions().position(latLng).icon(BitmapDescriptorFactory.fromBitmap(l(context, i))).draggable(false));
    }

    public static Marker b(LatLng latLng, int i, GoogleMap googleMap) {
        return googleMap.addMarker(new MarkerOptions().position(latLng).anchor(0.5f, 0.5f).icon(BitmapDescriptorFactory.fromResource(i)).draggable(false));
    }

    public static List<Marker> c(Context context, GoogleMap googleMap, com.disney.wdpro.wayfinding.model.d dVar) {
        ArrayList arrayListI = q1.i();
        rd0.b bVar = new rd0.b(context);
        for (com.disney.wdpro.wayfinding.model.e eVar : dVar.o()) {
            if (eVar.p()) {
                View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(m2.map_item_pin, (ViewGroup) null);
                ((TextView) viewInflate.findViewById(r90.f.img_facility_type)).setText(com.disney.wdpro.wayfindingui.dataModels.d.getTravelType(eVar.n().toString()).getIconResource());
                bVar.g(viewInflate);
                bVar.f(-1);
                bVar.e((Drawable) null);
                Bitmap bitmapC = bVar.c();
                List listA = kd0.b.a(eVar.k());
                if (!listA.isEmpty()) {
                    arrayListI.add(googleMap.addMarker(new MarkerOptions().position((LatLng) listA.get(0)).anchor(0.5f, 0.5f).icon(BitmapDescriptorFactory.fromBitmap(bitmapC)).draggable(false)));
                    arrayListI.add(googleMap.addMarker(new MarkerOptions().position((LatLng) listA.get(listA.size() - 1)).anchor(0.5f, 0.5f).icon(BitmapDescriptorFactory.fromBitmap(bitmapC)).draggable(false)));
                }
            }
        }
        return arrayListI;
    }

    public static List<Marker> d(com.disney.wdpro.wayfinding.model.d dVar, GoogleMap googleMap) {
        ArrayList arrayListI = q1.i();
        for (com.disney.wdpro.wayfinding.model.e eVar : dVar.o()) {
            if (dVar.o().indexOf(eVar) != 0 && eVar.q()) {
                arrayListI.add(googleMap.addMarker(new MarkerOptions().position(new LatLng(eVar.m().lat, eVar.m().lng)).icon(BitmapDescriptorFactory.fromResource(r90.d.waypoint)).anchor(0.5f, 0.5f).draggable(false)));
            }
        }
        return arrayListI;
    }

    public static void e(GoogleMap googleMap, LatLng latLng, LatLng latLng2, int i, int i2, int i3, boolean z) {
        float f = googleMap.getCameraPosition().zoom;
        if (z) {
            googleMap.setPadding(100, 300, 100, 60);
        } else {
            googleMap.setPadding(60, 60, 60, 60);
        }
        Projection projection = googleMap.getProjection();
        Point screenLocation = projection.toScreenLocation(latLng);
        Point screenLocation2 = projection.toScreenLocation(latLng2);
        if (f(screenLocation, screenLocation2)) {
            screenLocation.toString();
            screenLocation2.toString();
            googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, i));
            return;
        }
        if (k(screenLocation2, i2, i3) && k(screenLocation, i2, i3)) {
            float f2 = i;
            if (f < f2) {
                googleMap.setPadding(60, 60, 60, 300);
                Projection projection2 = googleMap.getProjection();
                Point screenLocation3 = projection2.toScreenLocation(latLng);
                Point screenLocation4 = projection2.toScreenLocation(latLng2);
                int iAbs = Math.abs(screenLocation3.x - screenLocation4.x);
                int iAbs2 = Math.abs(screenLocation3.y - screenLocation4.y);
                if (iAbs * 2 >= i3 || iAbs2 * 2 >= i2) {
                    return;
                }
                LatLng latLngC = g.c(latLng, latLng2, 0.5d);
                if (iAbs == 0) {
                    if (iAbs2 != 0) {
                        i = i2 / iAbs2;
                    }
                } else if (iAbs2 == 0) {
                    i = i3 / iAbs;
                } else {
                    int i4 = i3 / iAbs;
                    int i5 = i2 / iAbs2;
                    i = i4 < i5 ? i4 : i5;
                }
                float f3 = f + i;
                if (f3 <= f2) {
                    f2 = f3;
                }
                screenLocation3.toString();
                screenLocation4.toString();
                googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLngC, f2));
                return;
            }
        }
        if (!(k(screenLocation2, i2, i3) && k(screenLocation, i2, i3)) && i2 > 0) {
            LatLngBounds.Builder builder = LatLngBounds.builder();
            builder.include(latLng);
            builder.include(latLng2);
            googleMap.animateCamera(CameraUpdateFactory.newLatLngBounds(builder.build(), 0));
            return;
        }
        LatLng latLngC2 = g.c(latLng, latLng2, 0.5d);
        latLng.toString();
        latLng2.toString();
        latLngC2.toString();
        googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLngC2, i));
    }

    private static boolean f(Point point, Point point2) {
        return point != null && point2 != null && point.x == point2.x && point.y == point2.y;
    }

    private static Polyline g(Context context, GoogleMap googleMap, List<LatLng> list) {
        PolylineOptions polylineOptions = new PolylineOptions();
        polylineOptions.color(context.getResources().getColor(r90.c.colorPolylineTransit));
        polylineOptions.geodesic(true);
        polylineOptions.zIndex(2000.0f);
        polylineOptions.width(20.0f);
        polylineOptions.addAll(list);
        return googleMap.addPolyline(polylineOptions);
    }

    public static List<Polyline> h(com.disney.wdpro.wayfinding.model.d dVar, Context context, GoogleMap googleMap) {
        ArrayList arrayListI = q1.i();
        ArrayList arrayListI2 = q1.i();
        List<com.disney.wdpro.wayfinding.model.e> listO = dVar.o();
        int i = 0;
        while (i < listO.size()) {
            com.disney.wdpro.wayfinding.model.e eVar = listO.get(i);
            if (eVar.p() || eVar.n() == com.disney.wdpro.wayfinding.model.f.DEFAULT) {
                if (b.$SwitchMap$com$disney$wdpro$wayfinding$model$TransportType[eVar.n().ordinal()] != 1) {
                    arrayListI.add(i(context, googleMap, new LatLng(eVar.m().lat, eVar.m().lng), new LatLng(eVar.e().lat, eVar.e().lng)));
                } else {
                    arrayListI.add(g(context, googleMap, kd0.b.a(eVar.k())));
                }
                i++;
            } else {
                ArrayList arrayList = new ArrayList();
                while (i < listO.size() && listO.get(i).q() && eVar.q()) {
                    eVar = listO.get(i);
                    arrayList.addAll(kd0.b.a(eVar.k()));
                    i++;
                }
                arrayListI2.add(arrayList);
            }
        }
        arrayListI.addAll(j(context, googleMap, arrayListI2));
        return arrayListI;
    }

    private static Polyline i(Context context, GoogleMap googleMap, LatLng latLng, LatLng latLng2) {
        PolylineOptions polylineOptions = new PolylineOptions();
        polylineOptions.color(context.getResources().getColor(r90.c.colorPolylineTransit));
        polylineOptions.geodesic(true);
        polylineOptions.zIndex(2000.0f);
        polylineOptions.width(20.0f);
        polylineOptions.add(latLng, latLng2);
        return googleMap.addPolyline(polylineOptions);
    }

    private static List<Polyline> j(Context context, GoogleMap googleMap, List<List<LatLng>> list) {
        ArrayList arrayListI = q1.i();
        if (!list.isEmpty()) {
            for (List<LatLng> list2 : list) {
                PolylineOptions polylineOptions = new PolylineOptions();
                PolylineOptions polylineOptions2 = new PolylineOptions();
                for (LatLng latLng : list2) {
                    polylineOptions2.add(latLng);
                    polylineOptions.add(latLng);
                }
                polylineOptions.geodesic(true);
                polylineOptions.zIndex(1000.0f);
                polylineOptions.width(20.0f);
                polylineOptions.color(androidx.core.content.a.getColor(context, r90.c.colorPolylineWalking));
                polylineOptions2.geodesic(true);
                polylineOptions2.zIndex(900.0f);
                polylineOptions2.width(23.0f);
                polylineOptions2.color(androidx.core.content.a.getColor(context, r90.c.colorPolylineStrokeWalking));
                Polyline polylineAddPolyline = googleMap.addPolyline(polylineOptions2);
                arrayListI.add(googleMap.addPolyline(polylineOptions));
                arrayListI.add(polylineAddPolyline);
            }
        }
        return arrayListI;
    }

    private static boolean k(Point point, int i, int i2) {
        int i3;
        int i4;
        return point != null && (i3 = point.x) >= 0 && (i4 = point.y) >= 0 && i3 <= i2 && i4 <= i;
    }

    private static Bitmap l(Context context, int i) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inMutable = true;
        Typeface typefaceH = h.h(context, r90.e.peptasia);
        Bitmap bitmapDecodeResource = BitmapFactoryInstrumentation.decodeResource(context.getResources(), r90.d.pin, options);
        Paint paint = new Paint(64);
        paint.setColor(androidx.core.content.a.getColor(context, r90.c.dark_blue));
        paint.setTextSize(TypedValue.applyDimension(1, 26.0f, context.getResources().getDisplayMetrics()));
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, bitmapDecodeResource.getWidth() * 2, bitmapDecodeResource.getHeight() * 2, false);
        paint.setTypeface(typefaceH);
        new Canvas(bitmapCreateScaledBitmap).drawText(context.getString(i), bitmapCreateScaledBitmap.getWidth() / 8.0f, bitmapCreateScaledBitmap.getHeight() / PIN_TEXT_VERTICAL_POSITIONING, paint);
        return bitmapCreateScaledBitmap;
    }

    public static void m(Marker marker, float f) {
        Handler handler = new Handler();
        handler.post(new RunnableC0005a(SystemClock.uptimeMillis(), new LinearInterpolator(), f, marker.getRotation(), marker, handler));
    }
}
