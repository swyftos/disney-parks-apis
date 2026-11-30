package q30;

import com.disney.wdpro.facility.flex.DynamicAnalytics;
import com.disney.wdpro.facility.flex.TextDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: q30.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lq30/c;", "", "", "id", "Lcom/disney/wdpro/facility/flex/TextDTO;", "name", "Lcom/disney/wdpro/facility/flex/DynamicAnalytics;", "analytics", "", "Lq30/d;", "items", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/DynamicAnalytics;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Lcom/disney/wdpro/facility/flex/TextDTO;", "d", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "Lcom/disney/wdpro/facility/flex/DynamicAnalytics;", "a", "()Lcom/disney/wdpro/facility/flex/DynamicAnalytics;", "Ljava/util/List;", "c", "()Ljava/util/List;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Group {
    public static final int $stable = 8;

    @Nullable
    private final DynamicAnalytics analytics;

    @Nullable
    private final String id;

    @NotNull
    private final List<Item> items;

    @Nullable
    private final TextDTO name;

    public Group(@Nullable String str, @Nullable TextDTO textDTO, @Nullable DynamicAnalytics dynamicAnalytics, @NotNull List<Item> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        this.id = str;
        this.name = textDTO;
        this.analytics = dynamicAnalytics;
        this.items = list;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final DynamicAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<Item> c() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextDTO getName() {
        return this.name;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Group)) {
            return false;
        }
        Group group = (Group) other;
        return Intrinsics.areEqual(this.id, group.id) && Intrinsics.areEqual(this.name, group.name) && Intrinsics.areEqual(this.analytics, group.analytics) && Intrinsics.areEqual(this.items, group.items);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextDTO textDTO = this.name;
        int iHashCode2 = (iHashCode + (textDTO == null ? 0 : textDTO.hashCode())) * 31;
        DynamicAnalytics dynamicAnalytics = this.analytics;
        return ((iHashCode2 + (dynamicAnalytics != null ? dynamicAnalytics.hashCode() : 0)) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "Group(id=" + this.id + ", name=" + this.name + ", analytics=" + this.analytics + ", items=" + this.items + ")";
    }
}
