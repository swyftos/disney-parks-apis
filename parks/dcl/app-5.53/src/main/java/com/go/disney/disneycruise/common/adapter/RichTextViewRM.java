package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RichTextViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\rJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0019R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001a\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001e¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/RichTextViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "", "richText", "", "horizontalPadding", "topPadding", "bottomPadding", "bgColor", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRichText", "setRichText", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "getHorizontalPadding", "()Ljava/lang/Integer;", "setHorizontalPadding", "(Ljava/lang/Integer;)V", "getTopPadding", "setTopPadding", "getBottomPadding", "setBottomPadding", "getBgColor", "setBgColor", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class RichTextViewRM implements RecyclerViewType, Serializable {
    private Integer bgColor;
    private Integer bottomPadding;
    private Integer horizontalPadding;
    private String richText;
    private Integer topPadding;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RichTextViewRM)) {
            return false;
        }
        RichTextViewRM richTextViewRM = (RichTextViewRM) other;
        return Intrinsics.areEqual(this.richText, richTextViewRM.richText) && Intrinsics.areEqual(this.horizontalPadding, richTextViewRM.horizontalPadding) && Intrinsics.areEqual(this.topPadding, richTextViewRM.topPadding) && Intrinsics.areEqual(this.bottomPadding, richTextViewRM.bottomPadding) && Intrinsics.areEqual(this.bgColor, richTextViewRM.bgColor);
    }

    public int getViewType() {
        return 158;
    }

    public int hashCode() {
        String str = this.richText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.horizontalPadding;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.topPadding;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.bottomPadding;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.bgColor;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        return "RichTextViewRM(richText=" + this.richText + ", horizontalPadding=" + this.horizontalPadding + ", topPadding=" + this.topPadding + ", bottomPadding=" + this.bottomPadding + ", bgColor=" + this.bgColor + ')';
    }

    public RichTextViewRM(String str, Integer num, Integer num2, Integer num3, Integer num4) {
        this.richText = str;
        this.horizontalPadding = num;
        this.topPadding = num2;
        this.bottomPadding = num3;
        this.bgColor = num4;
    }

    public /* synthetic */ RichTextViewRM(String str, Integer num, Integer num2, Integer num3, Integer num4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : num3, (i & 16) != 0 ? null : num4);
    }

    public final String getRichText() {
        return this.richText;
    }

    public final Integer getHorizontalPadding() {
        return this.horizontalPadding;
    }

    public final Integer getTopPadding() {
        return this.topPadding;
    }

    public final Integer getBottomPadding() {
        return this.bottomPadding;
    }

    public final Integer getBgColor() {
        return this.bgColor;
    }
}
