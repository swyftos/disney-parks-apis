package com.disney.wdpro.facility.model;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facility/model/VideoProgressBar;", "Ljava/io/Serializable;", "backgroundColor", "", "dotColor", "fillColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundColor", "()Ljava/lang/String;", "getDotColor", "getFillColor", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VideoProgressBar implements Serializable {

    @Nullable
    private final String backgroundColor;

    @Nullable
    private final String dotColor;

    @Nullable
    private final String fillColor;

    public VideoProgressBar() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ VideoProgressBar copy$default(VideoProgressBar videoProgressBar, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoProgressBar.backgroundColor;
        }
        if ((i & 2) != 0) {
            str2 = videoProgressBar.dotColor;
        }
        if ((i & 4) != 0) {
            str3 = videoProgressBar.fillColor;
        }
        return videoProgressBar.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDotColor() {
        return this.dotColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFillColor() {
        return this.fillColor;
    }

    @NotNull
    public final VideoProgressBar copy(@JsonProperty("backgroundColor") @ColorDeserialize @Nullable String backgroundColor, @JsonProperty("dotColor") @ColorDeserialize @Nullable String dotColor, @JsonProperty("fillColor") @ColorDeserialize @Nullable String fillColor) {
        return new VideoProgressBar(backgroundColor, dotColor, fillColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoProgressBar)) {
            return false;
        }
        VideoProgressBar videoProgressBar = (VideoProgressBar) other;
        return Intrinsics.areEqual(this.backgroundColor, videoProgressBar.backgroundColor) && Intrinsics.areEqual(this.dotColor, videoProgressBar.dotColor) && Intrinsics.areEqual(this.fillColor, videoProgressBar.fillColor);
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final String getDotColor() {
        return this.dotColor;
    }

    @Nullable
    public final String getFillColor() {
        return this.fillColor;
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dotColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fillColor;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VideoProgressBar(backgroundColor=" + this.backgroundColor + ", dotColor=" + this.dotColor + ", fillColor=" + this.fillColor + ")";
    }

    public VideoProgressBar(@JsonProperty("backgroundColor") @ColorDeserialize @Nullable String str, @JsonProperty("dotColor") @ColorDeserialize @Nullable String str2, @JsonProperty("fillColor") @ColorDeserialize @Nullable String str3) {
        this.backgroundColor = str;
        this.dotColor = str2;
        this.fillColor = str3;
    }

    public /* synthetic */ VideoProgressBar(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
