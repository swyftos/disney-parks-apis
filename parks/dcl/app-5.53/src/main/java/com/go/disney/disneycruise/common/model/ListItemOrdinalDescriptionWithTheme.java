package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListItemWithOrdinalViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u001bR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001e\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b+\u0010 \"\u0004\b,\u0010\"R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001e\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"¨\u0006/"}, d2 = {"Lcom/go/disney/disneycruise/common/model/ListItemOrdinalDescriptionWithTheme;", "Lcom/go/disney/disneycruise/common/model/ListItemWithOrdinalViewState;", "", "ordinal", "description", "", "ordinalTextAppearance", "descriptionTextAppearance", "ordinalPadding", "marginStart", "marginBottom", "marginTop", "marginEnd", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOrdinal", "setOrdinal", "(Ljava/lang/String;)V", "getDescription", "setDescription", "Ljava/lang/Integer;", "getOrdinalTextAppearance", "()Ljava/lang/Integer;", "setOrdinalTextAppearance", "(Ljava/lang/Integer;)V", "getDescriptionTextAppearance", "setDescriptionTextAppearance", "getOrdinalPadding", "setOrdinalPadding", "getMarginStart", "setMarginStart", "getMarginBottom", "setMarginBottom", "getMarginTop", "setMarginTop", "getMarginEnd", "setMarginEnd", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ListItemOrdinalDescriptionWithTheme extends ListItemWithOrdinalViewState {
    private String description;
    private Integer descriptionTextAppearance;
    private Integer marginBottom;
    private Integer marginEnd;
    private Integer marginStart;
    private Integer marginTop;
    private String ordinal;
    private Integer ordinalPadding;
    private Integer ordinalTextAppearance;

    public ListItemOrdinalDescriptionWithTheme() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListItemOrdinalDescriptionWithTheme)) {
            return false;
        }
        ListItemOrdinalDescriptionWithTheme listItemOrdinalDescriptionWithTheme = (ListItemOrdinalDescriptionWithTheme) other;
        return Intrinsics.areEqual(this.ordinal, listItemOrdinalDescriptionWithTheme.ordinal) && Intrinsics.areEqual(this.description, listItemOrdinalDescriptionWithTheme.description) && Intrinsics.areEqual(this.ordinalTextAppearance, listItemOrdinalDescriptionWithTheme.ordinalTextAppearance) && Intrinsics.areEqual(this.descriptionTextAppearance, listItemOrdinalDescriptionWithTheme.descriptionTextAppearance) && Intrinsics.areEqual(this.ordinalPadding, listItemOrdinalDescriptionWithTheme.ordinalPadding) && Intrinsics.areEqual(this.marginStart, listItemOrdinalDescriptionWithTheme.marginStart) && Intrinsics.areEqual(this.marginBottom, listItemOrdinalDescriptionWithTheme.marginBottom) && Intrinsics.areEqual(this.marginTop, listItemOrdinalDescriptionWithTheme.marginTop) && Intrinsics.areEqual(this.marginEnd, listItemOrdinalDescriptionWithTheme.marginEnd);
    }

    public int hashCode() {
        String str = this.ordinal;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.ordinalTextAppearance;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.descriptionTextAppearance;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.ordinalPadding;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.marginStart;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.marginBottom;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.marginTop;
        int iHashCode8 = (iHashCode7 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.marginEnd;
        return iHashCode8 + (num7 != null ? num7.hashCode() : 0);
    }

    public String toString() {
        return "ListItemOrdinalDescriptionWithTheme(ordinal=" + this.ordinal + ", description=" + this.description + ", ordinalTextAppearance=" + this.ordinalTextAppearance + ", descriptionTextAppearance=" + this.descriptionTextAppearance + ", ordinalPadding=" + this.ordinalPadding + ", marginStart=" + this.marginStart + ", marginBottom=" + this.marginBottom + ", marginTop=" + this.marginTop + ", marginEnd=" + this.marginEnd + ')';
    }

    public /* synthetic */ ListItemOrdinalDescriptionWithTheme(String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : num3, (i & 32) != 0 ? null : num4, (i & 64) != 0 ? null : num5, (i & 128) != 0 ? null : num6, (i & 256) != 0 ? null : num7);
    }

    public final String getOrdinal() {
        return this.ordinal;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getOrdinalTextAppearance() {
        return this.ordinalTextAppearance;
    }

    public final Integer getDescriptionTextAppearance() {
        return this.descriptionTextAppearance;
    }

    public final Integer getOrdinalPadding() {
        return this.ordinalPadding;
    }

    public final Integer getMarginStart() {
        return this.marginStart;
    }

    public final Integer getMarginBottom() {
        return this.marginBottom;
    }

    public final Integer getMarginTop() {
        return this.marginTop;
    }

    public final Integer getMarginEnd() {
        return this.marginEnd;
    }

    public ListItemOrdinalDescriptionWithTheme(String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7) {
        super(null);
        this.ordinal = str;
        this.description = str2;
        this.ordinalTextAppearance = num;
        this.descriptionTextAppearance = num2;
        this.ordinalPadding = num3;
        this.marginStart = num4;
        this.marginBottom = num5;
        this.marginTop = num6;
        this.marginEnd = num7;
    }
}
