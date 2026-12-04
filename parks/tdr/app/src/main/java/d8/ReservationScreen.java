package D8;

import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: D8.K, reason: from toString */
/* JADX INFO: compiled from: ReservationScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LD8/K;", "", "LP7/e;", "reservation", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKeyData", "<init>", "(LP7/e;Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LP7/e;", "()LP7/e;", "c", "(LP7/e;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "()Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "d", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class ReservationScreen {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private P7.e reservation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private SmartKeyRealmObject smartKeyData;

    /* JADX WARN: Illegal instructions before constructor call */
    public ReservationScreen() {
        P7.e eVar = null;
        this(eVar, eVar, 3, eVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final P7.e getReservation() {
        return this.reservation;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SmartKeyRealmObject getSmartKeyData() {
        return this.smartKeyData;
    }

    public final void c(P7.e eVar) {
        this.reservation = eVar;
    }

    public final void d(SmartKeyRealmObject smartKeyRealmObject) {
        this.smartKeyData = smartKeyRealmObject;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationScreen)) {
            return false;
        }
        ReservationScreen reservationScreen = (ReservationScreen) other;
        return C1346t.a(this.reservation, reservationScreen.reservation) && C1346t.a(this.smartKeyData, reservationScreen.smartKeyData);
    }

    public int hashCode() {
        P7.e eVar = this.reservation;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        SmartKeyRealmObject smartKeyRealmObject = this.smartKeyData;
        return iHashCode + (smartKeyRealmObject != null ? smartKeyRealmObject.hashCode() : 0);
    }

    public String toString() {
        return "ReservationScreen(reservation=" + this.reservation + ", smartKeyData=" + this.smartKeyData + ")";
    }

    public ReservationScreen(P7.e eVar, SmartKeyRealmObject smartKeyRealmObject) {
        this.reservation = eVar;
        this.smartKeyData = smartKeyRealmObject;
    }

    public /* synthetic */ ReservationScreen(P7.e eVar, SmartKeyRealmObject smartKeyRealmObject, int i, C1338k c1338k) {
        this((i & 1) != 0 ? null : eVar, (i & 2) != 0 ? null : smartKeyRealmObject);
    }
}
