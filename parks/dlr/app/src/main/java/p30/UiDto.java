package p30;

import com.disney.wdpro.facility.flex.DynamicAnalyticsDTO;
import com.disney.wdpro.facility.flex.ModuleDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: p30.s, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b%\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lp30/s;", "", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "analytics", "", "impressionAction", "Lp30/n;", "errorMessage", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "header", "headerWithCopy", "Lp30/l;", "listItemStyles", "Lp30/q;", "tabData", "<init>", "(Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Ljava/lang/String;Lp30/n;Lcom/disney/wdpro/facility/flex/ModuleDTO;Lcom/disney/wdpro/facility/flex/ModuleDTO;Lp30/l;Lp30/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "a", "()Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "Ljava/lang/String;", "e", "Lp30/n;", "b", "()Lp30/n;", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "c", "()Lcom/disney/wdpro/facility/flex/ModuleDTO;", "d", "Lp30/l;", "f", "()Lp30/l;", "Lp30/q;", "g", "()Lp30/q;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UiDto {
    public static final int $stable = 8;

    @Nullable
    private final DynamicAnalyticsDTO analytics;

    @Nullable
    private final MessageDto errorMessage;

    @Nullable
    private final ModuleDTO header;

    @Nullable
    private final ModuleDTO headerWithCopy;

    @Nullable
    private final String impressionAction;

    @Nullable
    private final ListItemStylesDto listItemStyles;

    @Nullable
    private final TabDataDto tabData;

    public UiDto() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final MessageDto getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ModuleDTO getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final ModuleDTO getHeaderWithCopy() {
        return this.headerWithCopy;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getImpressionAction() {
        return this.impressionAction;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UiDto)) {
            return false;
        }
        UiDto uiDto = (UiDto) other;
        return Intrinsics.areEqual(this.analytics, uiDto.analytics) && Intrinsics.areEqual(this.impressionAction, uiDto.impressionAction) && Intrinsics.areEqual(this.errorMessage, uiDto.errorMessage) && Intrinsics.areEqual(this.header, uiDto.header) && Intrinsics.areEqual(this.headerWithCopy, uiDto.headerWithCopy) && Intrinsics.areEqual(this.listItemStyles, uiDto.listItemStyles) && Intrinsics.areEqual(this.tabData, uiDto.tabData);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final ListItemStylesDto getListItemStyles() {
        return this.listItemStyles;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final TabDataDto getTabData() {
        return this.tabData;
    }

    public int hashCode() {
        DynamicAnalyticsDTO dynamicAnalyticsDTO = this.analytics;
        int iHashCode = (dynamicAnalyticsDTO == null ? 0 : dynamicAnalyticsDTO.hashCode()) * 31;
        String str = this.impressionAction;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MessageDto messageDto = this.errorMessage;
        int iHashCode3 = (iHashCode2 + (messageDto == null ? 0 : messageDto.hashCode())) * 31;
        ModuleDTO moduleDTO = this.header;
        int iHashCode4 = (iHashCode3 + (moduleDTO == null ? 0 : moduleDTO.hashCode())) * 31;
        ModuleDTO moduleDTO2 = this.headerWithCopy;
        int iHashCode5 = (iHashCode4 + (moduleDTO2 == null ? 0 : moduleDTO2.hashCode())) * 31;
        ListItemStylesDto listItemStylesDto = this.listItemStyles;
        int iHashCode6 = (iHashCode5 + (listItemStylesDto == null ? 0 : listItemStylesDto.hashCode())) * 31;
        TabDataDto tabDataDto = this.tabData;
        return iHashCode6 + (tabDataDto != null ? tabDataDto.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UiDto(analytics=" + this.analytics + ", impressionAction=" + this.impressionAction + ", errorMessage=" + this.errorMessage + ", header=" + this.header + ", headerWithCopy=" + this.headerWithCopy + ", listItemStyles=" + this.listItemStyles + ", tabData=" + this.tabData + ")";
    }

    public UiDto(@Nullable DynamicAnalyticsDTO dynamicAnalyticsDTO, @Nullable String str, @Nullable MessageDto messageDto, @Nullable ModuleDTO moduleDTO, @Nullable ModuleDTO moduleDTO2, @Nullable ListItemStylesDto listItemStylesDto, @Nullable TabDataDto tabDataDto) {
        this.analytics = dynamicAnalyticsDTO;
        this.impressionAction = str;
        this.errorMessage = messageDto;
        this.header = moduleDTO;
        this.headerWithCopy = moduleDTO2;
        this.listItemStyles = listItemStylesDto;
        this.tabData = tabDataDto;
    }

    public /* synthetic */ UiDto(DynamicAnalyticsDTO dynamicAnalyticsDTO, String str, MessageDto messageDto, ModuleDTO moduleDTO, ModuleDTO moduleDTO2, ListItemStylesDto listItemStylesDto, TabDataDto tabDataDto, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : dynamicAnalyticsDTO, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : messageDto, (i & 8) != 0 ? null : moduleDTO, (i & 16) != 0 ? null : moduleDTO2, (i & 32) != 0 ? null : listItemStylesDto, (i & 64) != 0 ? null : tabDataDto);
    }
}
