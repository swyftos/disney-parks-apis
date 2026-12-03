package A8;

import O7.K0;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TpsTicketSelectScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"LA8/f0;", "Lw8/a;", "<init>", "()V", "b", "g", "h", "f", "d", "a", "e", "c", "LA8/f0$a;", "LA8/f0$b;", "LA8/f0$c;", "LA8/f0$d;", "LA8/f0$e;", "LA8/f0$f;", "LA8/f0$g;", "LA8/f0$h;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class f0 implements p066w8.a {

    /* JADX INFO: compiled from: TpsTicketSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/f0$a;", "LA8/f0;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends f0 {
        public static final a a = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.f0$b, reason: from toString */
    /* JADX INFO: compiled from: TpsTicketSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/f0$b;", "LA8/f0;", "LO7/N;", "parkType", "<init>", "(LO7/N;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/N;", "()LO7/N;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ParkSelected extends f0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final O7.N parkType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParkSelected(O7.N parkType) {
            super(null);
            C1346t.f(parkType, "parkType");
            this.parkType = parkType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final O7.N getParkType() {
            return this.parkType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParkSelected) && this.parkType == ((ParkSelected) other).parkType;
        }

        public int hashCode() {
            return this.parkType.hashCode();
        }

        public String toString() {
            return "ParkSelected(parkType=" + this.parkType + ")";
        }
    }

    /* JADX INFO: renamed from: A8.f0$c, reason: from toString */
    /* JADX INFO: compiled from: TpsTicketSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"LA8/f0$c;", "LA8/f0;", "", "refreshing", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class Reloaded extends f0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final boolean refreshing;

        public Reloaded(boolean z) {
            super(null);
            this.refreshing = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getRefreshing() {
            return this.refreshing;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Reloaded) && this.refreshing == ((Reloaded) other).refreshing;
        }

        public int hashCode() {
            return Boolean.hashCode(this.refreshing);
        }

        public String toString() {
            return "Reloaded(refreshing=" + this.refreshing + ")";
        }
    }

    /* JADX INFO: renamed from: A8.f0$d, reason: from toString */
    /* JADX INFO: compiled from: TpsTicketSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/f0$d;", "LA8/f0;", "", "scannedTicketNo", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ScannedTicketNumberUpdated extends f0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String scannedTicketNo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScannedTicketNumberUpdated(String scannedTicketNo) {
            super(null);
            C1346t.f(scannedTicketNo, "scannedTicketNo");
            this.scannedTicketNo = scannedTicketNo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getScannedTicketNo() {
            return this.scannedTicketNo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScannedTicketNumberUpdated) && C1346t.a(this.scannedTicketNo, ((ScannedTicketNumberUpdated) other).scannedTicketNo);
        }

        public int hashCode() {
            return this.scannedTicketNo.hashCode();
        }

        public String toString() {
            return "ScannedTicketNumberUpdated(scannedTicketNo=" + this.scannedTicketNo + ")";
        }
    }

    /* JADX INFO: compiled from: TpsTicketSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/f0$e;", "LA8/f0;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e extends f0 {
        public static final e a = new e();

        private e() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.f0$f, reason: from toString */
    /* JADX INFO: compiled from: TpsTicketSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/f0$f;", "LA8/f0;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "selectedTicket", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TicketSelected extends f0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final TicketGroupTicketV3 selectedTicket;

        public TicketSelected(TicketGroupTicketV3 ticketGroupTicketV3) {
            super(null);
            this.selectedTicket = ticketGroupTicketV3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TicketGroupTicketV3 getSelectedTicket() {
            return this.selectedTicket;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TicketSelected) && C1346t.a(this.selectedTicket, ((TicketSelected) other).selectedTicket);
        }

        public int hashCode() {
            TicketGroupTicketV3 ticketGroupTicketV3 = this.selectedTicket;
            if (ticketGroupTicketV3 == null) {
                return 0;
            }
            return ticketGroupTicketV3.hashCode();
        }

        public String toString() {
            return "TicketSelected(selectedTicket=" + this.selectedTicket + ")";
        }
    }

    /* JADX INFO: renamed from: A8.f0$g, reason: from toString */
    /* JADX INFO: compiled from: TpsTicketSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0018\u0010!¨\u0006\""}, d2 = {"LA8/f0$g;", "LA8/f0;", "LO7/N;", "selectedPark", "", "Lta/l;", "ticketDeleteTypes", "LO7/K0;", "ticketSpecificCategories", "LB8/b;", "actionErrorInfo", "<init>", "(LO7/N;Ljava/util/List;Ljava/util/List;LB8/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/N;", "b", "()LO7/N;", "Ljava/util/List;", "c", "()Ljava/util/List;", "d", "LB8/b;", "()LB8/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TicketsFetched extends f0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final O7.N selectedPark;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final List<p058ta.l> ticketDeleteTypes;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final List<K0> ticketSpecificCategories;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final B8.b actionErrorInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public TicketsFetched(O7.N selectedPark, List<? extends p058ta.l> ticketDeleteTypes, List<? extends K0> ticketSpecificCategories, B8.b bVar) {
            super(null);
            C1346t.f(selectedPark, "selectedPark");
            C1346t.f(ticketDeleteTypes, "ticketDeleteTypes");
            C1346t.f(ticketSpecificCategories, "ticketSpecificCategories");
            this.selectedPark = selectedPark;
            this.ticketDeleteTypes = ticketDeleteTypes;
            this.ticketSpecificCategories = ticketSpecificCategories;
            this.actionErrorInfo = bVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final B8.b getActionErrorInfo() {
            return this.actionErrorInfo;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final O7.N getSelectedPark() {
            return this.selectedPark;
        }

        public final List<p058ta.l> c() {
            return this.ticketDeleteTypes;
        }

        public final List<K0> d() {
            return this.ticketSpecificCategories;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TicketsFetched)) {
                return false;
            }
            TicketsFetched ticketsFetched = (TicketsFetched) other;
            return this.selectedPark == ticketsFetched.selectedPark && C1346t.a(this.ticketDeleteTypes, ticketsFetched.ticketDeleteTypes) && C1346t.a(this.ticketSpecificCategories, ticketsFetched.ticketSpecificCategories) && C1346t.a(this.actionErrorInfo, ticketsFetched.actionErrorInfo);
        }

        public int hashCode() {
            int iHashCode = ((((this.selectedPark.hashCode() * 31) + this.ticketDeleteTypes.hashCode()) * 31) + this.ticketSpecificCategories.hashCode()) * 31;
            B8.b bVar = this.actionErrorInfo;
            return iHashCode + (bVar == null ? 0 : bVar.hashCode());
        }

        public String toString() {
            return "TicketsFetched(selectedPark=" + this.selectedPark + ", ticketDeleteTypes=" + this.ticketDeleteTypes + ", ticketSpecificCategories=" + this.ticketSpecificCategories + ", actionErrorInfo=" + this.actionErrorInfo + ")";
        }
    }

    /* JADX INFO: renamed from: A8.f0$h, reason: from toString */
    /* JADX INFO: compiled from: TpsTicketSelectScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/f0$h;", "LA8/f0;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "allTickets", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TicketsLoaded extends f0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<TicketGroupTicketV3> allTickets;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TicketsLoaded(List<? extends TicketGroupTicketV3> allTickets) {
            super(null);
            C1346t.f(allTickets, "allTickets");
            this.allTickets = allTickets;
        }

        public final List<TicketGroupTicketV3> a() {
            return this.allTickets;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TicketsLoaded) && C1346t.a(this.allTickets, ((TicketsLoaded) other).allTickets);
        }

        public int hashCode() {
            return this.allTickets.hashCode();
        }

        public String toString() {
            return "TicketsLoaded(allTickets=" + this.allTickets + ")";
        }
    }

    public /* synthetic */ f0(C1338k c1338k) {
        this();
    }

    private f0() {
    }
}
