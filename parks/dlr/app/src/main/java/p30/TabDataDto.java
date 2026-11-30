package p30;

import com.disney.wdpro.facility.flex.ColorsDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: p30.q, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lp30/q;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "analyticsListValue", "Ljava/lang/String;", "getAnalyticsListValue", "Lcom/disney/wdpro/facility/flex/ColorsDTO;", "tabActive", "Lcom/disney/wdpro/facility/flex/ColorsDTO;", "a", "()Lcom/disney/wdpro/facility/flex/ColorsDTO;", "tabInactive", "b", "", "Lp30/r;", "tabs", "Ljava/util/List;", "c", "()Ljava/util/List;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TabDataDto {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final ColorsDTO tabActive;

    @Nullable
    private final ColorsDTO tabInactive;

    @NotNull
    private final List<TabDto> tabs;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ColorsDTO getTabActive() {
        return this.tabActive;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ColorsDTO getTabInactive() {
        return this.tabInactive;
    }

    @NotNull
    public final List<TabDto> c() {
        return this.tabs;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabDataDto)) {
            return false;
        }
        TabDataDto tabDataDto = (TabDataDto) other;
        return Intrinsics.areEqual(this.analyticsListValue, tabDataDto.analyticsListValue) && Intrinsics.areEqual(this.tabActive, tabDataDto.tabActive) && Intrinsics.areEqual(this.tabInactive, tabDataDto.tabInactive) && Intrinsics.areEqual(this.tabs, tabDataDto.tabs);
    }

    public int hashCode() {
        String str = this.analyticsListValue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ColorsDTO colorsDTO = this.tabActive;
        int iHashCode2 = (iHashCode + (colorsDTO == null ? 0 : colorsDTO.hashCode())) * 31;
        ColorsDTO colorsDTO2 = this.tabInactive;
        return ((iHashCode2 + (colorsDTO2 != null ? colorsDTO2.hashCode() : 0)) * 31) + this.tabs.hashCode();
    }

    @NotNull
    public String toString() {
        return "TabDataDto(analyticsListValue=" + this.analyticsListValue + ", tabActive=" + this.tabActive + ", tabInactive=" + this.tabInactive + ", tabs=" + this.tabs + ")";
    }
}
