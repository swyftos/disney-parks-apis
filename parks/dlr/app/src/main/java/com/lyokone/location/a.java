package com.lyokone.location;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.location.Location;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import androidx.core.app.ActivityCompat;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.location.SettingsClient;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
public class a implements PluginRegistry.RequestPermissionsResultListener, PluginRegistry.ActivityResultListener {
    public Activity a;
    public FusedLocationProviderClient b;
    private SettingsClient c;
    private LocationRequest d;
    private LocationSettingsRequest e;
    public LocationCallback f;

    @TargetApi(ComposeSessionReplayConstants.Defaults.DEFAULT_ICON_SIZE)
    private OnNmeaMessageListener g;
    private Double h;
    public EventChannel.EventSink m;
    public MethodChannel.Result n;
    private MethodChannel.Result o;
    public MethodChannel.Result p;
    private final LocationManager q;
    private long i = 5000;
    private long j = 5000 / 2;
    private Integer k = 100;
    private float l = 0.0f;
    public SparseArray<Integer> r = new C0074a();

    /* JADX INFO: renamed from: com.lyokone.location.a$a, reason: collision with other inner class name */
    class C0074a extends SparseArray<Integer> {
        C0074a() {
            put(0, 105);
            put(1, 104);
            put(2, 102);
            put(3, 100);
            put(4, 100);
            put(5, 104);
        }
    }

    class b extends LocationCallback {
        b() {
        }

        public void onLocationResult(LocationResult locationResult) {
            super.onLocationResult(locationResult);
            Location lastLocation = locationResult.getLastLocation();
            HashMap map = new HashMap();
            map.put("latitude", Double.valueOf(lastLocation.getLatitude()));
            map.put("longitude", Double.valueOf(lastLocation.getLongitude()));
            map.put("accuracy", Double.valueOf(lastLocation.getAccuracy()));
            map.put("verticalAccuracy", Double.valueOf(lastLocation.getVerticalAccuracyMeters()));
            map.put("headingAccuracy", Double.valueOf(lastLocation.getBearingAccuracyDegrees()));
            map.put("elapsedRealtimeUncertaintyNanos", Double.valueOf(lastLocation.getElapsedRealtimeUncertaintyNanos()));
            map.put("provider", lastLocation.getProvider());
            if (lastLocation.getExtras() != null) {
                map.put("satelliteNumber", Integer.valueOf(lastLocation.getExtras().getInt("satellites")));
            }
            map.put("elapsedRealtimeNanos", Double.valueOf(lastLocation.getElapsedRealtimeNanos()));
            if (lastLocation.isFromMockProvider()) {
                map.put("isMock", Double.valueOf(1.0d));
            }
            if (a.this.h != null) {
                map.put("altitude", a.this.h);
            } else {
                map.put("altitude", Double.valueOf(lastLocation.getAltitude()));
            }
            map.put("speed", Double.valueOf(lastLocation.getSpeed()));
            map.put("speed_accuracy", Double.valueOf(lastLocation.getSpeedAccuracyMetersPerSecond()));
            map.put("heading", Double.valueOf(lastLocation.getBearing()));
            map.put("time", Double.valueOf(lastLocation.getTime()));
            MethodChannel.Result result = a.this.p;
            if (result != null) {
                result.success(map);
                a.this.p = null;
            }
            a aVar = a.this;
            EventChannel.EventSink eventSink = aVar.m;
            if (eventSink != null) {
                eventSink.success(map);
                return;
            }
            FusedLocationProviderClient fusedLocationProviderClient = aVar.b;
            if (fusedLocationProviderClient != null) {
                fusedLocationProviderClient.removeLocationUpdates(aVar.f);
            }
        }
    }

    a(Context context, Activity activity) {
        this.a = activity;
        this.q = (LocationManager) context.getSystemService("location");
    }

    public static /* synthetic */ void a(a aVar, LocationSettingsResponse locationSettingsResponse) {
        aVar.q.addNmeaListener(aVar.g, (Handler) null);
        FusedLocationProviderClient fusedLocationProviderClient = aVar.b;
        if (fusedLocationProviderClient != null) {
            fusedLocationProviderClient.requestLocationUpdates(aVar.d, aVar.f, Looper.myLooper());
        }
    }

