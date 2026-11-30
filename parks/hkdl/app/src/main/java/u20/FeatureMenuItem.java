package u20;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.model.ActionItemWithStringIcon;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u20.b, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\tJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R'\u0010\u0004\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lu20/b;", "Lcom/disney/wdpro/commons/adapter/g;", "Lkotlin/Pair;", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "actionItems", "<init>", "(Lkotlin/Pair;)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Pair;", "a", "()Lkotlin/Pair;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FeatureMenuItem implements com.disney.wdpro.commons.adapter.g {
    private final Pair<ActionItemWithStringIcon, ActionItemWithStringIcon> actionItems;

    public FeatureMenuItem(Pair<ActionItemWithStringIcon, ActionItemWithStringIcon> pair) {
        Intrinsics.checkNotNullParameter(pair, "actionItems");
        this.actionItems = pair;
    }

    public final Pair<ActionItemWithStringIcon, ActionItemWithStringIcon> a() {
        return this.actionItems;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FeatureMenuItem) && Intrinsics.areEqual(this.actionItems, ((FeatureMenuItem) other).actionItems);
    }

    public int getViewType() {
        return 1001;
    }

    public int hashCode() {
        return this.actionItems.hashCode();
    }

    public String toString() {
        return "FeatureMenuItem(actionItems=" + this.actionItems + ")";
    }
}
