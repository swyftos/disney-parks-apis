package p128j9;

import Ka.l;
import P4.InterfaceC1678d;
import P4.k;
import P4.n;
import P4.r;
import W4.AbstractC2002j;
import W4.InterfaceC1998f;
import W4.InterfaceC1999g;
import android.annotation.SuppressLint;
import android.content.IntentSender;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import java.lang.ref.SoftReference;
import jp.tokyodisneyresort.portalapp.utils.U;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: LocationActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001%J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0010\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0016\u001a\u00020\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u001a\u001a\u00020\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u001dR\u001c\u0010$\u001a\u00020\u001f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lj9/m;", "", "LP4/k;", "x", "()LP4/k;", "Lcom/google/android/gms/location/LocationRequest;", "createLocationRequest", "()Lcom/google/android/gms/location/LocationRequest;", "LP4/m;", "buildLocationSettingsRequest", "()LP4/m;", "LP4/d;", "B0", "()LP4/d;", "d0", "(LP4/d;)V", "fusedLocationClient", "Lj9/m$b;", "o0", "()Lj9/m$b;", "J", "(Lj9/m$b;)V", "locationCallBack", "f0", "L", "(Lcom/google/android/gms/location/LocationRequest;)V", "locationRequest", "R0", "A", "(LP4/m;)V", "locationSettingsRequest", "LP4/r;", "o", "()LP4/r;", "n", "(LP4/r;)V", "settingsClient", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface m {

    /* JADX INFO: compiled from: LocationActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static P4.m f(m mVar) {
            P4.m mVarB = new P4.m.a().a(mVar.f0()).c(true).b();
            C4448t.e(mVarB, "build(...)");
            return mVarB;
        }

        public static p336z9.a.GpsNotice g(m mVar, final androidx.appcompat.app.c receiver, final z9.a.u transition) {
            C4448t.f(receiver, "$receiver");
            C4448t.f(transition, "transition");
            return new p336z9.a.GpsNotice(new Ka.a() { // from class: j9.k
                @Override // Ka.a
                public final Object invoke() {
                    return m.a.h();
                }
            }, new Ka.a() { // from class: j9.l
                @Override // Ka.a
                public final Object invoke() {
                    return m.a.i(transition, receiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G h() {
            return G.f62060a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G i(z9.a.u uVar, androidx.appcompat.app.c cVar) {
            int i10 = c.f37624a[uVar.ordinal()];
            if (i10 == 1) {
                U.a(cVar);
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                U.c(cVar);
            }
            return G.f62060a;
        }

        private static LocationRequest j(m mVar) {
            LocationRequest locationRequestH = LocationRequest.h();
            C4448t.e(locationRequestH, "create(...)");
            locationRequestH.k0(10000L);
            locationRequestH.j0(5000L);
            locationRequestH.l0(100);
            return locationRequestH;
        }

        public static void k(m mVar, androidx.appcompat.app.c receiver) {
            C4448t.f(receiver, "$receiver");
            mVar.d0(LocationServices.a(receiver));
            mVar.n(LocationServices.c(receiver));
            mVar.J(new b(mVar.x()));
            mVar.L(j(mVar));
            mVar.A(f(mVar));
        }

        @SuppressLint({"MissingPermission"})
        public static void l(final m mVar, final androidx.appcompat.app.c receiver) {
            C4448t.f(receiver, "$receiver");
            if (!mVar.o0().c()) {
                mVar.B0().i(mVar.o0());
                mVar.J(new b(mVar.x()));
            }
            AbstractC2002j<n> abstractC2002jF = mVar.o().f(mVar.R0());
            final l lVar = new l() { // from class: j9.h
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return m.a.m(mVar, (n) obj);
                }
            };
            abstractC2002jF.h(receiver, new InterfaceC1999g() { // from class: j9.i
                @Override // W4.InterfaceC1999g
                public final void onSuccess(Object obj) {
                    m.a.n(lVar, obj);
                }
            }).e(receiver, new InterfaceC1998f() { // from class: j9.j
                @Override // W4.InterfaceC1998f
                public final void b(Exception exc) {
                    m.a.o(receiver, exc);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G m(m mVar, n nVar) {
            mVar.B0().a(mVar.f0(), mVar.o0(), Looper.myLooper());
            return G.f62060a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void n(l lVar, Object obj) {
            lVar.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void o(androidx.appcompat.app.c cVar, Exception e10) {
            C4448t.f(e10, "e");
            if (e10 instanceof ApiException) {
                int iB = ((ApiException) e10).b();
                if (iB == 6) {
                    Log.i("LocationActivity", "Location settings are not satisfied. Attempting to upgrade location settings ");
                } else if (iB == 8502) {
                    Log.e("LocationActivity", "Location settings are inadequate, and cannot be fixed here. Fix in Settings.");
                }
            }
            if (e10 instanceof ResolvableApiException) {
                try {
                    ((ResolvableApiException) e10).d(cVar, 1);
                } catch (IntentSender.SendIntentException unused) {
                    Log.i("LocationActivity", "PendingIntent unable to execute request.");
                }
            }
        }

        public static void p(m mVar) {
            mVar.B0().i(mVar.o0());
        }
    }

    /* JADX INFO: compiled from: LocationActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00010\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lj9/m$b;", "LP4/k;", "locationCallback", "<init>", "(LP4/k;)V", "Lcom/google/android/gms/location/LocationResult;", "result", "Lza/G;", "b", "(Lcom/google/android/gms/location/LocationResult;)V", "Lcom/google/android/gms/location/LocationAvailability;", "locationAvailability", "a", "(Lcom/google/android/gms/location/LocationAvailability;)V", "Ljava/lang/ref/SoftReference;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/SoftReference;", "softLocationCallback", "", "c", "()Z", "hasReference", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SoftReference<k> softLocationCallback;

        public b(k locationCallback) {
            C4448t.f(locationCallback, "locationCallback");
            this.softLocationCallback = new SoftReference<>(locationCallback);
        }

        @Override // P4.k
        public void a(LocationAvailability locationAvailability) {
            C4448t.f(locationAvailability, "locationAvailability");
            super.a(locationAvailability);
            k kVar = this.softLocationCallback.get();
            if (kVar != null) {
                kVar.a(locationAvailability);
            }
        }

        @Override // P4.k
        public void b(LocationResult result) {
            C4448t.f(result, "result");
            super.b(result);
            k kVar = this.softLocationCallback.get();
            if (kVar != null) {
                kVar.b(result);
            }
        }

        public final boolean c() {
            return this.softLocationCallback.get() != null;
        }
    }

    /* JADX INFO: compiled from: LocationActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37624a;

        static {
            int[] iArr = new int[z9.a.u.values().length];
            try {
                iArr[z9.a.u.APPLICATION_DETAILS_SETTINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[z9.a.u.LOCATION_SETTINGS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f37624a = iArr;
        }
    }

    void A(P4.m mVar);

    InterfaceC1678d B0();

    void J(b bVar);

    void L(LocationRequest locationRequest);

    P4.m R0();

    void d0(InterfaceC1678d interfaceC1678d);

    LocationRequest f0();

    void n(r rVar);

    r o();

    b o0();

    k x();
}
