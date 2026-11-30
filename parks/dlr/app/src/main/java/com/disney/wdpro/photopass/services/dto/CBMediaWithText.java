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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBMediaWithText;", "Ljava/io/Serializable;", "src", "", "type", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getSrc", "()Ljava/lang/String;", "getType", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBMediaWithText implements Serializable {

    @Nullable
    private final String src;

    @Nullable
    private final CBText title;

    @Nullable
    private final String type;

    @JsonCreator
    public CBMediaWithText() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CBMediaWithText copy$default(CBMediaWithText cBMediaWithText, String str, String str2, CBText cBText, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cBMediaWithText.src;
        }
        if ((i & 2) != 0) {
            str2 = cBMediaWithText.type;
        }
        if ((i & 4) != 0) {
            cBText = cBMediaWithText.title;
        }
        return cBMediaWithText.copy(str, str2, cBText);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @NotNull
    public final CBMediaWithText copy(@JsonProperty("src") @Nullable String src, @JsonProperty("type") @Nullable String type, @JsonProperty("title") @Nullable CBText title) {
        return new CBMediaWithText(src, type, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBMediaWithText)) {
            return false;
        }
        CBMediaWithText cBMediaWithText = (CBMediaWithText) other;
        return Intrinsics.areEqual(this.src, cBMediaWithText.src) && Intrinsics.areEqual(this.type, cBMediaWithText.type) && Intrinsics.areEqual(this.title, cBMediaWithText.title);
    }

    @Nullable
    public final String getSrc() {
        return this.src;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.src;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CBText cBText = this.title;
        return iHashCode2 + (cBText != null ? cBText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBMediaWithText(src=" + this.src + ", type=" + this.type + ", title=" + this.title + ")";
    }

    @JsonCreator
    public CBMediaWithText(@JsonProperty("src") @Nullable String str, @JsonProperty("type") @Nullable String str2, @JsonProperty("title") @Nullable CBText cBText) {
        this.src = str;
        this.type = str2;
        this.title = cBText;
    }

    public /* synthetic */ CBMediaWithText(String str, String str2, CBText cBText, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : cBText);
    }
}
