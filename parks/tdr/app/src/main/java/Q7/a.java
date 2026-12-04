package Q7;

import android.content.Intent;
import android.net.Uri;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: DeepLinkInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"LQ7/a;", "", "<init>", "()V", "d", "f", "a", "b", "l", "c", "e", "h", "i", "j", "k", "g", "LQ7/a$a;", "LQ7/a$b;", "LQ7/a$c;", "LQ7/a$d;", "LQ7/a$e;", "LQ7/a$f;", "LQ7/a$g;", "LQ7/a$h;", "LQ7/a$i;", "LQ7/a$j;", "LQ7/a$k;", "LQ7/a$l;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: Q7.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: DeepLinkInfo.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LQ7/a$a;", "LQ7/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "attraction", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AttractionDetailDeepLinkInfo extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final AttractionV2 attraction;

        public AttractionDetailDeepLinkInfo(AttractionV2 attractionV2) {
            super(null);
            this.attraction = attractionV2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AttractionV2 getAttraction() {
            return this.attraction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttractionDetailDeepLinkInfo) && t.a(this.attraction, ((AttractionDetailDeepLinkInfo) other).attraction);
        }

        public int hashCode() {
            AttractionV2 attractionV2 = this.attraction;
            if (attractionV2 == null) {
                return 0;
            }
            return attractionV2.hashCode();
        }

        public String toString() {
            return "AttractionDetailDeepLinkInfo(attraction=" + this.attraction + ")";
        }
    }

    /* JADX INFO: renamed from: Q7.a$b, reason: from toString */
    /* JADX INFO: compiled from: DeepLinkInfo.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LQ7/a$b;", "LQ7/a;", "LP7/a;", "facility", "<init>", "(LP7/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LP7/a;", "()LP7/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class InAppFacilityDetailDeepLinkInfo extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final P7.a facility;

        public InAppFacilityDetailDeepLinkInfo(P7.a aVar) {
            super(null);
            this.facility = aVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final P7.a getFacility() {
            return this.facility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InAppFacilityDetailDeepLinkInfo) && t.a(this.facility, ((InAppFacilityDetailDeepLinkInfo) other).facility);
        }

        public int hashCode() {
            P7.a aVar = this.facility;
            if (aVar == null) {
                return 0;
            }
            return aVar.hashCode();
        }

        public String toString() {
            return "InAppFacilityDetailDeepLinkInfo(facility=" + this.facility + ")";
        }
    }

    /* JADX INFO: compiled from: DeepLinkInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LQ7/a$c;", "LQ7/a;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends a {
        public static final c a = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: Q7.a$d, reason: from toString */
    /* JADX INFO: compiled from: DeepLinkInfo.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LQ7/a$d;", "LQ7/a;", "", "mobileOrderId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MobileOrderDeepLinkInfo extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String mobileOrderId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MobileOrderDeepLinkInfo(String str) {
            super(null);
            t.f(str, "mobileOrderId");
            this.mobileOrderId = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMobileOrderId() {
            return this.mobileOrderId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MobileOrderDeepLinkInfo) && t.a(this.mobileOrderId, ((MobileOrderDeepLinkInfo) other).mobileOrderId);
        }

        public int hashCode() {
            return this.mobileOrderId.hashCode();
        }

        public String toString() {
            return "MobileOrderDeepLinkInfo(mobileOrderId=" + this.mobileOrderId + ")";
        }
    }

    /* JADX INFO: renamed from: Q7.a$e, reason: from toString */
    /* JADX INFO: compiled from: DeepLinkInfo.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"LQ7/a$e;", "LQ7/a;", "", "ticket", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTicket", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ReceivedTicketDeepLinkInfo extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String ticket;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceivedTicketDeepLinkInfo(String str) {
            super(null);
            t.f(str, "ticket");
            this.ticket = str;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReceivedTicketDeepLinkInfo) && t.a(this.ticket, ((ReceivedTicketDeepLinkInfo) other).ticket);
        }

        public int hashCode() {
            return this.ticket.hashCode();
        }

        public String toString() {
            return "ReceivedTicketDeepLinkInfo(ticket=" + this.ticket + ")";
        }
    }

    /* JADX INFO: renamed from: Q7.a$f, reason: from toString */
    /* JADX INFO: compiled from: DeepLinkInfo.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LQ7/a$f;", "LQ7/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurant", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "()Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RestaurantDetailDeepLinkInfo extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Restaurant restaurant;

        public RestaurantDetailDeepLinkInfo(Restaurant restaurant) {
            super(null);
            this.restaurant = restaurant;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Restaurant getRestaurant() {
            return this.restaurant;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RestaurantDetailDeepLinkInfo) && t.a(this.restaurant, ((RestaurantDetailDeepLinkInfo) other).restaurant);
        }

        public int hashCode() {
            Restaurant restaurant = this.restaurant;
            if (restaurant == null) {
                return 0;
            }
            return restaurant.hashCode();
        }

        public String toString() {
            return "RestaurantDetailDeepLinkInfo(restaurant=" + this.restaurant + ")";
        }
    }

    /* JADX INFO: renamed from: Q7.a$g, reason: from toString */
    /* JADX INFO: compiled from: DeepLinkInfo.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LQ7/a$g;", "LQ7/a;", "Landroid/net/Uri;", "uri", "<init>", "(Landroid/net/Uri;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "()Landroid/net/Uri;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowBrazeDeepLinkUriInfo extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Uri uri;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowBrazeDeepLinkUriInfo(Uri uri) {
            super(null);
            t.f(uri, "uri");
            this.uri = uri;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowBrazeDeepLinkUriInfo) && t.a(this.uri, ((ShowBrazeDeepLinkUriInfo) other).uri);
        }

        public int hashCode() {
            return this.uri.hashCode();
        }

        public String toString() {
            return "ShowBrazeDeepLinkUriInfo(uri=" + this.uri + ")";
        }
    }

    /* JADX INFO: compiled from: DeepLinkInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LQ7/a$h;", "LQ7/a;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h extends a {
        public static final h a = new h();

        private h() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DeepLinkInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LQ7/a$i;", "LQ7/a;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i extends a {
        public static final i a = new i();

        private i() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DeepLinkInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LQ7/a$j;", "LQ7/a;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class j extends a {
        public static final j a = new j();

        private j() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DeepLinkInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LQ7/a$k;", "LQ7/a;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class k extends a {
        public static final k a = new k();

        private k() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: Q7.a$l, reason: from toString */
    /* JADX INFO: compiled from: DeepLinkInfo.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LQ7/a$l;", "LQ7/a;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/content/Intent;", "()Landroid/content/Intent;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TpsShoppingDeepLinkInfo extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Intent intent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TpsShoppingDeepLinkInfo(Intent intent) {
            super(null);
            t.f(intent, "intent");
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
            return (other instanceof TpsShoppingDeepLinkInfo) && t.a(this.intent, ((TpsShoppingDeepLinkInfo) other).intent);
        }

        public int hashCode() {
            return this.intent.hashCode();
        }

        public String toString() {
            return "TpsShoppingDeepLinkInfo(intent=" + this.intent + ")";
        }
    }

    public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
        this();
    }

    private a() {
    }
}
