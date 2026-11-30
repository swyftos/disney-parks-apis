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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/facility/model/RotationCue;", "Ljava/io/Serializable;", "backgroundColor", "", "iconColor", "shadowColor", "textColor", "timeoutInMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getBackgroundColor", "()Ljava/lang/String;", "getIconColor", "getShadowColor", "getTextColor", "getTimeoutInMs", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RotationCue implements Serializable {

    @Nullable
    private final String backgroundColor;

    @Nullable
    private final String iconColor;

    @Nullable
    private final String shadowColor;

    @Nullable
    private final String textColor;
    private final int timeoutInMs;

    public RotationCue() {
        this(null, null, null, null, 0, 31, null);
    }

    public static /* synthetic */ RotationCue copy$default(RotationCue rotationCue, String str, String str2, String str3, String str4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rotationCue.backgroundColor;
        }
        if ((i2 & 2) != 0) {
            str2 = rotationCue.iconColor;
        }
        if ((i2 & 4) != 0) {
            str3 = rotationCue.shadowColor;
        }
        if ((i2 & 8) != 0) {
            str4 = rotationCue.textColor;
        }
        if ((i2 & 16) != 0) {
            i = rotationCue.timeoutInMs;
        }
        int i3 = i;
        String str5 = str3;
        return rotationCue.copy(str, str2, str5, str4, i3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShadowColor() {
        return this.shadowColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTimeoutInMs() {
        return this.timeoutInMs;
    }

    @NotNull
    public final RotationCue copy(@JsonProperty("backgroundColor") @ColorDeserialize @Nullable String backgroundColor, @JsonProperty("iconColor") @ColorDeserialize @Nullable String iconColor, @JsonProperty("shadowColor") @ColorDeserialize @Nullable String shadowColor, @JsonProperty("textColor") @ColorDeserialize @Nullable String textColor, @JsonProperty("timeoutInMs") int timeoutInMs) {
        return new RotationCue(backgroundColor, iconColor, shadowColor, textColor, timeoutInMs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotationCue)) {
            return false;
        }
        RotationCue rotationCue = (RotationCue) other;
        return Intrinsics.areEqual(this.backgroundColor, rotationCue.backgroundColor) && Intrinsics.areEqual(this.iconColor, rotationCue.iconColor) && Intrinsics.areEqual(this.shadowColor, rotationCue.shadowColor) && Intrinsics.areEqual(this.textColor, rotationCue.textColor) && this.timeoutInMs == rotationCue.timeoutInMs;
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final String getIconColor() {
        return this.iconColor;
    }

    @Nullable
    public final String getShadowColor() {
        return this.shadowColor;
    }

    @Nullable
    public final String getTextColor() {
        return this.textColor;
    }

    public final int getTimeoutInMs() {
        return this.timeoutInMs;
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.iconColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shadowColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textColor;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Integer.hashCode(this.timeoutInMs);
    }

    @NotNull
    public String toString() {
        return "RotationCue(backgroundColor=" + this.backgroundColor + ", iconColor=" + this.iconColor + ", shadowColor=" + this.shadowColor + ", textColor=" + this.textColor + ", timeoutInMs=" + this.timeoutInMs + ")";
    }

    public RotationCue(@JsonProperty("backgroundColor") @ColorDeserialize @Nullable String str, @JsonProperty("iconColor") @ColorDeserialize @Nullable String str2, @JsonProperty("shadowColor") @ColorDeserialize @Nullable String str3, @JsonProperty("textColor") @ColorDeserialize @Nullable String str4, @JsonProperty("timeoutInMs") int i) {
        this.backgroundColor = str;
        this.iconColor = str2;
        this.shadowColor = str3;
        this.textColor = str4;
        this.timeoutInMs = i;
    }

    public /* synthetic */ RotationCue(String str, String str2, String str3, String str4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? 0 : i);
    }
}
