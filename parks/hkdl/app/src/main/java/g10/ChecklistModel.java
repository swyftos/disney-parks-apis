package g10;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import f10.UiDto;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g10.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Lg10/a;", "", "Lf10/o;", "ui", "", "Lg10/c;", "exploreItems", "completedItems", "<init>", "(Lf10/o;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lf10/o;", "c", "()Lf10/o;", "Ljava/util/List;", "b", "()Ljava/util/List;", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ChecklistModel {
    private final List<Group> completedItems;
    private final List<Group> exploreItems;
    private final UiDto ui;

    public ChecklistModel(UiDto uiDto, List<Group> list, List<Group> list2) {
        Intrinsics.checkNotNullParameter(list, "exploreItems");
        Intrinsics.checkNotNullParameter(list2, "completedItems");
        this.ui = uiDto;
        this.exploreItems = list;
        this.completedItems = list2;
    }

    public final List<Group> a() {
        return this.completedItems;
    }

    public final List<Group> b() {
        return this.exploreItems;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final UiDto getUi() {
        return this.ui;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChecklistModel)) {
            return false;
        }
        ChecklistModel checklistModel = (ChecklistModel) other;
        return Intrinsics.areEqual(this.ui, checklistModel.ui) && Intrinsics.areEqual(this.exploreItems, checklistModel.exploreItems) && Intrinsics.areEqual(this.completedItems, checklistModel.completedItems);
    }

    public int hashCode() {
        UiDto uiDto = this.ui;
        return ((((uiDto == null ? 0 : uiDto.hashCode()) * 31) + this.exploreItems.hashCode()) * 31) + this.completedItems.hashCode();
    }

    public String toString() {
        return "ChecklistModel(ui=" + this.ui + ", exploreItems=" + this.exploreItems + ", completedItems=" + this.completedItems + ")";
    }
}
