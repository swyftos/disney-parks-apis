package com.disney.wdpro.facility.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.facility.flex.CtaDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoPlayer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b'\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/facility/model/VideoPlayer;", "Ljava/io/Serializable;", "", "backgroundColor", "Lcom/disney/wdpro/facility/flex/CtaDTO;", "primaryCTA", "secondaryCTA", "Lcom/disney/wdpro/facility/model/VideoProgressBar;", "progressBar", "Lcom/disney/wdpro/facility/model/RotationCue;", "rotationCue", "Lcom/disney/wdpro/facility/model/TheaterMode;", "theaterMode", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/CtaDTO;Lcom/disney/wdpro/facility/flex/CtaDTO;Lcom/disney/wdpro/facility/model/VideoProgressBar;Lcom/disney/wdpro/facility/model/RotationCue;Lcom/disney/wdpro/facility/model/TheaterMode;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBackgroundColor", "Lcom/disney/wdpro/facility/model/VideoProgressBar;", "getProgressBar", "()Lcom/disney/wdpro/facility/model/VideoProgressBar;", "Lcom/disney/wdpro/facility/model/RotationCue;", "getRotationCue", "()Lcom/disney/wdpro/facility/model/RotationCue;", "Lcom/disney/wdpro/facility/model/TheaterMode;", "getTheaterMode", "()Lcom/disney/wdpro/facility/model/TheaterMode;", "Lcom/disney/wdpro/facility/flex/CtaDTO;", "getPrimaryCTA", "()Lcom/disney/wdpro/facility/flex/CtaDTO;", "getSecondaryCTA", "facility-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class VideoPlayer implements Serializable {
    private final String backgroundColor;
    private final VideoProgressBar progressBar;
    private final RotationCue rotationCue;
    private final TheaterMode theaterMode;

    public VideoPlayer() {
        this(null, null, null, null, null, null, 63, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoPlayer)) {
            return false;
        }
        VideoPlayer videoPlayer = (VideoPlayer) other;
        return Intrinsics.areEqual(this.backgroundColor, videoPlayer.backgroundColor) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.progressBar, videoPlayer.progressBar) && Intrinsics.areEqual(this.rotationCue, videoPlayer.rotationCue) && Intrinsics.areEqual(this.theaterMode, videoPlayer.theaterMode);
    }

    public final CtaDTO getPrimaryCTA() {
        return null;
    }

    public final CtaDTO getSecondaryCTA() {
        return null;
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 29791;
        VideoProgressBar videoProgressBar = this.progressBar;
        int iHashCode2 = (iHashCode + (videoProgressBar == null ? 0 : videoProgressBar.hashCode())) * 31;
        RotationCue rotationCue = this.rotationCue;
        int iHashCode3 = (iHashCode2 + (rotationCue == null ? 0 : rotationCue.hashCode())) * 31;
        TheaterMode theaterMode = this.theaterMode;
        return iHashCode3 + (theaterMode != null ? theaterMode.hashCode() : 0);
    }

    public String toString() {
        return "VideoPlayer(backgroundColor=" + this.backgroundColor + ", primaryCTA=" + ((Object) null) + ", secondaryCTA=" + ((Object) null) + ", progressBar=" + this.progressBar + ", rotationCue=" + this.rotationCue + ", theaterMode=" + this.theaterMode + ")";
    }

    public VideoPlayer(@JsonProperty("backgroundColor") String str, @JsonProperty("primaryCta") CtaDTO ctaDTO, @JsonProperty("secondaryCta") CtaDTO ctaDTO2, @JsonProperty("progressBar") VideoProgressBar videoProgressBar, @JsonProperty("rotationCue") RotationCue rotationCue, @JsonProperty("theaterMode") TheaterMode theaterMode) {
        this.backgroundColor = str;
        this.progressBar = videoProgressBar;
        this.rotationCue = rotationCue;
        this.theaterMode = theaterMode;
    }

    public /* synthetic */ VideoPlayer(String str, CtaDTO ctaDTO, CtaDTO ctaDTO2, VideoProgressBar videoProgressBar, RotationCue rotationCue, TheaterMode theaterMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : ctaDTO, (i & 4) != 0 ? null : ctaDTO2, (i & 8) != 0 ? null : videoProgressBar, (i & 16) != 0 ? null : rotationCue, (i & 32) != 0 ? null : theaterMode);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final VideoProgressBar getProgressBar() {
        return this.progressBar;
    }

    public final RotationCue getRotationCue() {
        return this.rotationCue;
    }

    public final TheaterMode getTheaterMode() {
        return this.theaterMode;
    }
}
