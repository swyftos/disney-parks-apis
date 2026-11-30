package t00;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lt00/u;", "Lru/b;", "", "getViewType", "()I", "", "title", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "positionAccessibility", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "setPositionAccessibility", "(Ljava/lang/Integer;)V", "totalItemsAccessibility", "e", "setTotalItemsAccessibility", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReceiptModifierComboMealRecyclerModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReceiptModifierComboMealRecyclerModel.kt\ncom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
public final class u extends ru.b {
    private Integer positionAccessibility;
    private final String title;
    private Integer totalItemsAccessibility;

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getPositionAccessibility() {
        return this.positionAccessibility;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getTotalItemsAccessibility() {
        return this.totalItemsAccessibility;
    }

    public int getViewType() {
        return 2013;
    }
}
