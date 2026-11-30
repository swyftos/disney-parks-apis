package com.disney.wdpro.eservices_ui.resort.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/BackgroundImage;", "Ljava/io/Serializable;", "componentName", "", "contentType", "src", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getComponentName", "()Ljava/lang/String;", "getContentType", "getSrc", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class BackgroundImage implements Serializable {

    @Nullable
    private final String componentName;

    @Nullable
    private final String contentType;

    @Nullable
    private final String src;

    @Nullable
    private final String type;

    @JsonCreator
    public BackgroundImage() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ BackgroundImage copy$default(BackgroundImage backgroundImage, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = backgroundImage.getComponentName();
        }
        if ((i & 2) != 0) {
            str2 = backgroundImage.getContentType();
        }
        if ((i & 4) != 0) {
            str3 = backgroundImage.getSrc();
        }
        if ((i & 8) != 0) {
            str4 = backgroundImage.getType();
        }
        return backgroundImage.copy(str, str2, str3, str4);
    }

    @Nullable
    public final String component1() {
        return getComponentName();
    }

    @Nullable
    public final String component2() {
        return getContentType();
    }

    @Nullable
    public final String component3() {
        return getSrc();
    }

    @Nullable
    public final String component4() {
        return getType();
    }

    @NotNull
    public final BackgroundImage copy(@JsonProperty("componentName") @Nullable String componentName, @JsonProperty("contentType") @Nullable String contentType, @JsonProperty("src") @Nullable String src, @JsonProperty("type") @Nullable String type) {
        return new BackgroundImage(componentName, contentType, src, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackgroundImage)) {
            return false;
        }
        BackgroundImage backgroundImage = (BackgroundImage) other;
        return Intrinsics.areEqual(getComponentName(), backgroundImage.getComponentName()) && Intrinsics.areEqual(getContentType(), backgroundImage.getContentType()) && Intrinsics.areEqual(getSrc(), backgroundImage.getSrc()) && Intrinsics.areEqual(getType(), backgroundImage.getType());
    }

    @Nullable
    public String getComponentName() {
        return this.componentName;
    }

    @Nullable
    public String getContentType() {
        return this.contentType;
    }

    @Nullable
    public String getSrc() {
        return this.src;
    }

    @Nullable
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return ((((((getComponentName() == null ? 0 : getComponentName().hashCode()) * 31) + (getContentType() == null ? 0 : getContentType().hashCode())) * 31) + (getSrc() == null ? 0 : getSrc().hashCode())) * 31) + (getType() != null ? getType().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BackgroundImage(componentName=" + getComponentName() + ", contentType=" + getContentType() + ", src=" + getSrc() + ", type=" + getType() + ")";
    }

    @JsonCreator
    public BackgroundImage(@JsonProperty("componentName") @Nullable String str, @JsonProperty("contentType") @Nullable String str2, @JsonProperty("src") @Nullable String str3, @JsonProperty("type") @Nullable String str4) {
        this.componentName = str;
        this.contentType = str2;
        this.src = str3;
        this.type = str4;
    }

    public /* synthetic */ BackgroundImage(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
