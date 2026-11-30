package jo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: jo.f, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljo/f;", "Lcom/disney/wdpro/commons/adapter/g;", "Lro/x;", "finderItem", "<init>", "(Lro/x;)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lro/x;", "a", "()Lro/x;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CharacterAppearancesItem implements com.disney.wdpro.commons.adapter.g {

    @NotNull
    private final ro.x finderItem;

    public CharacterAppearancesItem(@NotNull ro.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "finderItem");
        this.finderItem = xVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ro.x getFinderItem() {
        return this.finderItem;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CharacterAppearancesItem) && Intrinsics.areEqual(this.finderItem, ((CharacterAppearancesItem) other).finderItem);
    }

    public int getViewType() {
        return 25013;
    }

    public int hashCode() {
        return this.finderItem.hashCode();
    }

    @NotNull
    public String toString() {
        return "CharacterAppearancesItem(finderItem=" + this.finderItem + ")";
    }
}
