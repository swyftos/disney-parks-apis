package jo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: jo.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljo/a;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "finderDetailViewModel", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/q;)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facilityui/fragments/detail/q;", "a", "()Lcom/disney/wdpro/facilityui/fragments/detail/q;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AccessibilityInfoItem implements com.disney.wdpro.commons.adapter.g {

    @NotNull
    private final com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel;

    public AccessibilityInfoItem(@NotNull com.disney.wdpro.facilityui.fragments.detail.q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "finderDetailViewModel");
        this.finderDetailViewModel = qVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final com.disney.wdpro.facilityui.fragments.detail.q getFinderDetailViewModel() {
        return this.finderDetailViewModel;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AccessibilityInfoItem) && Intrinsics.areEqual(this.finderDetailViewModel, ((AccessibilityInfoItem) other).finderDetailViewModel);
    }

    public int getViewType() {
        return 25009;
    }

    public int hashCode() {
        return this.finderDetailViewModel.hashCode();
    }

    @NotNull
    public String toString() {
        return "AccessibilityInfoItem(finderDetailViewModel=" + this.finderDetailViewModel + ")";
    }
}
