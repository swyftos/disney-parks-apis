package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend;

import L7.EnumC1461v;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: RouteStepListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b;", "", "b", "c", "a", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$a;", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$b;", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: RouteStepListAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$a;", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f45506a = new a();

        private a() {
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.b$b, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: RouteStepListAdapter.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$b;", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b;", "", "roomNumber", "LL7/v;", "hotelCode", "<init>", "(Ljava/lang/Integer;LL7/v;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "LL7/v;", "()LL7/v;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RoomInfo implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Integer roomNumber;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final EnumC1461v hotelCode;

        public RoomInfo(Integer num, EnumC1461v enumC1461v) {
            this.roomNumber = num;
            this.hotelCode = enumC1461v;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EnumC1461v getHotelCode() {
            return this.hotelCode;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getRoomNumber() {
            return this.roomNumber;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RoomInfo)) {
                return false;
            }
            RoomInfo roomInfo = (RoomInfo) other;
            return C4448t.a(this.roomNumber, roomInfo.roomNumber) && this.hotelCode == roomInfo.hotelCode;
        }

        public int hashCode() {
            Integer num = this.roomNumber;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            EnumC1461v enumC1461v = this.hotelCode;
            return iHashCode + (enumC1461v != null ? enumC1461v.hashCode() : 0);
        }

        public String toString() {
            return "RoomInfo(roomNumber=" + this.roomNumber + ", hotelCode=" + this.hotelCode + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.b$c, reason: from toString */
    /* JADX INFO: compiled from: RouteStepListAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$c;", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b;", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;", "routeData", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;", "()Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RouteStep implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final HotelRoomGuideRouteStep routeData;

        public RouteStep(HotelRoomGuideRouteStep routeData) {
            C4448t.f(routeData, "routeData");
            this.routeData = routeData;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final HotelRoomGuideRouteStep getRouteData() {
            return this.routeData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RouteStep) && C4448t.a(this.routeData, ((RouteStep) other).routeData);
        }

        public int hashCode() {
            return this.routeData.hashCode();
        }

        public String toString() {
            return "RouteStep(routeData=" + this.routeData + ")";
        }
    }
}
