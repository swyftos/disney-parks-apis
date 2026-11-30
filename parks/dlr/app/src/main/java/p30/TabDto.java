package p30;

import com.disney.wdpro.facility.flex.DynamicAnalyticsDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: p30.r, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001f\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b&\u0010%R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b'\u0010\u0011¨\u0006("}, d2 = {"Lp30/r;", "", "", "id", "accessibility", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "analytics", "counterFormat", "Lp30/n;", "emptyMessage", "Lcom/disney/wdpro/facility/flex/TextDTO;", "subtitle", "title", "minAppVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Ljava/lang/String;Lp30/n;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/TextDTO;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "getAccessibility", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "a", "()Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "b", "Lp30/n;", "c", "()Lp30/n;", "Lcom/disney/wdpro/facility/flex/TextDTO;", "getSubtitle", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "e", "getMinAppVersion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TabDto {
    public static final int $stable = 8;

    @Nullable
    private final String accessibility;

    @Nullable
    private final DynamicAnalyticsDTO analytics;

    @Nullable
    private final String counterFormat;

    @Nullable
    private final MessageDto emptyMessage;

    @Nullable
    private final String id;

    @Nullable
    private final String minAppVersion;

    @Nullable
    private final TextDTO subtitle;

    @Nullable
    private final TextDTO title;

    public TabDto() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCounterFormat() {
        return this.counterFormat;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final MessageDto getEmptyMessage() {
        return this.emptyMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final TextDTO getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabDto)) {
            return false;
        }
        TabDto tabDto = (TabDto) other;
        return Intrinsics.areEqual(this.id, tabDto.id) && Intrinsics.areEqual(this.accessibility, tabDto.accessibility) && Intrinsics.areEqual(this.analytics, tabDto.analytics) && Intrinsics.areEqual(this.counterFormat, tabDto.counterFormat) && Intrinsics.areEqual(this.emptyMessage, tabDto.emptyMessage) && Intrinsics.areEqual(this.subtitle, tabDto.subtitle) && Intrinsics.areEqual(this.title, tabDto.title) && Intrinsics.areEqual(this.minAppVersion, tabDto.minAppVersion);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        DynamicAnalyticsDTO dynamicAnalyticsDTO = this.analytics;
        int iHashCode3 = (iHashCode2 + (dynamicAnalyticsDTO == null ? 0 : dynamicAnalyticsDTO.hashCode())) * 31;
        String str3 = this.counterFormat;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        MessageDto messageDto = this.emptyMessage;
        int iHashCode5 = (iHashCode4 + (messageDto == null ? 0 : messageDto.hashCode())) * 31;
        TextDTO textDTO = this.subtitle;
        int iHashCode6 = (iHashCode5 + (textDTO == null ? 0 : textDTO.hashCode())) * 31;
        TextDTO textDTO2 = this.title;
        int iHashCode7 = (iHashCode6 + (textDTO2 == null ? 0 : textDTO2.hashCode())) * 31;
        String str4 = this.minAppVersion;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TabDto(id=" + this.id + ", accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", counterFormat=" + this.counterFormat + ", emptyMessage=" + this.emptyMessage + ", subtitle=" + this.subtitle + ", title=" + this.title + ", minAppVersion=" + this.minAppVersion + ")";
    }

    public TabDto(@Nullable String str, @Nullable String str2, @Nullable DynamicAnalyticsDTO dynamicAnalyticsDTO, @Nullable String str3, @Nullable MessageDto messageDto, @Nullable TextDTO textDTO, @Nullable TextDTO textDTO2, @Nullable String str4) {
        this.id = str;
        this.accessibility = str2;
        this.analytics = dynamicAnalyticsDTO;
        this.counterFormat = str3;
        this.emptyMessage = messageDto;
        this.subtitle = textDTO;
        this.title = textDTO2;
        this.minAppVersion = str4;
    }

    public /* synthetic */ TabDto(String str, String str2, DynamicAnalyticsDTO dynamicAnalyticsDTO, String str3, MessageDto messageDto, TextDTO textDTO, TextDTO textDTO2, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : dynamicAnalyticsDTO, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : messageDto, (i & 32) != 0 ? null : textDTO, (i & 64) != 0 ? null : textDTO2, (i & 128) != 0 ? null : str4);
    }
}
