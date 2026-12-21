package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonTitleViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001c\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001c\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001c\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010 R$\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001c\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010 ¨\u0006/"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonTitleViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "title", "contentDescription", "", "marginTop", "marginBottom", "topPadding", "bottomPadding", "startPadding", "endPadding", "commonTitleViewId", "bgColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getViewType", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getContentDescription", "Ljava/lang/Integer;", "getMarginTop", "()Ljava/lang/Integer;", "setMarginTop", "(Ljava/lang/Integer;)V", "getMarginBottom", "setMarginBottom", "getTopPadding", "setTopPadding", "getBottomPadding", "setBottomPadding", "getStartPadding", "setStartPadding", "getEndPadding", "setEndPadding", "getCommonTitleViewId", "setCommonTitleViewId", "getBgColor", "setBgColor", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CommonTitleViewRM implements RecyclerViewType {
    private Integer bgColor;
    private Integer bottomPadding;
    private Integer commonTitleViewId;
    private final String contentDescription;
    private Integer endPadding;
    private Integer marginBottom;
    private Integer marginTop;
    private Integer startPadding;
    private final String title;
    private Integer topPadding;

    public int getViewType() {
        return 108;
    }

    public CommonTitleViewRM(String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8) {
        Intrinsics.checkNotNullParameter(str, "title");
        this.title = str;
        this.contentDescription = str2;
        this.marginTop = num;
        this.marginBottom = num2;
        this.topPadding = num3;
        this.bottomPadding = num4;
        this.startPadding = num5;
        this.endPadding = num6;
        this.commonTitleViewId = num7;
        this.bgColor = num8;
    }

    public /* synthetic */ CommonTitleViewRM(String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : num3, (i & 32) != 0 ? null : num4, (i & 64) != 0 ? null : num5, (i & 128) != 0 ? null : num6, (i & 256) != 0 ? null : num7, (i & 512) != 0 ? null : num8);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final Integer getMarginTop() {
        return this.marginTop;
    }

    public final Integer getMarginBottom() {
        return this.marginBottom;
    }

    public final Integer getTopPadding() {
        return this.topPadding;
    }

    public final Integer getBottomPadding() {
        return this.bottomPadding;
    }

    public final Integer getStartPadding() {
        return this.startPadding;
    }

    public final Integer getEndPadding() {
        return this.endPadding;
    }

    public final Integer getCommonTitleViewId() {
        return this.commonTitleViewId;
    }

    public final Integer getBgColor() {
        return this.bgColor;
    }

    public boolean equals(Object other) {
        if (other instanceof CommonTitleViewRM) {
            return ((CommonTitleViewRM) other).getViewType() == getViewType();
        }
        return super.equals(other);
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.contentDescription;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.marginTop;
        int iIntValue = (iHashCode2 + (num != null ? num.intValue() : 0)) * 31;
        Integer num2 = this.marginBottom;
        int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
        Integer num3 = this.topPadding;
        int iIntValue3 = (iIntValue2 + (num3 != null ? num3.intValue() : 0)) * 31;
        Integer num4 = this.bottomPadding;
        int iIntValue4 = (iIntValue3 + (num4 != null ? num4.intValue() : 0)) * 31;
        Integer num5 = this.startPadding;
        int iIntValue5 = (iIntValue4 + (num5 != null ? num5.intValue() : 0)) * 31;
        Integer num6 = this.endPadding;
        int iIntValue6 = (iIntValue5 + (num6 != null ? num6.intValue() : 0)) * 31;
        Integer num7 = this.commonTitleViewId;
        int iIntValue7 = (iIntValue6 + (num7 != null ? num7.intValue() : 0)) * 31;
        Integer num8 = this.bgColor;
        return iIntValue7 + (num8 != null ? num8.intValue() : 0);
    }
}
