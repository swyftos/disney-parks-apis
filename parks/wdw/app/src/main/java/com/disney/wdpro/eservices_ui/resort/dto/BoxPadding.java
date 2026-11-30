package com.disney.wdpro.eservices_ui.resort.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH\u0016J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/BoxPadding;", "Ljava/io/Serializable;", "left", "", "right", "top", "bottom", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLeft", "()Ljava/lang/String;", "getRight", "getTop", "getBottom", "toMap", "", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class BoxPadding implements Serializable {

    @Nullable
    private final String bottom;

    @Nullable
    private final String left;

    @Nullable
    private final String right;

    @Nullable
    private final String top;

    @JsonCreator
    public BoxPadding(@JsonProperty("left") @Nullable String str, @JsonProperty("right") @Nullable String str2, @JsonProperty("top") @Nullable String str3, @JsonProperty("bottom") @Nullable String str4) {
        this.left = str;
        this.right = str2;
        this.top = str3;
        this.bottom = str4;
    }

    public static /* synthetic */ BoxPadding copy$default(BoxPadding boxPadding, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = boxPadding.getLeft();
        }
        if ((i & 2) != 0) {
            str2 = boxPadding.getRight();
        }
        if ((i & 4) != 0) {
            str3 = boxPadding.getTop();
        }
        if ((i & 8) != 0) {
            str4 = boxPadding.getBottom();
        }
        return boxPadding.copy(str, str2, str3, str4);
    }

    @Nullable
    public final String component1() {
        return getLeft();
    }

    @Nullable
    public final String component2() {
        return getRight();
    }

    @Nullable
    public final String component3() {
        return getTop();
    }

    @Nullable
    public final String component4() {
        return getBottom();
    }

    @NotNull
    public final BoxPadding copy(@JsonProperty("left") @Nullable String left, @JsonProperty("right") @Nullable String right, @JsonProperty("top") @Nullable String top, @JsonProperty("bottom") @Nullable String bottom) {
        return new BoxPadding(left, right, top, bottom);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoxPadding)) {
            return false;
        }
        BoxPadding boxPadding = (BoxPadding) other;
        return Intrinsics.areEqual(getLeft(), boxPadding.getLeft()) && Intrinsics.areEqual(getRight(), boxPadding.getRight()) && Intrinsics.areEqual(getTop(), boxPadding.getTop()) && Intrinsics.areEqual(getBottom(), boxPadding.getBottom());
    }

    @Nullable
    public String getBottom() {
        return this.bottom;
    }

    @Nullable
    public String getLeft() {
        return this.left;
    }

    @Nullable
    public String getRight() {
        return this.right;
    }

    @Nullable
    public String getTop() {
        return this.top;
    }

    public int hashCode() {
        return ((((((getLeft() == null ? 0 : getLeft().hashCode()) * 31) + (getRight() == null ? 0 : getRight().hashCode())) * 31) + (getTop() == null ? 0 : getTop().hashCode())) * 31) + (getBottom() != null ? getBottom().hashCode() : 0);
    }

    @NotNull
    public Map<String, Object> toMap() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("left", getLeft()), TuplesKt.to("right", getRight()), TuplesKt.to("top", getTop()), TuplesKt.to("bottom", getBottom())});
    }

    @NotNull
    public String toString() {
        return "BoxPadding(left=" + getLeft() + ", right=" + getRight() + ", top=" + getTop() + ", bottom=" + getBottom() + ")";
    }
}
