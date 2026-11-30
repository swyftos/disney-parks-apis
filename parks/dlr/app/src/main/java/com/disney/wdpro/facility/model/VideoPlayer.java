package com.disney.wdpro.facility.model;

import com.disney.wdpro.facility.flex.CtaDTO;
import com.disney.wdpro.facility.flex.deserializer.ColorDeserialize;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JQ\u0010 \u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/wdpro/facility/model/VideoPlayer;", "Ljava/io/Serializable;", "backgroundColor", "", "primaryCTA", "Lcom/disney/wdpro/facility/flex/CtaDTO;", "secondaryCTA", "progressBar", "Lcom/disney/wdpro/facility/model/VideoProgressBar;", "rotationCue", "Lcom/disney/wdpro/facility/model/RotationCue;", "theaterMode", "Lcom/disney/wdpro/facility/model/TheaterMode;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/CtaDTO;Lcom/disney/wdpro/facility/flex/CtaDTO;Lcom/disney/wdpro/facility/model/VideoProgressBar;Lcom/disney/wdpro/facility/model/RotationCue;Lcom/disney/wdpro/facility/model/TheaterMode;)V", "getBackgroundColor", "()Ljava/lang/String;", "getPrimaryCTA", "()Lcom/disney/wdpro/facility/flex/CtaDTO;", "getSecondaryCTA", "getProgressBar", "()Lcom/disney/wdpro/facility/model/VideoProgressBar;", "getRotationCue", "()Lcom/disney/wdpro/facility/model/RotationCue;", "getTheaterMode", "()Lcom/disney/wdpro/facility/model/TheaterMode;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VideoPlayer implements Serializable {

    @Nullable
    private final String backgroundColor;

    @Nullable
    private final CtaDTO primaryCTA;

    @Nullable
    private final VideoProgressBar progressBar;

    @Nullable
    private final RotationCue rotationCue;

    @Nullable
    private final CtaDTO secondaryCTA;

    @Nullable
    private final TheaterMode theaterMode;

    public VideoPlayer() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ VideoPlayer copy$default(VideoPlayer videoPlayer, String str, CtaDTO ctaDTO, CtaDTO ctaDTO2, VideoProgressBar videoProgressBar, RotationCue rotationCue, TheaterMode theaterMode, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoPlayer.backgroundColor;
        }
        if ((i & 2) != 0) {
            ctaDTO = videoPlayer.primaryCTA;
        }
        if ((i & 4) != 0) {
            ctaDTO2 = videoPlayer.secondaryCTA;
        }
        if ((i & 8) != 0) {
            videoProgressBar = videoPlayer.progressBar;
        }
        if ((i & 16) != 0) {
            rotationCue = videoPlayer.rotationCue;
        }
        if ((i & 32) != 0) {
            theaterMode = videoPlayer.theaterMode;
        }
        RotationCue rotationCue2 = rotationCue;
        TheaterMode theaterMode2 = theaterMode;
        return videoPlayer.copy(str, ctaDTO, ctaDTO2, videoProgressBar, rotationCue2, theaterMode2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CtaDTO getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CtaDTO getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final VideoProgressBar getProgressBar() {
        return this.progressBar;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RotationCue getRotationCue() {
        return this.rotationCue;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TheaterMode getTheaterMode() {
        return this.theaterMode;
    }

    @NotNull
    public final VideoPlayer copy(@JsonProperty("backgroundColor") @ColorDeserialize @Nullable String backgroundColor, @JsonProperty("primaryCta") @Nullable CtaDTO primaryCTA, @JsonProperty("secondaryCta") @Nullable CtaDTO secondaryCTA, @JsonProperty("progressBar") @Nullable VideoProgressBar progressBar, @JsonProperty("rotationCue") @Nullable RotationCue rotationCue, @JsonProperty("theaterMode") @Nullable TheaterMode theaterMode) {
        return new VideoPlayer(backgroundColor, primaryCTA, secondaryCTA, progressBar, rotationCue, theaterMode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoPlayer)) {
            return false;
        }
        VideoPlayer videoPlayer = (VideoPlayer) other;
        return Intrinsics.areEqual(this.backgroundColor, videoPlayer.backgroundColor) && Intrinsics.areEqual(this.primaryCTA, videoPlayer.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, videoPlayer.secondaryCTA) && Intrinsics.areEqual(this.progressBar, videoPlayer.progressBar) && Intrinsics.areEqual(this.rotationCue, videoPlayer.rotationCue) && Intrinsics.areEqual(this.theaterMode, videoPlayer.theaterMode);
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final CtaDTO getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    public final VideoProgressBar getProgressBar() {
        return this.progressBar;
    }

    @Nullable
    public final RotationCue getRotationCue() {
        return this.rotationCue;
    }

    @Nullable
    public final CtaDTO getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    public final TheaterMode getTheaterMode() {
        return this.theaterMode;
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CtaDTO ctaDTO = this.primaryCTA;
        int iHashCode2 = (iHashCode + (ctaDTO == null ? 0 : ctaDTO.hashCode())) * 31;
        CtaDTO ctaDTO2 = this.secondaryCTA;
        int iHashCode3 = (iHashCode2 + (ctaDTO2 == null ? 0 : ctaDTO2.hashCode())) * 31;
        VideoProgressBar videoProgressBar = this.progressBar;
        int iHashCode4 = (iHashCode3 + (videoProgressBar == null ? 0 : videoProgressBar.hashCode())) * 31;
        RotationCue rotationCue = this.rotationCue;
        int iHashCode5 = (iHashCode4 + (rotationCue == null ? 0 : rotationCue.hashCode())) * 31;
        TheaterMode theaterMode = this.theaterMode;
        return iHashCode5 + (theaterMode != null ? theaterMode.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VideoPlayer(backgroundColor=" + this.backgroundColor + ", primaryCTA=" + this.primaryCTA + ", secondaryCTA=" + this.secondaryCTA + ", progressBar=" + this.progressBar + ", rotationCue=" + this.rotationCue + ", theaterMode=" + this.theaterMode + ")";
    }

    public VideoPlayer(@JsonProperty("backgroundColor") @ColorDeserialize @Nullable String str, @JsonProperty("primaryCta") @Nullable CtaDTO ctaDTO, @JsonProperty("secondaryCta") @Nullable CtaDTO ctaDTO2, @JsonProperty("progressBar") @Nullable VideoProgressBar videoProgressBar, @JsonProperty("rotationCue") @Nullable RotationCue rotationCue, @JsonProperty("theaterMode") @Nullable TheaterMode theaterMode) {
        this.backgroundColor = str;
        this.primaryCTA = ctaDTO;
        this.secondaryCTA = ctaDTO2;
        this.progressBar = videoProgressBar;
        this.rotationCue = rotationCue;
        this.theaterMode = theaterMode;
    }

    public /* synthetic */ VideoPlayer(String str, CtaDTO ctaDTO, CtaDTO ctaDTO2, VideoProgressBar videoProgressBar, RotationCue rotationCue, TheaterMode theaterMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : ctaDTO, (i & 4) != 0 ? null : ctaDTO2, (i & 8) != 0 ? null : videoProgressBar, (i & 16) != 0 ? null : rotationCue, (i & 32) != 0 ? null : theaterMode);
    }
}
