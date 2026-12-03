package p029k9;

import Ka.l;
import Q4.d;
import Q4.k;
import Q4.n;
import Q4.r;
import X4.f;
import X4.g;
import X4.j;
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
import jp.tokyodisneyresort.portalapp.utils.S;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: LocationActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001%J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0010\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0016\u001a\u00020\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u001a\u001a\u00020\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u001dR\u001c\u0010$\u001a\u00020\u001f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lk9/m;", "", "LQ4/k;", "w", "()LQ4/k;", "Lcom/google/android/gms/location/LocationRequest;", "createLocationRequest", "()Lcom/google/android/gms/location/LocationRequest;", "LQ4/m;", "buildLocationSettingsRequest", "()LQ4/m;", "LQ4/d;", "A0", "()LQ4/d;", "L", "(LQ4/d;)V", "fusedLocationClient", "Lk9/m$b;", "n0", "()Lk9/m$b;", "e0", "(Lk9/m$b;)V", "locationCallBack", "d0", "N", "(Lcom/google/android/gms/location/LocationRequest;)V", "locationRequest", "R0", "h0", "(LQ4/m;)V", "locationSettingsRequest", "LQ4/r;", "m", "()LQ4/r;", "K", "(LQ4/r;)V", "settingsClient", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface m {

    /* JADX INFO: compiled from: LocationActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {
        private static Q4.m f(m mVar) {
            Q4.m mVarB = new Q4.m.a().a(mVar.d0()).c(true).b();
            C1346t.e(mVarB, "build(...)");
            return mVarB;
        }

        public static A9.a.GpsNotice g(m mVar, final androidx.appcompat.app.c receiver, final A9.a.u transition) {
            C1346t.f(receiver, "$receiver");
            C1346t.f(transition, "transition");
            return new A9.a.GpsNotice(new Ka.a() { // from class: k9.k
                @Override // Ka.a
                public final Object invoke() {
                    return m.a.h();
                }
            }, new Ka.a() { // from class: k9.l
                @Override // Ka.a
                public final Object invoke() {
                    return m.a.i(transition, receiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G h() {
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G i(A9.a.u uVar, androidx.appcompat.app.c cVar) {
            int i = c.a[uVar.ordinal()];
            if (i == 1) {
                S.a(cVar);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                S.c(cVar);
            }
            return G.a;
        }

        private static LocationRequest j(m mVar) {
            LocationRequest locationRequestH = LocationRequest.h();
            C1346t.e(locationRequestH, "create(...)");
            locationRequestH.k0(10000L);
            locationRequestH.j0(5000L);
            locationRequestH.l0(100);
            return locationRequestH;
        }

        public static void k(m mVar, androidx.appcompat.app.c receiver) {
            C1346t.f(receiver, "$receiver");
            mVar.L(LocationServices.a(receiver));
            mVar.K(LocationServices.c(receiver));
            mVar.e0(new b(mVar.w()));
            mVar.N(j(mVar));
            mVar.h0(f(mVar));
        }

        @SuppressLint({"MissingPermission"})
        public static void l(final m mVar, final androidx.appcompat.app.c receiver) {
            C1346t.f(receiver, "$receiver");
            if (!mVar.n0().c()) {
                mVar.A0().c(mVar.n0());
                mVar.e0(new b(mVar.w()));
            }
            j jVarH = mVar.m().h(mVar.R0());
            final l lVar = new l() { // from class: k9.h
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return m.a.m(mVar, (n) obj);
                }
            };
            jVarH.h(receiver, new g() { // from class: k9.i
                public final void onSuccess(Object obj) {
                    m.a.n(lVar, obj);
                }
            }).e(receiver, new f() { // from class: k9.j
                public final void b(Exception exc) {
                    m.a.o(receiver, exc);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G m(m mVar, n nVar) {
            mVar.A0().e(mVar.d0(), mVar.n0(), Looper.myLooper());
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void n(l lVar, Object obj) {
            lVar.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void o(androidx.appcompat.app.c cVar, Exception e) {
            C1346t.f(e, "e");
            if (e instanceof ApiException) {
                int iB = ((ApiException) e).b();
                if (iB == 6) {
                    Log.i("LocationActivity", "Location settings are not satisfied. Attempting to upgrade location settings ");
                } else if (iB == 8502) {
                    Log.e("LocationActivity", "Location settings are inadequate, and cannot be fixed here. Fix in Settings.");
                }
            }
            if (e instanceof ResolvableApiException) {
                try {
                    ((ResolvableApiException) e).d(cVar, 1);
                } catch (IntentSender.SendIntentException unused) {
                    Log.i("LocationActivity", "PendingIntent unable to execute request.");
                }
            }
        }

        public static void p(m mVar) {
            mVar.A0().c(mVar.n0());
        }
    }

    /* JADX INFO: compiled from: LocationActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00010\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lk9/m$b;", "LQ4/k;", "locationCallback", "<init>", "(LQ4/k;)V", "Lcom/google/android/gms/location/LocationResult;", "result", "Lza/G;", "b", "(Lcom/google/android/gms/location/LocationResult;)V", "Lcom/google/android/gms/location/LocationAvailability;", "locationAvailability", "a", "(Lcom/google/android/gms/location/LocationAvailability;)V", "Ljava/lang/ref/SoftReference;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/SoftReference;", "softLocationCallback", "", "c", "()Z", "hasReference", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends k {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SoftReference<k> softLocationCallback;

        public b(k locationCallback) {
            C1346t.f(locationCallback, "locationCallback");
            this.softLocationCallback = new SoftReference<>(locationCallback);
        }

        public void a(LocationAvailability locationAvailability) {
            C1346t.f(locationAvailability, "locationAvailability");
            super.a(locationAvailability);
            k kVar = this.softLocationCallback.get();
            if (kVar != null) {
                kVar.a(locationAvailability);
            }
        }

        public void b(LocationResult result) {
            C1346t.f(result, "result");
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
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[A9.a.u.values().length];
            try {
                iArr[A9.a.u.APPLICATION_DETAILS_SETTINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[A9.a.u.LOCATION_SETTINGS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    d A0();

    void K(r rVar);

    void L(d dVar);

    void N(LocationRequest locationRequest);

    Q4.m R0();

    LocationRequest d0();

    void e0(b bVar);

    void h0(Q4.m mVar);

    r m();

    b n0();

    k w();
}
