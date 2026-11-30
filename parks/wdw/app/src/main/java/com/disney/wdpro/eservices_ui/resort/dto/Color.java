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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0016J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/Color;", "Ljava/io/Serializable;", "color", "", "opacity", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getColor", "()Ljava/lang/String;", "getOpacity", "toMap", "", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Color implements Serializable {

    @Nullable
    private final String color;

    @Nullable
    private final String opacity;

    /* JADX WARN: Illegal instructions before constructor call */
    @JsonCreator
    public Color() {
        String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ Color copy$default(Color color, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = color.getColor();
        }
        if ((i & 2) != 0) {
            str2 = color.getOpacity();
        }
        return color.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return getColor();
    }

    @Nullable
    public final String component2() {
        return getOpacity();
    }

    @NotNull
    public final Color copy(@JsonProperty("color") @Nullable String color, @JsonProperty("opacity") @Nullable String opacity) {
        return new Color(color, opacity);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Color)) {
            return false;
        }
        Color color = (Color) other;
        return Intrinsics.areEqual(getColor(), color.getColor()) && Intrinsics.areEqual(getOpacity(), color.getOpacity());
    }

    @Nullable
    public String getColor() {
        return this.color;
    }

    @Nullable
    public String getOpacity() {
        return this.opacity;
    }

    public int hashCode() {
        return ((getColor() == null ? 0 : getColor().hashCode()) * 31) + (getOpacity() != null ? getOpacity().hashCode() : 0);
    }

    @NotNull
    public Map<String, Object> toMap() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("color", getColor()), TuplesKt.to("opacity", getOpacity())});
    }

    @NotNull
    public String toString() {
        return "Color(color=" + getColor() + ", opacity=" + getOpacity() + ")";
    }

    @JsonCreator
    public Color(@JsonProperty("color") @Nullable String str, @JsonProperty("opacity") @Nullable String str2) {
        this.color = str;
        this.opacity = str2;
    }

    public /* synthetic */ Color(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
