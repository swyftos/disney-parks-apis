package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;", "Ljava/io/Serializable;", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "navigateTo", "", "text", "type", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getNavigateTo", "()Ljava/lang/String;", "getText", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBLinkedText implements Serializable {

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final String navigateTo;

    @Nullable
    private final String text;

    @Nullable
    private final String type;

    @JsonCreator
    public CBLinkedText() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CBLinkedText copy$default(CBLinkedText cBLinkedText, CBAnalytics cBAnalytics, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            cBAnalytics = cBLinkedText.analytics;
        }
        if ((i & 2) != 0) {
            str = cBLinkedText.navigateTo;
        }
        if ((i & 4) != 0) {
            str2 = cBLinkedText.text;
        }
        if ((i & 8) != 0) {
            str3 = cBLinkedText.type;
        }
        return cBLinkedText.copy(cBAnalytics, str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNavigateTo() {
        return this.navigateTo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final CBLinkedText copy(@JsonProperty("analytics") @Nullable CBAnalytics analytics, @JsonProperty("navigateTo") @Nullable String navigateTo, @JsonProperty("text") @Nullable String text, @JsonProperty("type") @Nullable String type) {
        return new CBLinkedText(analytics, navigateTo, text, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBLinkedText)) {
            return false;
        }
        CBLinkedText cBLinkedText = (CBLinkedText) other;
        return Intrinsics.areEqual(this.analytics, cBLinkedText.analytics) && Intrinsics.areEqual(this.navigateTo, cBLinkedText.navigateTo) && Intrinsics.areEqual(this.text, cBLinkedText.text) && Intrinsics.areEqual(this.type, cBLinkedText.type);
    }

    @Nullable
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final String getNavigateTo() {
        return this.navigateTo;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        CBAnalytics cBAnalytics = this.analytics;
        int iHashCode = (cBAnalytics == null ? 0 : cBAnalytics.hashCode()) * 31;
        String str = this.navigateTo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.text;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBLinkedText(analytics=" + this.analytics + ", navigateTo=" + this.navigateTo + ", text=" + this.text + ", type=" + this.type + ")";
    }

    @JsonCreator
    public CBLinkedText(@JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("navigateTo") @Nullable String str, @JsonProperty("text") @Nullable String str2, @JsonProperty("type") @Nullable String str3) {
        this.analytics = cBAnalytics;
        this.navigateTo = str;
        this.text = str2;
        this.type = str3;
    }

    public /* synthetic */ CBLinkedText(CBAnalytics cBAnalytics, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBAnalytics, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }
}