    public static /* synthetic */ void b(a aVar, Exception exc) {
        aVar.getClass();
        if (!(exc instanceof ResolvableApiException)) {
            if (((ApiException) exc).getStatusCode() != 8502) {
                aVar.o("UNEXPECTED_ERROR", exc.getMessage(), null);
                return;
            } else {
                aVar.q.addNmeaListener(aVar.g, (Handler) null);
                aVar.b.requestLocationUpdates(aVar.d, aVar.f, Looper.myLooper());
                return;
            }
        }
        ResolvableApiException resolvableApiException = (ResolvableApiException) exc;
        if (resolvableApiException.getStatusCode() == 6) {
            try {
                resolvableApiException.startResolutionForResult(aVar.a, 1);
            } catch (IntentSender.SendIntentException unused) {
                LogInstrumentation.i("FlutterLocation", "PendingIntent unable to execute request.");
            }
        }
    }

    public static /* synthetic */ void c(a aVar, String str, long j) {
        aVar.getClass();
        if (str.startsWith("$")) {
            String[] strArrSplit = str.split(",");
            if (!strArrSplit[0].startsWith("$GPGGA") || strArrSplit.length <= 9 || strArrSplit[9].isEmpty()) {
                return;
            }
            aVar.h = Double.valueOf(Double.parseDouble(strArrSplit[9]));
        }
    }

    public static /* synthetic */ void d(a aVar, MethodChannel.Result result, Exception exc) {
        aVar.getClass();
        if (!(exc instanceof ResolvableApiException)) {
            result.error("SERVICE_STATUS_ERROR", "Unexpected error type received", (Object) null);
            return;
        }
        ResolvableApiException resolvableApiException = (ResolvableApiException) exc;
        int statusCode = resolvableApiException.getStatusCode();
        if (statusCode != 6) {
            if (statusCode != 8502) {
                return;
            }
            result.error("SERVICE_STATUS_DISABLED", "Failed to get location. Location services disabled", (Object) null);
        } else {
            try {
                resolvableApiException.startResolutionForResult(aVar.a, 4097);
            } catch (IntentSender.SendIntentException unused) {
                result.error("SERVICE_STATUS_ERROR", "Could not resolve location request", (Object) null);
            }
        }
    }

    private void f() {
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder();
        builder.addLocationRequest(this.d);
        this.e = builder.build();
    }

    private void j() {
        LocationCallback locationCallback = this.f;
        if (locationCallback != null) {
            this.b.removeLocationUpdates(locationCallback);
            this.f = null;
        }
        this.f = new b();
        this.g = new OnNmeaMessageListener() { // from class: ue0.d
            @Override // android.location.OnNmeaMessageListener
            public final void onNmeaMessage(String str, long j) {
                com.lyokone.location.a.c(this.a, str, j);
            }
        };
    }

    private void k() {
        LocationRequest locationRequestCreate = LocationRequest.create();
        this.d = locationRequestCreate;
        locationRequestCreate.setInterval(this.i);
        this.d.setFastestInterval(this.j);
        this.d.setPriority(this.k.intValue());
        this.d.setSmallestDisplacement(this.l);
    }

    private void o(String str, String str2, Object obj) {
        MethodChannel.Result result = this.p;
        if (result != null) {
            result.error(str, str2, obj);
            this.p = null;
        }
        EventChannel.EventSink eventSink = this.m;
        if (eventSink != null) {
            eventSink.error(str, str2, obj);
            this.m = null;
        }
    }

    public void g(Integer num, Long l, Long l2, Float f) {
        this.k = num;
        this.i = l.longValue();
        this.j = l2.longValue();
        this.l = f.floatValue();
        j();
        k();
        f();
        r();
    }

    public boolean h() {
        Activity activity = this.a;
        if (activity != null) {
            return androidx.core.content.a.checkSelfPermission(activity, "android.permission.ACCESS_FINE_LOCATION") == 0;
        }
        this.n.error("MISSING_ACTIVITY", "You should not checkPermissions activation outside of an activity.", (Object) null);
        throw new ActivityNotFoundException();
    }

    public boolean i() {
        return this.q.isLocationEnabled();
    }

