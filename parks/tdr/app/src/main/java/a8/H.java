package A8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.MobileOrderOrderInfo;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: MobileOrderScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"LA8/H;", "Lw8/a;", "<init>", "()V", "i", "j", "f", "g", "b", "c", "d", "e", "h", "a", "LA8/H$b;", "LA8/H$c;", "LA8/H$d;", "LA8/H$e;", "LA8/H$f;", "LA8/H$g;", "LA8/H$h;", "LA8/H$i;", "LA8/H$j;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class H implements p066w8.a {

    /* JADX INFO: compiled from: MobileOrderScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"LA8/H$a;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public enum a {
        SHOW_MAP,
        SHOW_FACILITY_DETAIL;

        private static final /* synthetic */ Ea.a d = Ea.b.a(a());
    }

    /* JADX INFO: renamed from: A8.H$b, reason: from toString */
    /* JADX INFO: compiled from: MobileOrderScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/H$b;", "LA8/H;", "Lb8/b;", "conflictInfo", "<init>", "(Lb8/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lb8/b;", "()Lb8/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ConflictChecked extends H {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final b8.b conflictInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConflictChecked(b8.b conflictInfo) {
            super(null);
            C1346t.f(conflictInfo, "conflictInfo");
            this.conflictInfo = conflictInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final b8.b getConflictInfo() {
            return this.conflictInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConflictChecked) && C1346t.a(this.conflictInfo, ((ConflictChecked) other).conflictInfo);
        }

        public int hashCode() {
            return this.conflictInfo.hashCode();
        }

        public String toString() {
            return "ConflictChecked(conflictInfo=" + this.conflictInfo + ")";
        }
    }

    /* JADX INFO: compiled from: MobileOrderScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/H$c;", "LA8/H;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c extends H {
        public static final c a = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MobileOrderScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/H$d;", "LA8/H;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends H {
        public static final d a = new d();

        private d() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.H$e, reason: from toString */
    /* JADX INFO: compiled from: MobileOrderScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/H$e;", "LA8/H;", "Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "orderInfo", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "()Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class MobileOrderOrderInfoFound extends H {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final MobileOrderOrderInfo orderInfo;

        public MobileOrderOrderInfoFound(MobileOrderOrderInfo mobileOrderOrderInfo) {
            super(null);
            this.orderInfo = mobileOrderOrderInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final MobileOrderOrderInfo getOrderInfo() {
            return this.orderInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MobileOrderOrderInfoFound) && C1346t.a(this.orderInfo, ((MobileOrderOrderInfoFound) other).orderInfo);
        }

        public int hashCode() {
            MobileOrderOrderInfo mobileOrderOrderInfo = this.orderInfo;
            if (mobileOrderOrderInfo == null) {
                return 0;
            }
            return mobileOrderOrderInfo.hashCode();
        }

        public String toString() {
            return "MobileOrderOrderInfoFound(orderInfo=" + this.orderInfo + ")";
        }
    }

    /* JADX INFO: renamed from: A8.H$f, reason: from toString */
    /* JADX INFO: compiled from: MobileOrderScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"LA8/H$f;", "LA8/H;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "a", "Ljava/util/List;", "()Ljava/util/List;", "mobileOrderOrders", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class MobileOrderOrdersRequested extends H {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<MobileOrderOrderInfo> mobileOrderOrders;

        public final List<MobileOrderOrderInfo> a() {
            return this.mobileOrderOrders;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MobileOrderOrdersRequested) && C1346t.a(this.mobileOrderOrders, ((MobileOrderOrdersRequested) other).mobileOrderOrders);
        }

        public int hashCode() {
            return this.mobileOrderOrders.hashCode();
        }

        public String toString() {
            return "MobileOrderOrdersRequested(mobileOrderOrders=" + this.mobileOrderOrders + ")";
        }
    }

    /* JADX INFO: renamed from: A8.H$g, reason: from toString */
    /* JADX INFO: compiled from: MobileOrderScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0004¨\u0006\u0016"}, d2 = {"LA8/H$g;", "LA8/H;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "a", "Ljava/util/List;", "()Ljava/util/List;", "mobileOrderOrders", "b", "Ljava/lang/String;", "orderId", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class MobileOrderOrdersRequestedWithOrderId extends H {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<MobileOrderOrderInfo> mobileOrderOrders;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String orderId;

        public final List<MobileOrderOrderInfo> a() {
            return this.mobileOrderOrders;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MobileOrderOrdersRequestedWithOrderId)) {
                return false;
            }
            MobileOrderOrdersRequestedWithOrderId mobileOrderOrdersRequestedWithOrderId = (MobileOrderOrdersRequestedWithOrderId) other;
            return C1346t.a(this.mobileOrderOrders, mobileOrderOrdersRequestedWithOrderId.mobileOrderOrders) && C1346t.a(this.orderId, mobileOrderOrdersRequestedWithOrderId.orderId);
        }

        public int hashCode() {
            return (this.mobileOrderOrders.hashCode() * 31) + this.orderId.hashCode();
        }

        public String toString() {
            return "MobileOrderOrdersRequestedWithOrderId(mobileOrderOrders=" + this.mobileOrderOrders + ", orderId=" + this.orderId + ")";
        }
    }

    /* JADX INFO: renamed from: A8.H$h, reason: from toString */
    /* JADX INFO: compiled from: MobileOrderScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"LA8/H$h;", "LA8/H;", "", "ticketsNum", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class MobileOrderTicketSelectedNumGot extends H {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int ticketsNum;

        public MobileOrderTicketSelectedNumGot(int i) {
            super(null);
            this.ticketsNum = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getTicketsNum() {
            return this.ticketsNum;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MobileOrderTicketSelectedNumGot) && this.ticketsNum == ((MobileOrderTicketSelectedNumGot) other).ticketsNum;
        }

        public int hashCode() {
            return Integer.hashCode(this.ticketsNum);
        }

        public String toString() {
            return "MobileOrderTicketSelectedNumGot(ticketsNum=" + this.ticketsNum + ")";
        }
    }

    /* JADX INFO: renamed from: A8.H$i, reason: from toString */
    /* JADX INFO: compiled from: MobileOrderScreenAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, d2 = {"LA8/H$i;", "LA8/H;", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurant", "LA8/H$a;", "actionName", "", "canOrder", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;LA8/H$a;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "c", "()Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "b", "LA8/H$a;", "()LA8/H$a;", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class RestaurantFound extends H {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Restaurant restaurant;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final a actionName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final boolean canOrder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RestaurantFound(Restaurant restaurant, a actionName, boolean z) {
            super(null);
            C1346t.f(actionName, "actionName");
            this.restaurant = restaurant;
            this.actionName = actionName;
            this.canOrder = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getActionName() {
            return this.actionName;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getCanOrder() {
            return this.canOrder;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Restaurant getRestaurant() {
            return this.restaurant;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RestaurantFound)) {
                return false;
            }
            RestaurantFound restaurantFound = (RestaurantFound) other;
            return C1346t.a(this.restaurant, restaurantFound.restaurant) && this.actionName == restaurantFound.actionName && this.canOrder == restaurantFound.canOrder;
        }

        public int hashCode() {
            Restaurant restaurant = this.restaurant;
            return ((((restaurant == null ? 0 : restaurant.hashCode()) * 31) + this.actionName.hashCode()) * 31) + Boolean.hashCode(this.canOrder);
        }

        public String toString() {
            return "RestaurantFound(restaurant=" + this.restaurant + ", actionName=" + this.actionName + ", canOrder=" + this.canOrder + ")";
        }
    }

    /* JADX INFO: renamed from: A8.H$j, reason: from toString */
    /* JADX INFO: compiled from: MobileOrderScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"LA8/H$j;", "LA8/H;", "", "isVisitedTdl", "isVisitedTds", "<init>", "(ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class VisitedTicketChecked extends H {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final boolean isVisitedTdl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final boolean isVisitedTds;

        public VisitedTicketChecked(boolean z, boolean z2) {
            super(null);
            this.isVisitedTdl = z;
            this.isVisitedTds = z2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsVisitedTdl() {
            return this.isVisitedTdl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsVisitedTds() {
            return this.isVisitedTds;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VisitedTicketChecked)) {
                return false;
            }
            VisitedTicketChecked visitedTicketChecked = (VisitedTicketChecked) other;
            return this.isVisitedTdl == visitedTicketChecked.isVisitedTdl && this.isVisitedTds == visitedTicketChecked.isVisitedTds;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isVisitedTdl) * 31) + Boolean.hashCode(this.isVisitedTds);
        }

        public String toString() {
            return "VisitedTicketChecked(isVisitedTdl=" + this.isVisitedTdl + ", isVisitedTds=" + this.isVisitedTds + ")";
        }
    }

    public /* synthetic */ H(C1338k c1338k) {
        this();
    }

    private H() {
    }
}
