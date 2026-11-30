package e40;

import com.disney.wdpro.park.model.ActionItemWithStringIcon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: e40.g, reason: from toString */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\nJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Le40/g;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "actionItem", "", "isLastItem", "<init>", "(Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;Z)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "a", "()Lcom/disney/wdpro/park/model/ActionItemWithStringIcon;", "Z", "b", "()Z", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MoreMenuItem implements com.disney.wdpro.commons.adapter.g {
    public static final int $stable = 8;

    @NotNull
    private final ActionItemWithStringIcon actionItem;
    private final boolean isLastItem;

    public MoreMenuItem(@NotNull ActionItemWithStringIcon actionItemWithStringIcon, boolean z) {
        Intrinsics.checkNotNullParameter(actionItemWithStringIcon, "actionItem");
        this.actionItem = actionItemWithStringIcon;
        this.isLastItem = z;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ActionItemWithStringIcon getActionItem() {
        return this.actionItem;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsLastItem() {
        return this.isLastItem;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoreMenuItem)) {
            return false;
        }
        MoreMenuItem moreMenuItem = (MoreMenuItem) other;
        return Intrinsics.areEqual(this.actionItem, moreMenuItem.actionItem) && this.isLastItem == moreMenuItem.isLastItem;
    }

    public int getViewType() {
        return 1003;
    }

    public int hashCode() {
        return (this.actionItem.hashCode() * 31) + Boolean.hashCode(this.isLastItem);
    }

    @NotNull
    public String toString() {
        return "MoreMenuItem(actionItem=" + this.actionItem + ", isLastItem=" + this.isLastItem + ")";
    }
}