    public boolean l(int i, String[] strArr, int[] iArr) {
        if (i != 34 || strArr.length != 1 || !strArr[0].equals("android.permission.ACCESS_FINE_LOCATION")) {
            return false;
        }
        if (iArr[0] == 0) {
            if (this.p != null || this.m != null) {
                r();
            }
            MethodChannel.Result result = this.n;
            if (result != null) {
                result.success(1);
                this.n = null;
            }
        } else if (q()) {
            o("PERMISSION_DENIED", "Location permission denied", null);
            MethodChannel.Result result2 = this.n;
            if (result2 != null) {
                result2.success(0);
                this.n = null;
            }
        } else {
            o("PERMISSION_DENIED_NEVER_ASK", "Location permission denied forever - please open app settings", null);
            MethodChannel.Result result3 = this.n;
            if (result3 != null) {
                result3.success(2);
                this.n = null;
            }
        }
        return true;
    }

    public void m() {
        if (this.a == null) {
            this.n.error("MISSING_ACTIVITY", "You should not requestPermissions activation outside of an activity.", (Object) null);
            throw new ActivityNotFoundException();
        }
        if (h()) {
            this.n.success(1);
        } else {
            ActivityCompat.requestPermissions(this.a, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 34);
        }
    }

    public void n(final MethodChannel.Result result) {
        if (this.a == null) {
            result.error("MISSING_ACTIVITY", "You should not requestService activation outside of an activity.", (Object) null);
            throw new ActivityNotFoundException();
        }
        try {
            if (i()) {
                result.success(1);
            } else {
                this.o = result;
                this.c.checkLocationSettings(this.e).addOnFailureListener(this.a, new OnFailureListener() { // from class: ue0.e
                    public final void onFailure(Exception exc) {
                        com.lyokone.location.a.d(this.a, result, exc);
                    }
                });
            }
        } catch (Exception unused) {
            result.error("SERVICE_STATUS_ERROR", "Location service status couldn't be determined", (Object) null);
        }
    }

    public boolean onActivityResult(int i, int i2, Intent intent) {
        MethodChannel.Result result;
        if (i != 1) {
            if (i != 4097 || (result = this.o) == null) {
                return false;
            }
            if (i2 == -1) {
                result.success(1);
            } else {
                result.success(0);
            }
            this.o = null;
            return true;
        }
        MethodChannel.Result result2 = this.n;
        if (result2 == null) {
            return false;
        }
        if (i2 == -1) {
            r();
            return true;
        }
        result2.error("SERVICE_STATUS_DISABLED", "Failed to get location. Location services disabled", (Object) null);
        this.n = null;
        return true;
    }

    public boolean onRequestPermissionsResult(int i, @NotNull String[] strArr, @NotNull int[] iArr) {
        return l(i, strArr, iArr);
    }

    void p(Activity activity) {
        this.a = activity;
        if (activity != null) {
            this.b = LocationServices.getFusedLocationProviderClient(activity);
            this.c = LocationServices.getSettingsClient(activity);
            j();
            k();
            f();
            return;
        }
        FusedLocationProviderClient fusedLocationProviderClient = this.b;
        if (fusedLocationProviderClient != null) {
            fusedLocationProviderClient.removeLocationUpdates(this.f);
        }
        this.b = null;
        this.c = null;
        LocationManager locationManager = this.q;
        if (locationManager != null) {
            locationManager.removeNmeaListener(this.g);
            this.g = null;
        }
    }

    public boolean q() {
        Activity activity = this.a;
        if (activity == null) {
            return false;
        }
        return ActivityCompat.shouldShowRequestPermissionRationale(activity, "android.permission.ACCESS_FINE_LOCATION");
    }

    public void r() {
        if (this.a != null) {
            this.c.checkLocationSettings(this.e).addOnSuccessListener(this.a, new OnSuccessListener() { // from class: ue0.b
                public final void onSuccess(Object obj) {
                    com.lyokone.location.a.a(this.a, (LocationSettingsResponse) obj);
                }
            }).addOnFailureListener(this.a, new OnFailureListener() { // from class: ue0.c
                public final void onFailure(Exception exc) {
                    com.lyokone.location.a.b(this.a, exc);
                }
            });
        } else {
            this.n.error("MISSING_ACTIVITY", "You should not requestLocation activation outside of an activity.", (Object) null);
            throw new ActivityNotFoundException();
        }
    }
}
