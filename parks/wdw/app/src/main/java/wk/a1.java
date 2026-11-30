package wk;

import android.content.Context;
import android.location.Location;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0096\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012o\b\u0002\u0010\u0014\u001ai\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0004\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012+\u0012)\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\bj\u0002`\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR{\u0010\u0014\u001ai\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0004\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012+\u0012)\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\bj\u0002`\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010\"\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00030\u00030\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lwk/a1;", "Lwl0/t;", "Lcom/snap/camerakit/d;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lkotlin/Function1;", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "fusedLocationProviderClientFactory", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "permissions", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "callback", "Ljava/io/Closeable;", "Lcom/snap/camerakit/support/permissions/PermissionsRequester;", "permissionRequester", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "processor", "h", "(Lcom/snap/camerakit/d;)Ljava/io/Closeable;", "a", "Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function3;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "c", "Ljava/lang/ref/WeakReference;", "contextWeakReference", "Lkotlin/Lazy;", "d", "Lkotlin/Lazy;", "client", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a1 implements wl0.t<com.snap.camerakit.d> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Function1<Context, FusedLocationProviderClient> fusedLocationProviderClientFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Function3<Context, Set<String>, Function1<? super Map<String, Boolean>, Unit>, Closeable> permissionRequester;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final WeakReference<Context> contextWeakReference;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Lazy<FusedLocationProviderClient> client;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"wk/a1$a", "Lcom/snap/camerakit/d$a;", "Lcom/snap/camerakit/d$a$a;", "trackingRequirements", "Lcom/snap/camerakit/common/Consumer;", "Landroid/location/Location;", "onLocationAvailable", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/d$a$a;Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements com.snap.camerakit.d.a {

        /* JADX INFO: renamed from: wk.a1$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"wk/a1$a$a", "Lcom/google/android/gms/location/LocationCallback;", "Lcom/google/android/gms/location/LocationResult;", UXProxyConstants.Telemetry.RESULT_KEY, C4Constants.LogDomain.DEFAULT, "onLocationResult", "(Lcom/google/android/gms/location/LocationResult;)V", "Lcom/google/android/gms/location/LocationAvailability;", "availability", "onLocationAvailability", "(Lcom/google/android/gms/location/LocationAvailability;)V", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class C0046a extends LocationCallback {
            final /* synthetic */ Consumer<Location> a;

            C0046a(Consumer<Location> consumer) {
                this.a = consumer;
            }

            public void onLocationAvailability(LocationAvailability availability) {
                Intrinsics.checkNotNullParameter(availability, "availability");
            }

            public void onLocationResult(LocationResult result) {
                Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
                Location lastLocation = result.getLastLocation();
                if (lastLocation != null) {
                    this.a.accept(lastLocation);
                }
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(a1 a1Var, C0046a c0046a) {
            if (a1Var.client.isInitialized()) {
                ((FusedLocationProviderClient) a1Var.client.getValue()).removeLocationUpdates(c0046a);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(com.snap.camerakit.d.a.a aVar, a1 a1Var, C0046a c0046a, Context context, Map map) {
            Intrinsics.checkNotNullParameter(map, "results");
            Object obj = map.get("android.permission.ACCESS_FINE_LOCATION");
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(obj, bool) || Intrinsics.areEqual(map.get("android.permission.ACCESS_COARSE_LOCATION"), bool)) {
                long millis = aVar.b().toMillis(aVar.a());
                LocationRequest locationRequestCreate = LocationRequest.create();
                locationRequestCreate.setInterval(millis);
                locationRequestCreate.setFastestInterval(millis);
                locationRequestCreate.setPriority(100);
                Intrinsics.checkNotNullExpressionValue(locationRequestCreate, "also(...)");
                ((FusedLocationProviderClient) a1Var.client.getValue()).requestLocationUpdates(locationRequestCreate, c0046a, context.getMainLooper());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(Closeable closeable, Closeable closeable2) throws IOException {
            closeable.close();
            closeable2.close();
        }

        public Closeable a(final com.snap.camerakit.d.a.a trackingRequirements, Consumer<Location> onLocationAvailable) {
            final Closeable closeable;
            Intrinsics.checkNotNullParameter(trackingRequirements, "trackingRequirements");
            Intrinsics.checkNotNullParameter(onLocationAvailable, "onLocationAvailable");
            final C0046a c0046a = new C0046a(onLocationAvailable);
            final a1 a1Var = a1.this;
            final Closeable closeable2 = new Closeable() { // from class: wk.w0
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    a1.a.f(a1Var, c0046a);
                }
            };
            final Context context = (Context) a1.this.contextWeakReference.get();
            if (context != null) {
                Function3 function3 = a1.this.permissionRequester;
                Set of = SetsKt.setOf(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
                final a1 a1Var2 = a1.this;
                closeable = (Closeable) function3.invoke(context, of, new Function1() { // from class: wk.x0
                    public final Object invoke(Object obj) {
                        return a1.a.g(trackingRequirements, a1Var2, c0046a, context, (Map) obj);
                    }
                });
            } else {
                closeable = new Closeable() { // from class: wk.y0
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        a1.a.h();
                    }
                };
            }
            return new Closeable() { // from class: wk.z0
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() throws IOException {
                    a1.a.i(closeable, closeable2);
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a1(@NotNull Context context, @NotNull Function1<? super Context, ? extends FusedLocationProviderClient> function1, @NotNull Function3<? super Context, ? super Set<String>, ? super Function1<? super Map<String, Boolean>, Unit>, ? extends Closeable> function3) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(function1, "fusedLocationProviderClientFactory");
        Intrinsics.checkNotNullParameter(function3, "permissionRequester");
        this.fusedLocationProviderClientFactory = function1;
        this.permissionRequester = function3;
        this.contextWeakReference = new WeakReference<>(context);
        this.client = LazyKt.lazy(new Function0() { // from class: wk.v0
            public final Object invoke() {
                return a1.i(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FusedLocationProviderClient d(Context context) {
        Intrinsics.checkNotNullParameter(context, "it");
        return LocationServices.getFusedLocationProviderClient(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FusedLocationProviderClient i(a1 a1Var) {
        FusedLocationProviderClient fusedLocationProviderClient;
        Context context = a1Var.contextWeakReference.get();
        if (context == null || (fusedLocationProviderClient = (FusedLocationProviderClient) a1Var.fusedLocationProviderClientFactory.invoke(context)) == null) {
            throw new IllegalStateException("Unexpected null reference to the provided Context");
        }
        return fusedLocationProviderClient;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Closeable c(@NotNull com.snap.camerakit.d processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        return processor.connectInput(new a());
    }

    public /* synthetic */ a1(Context context, Function1 function1, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new Function1() { // from class: wk.u0
            public final Object invoke(Object obj) {
                return a1.d((Context) obj);
            }
        } : function1, (i & 4) != 0 ? bm0.c.a : function3);
    }
}
