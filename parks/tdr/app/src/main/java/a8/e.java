package A8;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: MessageDetailScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"LA8/E;", "Lw8/a;", "<init>", "()V", "e", "b", "d", "c", "a", "LA8/E$a;", "LA8/E$b;", "LA8/E$c;", "LA8/E$d;", "LA8/E$e;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class E implements p066w8.a {

    /* JADX INFO: renamed from: A8.E$a, reason: from toString */
    /* JADX INFO: compiled from: MessageDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/E$a;", "LA8/E;", "LP7/a;", "facility", "<init>", "(LP7/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LP7/a;", "()LP7/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class MessageDetailFacilityGot extends E {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final P7.a facility;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessageDetailFacilityGot(P7.a facility) {
            super(null);
            C1346t.f(facility, "facility");
            this.facility = facility;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final P7.a getFacility() {
            return this.facility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MessageDetailFacilityGot) && C1346t.a(this.facility, ((MessageDetailFacilityGot) other).facility);
        }

        public int hashCode() {
            return this.facility.hashCode();
        }

        public String toString() {
            return "MessageDetailFacilityGot(facility=" + this.facility + ")";
        }
    }

    /* JADX INFO: renamed from: A8.E$b, reason: from toString */
    /* JADX INFO: compiled from: MessageDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/E$b;", "LA8/E;", "", "menuUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class MessageDetailRestaurantMenuUrlGot extends E {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String menuUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessageDetailRestaurantMenuUrlGot(String menuUrl) {
            super(null);
            C1346t.f(menuUrl, "menuUrl");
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
            return (other instanceof MessageDetailRestaurantMenuUrlGot) && C1346t.a(this.menuUrl, ((MessageDetailRestaurantMenuUrlGot) other).menuUrl);
        }

        public int hashCode() {
            return this.menuUrl.hashCode();
        }

        public String toString() {
            return "MessageDetailRestaurantMenuUrlGot(menuUrl=" + this.menuUrl + ")";
        }
    }

    /* JADX INFO: renamed from: A8.E$c, reason: from toString */
    /* JADX INFO: compiled from: MessageDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/E$c;", "LA8/E;", "", "tpsBaseUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class MessageDetailTpsBaseUrlGot extends E {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String tpsBaseUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessageDetailTpsBaseUrlGot(String tpsBaseUrl) {
            super(null);
            C1346t.f(tpsBaseUrl, "tpsBaseUrl");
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
            return (other instanceof MessageDetailTpsBaseUrlGot) && C1346t.a(this.tpsBaseUrl, ((MessageDetailTpsBaseUrlGot) other).tpsBaseUrl);
        }

        public int hashCode() {
            return this.tpsBaseUrl.hashCode();
        }

        public String toString() {
            return "MessageDetailTpsBaseUrlGot(tpsBaseUrl=" + this.tpsBaseUrl + ")";
        }
    }

    /* JADX INFO: renamed from: A8.E$d, reason: from toString */
    /* JADX INFO: compiled from: MessageDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/E$d;", "LA8/E;", "", "tpsToken", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class MessageDetailTpsTokenGot extends E {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String tpsToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessageDetailTpsTokenGot(String tpsToken) {
            super(null);
            C1346t.f(tpsToken, "tpsToken");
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
            return (other instanceof MessageDetailTpsTokenGot) && C1346t.a(this.tpsToken, ((MessageDetailTpsTokenGot) other).tpsToken);
        }

        public int hashCode() {
            return this.tpsToken.hashCode();
        }

        public String toString() {
            return "MessageDetailTpsTokenGot(tpsToken=" + this.tpsToken + ")";
        }
    }

    /* JADX INFO: renamed from: A8.E$e, reason: from toString */
    /* JADX INFO: compiled from: MessageDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/E$e;", "LA8/E;", "Ljp/tokyodisneyresort/portalapp/ui/news/a$c;", "news", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/news/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/ui/news/a$c;", "()Ljp/tokyodisneyresort/portalapp/ui/news/a$c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class MessageGot extends E {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry news;

        public MessageGot(jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry brazeNewsEntry) {
            super(null);
            this.news = brazeNewsEntry;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry getNews() {
            return this.news;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MessageGot) && C1346t.a(this.news, ((MessageGot) other).news);
        }

        public int hashCode() {
            jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry brazeNewsEntry = this.news;
            if (brazeNewsEntry == null) {
                return 0;
            }
            return brazeNewsEntry.hashCode();
        }

        public String toString() {
            return "MessageGot(news=" + this.news + ")";
        }
    }

    public /* synthetic */ E(C1338k c1338k) {
        this();
    }

    private E() {
    }
}
