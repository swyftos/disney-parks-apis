package p335z8;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;

/* JADX INFO: compiled from: MessageDetailScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lz8/E;", "Lv8/a;", "<init>", "()V", "e", "b", "d", "c", "a", "Lz8/E$a;", "Lz8/E$b;", "Lz8/E$c;", "Lz8/E$d;", "Lz8/E$e;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class E implements a {

    /* JADX INFO: renamed from: z8.E$a, reason: from toString */
    /* JADX INFO: compiled from: MessageDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/E$a;", "Lz8/E;", "LM7/a;", "facility", "<init>", "(LM7/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LM7/a;", "()LM7/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MessageDetailFacilityGot extends E {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final M7.a facility;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessageDetailFacilityGot(M7.a facility) {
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
            return (other instanceof MessageDetailFacilityGot) && C4448t.a(this.facility, ((MessageDetailFacilityGot) other).facility);
        }

        public int hashCode() {
            return this.facility.hashCode();
        }

        public String toString() {
            return "MessageDetailFacilityGot(facility=" + this.facility + ")";
        }
    }

    /* JADX INFO: renamed from: z8.E$b, reason: from toString */
    /* JADX INFO: compiled from: MessageDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lz8/E$b;", "Lz8/E;", "", "menuUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MessageDetailRestaurantMenuUrlGot extends E {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String menuUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessageDetailRestaurantMenuUrlGot(String menuUrl) {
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
            return (other instanceof MessageDetailRestaurantMenuUrlGot) && C4448t.a(this.menuUrl, ((MessageDetailRestaurantMenuUrlGot) other).menuUrl);
        }

        public int hashCode() {
            return this.menuUrl.hashCode();
        }

        public String toString() {
            return "MessageDetailRestaurantMenuUrlGot(menuUrl=" + this.menuUrl + ")";
        }
    }

    /* JADX INFO: renamed from: z8.E$c, reason: from toString */
    /* JADX INFO: compiled from: MessageDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lz8/E$c;", "Lz8/E;", "", "tpsBaseUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MessageDetailTpsBaseUrlGot extends E {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String tpsBaseUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessageDetailTpsBaseUrlGot(String tpsBaseUrl) {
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
            return (other instanceof MessageDetailTpsBaseUrlGot) && C4448t.a(this.tpsBaseUrl, ((MessageDetailTpsBaseUrlGot) other).tpsBaseUrl);
        }

        public int hashCode() {
            return this.tpsBaseUrl.hashCode();
        }

        public String toString() {
            return "MessageDetailTpsBaseUrlGot(tpsBaseUrl=" + this.tpsBaseUrl + ")";
        }
    }

    /* JADX INFO: renamed from: z8.E$d, reason: from toString */
    /* JADX INFO: compiled from: MessageDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lz8/E$d;", "Lz8/E;", "", "tpsToken", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MessageDetailTpsTokenGot extends E {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String tpsToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessageDetailTpsTokenGot(String tpsToken) {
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
            return (other instanceof MessageDetailTpsTokenGot) && C4448t.a(this.tpsToken, ((MessageDetailTpsTokenGot) other).tpsToken);
        }

        public int hashCode() {
            return this.tpsToken.hashCode();
        }

        public String toString() {
            return "MessageDetailTpsTokenGot(tpsToken=" + this.tpsToken + ")";
        }
    }

    /* JADX INFO: renamed from: z8.E$e, reason: from toString */
    /* JADX INFO: compiled from: MessageDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/E$e;", "Lz8/E;", "Ljp/tokyodisneyresort/portalapp/ui/news/a$c;", "news", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/news/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/ui/news/a$c;", "()Ljp/tokyodisneyresort/portalapp/ui/news/a$c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MessageGot extends E {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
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
            return (other instanceof MessageGot) && C4448t.a(this.news, ((MessageGot) other).news);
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

    public /* synthetic */ E(C4440k c4440k) {
        this();
    }

    private E() {
    }
}
