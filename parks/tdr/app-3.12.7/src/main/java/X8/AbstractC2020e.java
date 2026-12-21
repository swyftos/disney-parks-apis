package X8;

import android.content.Intent;
import android.net.Uri;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: X8.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeepLinkEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"LX8/e;", "", "<init>", "()V", "i", "a", "c", "e", "l", "d", "h", "f", "g", "j", "k", "b", "LX8/e$a;", "LX8/e$b;", "LX8/e$c;", "LX8/e$d;", "LX8/e$e;", "LX8/e$f;", "LX8/e$g;", "LX8/e$h;", "LX8/e$i;", "LX8/e$j;", "LX8/e$k;", "LX8/e$l;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC2020e {

    /* JADX INFO: renamed from: X8.e$a, reason: from toString */
    /* JADX INFO: compiled from: DeepLinkEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LX8/e$a;", "LX8/e;", "", "facilityCode", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowAttractionDetailDeepLink extends AbstractC2020e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String facilityCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowAttractionDetailDeepLink(String facilityCode) {
            super(null);
            C4448t.f(facilityCode, "facilityCode");
            this.facilityCode = facilityCode;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFacilityCode() {
            return this.facilityCode;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowAttractionDetailDeepLink) && C4448t.a(this.facilityCode, ((ShowAttractionDetailDeepLink) other).facilityCode);
        }

        public int hashCode() {
            return this.facilityCode.hashCode();
        }

        public String toString() {
            return "ShowAttractionDetailDeepLink(facilityCode=" + this.facilityCode + ")";
        }
    }

    /* JADX INFO: renamed from: X8.e$b, reason: from toString */
    /* JADX INFO: compiled from: DeepLinkEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LX8/e$b;", "LX8/e;", "Landroid/net/Uri;", "decodeUriData", "<init>", "(Landroid/net/Uri;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "()Landroid/net/Uri;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowBrazeDeepLinkUri extends AbstractC2020e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Uri decodeUriData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowBrazeDeepLinkUri(Uri decodeUriData) {
            super(null);
            C4448t.f(decodeUriData, "decodeUriData");
            this.decodeUriData = decodeUriData;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Uri getDecodeUriData() {
            return this.decodeUriData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowBrazeDeepLinkUri) && C4448t.a(this.decodeUriData, ((ShowBrazeDeepLinkUri) other).decodeUriData);
        }

        public int hashCode() {
            return this.decodeUriData.hashCode();
        }

        public String toString() {
            return "ShowBrazeDeepLinkUri(decodeUriData=" + this.decodeUriData + ")";
        }
    }

    /* JADX INFO: renamed from: X8.e$c, reason: from toString */
    /* JADX INFO: compiled from: DeepLinkEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LX8/e$c;", "LX8/e;", "", "facilityCode", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowInAppFacilityDetailDeepLink extends AbstractC2020e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String facilityCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowInAppFacilityDetailDeepLink(String facilityCode) {
            super(null);
            C4448t.f(facilityCode, "facilityCode");
            this.facilityCode = facilityCode;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFacilityCode() {
            return this.facilityCode;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowInAppFacilityDetailDeepLink) && C4448t.a(this.facilityCode, ((ShowInAppFacilityDetailDeepLink) other).facilityCode);
        }

        public int hashCode() {
            return this.facilityCode.hashCode();
        }

        public String toString() {
            return "ShowInAppFacilityDetailDeepLink(facilityCode=" + this.facilityCode + ")";
        }
    }

    /* JADX INFO: renamed from: X8.e$d */
    /* JADX INFO: compiled from: DeepLinkEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LX8/e$d;", "LX8/e;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends AbstractC2020e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f13240a = new d();

        private d() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: X8.e$e, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: DeepLinkEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LX8/e$e;", "LX8/e;", "", "mobileOrderId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowMobileOrderDetailDeepLink extends AbstractC2020e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String mobileOrderId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowMobileOrderDetailDeepLink(String mobileOrderId) {
            super(null);
            C4448t.f(mobileOrderId, "mobileOrderId");
            this.mobileOrderId = mobileOrderId;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMobileOrderId() {
            return this.mobileOrderId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowMobileOrderDetailDeepLink) && C4448t.a(this.mobileOrderId, ((ShowMobileOrderDetailDeepLink) other).mobileOrderId);
        }

        public int hashCode() {
            return this.mobileOrderId.hashCode();
        }

        public String toString() {
            return "ShowMobileOrderDetailDeepLink(mobileOrderId=" + this.mobileOrderId + ")";
        }
    }

    /* JADX INFO: renamed from: X8.e$f */
    /* JADX INFO: compiled from: DeepLinkEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LX8/e$f;", "LX8/e;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends AbstractC2020e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f13242a = new f();

        private f() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: X8.e$g */
    /* JADX INFO: compiled from: DeepLinkEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LX8/e$g;", "LX8/e;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends AbstractC2020e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f13243a = new g();

        private g() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: X8.e$h, reason: from toString */
    /* JADX INFO: compiled from: DeepLinkEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LX8/e$h;", "LX8/e;", "", "ticket", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowReceivedTicketDeepLink extends AbstractC2020e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String ticket;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowReceivedTicketDeepLink(String ticket) {
            super(null);
            C4448t.f(ticket, "ticket");
            this.ticket = ticket;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getTicket() {
            return this.ticket;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowReceivedTicketDeepLink) && C4448t.a(this.ticket, ((ShowReceivedTicketDeepLink) other).ticket);
        }

        public int hashCode() {
            return this.ticket.hashCode();
        }

        public String toString() {
            return "ShowReceivedTicketDeepLink(ticket=" + this.ticket + ")";
        }
    }

    /* JADX INFO: renamed from: X8.e$i, reason: from toString */
    /* JADX INFO: compiled from: DeepLinkEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LX8/e$i;", "LX8/e;", "", "facilityCode", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowRestaurantDetailDeepLink extends AbstractC2020e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String facilityCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowRestaurantDetailDeepLink(String facilityCode) {
            super(null);
            C4448t.f(facilityCode, "facilityCode");
            this.facilityCode = facilityCode;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFacilityCode() {
            return this.facilityCode;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowRestaurantDetailDeepLink) && C4448t.a(this.facilityCode, ((ShowRestaurantDetailDeepLink) other).facilityCode);
        }

        public int hashCode() {
            return this.facilityCode.hashCode();
        }

        public String toString() {
            return "ShowRestaurantDetailDeepLink(facilityCode=" + this.facilityCode + ")";
        }
    }

    /* JADX INFO: renamed from: X8.e$j */
    /* JADX INFO: compiled from: DeepLinkEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LX8/e$j;", "LX8/e;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class j extends AbstractC2020e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f13246a = new j();

        private j() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: X8.e$k */
    /* JADX INFO: compiled from: DeepLinkEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LX8/e$k;", "LX8/e;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class k extends AbstractC2020e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f13247a = new k();

        private k() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: X8.e$l, reason: from toString */
    /* JADX INFO: compiled from: DeepLinkEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LX8/e$l;", "LX8/e;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/content/Intent;", "()Landroid/content/Intent;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowTpsShoppingDeepLink extends AbstractC2020e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Intent intent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowTpsShoppingDeepLink(Intent intent) {
            super(null);
            C4448t.f(intent, "intent");
            this.intent = intent;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Intent getIntent() {
            return this.intent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowTpsShoppingDeepLink) && C4448t.a(this.intent, ((ShowTpsShoppingDeepLink) other).intent);
        }

        public int hashCode() {
            return this.intent.hashCode();
        }

        public String toString() {
            return "ShowTpsShoppingDeepLink(intent=" + this.intent + ")";
        }
    }

    public /* synthetic */ AbstractC2020e(C4440k c4440k) {
        this();
    }

    private AbstractC2020e() {
    }
}
