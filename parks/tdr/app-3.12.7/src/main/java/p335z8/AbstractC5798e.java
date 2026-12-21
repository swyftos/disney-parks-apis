package p335z8;

import D7.RecommendGoodsResponse;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;

/* JADX INFO: renamed from: z8.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BuyTabScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lz8/e;", "Lv8/a;", "<init>", "()V", "b", "a", "c", "d", "Lz8/e$a;", "Lz8/e$b;", "Lz8/e$c;", "Lz8/e$d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC5798e implements a {

    /* JADX INFO: renamed from: z8.e$a, reason: from toString */
    /* JADX INFO: compiled from: BuyTabScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"Lz8/e$a;", "Lz8/e;", "", "displayCount", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DisplayCountUpdated extends AbstractC5798e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int displayCount;

        public DisplayCountUpdated(int i10) {
            super(null);
            this.displayCount = i10;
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

    /* JADX INFO: renamed from: z8.e$b, reason: from toString */
    /* JADX INFO: compiled from: BuyTabScreenAction.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\r¨\u0006\u0018"}, d2 = {"Lz8/e$b;", "Lz8/e;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "allShops", "", "displayCount", "<init>", "(Ljava/util/List;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "I", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Initialized extends AbstractC5798e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<Shop> allShops;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final int displayCount;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Initialized(List<? extends Shop> allShops, int i10) {
            super(null);
            C4448t.f(allShops, "allShops");
            this.allShops = allShops;
            this.displayCount = i10;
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
            return C4448t.a(this.allShops, initialized.allShops) && this.displayCount == initialized.displayCount;
        }

        public int hashCode() {
            return (this.allShops.hashCode() * 31) + Integer.hashCode(this.displayCount);
        }

        public String toString() {
            return "Initialized(allShops=" + this.allShops + ", displayCount=" + this.displayCount + ")";
        }
    }

    /* JADX INFO: renamed from: z8.e$c, reason: from toString */
    /* JADX INFO: compiled from: BuyTabScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/e$c;", "Lz8/e;", "LD7/I;", "recommendGoodsResponse", "<init>", "(LD7/I;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LD7/I;", "()LD7/I;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RecommendGoodsRequested extends AbstractC5798e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final RecommendGoodsResponse recommendGoodsResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecommendGoodsRequested(RecommendGoodsResponse recommendGoodsResponse) {
            super(null);
            C4448t.f(recommendGoodsResponse, "recommendGoodsResponse");
            this.recommendGoodsResponse = recommendGoodsResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final RecommendGoodsResponse getRecommendGoodsResponse() {
            return this.recommendGoodsResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RecommendGoodsRequested) && C4448t.a(this.recommendGoodsResponse, ((RecommendGoodsRequested) other).recommendGoodsResponse);
        }

        public int hashCode() {
            return this.recommendGoodsResponse.hashCode();
        }

        public String toString() {
            return "RecommendGoodsRequested(recommendGoodsResponse=" + this.recommendGoodsResponse + ")";
        }
    }

    /* JADX INFO: renamed from: z8.e$d, reason: from toString */
    /* JADX INFO: compiled from: BuyTabScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lz8/e$d;", "Lz8/e;", "", "tpsToken", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TpsRequested extends AbstractC5798e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String tpsToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TpsRequested(String tpsToken) {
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
            return (other instanceof TpsRequested) && C4448t.a(this.tpsToken, ((TpsRequested) other).tpsToken);
        }

        public int hashCode() {
            return this.tpsToken.hashCode();
        }

        public String toString() {
            return "TpsRequested(tpsToken=" + this.tpsToken + ")";
        }
    }

    public /* synthetic */ AbstractC5798e(C4440k c4440k) {
        this();
    }

    private AbstractC5798e() {
    }
}
