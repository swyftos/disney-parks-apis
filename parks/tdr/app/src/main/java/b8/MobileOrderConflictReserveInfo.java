package b8;

import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: renamed from: b8.b, reason: from toString */
/* JADX INFO: compiled from: MobileOrderConflictReserveInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010\u000fR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\u0017\u0010\"¨\u0006#"}, d2 = {"Lb8/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurant", "Ljava/util/Date;", "hourFrom", "hourTo", "", "orderId", "", "LP7/e;", "conflictedReservations", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "e", "()Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "b", "Ljava/util/Date;", "()Ljava/util/Date;", "c", "d", "Ljava/lang/String;", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MobileOrderConflictReserveInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Restaurant restaurant;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Date hourFrom;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Date hourTo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String orderId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final List<P7.e> conflictedReservations;

    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderConflictReserveInfo(Restaurant restaurant, Date date, Date date2, String str, List<? extends P7.e> list) {
        t.f(str, "orderId");
        t.f(list, "conflictedReservations");
        this.restaurant = restaurant;
        this.hourFrom = date;
        this.hourTo = date2;
        this.orderId = str;
        this.conflictedReservations = list;
    }

    public final List<P7.e> a() {
        return this.conflictedReservations;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Date getHourFrom() {
        return this.hourFrom;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Date getHourTo() {
        return this.hourTo;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Restaurant getRestaurant() {
        return this.restaurant;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderConflictReserveInfo)) {
            return false;
        }
        MobileOrderConflictReserveInfo mobileOrderConflictReserveInfo = (MobileOrderConflictReserveInfo) other;
        return t.a(this.restaurant, mobileOrderConflictReserveInfo.restaurant) && t.a(this.hourFrom, mobileOrderConflictReserveInfo.hourFrom) && t.a(this.hourTo, mobileOrderConflictReserveInfo.hourTo) && t.a(this.orderId, mobileOrderConflictReserveInfo.orderId) && t.a(this.conflictedReservations, mobileOrderConflictReserveInfo.conflictedReservations);
    }

    public int hashCode() {
        Restaurant restaurant = this.restaurant;
        int iHashCode = (restaurant == null ? 0 : restaurant.hashCode()) * 31;
        Date date = this.hourFrom;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.hourTo;
        return ((((iHashCode2 + (date2 != null ? date2.hashCode() : 0)) * 31) + this.orderId.hashCode()) * 31) + this.conflictedReservations.hashCode();
    }

    public String toString() {
        return "MobileOrderConflictReserveInfo(restaurant=" + this.restaurant + ", hourFrom=" + this.hourFrom + ", hourTo=" + this.hourTo + ", orderId=" + this.orderId + ", conflictedReservations=" + this.conflictedReservations + ")";
    }

    public /* synthetic */ MobileOrderConflictReserveInfo(Restaurant restaurant, Date date, Date date2, String str, List list, int i, k kVar) {
        this(restaurant, (i & 2) != 0 ? null : date, (i & 4) != 0 ? null : date2, (i & 8) != 0 ? "" : str, list);
    }
}
