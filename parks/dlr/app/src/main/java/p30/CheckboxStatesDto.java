package p30;

import com.disney.wdpro.park.checklist.dao.CheckboxIconDto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: p30.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, d2 = {"Lp30/b;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/park/checklist/dao/CheckboxIconDto;", "disabledSelected", "Lcom/disney/wdpro/park/checklist/dao/CheckboxIconDto;", "a", "()Lcom/disney/wdpro/park/checklist/dao/CheckboxIconDto;", "disabledUnselected", "b", "selected", "c", "unselected", "d", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckboxStatesDto {
    public static final int $stable = 8;

    @Nullable
    private final CheckboxIconDto disabledSelected;

    @Nullable
    private final CheckboxIconDto disabledUnselected;

    @Nullable
    private final CheckboxIconDto selected;

    @Nullable
    private final CheckboxIconDto unselected;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final CheckboxIconDto getDisabledSelected() {
        return this.disabledSelected;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final CheckboxIconDto getDisabledUnselected() {
        return this.disabledUnselected;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final CheckboxIconDto getSelected() {
        return this.selected;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final CheckboxIconDto getUnselected() {
        return this.unselected;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckboxStatesDto)) {
            return false;
        }
        CheckboxStatesDto checkboxStatesDto = (CheckboxStatesDto) other;
        return Intrinsics.areEqual(this.disabledSelected, checkboxStatesDto.disabledSelected) && Intrinsics.areEqual(this.disabledUnselected, checkboxStatesDto.disabledUnselected) && Intrinsics.areEqual(this.selected, checkboxStatesDto.selected) && Intrinsics.areEqual(this.unselected, checkboxStatesDto.unselected);
    }

    public int hashCode() {
        CheckboxIconDto checkboxIconDto = this.disabledSelected;
        int iHashCode = (checkboxIconDto == null ? 0 : checkboxIconDto.hashCode()) * 31;
        CheckboxIconDto checkboxIconDto2 = this.disabledUnselected;
        int iHashCode2 = (iHashCode + (checkboxIconDto2 == null ? 0 : checkboxIconDto2.hashCode())) * 31;
        CheckboxIconDto checkboxIconDto3 = this.selected;
        int iHashCode3 = (iHashCode2 + (checkboxIconDto3 == null ? 0 : checkboxIconDto3.hashCode())) * 31;
        CheckboxIconDto checkboxIconDto4 = this.unselected;
        return iHashCode3 + (checkboxIconDto4 != null ? checkboxIconDto4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckboxStatesDto(disabledSelected=" + this.disabledSelected + ", disabledUnselected=" + this.disabledUnselected + ", selected=" + this.selected + ", unselected=" + this.unselected + ")";
    }
}
