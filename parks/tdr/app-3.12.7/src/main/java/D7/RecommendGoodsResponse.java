package D7;

import L7.RecommendGoodsAuthentication;
import L7.RecommendGoodsInfo;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: D7.I, reason: from toString */
/* JADX INFO: compiled from: RecommendGoodsResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"LD7/I;", "", "", "LL7/o0;", "goodsList", "LL7/n0;", "authentication", "<init>", "(Ljava/util/List;LL7/n0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "LL7/n0;", "()LL7/n0;", "setAuthentication", "(LL7/n0;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecommendGoodsResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("goodsList")
    private List<RecommendGoodsInfo> goodsList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("authentication")
    private RecommendGoodsAuthentication authentication;

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendGoodsResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final RecommendGoodsAuthentication getAuthentication() {
        return this.authentication;
    }

    public final List<RecommendGoodsInfo> b() {
        return this.goodsList;
    }

    public final void c(List<RecommendGoodsInfo> list) {
        C4448t.f(list, "<set-?>");
        this.goodsList = list;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendGoodsResponse)) {
            return false;
        }
        RecommendGoodsResponse recommendGoodsResponse = (RecommendGoodsResponse) other;
        return C4448t.a(this.goodsList, recommendGoodsResponse.goodsList) && C4448t.a(this.authentication, recommendGoodsResponse.authentication);
    }

    public int hashCode() {
        return (this.goodsList.hashCode() * 31) + this.authentication.hashCode();
    }

    public String toString() {
        return "RecommendGoodsResponse(goodsList=" + this.goodsList + ", authentication=" + this.authentication + ")";
    }

    public RecommendGoodsResponse(List<RecommendGoodsInfo> goodsList, RecommendGoodsAuthentication authentication) {
        C4448t.f(goodsList, "goodsList");
        C4448t.f(authentication, "authentication");
        this.goodsList = goodsList;
        this.authentication = authentication;
    }

    public /* synthetic */ RecommendGoodsResponse(List list, RecommendGoodsAuthentication recommendGoodsAuthentication, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? C4423q.k() : list, (i10 & 2) != 0 ? new RecommendGoodsAuthentication(null, null, 3, null) : recommendGoodsAuthentication);
    }
}
