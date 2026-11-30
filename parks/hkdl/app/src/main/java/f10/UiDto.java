package f10;

import com.disney.wdpro.facility.flex.DynamicAnalyticsDTO;
import com.disney.wdpro.facility.flex.ModuleDTO;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f10.o, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b\"\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lf10/o;", "", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "analytics", "", "impressionAction", "Lf10/l;", "errorMessage", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "header", "headerWithCopy", "Lf10/k;", "listItemStyles", "Lf10/m;", "tabData", "<init>", "(Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Ljava/lang/String;Lf10/l;Lcom/disney/wdpro/facility/flex/ModuleDTO;Lcom/disney/wdpro/facility/flex/ModuleDTO;Lf10/k;Lf10/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "a", "()Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "Ljava/lang/String;", "e", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "c", "()Lcom/disney/wdpro/facility/flex/ModuleDTO;", "d", "Lf10/l;", "b", "()Lf10/l;", "Lf10/k;", "f", "()Lf10/k;", "Lf10/m;", "g", "()Lf10/m;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UiDto {
    private final DynamicAnalyticsDTO analytics;
    private final ModuleDTO header;
    private final ModuleDTO headerWithCopy;
    private final String impressionAction;

    public UiDto() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    public final l b() {
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ModuleDTO getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ModuleDTO getHeaderWithCopy() {
        return this.headerWithCopy;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getImpressionAction() {
        return this.impressionAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiDto)) {
            return false;
        }
        UiDto uiDto = (UiDto) other;
        return Intrinsics.areEqual(this.analytics, uiDto.analytics) && Intrinsics.areEqual(this.impressionAction, uiDto.impressionAction) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.header, uiDto.header) && Intrinsics.areEqual(this.headerWithCopy, uiDto.headerWithCopy) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final k f() {
        return null;
    }

    public final m g() {
        return null;
    }

    public int hashCode() {
        DynamicAnalyticsDTO dynamicAnalyticsDTO = this.analytics;
        int iHashCode = (dynamicAnalyticsDTO == null ? 0 : dynamicAnalyticsDTO.hashCode()) * 31;
        String str = this.impressionAction;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 961;
        ModuleDTO moduleDTO = this.header;
        int iHashCode3 = (iHashCode2 + (moduleDTO == null ? 0 : moduleDTO.hashCode())) * 31;
        ModuleDTO moduleDTO2 = this.headerWithCopy;
        return (iHashCode3 + (moduleDTO2 != null ? moduleDTO2.hashCode() : 0)) * 961;
    }

    public String toString() {
        return "UiDto(analytics=" + this.analytics + ", impressionAction=" + this.impressionAction + ", errorMessage=" + ((Object) null) + ", header=" + this.header + ", headerWithCopy=" + this.headerWithCopy + ", listItemStyles=" + ((Object) null) + ", tabData=" + ((Object) null) + ")";
    }

    public UiDto(DynamicAnalyticsDTO dynamicAnalyticsDTO, String str, l lVar, ModuleDTO moduleDTO, ModuleDTO moduleDTO2, k kVar, m mVar) {
        this.analytics = dynamicAnalyticsDTO;
        this.impressionAction = str;
        this.header = moduleDTO;
        this.headerWithCopy = moduleDTO2;
    }

    public /* synthetic */ UiDto(DynamicAnalyticsDTO dynamicAnalyticsDTO, String str, l lVar, ModuleDTO moduleDTO, ModuleDTO moduleDTO2, k kVar, m mVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : dynamicAnalyticsDTO, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : lVar, (i & 8) != 0 ? null : moduleDTO, (i & 16) != 0 ? null : moduleDTO2, (i & 32) != 0 ? null : kVar, (i & 64) != 0 ? null : mVar);
    }
}
