package k40;

import com.disney.wdpro.service.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k40.c, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lk40/c;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lk40/b;", "clickType", "Lk40/b;", Constants.VALUE, "Ljava/lang/String;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderAnalyticsCardClickTypeInfo {
    private final b clickType;
    private final String value;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderAnalyticsCardClickTypeInfo)) {
            return false;
        }
        RecommenderAnalyticsCardClickTypeInfo recommenderAnalyticsCardClickTypeInfo = (RecommenderAnalyticsCardClickTypeInfo) other;
        return this.clickType == recommenderAnalyticsCardClickTypeInfo.clickType && Intrinsics.areEqual(this.value, recommenderAnalyticsCardClickTypeInfo.value);
    }

    public int hashCode() {
        return (this.clickType.hashCode() * 31) + this.value.hashCode();
    }

    public String toString() {
        return "RecommenderAnalyticsCardClickTypeInfo(clickType=" + this.clickType + ", value=" + this.value + ")";
    }
}
