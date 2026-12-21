package L7;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: L7.o0, reason: from toString */
/* JADX INFO: compiled from: RecommendGoodsInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001c\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u0014\u0010\f\"\u0004\b\"\u0010\u0018¨\u0006#"}, d2 = {"LL7/o0;", "", "", "name", "imageUrl", "articleUrl", "", "weight", "analyticsName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "setName", "(Ljava/lang/String;)V", "b", "c", "setImageUrl", "setArticleUrl", "J", "e", "()J", "setWeight", "(J)V", "setAnalyticsName", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecommendGoodsInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("name")
    private String name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("articleUrl")
    private String articleUrl;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("weight")
    private long weight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("analyticsName")
    private String analyticsName;

    public RecommendGoodsInfo() {
        this(null, null, null, 0L, null, 31, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAnalyticsName() {
        return this.analyticsName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getArticleUrl() {
        return this.articleUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendGoodsInfo)) {
            return false;
        }
        RecommendGoodsInfo recommendGoodsInfo = (RecommendGoodsInfo) other;
        return C4448t.a(this.name, recommendGoodsInfo.name) && C4448t.a(this.imageUrl, recommendGoodsInfo.imageUrl) && C4448t.a(this.articleUrl, recommendGoodsInfo.articleUrl) && this.weight == recommendGoodsInfo.weight && C4448t.a(this.analyticsName, recommendGoodsInfo.analyticsName);
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.imageUrl;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.articleUrl.hashCode()) * 31) + Long.hashCode(this.weight)) * 31) + this.analyticsName.hashCode();
    }

    public String toString() {
        return "RecommendGoodsInfo(name=" + this.name + ", imageUrl=" + this.imageUrl + ", articleUrl=" + this.articleUrl + ", weight=" + this.weight + ", analyticsName=" + this.analyticsName + ")";
    }

    public RecommendGoodsInfo(String name, String str, String articleUrl, long j10, String analyticsName) {
        C4448t.f(name, "name");
        C4448t.f(articleUrl, "articleUrl");
        C4448t.f(analyticsName, "analyticsName");
        this.name = name;
        this.imageUrl = str;
        this.articleUrl = articleUrl;
        this.weight = j10;
        this.analyticsName = analyticsName;
    }

    public /* synthetic */ RecommendGoodsInfo(String str, String str2, String str3, long j10, String str4, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? 0L : j10, (i10 & 16) != 0 ? "" : str4);
    }
}
