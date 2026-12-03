package C9;

import L8.Y;
import U7.C1936n;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.S;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: OnlineCheckInScanner.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"LC9/s;", "", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface s {

    /* JADX INFO: compiled from: OnlineCheckInScanner.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static G A(Ka.a aVar, Q4.n nVar) {
            aVar.invoke();
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void B(Ka.l lVar, Object obj) {
            lVar.invoke(obj);
        }

        public static void C(s sVar, final Fragment receiver, final Ka.a<G> onCancel) {
            C1346t.f(receiver, "$receiver");
            C1346t.f(onCancel, "onCancel");
            Y yB = Y.INSTANCE.b(new Ka.l() { // from class: C9.o
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return s.a.D(receiver, (Y.a) obj);
                }
            });
            yB.o(new Ka.l() { // from class: C9.p
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return s.a.E(onCancel, (String) obj);
                }
            });
            yB.f0(onCancel);
            FragmentManager childFragmentManager = receiver.getChildFragmentManager();
            C1346t.e(childFragmentManager, "getChildFragmentManager(...)");
            yB.h0(childFragmentManager, "OlcBlurDialogFragment");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G D(Fragment fragment, Y.a build) {
            C1346t.f(build, "$this$build");
            build.f(fragment.getString(R.string.label_smart_check_in_no_bluetooth_message));
            build.c(false);
            String string = fragment.getString(R.string.label_ok);
            C1346t.e(string, "getString(...)");
            build.a(string, Y.b.PRIMARY);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G E(Ka.a aVar, String it) {
            C1346t.f(it, "it");
            aVar.invoke();
            return G.a;
        }

        public static A9.a.BluetoothNotice l(s sVar, final Fragment receiver) {
            C1346t.f(receiver, "$receiver");
            String string = receiver.getString(R.string.label_smart_check_in_check_in_error_bluetooth_title);
            C1346t.e(string, "getString(...)");
            String string2 = receiver.getString(R.string.label_smart_check_in_check_in_error_bluetooth_message);
            C1346t.e(string2, "getString(...)");
            return new A9.a.BluetoothNotice(string, string2, new Ka.a() { // from class: C9.m
                @Override // Ka.a
                public final Object invoke() {
                    return s.a.m();
                }
            }, new Ka.a() { // from class: C9.n
                @Override // Ka.a
                public final Object invoke() {
                    return s.a.n(receiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G m() {
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G n(Fragment fragment) {
            Context contextRequireContext = fragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            S.b(contextRequireContext);
            return G.a;
        }

        public static A9.a.BluetoothNotice o(s sVar, final Fragment receiver) {
            C1346t.f(receiver, "$receiver");
            String string = receiver.getString(R.string.label_smart_check_in_check_in_error_bluetooth_permissions_title);
            C1346t.e(string, "getString(...)");
            String string2 = receiver.getString(R.string.label_smart_check_in_check_in_error_bluetooth_permissions_message);
            C1346t.e(string2, "getString(...)");
            return new A9.a.BluetoothNotice(string, string2, new Ka.a() { // from class: C9.h
                @Override // Ka.a
                public final Object invoke() {
                    return s.a.p();
                }
            }, new Ka.a() { // from class: C9.j
                @Override // Ka.a
                public final Object invoke() {
                    return s.a.q(receiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G p() {
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G q(Fragment fragment) {
            Context contextRequireContext = fragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            S.a(contextRequireContext);
            return G.a;
        }

        public static A9.a.GpsNoticeSmartCheckIn r(s sVar, final Fragment receiver) {
            C1346t.f(receiver, "$receiver");
            return new A9.a.GpsNoticeSmartCheckIn(new Ka.a() { // from class: C9.k
                @Override // Ka.a
                public final Object invoke() {
                    return s.a.s();
                }
            }, new Ka.a() { // from class: C9.l
                @Override // Ka.a
                public final Object invoke() {
                    return s.a.t(receiver);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G s() {
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static G t(Fragment fragment) {
            Context contextRequireContext = fragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            S.c(contextRequireContext);
            return G.a;
        }

        public static boolean u(s sVar, Fragment receiver) {
            C1346t.f(receiver, "$receiver");
            Context contextRequireContext = receiver.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            return (Build.VERSION.SDK_INT < 31 || (C1936n.l(contextRequireContext, "android.permission.BLUETOOTH_SCAN") && C1936n.l(contextRequireContext, "android.permission.BLUETOOTH_CONNECT"))) && C1936n.l(contextRequireContext, "android.permission.ACCESS_FINE_LOCATION");
        }

        public static String[] v(s sVar) {
            return Build.VERSION.SDK_INT >= 31 ? new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_FINE_LOCATION"};
        }

        public static Boolean w(s sVar, Fragment receiver) {
            BluetoothAdapter adapter;
            C1346t.f(receiver, "$receiver");
            Object systemService = receiver.requireContext().getSystemService("bluetooth");
            BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
            if (bluetoothManager == null || (adapter = bluetoothManager.getAdapter()) == null) {
                return null;
            }
            return Boolean.valueOf(adapter.isEnabled());
        }

        public static boolean x(s sVar, Fragment receiver) {
            C1346t.f(receiver, "$receiver");
            Object systemService = receiver.requireContext().getSystemService("location");
            LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
            if (locationManager == null) {
                return false;
            }
            return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
        }

        public static void y(s sVar, Fragment receiver, final Ka.a<G> onSuccessListener, final Ka.l<? super ResolvableApiException, G> onFailureListener) {
            C1346t.f(receiver, "$receiver");
            C1346t.f(onSuccessListener, "onSuccessListener");
            C1346t.f(onFailureListener, "onFailureListener");
            LocationRequest locationRequestH = LocationRequest.h();
            locationRequestH.k0(10000L);
            locationRequestH.j0(10000L);
            locationRequestH.l0(102);
            C1346t.e(locationRequestH, "apply(...)");
            Q4.m mVarB = new Q4.m.a().a(locationRequestH).c(true).b();
            C1346t.e(mVarB, "build(...)");
            X4.j jVarH = LocationServices.c(receiver.requireActivity()).h(mVarB);
            final Ka.l lVar = new Ka.l() { // from class: C9.q
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return s.a.A(onSuccessListener, (Q4.n) obj);
                }
            };
            jVarH.g(new X4.g() { // from class: C9.r
                public final void onSuccess(Object obj) {
                    s.a.B(lVar, obj);
                }
            }).d(new X4.f() { // from class: C9.i
                public final void b(Exception exc) {
                    s.a.z(onFailureListener, exc);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void z(Ka.l lVar, Exception e) {
            C1346t.f(e, "e");
            if (e instanceof ResolvableApiException) {
                lVar.invoke(e);
            }
        }
    }
}
