package qe;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.IntentSender;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import com.baidu.platform.comapi.map.NodeType;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.location.LocationSettingsStates;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.security.SecureRandom;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
class j implements o {
    private final Context a;
    private final LocationCallback b;
    private final FusedLocationProviderClient c;
    private final v d;
    private final int e = s();
    private final r f;
    private pe.a g;
    private w h;

    @Instrumented
    class a extends LocationCallback {
        final /* synthetic */ r a;
        final /* synthetic */ Context b;

        a(r rVar, Context context) {
            this.a = rVar;
            this.b = context;
        }

        public synchronized void onLocationAvailability(LocationAvailability locationAvailability) {
            if (!locationAvailability.isLocationAvailable() && !j.this.c(this.b) && j.this.g != null) {
                j.this.g.a(pe.b.locationServicesDisabled);
            }
        }

        public synchronized void onLocationResult(LocationResult locationResult) {
            if (j.this.h == null) {
                LogInstrumentation.e("FlutterGeolocator", "LocationCallback was called with empty locationResult or no positionChangedCallback was registered.");
                j.this.c.removeLocationUpdates(j.this.b);
                if (j.this.g != null) {
                    j.this.g.a(pe.b.errorWhileAcquiringPosition);
                }
                return;
            }
            Location lastLocation = locationResult.getLastLocation();
            if (lastLocation == null) {
                return;
            }
            if (lastLocation.getExtras() == null) {
                lastLocation.setExtras(Bundle.EMPTY);
            }
            if (this.a != null) {
                lastLocation.getExtras().putBoolean("geolocator_use_mslAltitude", this.a.d());
            }
            j.this.d.f(lastLocation);
            j.this.h.a(lastLocation);
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[l.values().length];
            a = iArr;
            try {
                iArr[l.lowest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[l.low.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[l.medium.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(Context context, r rVar) {
        this.a = context;
        this.c = LocationServices.getFusedLocationProviderClient(context);
        this.f = rVar;
        this.d = new v(context, rVar);
        this.b = new a(rVar, context);
    }

    public static /* synthetic */ void h(j jVar, Activity activity, pe.a aVar, Exception exc) {
        jVar.getClass();
        if (!(exc instanceof ResolvableApiException)) {
            if (((ApiException) exc).getStatusCode() == 8502) {
                jVar.t(jVar.f);
                return;
            } else {
                aVar.a(pe.b.locationServicesDisabled);
                return;
            }
        }
        if (activity == null) {
            aVar.a(pe.b.locationServicesDisabled);
            return;
        }
        ResolvableApiException resolvableApiException = (ResolvableApiException) exc;
        if (resolvableApiException.getStatusCode() != 6) {
            aVar.a(pe.b.locationServicesDisabled);
            return;
        }
        try {
            resolvableApiException.startResolutionForResult(activity, jVar.e);
        } catch (IntentSender.SendIntentException unused) {
            aVar.a(pe.b.locationServicesDisabled);
        }
    }

    public static /* synthetic */ void i(s sVar, Task task) {
        if (!task.isSuccessful()) {
            sVar.b(pe.b.locationServicesDisabled);
            return;
        }
        LocationSettingsResponse locationSettingsResponse = (LocationSettingsResponse) task.getResult();
        if (locationSettingsResponse == null) {
            sVar.b(pe.b.locationServicesDisabled);
        } else {
            LocationSettingsStates locationSettingsStates = locationSettingsResponse.getLocationSettingsStates();
            sVar.a((locationSettingsStates != null && locationSettingsStates.isGpsUsable()) || (locationSettingsStates != null && locationSettingsStates.isNetworkLocationUsable()));
        }
    }

    public static /* synthetic */ void j(pe.a aVar, Exception exc) {
        LogInstrumentation.e("Geolocator", "Error trying to get last the last known GPS location");
        if (aVar != null) {
            aVar.a(pe.b.errorWhileAcquiringPosition);
        }
    }

    private static LocationRequest p(r rVar) {
        if (Build.VERSION.SDK_INT < 33) {
            return q(rVar);
        }
        LocationRequest.Builder builder = new LocationRequest.Builder(0L);
        if (rVar != null) {
            builder.setPriority(u(rVar.a()));
            builder.setIntervalMillis(rVar.c());
            builder.setMinUpdateIntervalMillis(rVar.c());
            builder.setMinUpdateDistanceMeters(rVar.b());
        }
        return builder.build();
    }

    private static LocationRequest q(r rVar) {
        LocationRequest locationRequestCreate = LocationRequest.create();
        if (rVar != null) {
            locationRequestCreate.setPriority(u(rVar.a()));
            locationRequestCreate.setInterval(rVar.c());
            locationRequestCreate.setFastestInterval(rVar.c() / 2);
            locationRequestCreate.setSmallestDisplacement(rVar.b());
        }
        return locationRequestCreate;
    }

    private static LocationSettingsRequest r(LocationRequest locationRequest) {
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder();
        builder.addLocationRequest(locationRequest);
        return builder.build();
    }

    private synchronized int s() {
        return new SecureRandom().nextInt(65536);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void t(r rVar) {
        LocationRequest locationRequestP = p(rVar);
        this.d.g();
        this.c.requestLocationUpdates(locationRequestP, this.b, Looper.getMainLooper());
    }

    private static int u(l lVar) {
        int i = b.a[lVar.ordinal()];
        if (i == 1) {
            return 105;
        }
        if (i != 2) {
            return i != 3 ? 100 : 102;
        }
        return NodeType.POI_ICON_ITEM;
    }

    @Override // qe.o
    public void a(final s sVar) {
        LocationServices.getSettingsClient(this.a).checkLocationSettings(new LocationSettingsRequest.Builder().build()).addOnCompleteListener(new OnCompleteListener() { // from class: qe.e
            public final void onComplete(Task task) {
                j.i(sVar, task);
            }
        });
    }

    @Override // qe.o
    @SuppressLint({"MissingPermission"})
    public void b(final w wVar, final pe.a aVar) {
        Task lastLocation = this.c.getLastLocation();
        Objects.requireNonNull(wVar);
        lastLocation.addOnSuccessListener(new OnSuccessListener() { // from class: qe.h
            public final void onSuccess(Object obj) {
                wVar.a((Location) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: qe.i
            public final void onFailure(Exception exc) {
                j.j(aVar, exc);
            }
        });
    }

    @Override // qe.o
    @SuppressLint({"MissingPermission"})
    public void d(final Activity activity, w wVar, final pe.a aVar) {
        this.h = wVar;
        this.g = aVar;
        LocationServices.getSettingsClient(this.a).checkLocationSettings(r(p(this.f))).addOnSuccessListener(new OnSuccessListener() { // from class: qe.f
            public final void onSuccess(Object obj) {
                j jVar = this.a;
                jVar.t(jVar.f);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: qe.g
            public final void onFailure(Exception exc) {
                j.h(this.a, activity, aVar, exc);
            }
        });
    }

    @Override // qe.o
    public boolean e(int i, int i2) {
        if (i == this.e) {
            if (i2 == -1) {
                r rVar = this.f;
                if (rVar == null || this.h == null || this.g == null) {
                    return false;
                }
                t(rVar);
                return true;
            }
            pe.a aVar = this.g;
            if (aVar != null) {
                aVar.a(pe.b.locationServicesDisabled);
            }
        }
        return false;
    }

    @Override // qe.o
    public void f() {
        this.d.h();
        this.c.removeLocationUpdates(this.b);
    }
}
