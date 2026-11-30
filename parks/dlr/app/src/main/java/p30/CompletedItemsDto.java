package p30;

import com.disney.wdpro.park.checklist.dao.ItemRefDto;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: p30.f, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lp30/f;", "", "", "Lcom/disney/wdpro/park/checklist/dao/ItemRefDto;", a.COMPLETED_ITEMS_KEY, "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CompletedItemsDto {
    public static final int $stable = 8;

    @NotNull
    private final List<ItemRefDto> groupItems;

    /* JADX WARN: Illegal instructions before constructor call */
    public CompletedItemsDto() {
        List list = null;
        this(list, 1, list);
    }

    @NotNull
    public final List<ItemRefDto> a() {
        return this.groupItems;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CompletedItemsDto) && Intrinsics.areEqual(this.groupItems, ((CompletedItemsDto) other).groupItems);
    }

    public int hashCode() {
        return this.groupItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "CompletedItemsDto(groupItems=" + this.groupItems + ")";
    }

    public CompletedItemsDto(@NotNull List<ItemRefDto> list) {
        Intrinsics.checkNotNullParameter(list, a.COMPLETED_ITEMS_KEY);
        this.groupItems = list;
    }

    public /* synthetic */ CompletedItemsDto(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list);
    }
}
