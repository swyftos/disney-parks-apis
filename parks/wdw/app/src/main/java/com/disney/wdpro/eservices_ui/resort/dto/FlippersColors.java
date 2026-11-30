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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0016J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/dto/FlippersColors;", "Ljava/io/Serializable;", "numbers", "", "numbersBackground", "label", "background", "Lcom/disney/wdpro/eservices_ui/resort/dto/Color;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/dto/Color;)V", "getNumbers", "()Ljava/lang/String;", "getNumbersBackground", "getLabel", "getBackground", "()Lcom/disney/wdpro/eservices_ui/resort/dto/Color;", "toMap", "", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class FlippersColors implements Serializable {

    @Nullable
    private final Color background;

    @Nullable
    private final String label;

    @Nullable
    private final String numbers;

    @Nullable
    private final String numbersBackground;

    @JsonCreator
    public FlippersColors() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ FlippersColors copy$default(FlippersColors flippersColors, String str, String str2, String str3, Color color, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = flippersColors.getNumbers();
        }
        if ((i & 2) != 0) {
            str2 = flippersColors.getNumbersBackground();
        }
        if ((i & 4) != 0) {
            str3 = flippersColors.getLabel();
        }
        if ((i & 8) != 0) {
            color = flippersColors.getBackground();
        }
        return flippersColors.copy(str, str2, str3, color);
    }

    @Nullable
    public final String component1() {
        return getNumbers();
    }

    @Nullable
    public final String component2() {
        return getNumbersBackground();
    }

    @Nullable
    public final String component3() {
        return getLabel();
    }

    @Nullable
    public final Color component4() {
        return getBackground();
    }

    @NotNull
    public final FlippersColors copy(@JsonProperty("numbers") @Nullable String numbers, @JsonProperty("numbersBackground") @Nullable String numbersBackground, @JsonProperty("label") @Nullable String label, @JsonProperty("background") @Nullable Color background) {
        return new FlippersColors(numbers, numbersBackground, label, background);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlippersColors)) {
            return false;
        }
        FlippersColors flippersColors = (FlippersColors) other;
        return Intrinsics.areEqual(getNumbers(), flippersColors.getNumbers()) && Intrinsics.areEqual(getNumbersBackground(), flippersColors.getNumbersBackground()) && Intrinsics.areEqual(getLabel(), flippersColors.getLabel()) && Intrinsics.areEqual(getBackground(), flippersColors.getBackground());
    }

    @Nullable
    public Color getBackground() {
        return this.background;
    }

    @Nullable
    public String getLabel() {
        return this.label;
    }

    @Nullable
    public String getNumbers() {
        return this.numbers;
    }

    @Nullable
    public String getNumbersBackground() {
        return this.numbersBackground;
    }

    public int hashCode() {
        return ((((((getNumbers() == null ? 0 : getNumbers().hashCode()) * 31) + (getNumbersBackground() == null ? 0 : getNumbersBackground().hashCode())) * 31) + (getLabel() == null ? 0 : getLabel().hashCode())) * 31) + (getBackground() != null ? getBackground().hashCode() : 0);
    }

    @NotNull
    public Map<String, Object> toMap() {
        Pair pair = TuplesKt.to("number", getNumbers());
        Pair pair2 = TuplesKt.to("label", getLabel());
        Pair pair3 = TuplesKt.to("numbersBackground", getNumbersBackground());
        Color background = getBackground();
        return MapsKt.mapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("background", background != null ? background.toMap() : null)});
    }

    @NotNull
    public String toString() {
        return "FlippersColors(numbers=" + getNumbers() + ", numbersBackground=" + getNumbersBackground() + ", label=" + getLabel() + ", background=" + getBackground() + ")";
    }

    @JsonCreator
    public FlippersColors(@JsonProperty("numbers") @Nullable String str, @JsonProperty("numbersBackground") @Nullable String str2, @JsonProperty("label") @Nullable String str3, @JsonProperty("background") @Nullable Color color) {
        this.numbers = str;
        this.numbersBackground = str2;
        this.label = str3;
        this.background = color;
    }

    public /* synthetic */ FlippersColors(String str, String str2, String str3, Color color, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : color);
    }
}
