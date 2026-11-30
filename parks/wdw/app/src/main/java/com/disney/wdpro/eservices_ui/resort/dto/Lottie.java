package com.disney.wdpro.eservices_ui.resort.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013H\u0016J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/Lottie;", "Ljava/io/Serializable;", "componentName", "", "contentType", "lottieContent", "opacity", "src", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getComponentName", "()Ljava/lang/String;", "getContentType", "getLottieContent", "getOpacity", "getSrc", "getType", "toMap", "", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Lottie implements Serializable {

    @Nullable
    private final String componentName;

    @Nullable
    private final String contentType;

    @Nullable
    private final String lottieContent;

    @Nullable
    private final String opacity;

    @Nullable
    private final String src;

    @Nullable
    private final String type;

    @JsonCreator
    public Lottie() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ Lottie copy$default(Lottie lottie, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = lottie.getComponentName();
        }
        if ((i & 2) != 0) {
            str2 = lottie.getContentType();
        }
        if ((i & 4) != 0) {
            str3 = lottie.getLottieContent();
        }
        if ((i & 8) != 0) {
            str4 = lottie.getOpacity();
        }
        if ((i & 16) != 0) {
            str5 = lottie.getSrc();
        }
        if ((i & 32) != 0) {
            str6 = lottie.getType();
        }
        String str7 = str5;
        String str8 = str6;
        return lottie.copy(str, str2, str3, str4, str7, str8);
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
        return getLottieContent();
    }

    @Nullable
    public final String component4() {
        return getOpacity();
    }

    @Nullable
    public final String component5() {
        return getSrc();
    }

    @Nullable
    public final String component6() {
        return getType();
    }

    @NotNull
    public final Lottie copy(@JsonProperty("componentName") @Nullable String componentName, @JsonProperty("contentType") @Nullable String contentType, @JsonProperty("lottieContent") @Nullable String lottieContent, @JsonProperty("opacity") @Nullable String opacity, @JsonProperty("src") @Nullable String src, @JsonProperty("type") @Nullable String type) {
        return new Lottie(componentName, contentType, lottieContent, opacity, src, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Lottie)) {
            return false;
        }
        Lottie lottie = (Lottie) other;
        return Intrinsics.areEqual(getComponentName(), lottie.getComponentName()) && Intrinsics.areEqual(getContentType(), lottie.getContentType()) && Intrinsics.areEqual(getLottieContent(), lottie.getLottieContent()) && Intrinsics.areEqual(getOpacity(), lottie.getOpacity()) && Intrinsics.areEqual(getSrc(), lottie.getSrc()) && Intrinsics.areEqual(getType(), lottie.getType());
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
    public String getLottieContent() {
        return this.lottieContent;
    }

    @Nullable
    public String getOpacity() {
        return this.opacity;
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
        return ((((((((((getComponentName() == null ? 0 : getComponentName().hashCode()) * 31) + (getContentType() == null ? 0 : getContentType().hashCode())) * 31) + (getLottieContent() == null ? 0 : getLottieContent().hashCode())) * 31) + (getOpacity() == null ? 0 : getOpacity().hashCode())) * 31) + (getSrc() == null ? 0 : getSrc().hashCode())) * 31) + (getType() != null ? getType().hashCode() : 0);
    }

    @NotNull
    public Map<String, Object> toMap() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("lottieUrl", getSrc()), TuplesKt.to("lottieContent", getLottieContent()), TuplesKt.to("opacity", getOpacity())});
    }

    @NotNull
    public String toString() {
        return "Lottie(componentName=" + getComponentName() + ", contentType=" + getContentType() + ", lottieContent=" + getLottieContent() + ", opacity=" + getOpacity() + ", src=" + getSrc() + ", type=" + getType() + ")";
    }

    @JsonCreator
    public Lottie(@JsonProperty("componentName") @Nullable String str, @JsonProperty("contentType") @Nullable String str2, @JsonProperty("lottieContent") @Nullable String str3, @JsonProperty("opacity") @Nullable String str4, @JsonProperty("src") @Nullable String str5, @JsonProperty("type") @Nullable String str6) {
        this.componentName = str;
        this.contentType = str2;
        this.lottieContent = str3;
        this.opacity = str4;
        this.src = str5;
        this.type = str6;
    }

    public /* synthetic */ Lottie(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }
}
