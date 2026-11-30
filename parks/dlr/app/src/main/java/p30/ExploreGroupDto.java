package p30;

import com.disney.wdpro.facility.flex.DynamicAnalyticsDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.park.checklist.dao.ItemRefDto;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: p30.h, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lp30/h;", "", "", "id", "Lcom/disney/wdpro/facility/flex/TextDTO;", "name", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "analytics", "", "Lcom/disney/wdpro/park/checklist/dao/ItemRefDto;", a.COMPLETED_ITEMS_KEY, "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "Lcom/disney/wdpro/facility/flex/TextDTO;", "d", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "a", "()Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "Ljava/util/List;", "b", "()Ljava/util/List;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExploreGroupDto {
    public static final int $stable = 8;

    @Nullable
    private final DynamicAnalyticsDTO analytics;

    @NotNull
    private final List<ItemRefDto> groupItems;

    @Nullable
    private final String id;

    @Nullable
    private final TextDTO name;

    public ExploreGroupDto() {
        this(null, null, null, null, 15, null);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<ItemRefDto> b() {
        return this.groupItems;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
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
        if (!(other instanceof ExploreGroupDto)) {
            return false;
        }
        ExploreGroupDto exploreGroupDto = (ExploreGroupDto) other;
        return Intrinsics.areEqual(this.id, exploreGroupDto.id) && Intrinsics.areEqual(this.name, exploreGroupDto.name) && Intrinsics.areEqual(this.analytics, exploreGroupDto.analytics) && Intrinsics.areEqual(this.groupItems, exploreGroupDto.groupItems);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextDTO textDTO = this.name;
        int iHashCode2 = (iHashCode + (textDTO == null ? 0 : textDTO.hashCode())) * 31;
        DynamicAnalyticsDTO dynamicAnalyticsDTO = this.analytics;
        return ((iHashCode2 + (dynamicAnalyticsDTO != null ? dynamicAnalyticsDTO.hashCode() : 0)) * 31) + this.groupItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExploreGroupDto(id=" + this.id + ", name=" + this.name + ", analytics=" + this.analytics + ", groupItems=" + this.groupItems + ")";
    }

    public ExploreGroupDto(@Nullable String str, @Nullable TextDTO textDTO, @Nullable DynamicAnalyticsDTO dynamicAnalyticsDTO, @NotNull List<ItemRefDto> list) {
        Intrinsics.checkNotNullParameter(list, a.COMPLETED_ITEMS_KEY);
        this.id = str;
        this.name = textDTO;
        this.analytics = dynamicAnalyticsDTO;
        this.groupItems = list;
    }

    public /* synthetic */ ExploreGroupDto(String str, TextDTO textDTO, DynamicAnalyticsDTO dynamicAnalyticsDTO, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : textDTO, (i & 4) != 0 ? null : dynamicAnalyticsDTO, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }
}
