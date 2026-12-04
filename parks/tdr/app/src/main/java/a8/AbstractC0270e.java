package A8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: A8.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BuyTabScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"LA8/e;", "Lw8/a;", "<init>", "()V", "b", "a", "c", "d", "LA8/e$a;", "LA8/e$b;", "LA8/e$c;", "LA8/e$d;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0270e implements p066w8.a {

    /* JADX INFO: renamed from: A8.e$a, reason: from toString */
    /* JADX INFO: compiled from: BuyTabScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"LA8/e$a;", "LA8/e;", "", "displayCount", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class DisplayCountUpdated extends AbstractC0270e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int displayCount;

        public DisplayCountUpdated(int i) {
            super(null);
            this.displayCount = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getDisplayCount() {
            return this.displayCount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayCountUpdated) && this.displayCount == ((DisplayCountUpdated) other).displayCount;
        }

        public int hashCode() {
            return Integer.hashCode(this.displayCount);
        }

        public String toString() {
            return "DisplayCountUpdated(displayCount=" + this.displayCount + ")";
        }
    }

    /* JADX INFO: renamed from: A8.e$b, reason: from toString */
    /* JADX INFO: compiled from: BuyTabScreenAction.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\r¨\u0006\u0018"}, d2 = {"LA8/e$b;", "LA8/e;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "allShops", "", "displayCount", "<init>", "(Ljava/util/List;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class Initialized extends AbstractC0270e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<Shop> allShops;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final int displayCount;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialized(List<? extends Shop> allShops, int i) {
            super(null);
            C1346t.f(allShops, "allShops");
            this.allShops = allShops;
            this.displayCount = i;
        }

        public final List<Shop> a() {
            return this.allShops;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getDisplayCount() {
            return this.displayCount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Initialized)) {
                return false;
            }
            Initialized initialized = (Initialized) other;
            return C1346t.a(this.allShops, initialized.allShops) && this.displayCount == initialized.displayCount;
        }

        public int hashCode() {
            return (this.allShops.hashCode() * 31) + Integer.hashCode(this.displayCount);
        }

        public String toString() {
            return "Initialized(allShops=" + this.allShops + ", displayCount=" + this.displayCount + ")";
        }
    }

    /* JADX INFO: renamed from: A8.e$c, reason: from toString */
    /* JADX INFO: compiled from: BuyTabScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/e$c;", "LA8/e;", "LG7/I;", "recommendGoodsResponse", "<init>", "(LG7/I;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LG7/I;", "()LG7/I;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class RecommendGoodsRequested extends AbstractC0270e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final G7.I recommendGoodsResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecommendGoodsRequested(G7.I recommendGoodsResponse) {
            super(null);
            C1346t.f(recommendGoodsResponse, "recommendGoodsResponse");
            this.recommendGoodsResponse = recommendGoodsResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final G7.I getRecommendGoodsResponse() {
            return this.recommendGoodsResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RecommendGoodsRequested) && C1346t.a(this.recommendGoodsResponse, ((RecommendGoodsRequested) other).recommendGoodsResponse);
        }

        public int hashCode() {
            return this.recommendGoodsResponse.hashCode();
        }

        public String toString() {
            return "RecommendGoodsRequested(recommendGoodsResponse=" + this.recommendGoodsResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.e$d, reason: from toString */
    /* JADX INFO: compiled from: BuyTabScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/e$d;", "LA8/e;", "", "tpsToken", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TpsRequested extends AbstractC0270e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String tpsToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TpsRequested(String tpsToken) {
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
            return (other instanceof TpsRequested) && C1346t.a(this.tpsToken, ((TpsRequested) other).tpsToken);
        }

        public int hashCode() {
            return this.tpsToken.hashCode();
        }

        public String toString() {
            return "TpsRequested(tpsToken=" + this.tpsToken + ")";
        }
    }

    public /* synthetic */ AbstractC0270e(C1338k c1338k) {
        this();
    }

    private AbstractC0270e() {
    }
}
