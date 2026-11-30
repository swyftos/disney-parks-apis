package p30;

import com.disney.wdpro.facility.flex.IconDTO;
import com.disney.wdpro.facility.flex.ImageDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: p30.m, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lp30/m;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facility/flex/IconDTO;", "icon", "Lcom/disney/wdpro/facility/flex/IconDTO;", "a", "()Lcom/disney/wdpro/facility/flex/IconDTO;", "Lcom/disney/wdpro/facility/flex/ImageDTO;", "image", "Lcom/disney/wdpro/facility/flex/ImageDTO;", "b", "()Lcom/disney/wdpro/facility/flex/ImageDTO;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MediaOptions {
    public static final int $stable = 8;

    @Nullable
    private final IconDTO icon;

    @Nullable
    private final ImageDTO image;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final IconDTO getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ImageDTO getImage() {
        return this.image;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaOptions)) {
            return false;
        }
        MediaOptions mediaOptions = (MediaOptions) other;
        return Intrinsics.areEqual(this.icon, mediaOptions.icon) && Intrinsics.areEqual(this.image, mediaOptions.image);
    }

    public int hashCode() {
        IconDTO iconDTO = this.icon;
        int iHashCode = (iconDTO == null ? 0 : iconDTO.hashCode()) * 31;
        ImageDTO imageDTO = this.image;
        return iHashCode + (imageDTO != null ? imageDTO.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MediaOptions(icon=" + this.icon + ", image=" + this.image + ")";
    }
}
