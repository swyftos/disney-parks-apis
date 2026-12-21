package p335z8;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;

/* JADX INFO: renamed from: z8.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BrazeRoutingAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lz8/d;", "Lv8/a;", "<init>", "()V", "a", "d", "c", "f", "e", "b", "Lz8/d$a;", "Lz8/d$b;", "Lz8/d$c;", "Lz8/d$d;", "Lz8/d$e;", "Lz8/d$f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC5797d implements a {

    /* JADX INFO: renamed from: z8.d$a, reason: from toString */
    /* JADX INFO: compiled from: BrazeRoutingAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/d$a;", "Lz8/d;", "Ljp/tokyodisneyresort/portalapp/ui/news/a;", "newsEntry", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/news/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/ui/news/a;", "()Ljp/tokyodisneyresort/portalapp/ui/news/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BrazeActionTypeRouting extends AbstractC5797d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final jp.tokyodisneyresort.portalapp.ui.news.a newsEntry;

        public BrazeActionTypeRouting(jp.tokyodisneyresort.portalapp.ui.news.a aVar) {
            super(null);
            this.newsEntry = aVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final jp.tokyodisneyresort.portalapp.ui.news.a getNewsEntry() {
            return this.newsEntry;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BrazeActionTypeRouting) && C4448t.a(this.newsEntry, ((BrazeActionTypeRouting) other).newsEntry);
        }

        public int hashCode() {
            jp.tokyodisneyresort.portalapp.ui.news.a aVar = this.newsEntry;
            if (aVar == null) {
                return 0;
            }
            return aVar.hashCode();
        }

        public String toString() {
            return "BrazeActionTypeRouting(newsEntry=" + this.newsEntry + ")";
        }
    }

    /* JADX INFO: renamed from: z8.d$b, reason: from toString */
    /* JADX INFO: compiled from: BrazeRoutingAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/d$b;", "Lz8/d;", "LM7/a;", "facility", "<init>", "(LM7/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LM7/a;", "()LM7/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BrazeFacilityGot extends AbstractC5797d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final M7.a facility;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BrazeFacilityGot(M7.a facility) {
            super(null);
            C4448t.f(facility, "facility");
            this.facility = facility;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final M7.a getFacility() {
            return this.facility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BrazeFacilityGot) && C4448t.a(this.facility, ((BrazeFacilityGot) other).facility);
        }

        public int hashCode() {
            return this.facility.hashCode();
        }

        public String toString() {
            return "BrazeFacilityGot(facility=" + this.facility + ")";
        }
    }

    /* JADX INFO: renamed from: z8.d$c, reason: from toString */
    /* JADX INFO: compiled from: BrazeRoutingAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lz8/d$c;", "Lz8/d;", "", "menuUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BrazeRestaurantMenuUrlGot extends AbstractC5797d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String menuUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BrazeRestaurantMenuUrlGot(String menuUrl) {
            super(null);
            C4448t.f(menuUrl, "menuUrl");
            this.menuUrl = menuUrl;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMenuUrl() {
            return this.menuUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BrazeRestaurantMenuUrlGot) && C4448t.a(this.menuUrl, ((BrazeRestaurantMenuUrlGot) other).menuUrl);
        }

        public int hashCode() {
            return this.menuUrl.hashCode();
        }

        public String toString() {
            return "BrazeRestaurantMenuUrlGot(menuUrl=" + this.menuUrl + ")";
        }
    }

    /* JADX INFO: renamed from: z8.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BrazeRoutingAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/d$d;", "Lz8/d;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0599d extends AbstractC5797d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0599d f61638a = new C0599d();

        private C0599d() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.d$e, reason: from toString */
    /* JADX INFO: compiled from: BrazeRoutingAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lz8/d$e;", "Lz8/d;", "", "tpsBaseUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BrazeTpsBaseUrlGot extends AbstractC5797d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String tpsBaseUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BrazeTpsBaseUrlGot(String tpsBaseUrl) {
            super(null);
            C4448t.f(tpsBaseUrl, "tpsBaseUrl");
            this.tpsBaseUrl = tpsBaseUrl;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getTpsBaseUrl() {
            return this.tpsBaseUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BrazeTpsBaseUrlGot) && C4448t.a(this.tpsBaseUrl, ((BrazeTpsBaseUrlGot) other).tpsBaseUrl);
        }

        public int hashCode() {
            return this.tpsBaseUrl.hashCode();
        }

        public String toString() {
            return "BrazeTpsBaseUrlGot(tpsBaseUrl=" + this.tpsBaseUrl + ")";
        }
    }

    /* JADX INFO: renamed from: z8.d$f, reason: from toString */
    /* JADX INFO: compiled from: BrazeRoutingAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lz8/d$f;", "Lz8/d;", "", "tpsToken", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BrazeTpsTokenUrlGot extends AbstractC5797d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String tpsToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BrazeTpsTokenUrlGot(String tpsToken) {
            super(null);
            C4448t.f(tpsToken, "tpsToken");
            this.tpsToken = tpsToken;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getTpsToken() {
            return this.tpsToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BrazeTpsTokenUrlGot) && C4448t.a(this.tpsToken, ((BrazeTpsTokenUrlGot) other).tpsToken);
        }

        public int hashCode() {
            return this.tpsToken.hashCode();
        }

        public String toString() {
            return "BrazeTpsTokenUrlGot(tpsToken=" + this.tpsToken + ")";
        }
    }

    public /* synthetic */ AbstractC5797d(C4440k c4440k) {
        this();
    }

    private AbstractC5797d() {
    }
}
