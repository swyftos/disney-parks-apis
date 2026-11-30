package f40;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f40.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lf40/a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "products", "Ljava/util/List;", "getProducts", "()Ljava/util/List;", "premierBenefits", "getPremierBenefits", "multiPassBenefits", "getMultiPassBenefits", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPlanDataContent {
    private final List<String> multiPassBenefits;
    private final List<String> premierBenefits;
    private final List<Object> products;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPlanDataContent)) {
            return false;
        }
        RecommenderPlanDataContent recommenderPlanDataContent = (RecommenderPlanDataContent) other;
        return Intrinsics.areEqual(this.products, recommenderPlanDataContent.products) && Intrinsics.areEqual(this.premierBenefits, recommenderPlanDataContent.premierBenefits) && Intrinsics.areEqual(this.multiPassBenefits, recommenderPlanDataContent.multiPassBenefits);
    }

    public int hashCode() {
        return (((this.products.hashCode() * 31) + this.premierBenefits.hashCode()) * 31) + this.multiPassBenefits.hashCode();
    }

    public String toString() {
        return "RecommenderPlanDataContent(products=" + this.products + ", premierBenefits=" + this.premierBenefits + ", multiPassBenefits=" + this.multiPassBenefits + ")";
    }
}
