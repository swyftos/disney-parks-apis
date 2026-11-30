package p30;

import com.disney.wdpro.facility.flex.DynamicAnalyticsDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: p30.n, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lp30/n;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lp30/m;", "mediaOptions", "Lp30/m;", "b", "()Lp30/m;", "Lcom/disney/wdpro/facility/flex/TextDTO;", "subtitle", "Lcom/disney/wdpro/facility/flex/TextDTO;", "c", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "title", "d", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "analytics", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "a", "()Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MessageDto {
    public static final int $stable = 8;

    @Nullable
    private final DynamicAnalyticsDTO analytics;

    @Nullable
    private final MediaOptions mediaOptions;

    @Nullable
    private final TextDTO subtitle;

    @Nullable
    private final TextDTO title;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final MediaOptions getMediaOptions() {
        return this.mediaOptions;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextDTO getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageDto)) {
            return false;
        }
        MessageDto messageDto = (MessageDto) other;
        return Intrinsics.areEqual(this.mediaOptions, messageDto.mediaOptions) && Intrinsics.areEqual(this.subtitle, messageDto.subtitle) && Intrinsics.areEqual(this.title, messageDto.title) && Intrinsics.areEqual(this.analytics, messageDto.analytics);
    }

    public int hashCode() {
        MediaOptions mediaOptions = this.mediaOptions;
        int iHashCode = (mediaOptions == null ? 0 : mediaOptions.hashCode()) * 31;
        TextDTO textDTO = this.subtitle;
        int iHashCode2 = (iHashCode + (textDTO == null ? 0 : textDTO.hashCode())) * 31;
        TextDTO textDTO2 = this.title;
        int iHashCode3 = (iHashCode2 + (textDTO2 == null ? 0 : textDTO2.hashCode())) * 31;
        DynamicAnalyticsDTO dynamicAnalyticsDTO = this.analytics;
        return iHashCode3 + (dynamicAnalyticsDTO != null ? dynamicAnalyticsDTO.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessageDto(mediaOptions=" + this.mediaOptions + ", subtitle=" + this.subtitle + ", title=" + this.title + ", analytics=" + this.analytics + ")";
    }
}
