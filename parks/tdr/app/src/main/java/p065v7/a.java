package p065v7;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapConstants.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, d2 = {"Lv7/a;", "", "<init>", "()V", "Lcom/google/android/gms/maps/model/LatLng;", "b", "Lcom/google/android/gms/maps/model/LatLng;", "a", "()Lcom/google/android/gms/maps/model/LatLng;", "cinderellaCastle", "c", "getVolcano", "volcano", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final LatLng cinderellaCastle = new LatLng(35.63203d, 139.881141d);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final LatLng volcano = new LatLng(35.626302d, 139.884713d);

    /* JADX INFO: renamed from: v7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MapConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lv7/a$a;", "", "<init>", "()V", "Lcom/google/android/gms/maps/model/LatLngBounds;", "b", "Lcom/google/android/gms/maps/model/LatLngBounds;", "a", "()Lcom/google/android/gms/maps/model/LatLngBounds;", "CAMERA_TARGET", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0120a {
        public static final C0120a a = new C0120a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final LatLngBounds CAMERA_TARGET = new LatLngBounds(new LatLng(35.618477d, 139.868717d), new LatLng(35.640781d, 139.897597d));

        private C0120a() {
        }

        public final LatLngBounds a() {
            return CAMERA_TARGET;
        }
    }

    private a() {
    }

    public final LatLng a() {
        return cinderellaCastle;
    }
}
