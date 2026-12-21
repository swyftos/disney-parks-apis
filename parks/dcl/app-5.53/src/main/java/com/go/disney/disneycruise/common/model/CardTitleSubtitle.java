package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardTitleSubtitleViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b#\u0010\"¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/common/model/CardTitleSubtitle;", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "", "title", "middleText", "subtitle", "", "background", "", "splitTitleAndSubTitleForAccessibility", "markTitleAsHeading", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getMiddleText", "setMiddleText", "getSubtitle", "setSubtitle", "Ljava/lang/Integer;", "getBackground", "()Ljava/lang/Integer;", "Z", "getSplitTitleAndSubTitleForAccessibility", "()Z", "getMarkTitleAsHeading", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class CardTitleSubtitle extends CardTitleSubtitleViewState {
    private final Integer background;
    private final boolean markTitleAsHeading;
    private String middleText;
    private final boolean splitTitleAndSubTitleForAccessibility;
    private String subtitle;
    private String title;

    public CardTitleSubtitle() {
        this(null, null, null, null, false, false, 63, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardTitleSubtitle)) {
            return false;
        }
        CardTitleSubtitle cardTitleSubtitle = (CardTitleSubtitle) other;
        return Intrinsics.areEqual(this.title, cardTitleSubtitle.title) && Intrinsics.areEqual(this.middleText, cardTitleSubtitle.middleText) && Intrinsics.areEqual(this.subtitle, cardTitleSubtitle.subtitle) && Intrinsics.areEqual(this.background, cardTitleSubtitle.background) && this.splitTitleAndSubTitleForAccessibility == cardTitleSubtitle.splitTitleAndSubTitleForAccessibility && this.markTitleAsHeading == cardTitleSubtitle.markTitleAsHeading;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.middleText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.background;
        return ((((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.splitTitleAndSubTitleForAccessibility)) * 31) + Boolean.hashCode(this.markTitleAsHeading);
    }

    public String toString() {
        return "CardTitleSubtitle(title=" + this.title + ", middleText=" + this.middleText + ", subtitle=" + this.subtitle + ", background=" + this.background + ", splitTitleAndSubTitleForAccessibility=" + this.splitTitleAndSubTitleForAccessibility + ", markTitleAsHeading=" + this.markTitleAsHeading + ')';
    }

    public /* synthetic */ CardTitleSubtitle(String str, String str2, String str3, Integer num, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getMiddleText() {
        return this.middleText;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final Integer getBackground() {
        return this.background;
    }

    public final boolean getSplitTitleAndSubTitleForAccessibility() {
        return this.splitTitleAndSubTitleForAccessibility;
    }

    public final boolean getMarkTitleAsHeading() {
        return this.markTitleAsHeading;
    }

    public CardTitleSubtitle(String str, String str2, String str3, Integer num, boolean z, boolean z2) {
        super(null);
        this.title = str;
        this.middleText = str2;
        this.subtitle = str3;
        this.background = num;
        this.splitTitleAndSubTitleForAccessibility = z;
        this.markTitleAsHeading = z2;
    }
}
