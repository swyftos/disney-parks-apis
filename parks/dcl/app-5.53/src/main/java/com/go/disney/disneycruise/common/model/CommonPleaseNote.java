package com.go.disney.disneycruise.common.model;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonPleaseNoteViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\u001b\u0010\u001cR*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b,\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b-\u0010$R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b.\u0010$¨\u0006/"}, d2 = {"Lcom/go/disney/disneycruise/common/model/CommonPleaseNote;", "Lcom/go/disney/disneycruise/common/model/CommonPleaseNoteViewState;", "", "title", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "listItemWithOrdinalViewRMs", "", "titleTextAppearance", "background", "", "withDividers", "withoutTopAndBottomMargins", "listItemsTopMargin", "listItemsMarginStart", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "Ljava/util/List;", "getListItemWithOrdinalViewRMs", "()Ljava/util/List;", "setListItemWithOrdinalViewRMs", "(Ljava/util/List;)V", "Ljava/lang/Integer;", "getTitleTextAppearance", "()Ljava/lang/Integer;", "setTitleTextAppearance", "(Ljava/lang/Integer;)V", "getBackground", "setBackground", "Ljava/lang/Boolean;", "getWithDividers", "()Ljava/lang/Boolean;", "getWithoutTopAndBottomMargins", "getListItemsTopMargin", "getListItemsMarginStart", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class CommonPleaseNote extends CommonPleaseNoteViewState {
    private Integer background;
    private List<? extends RecyclerViewType> listItemWithOrdinalViewRMs;
    private final Integer listItemsMarginStart;
    private final Integer listItemsTopMargin;
    private String title;
    private Integer titleTextAppearance;
    private final Boolean withDividers;
    private final Boolean withoutTopAndBottomMargins;

    public CommonPleaseNote() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonPleaseNote)) {
            return false;
        }
        CommonPleaseNote commonPleaseNote = (CommonPleaseNote) other;
        return Intrinsics.areEqual(this.title, commonPleaseNote.title) && Intrinsics.areEqual(this.listItemWithOrdinalViewRMs, commonPleaseNote.listItemWithOrdinalViewRMs) && Intrinsics.areEqual(this.titleTextAppearance, commonPleaseNote.titleTextAppearance) && Intrinsics.areEqual(this.background, commonPleaseNote.background) && Intrinsics.areEqual(this.withDividers, commonPleaseNote.withDividers) && Intrinsics.areEqual(this.withoutTopAndBottomMargins, commonPleaseNote.withoutTopAndBottomMargins) && Intrinsics.areEqual(this.listItemsTopMargin, commonPleaseNote.listItemsTopMargin) && Intrinsics.areEqual(this.listItemsMarginStart, commonPleaseNote.listItemsMarginStart);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<? extends RecyclerViewType> list = this.listItemWithOrdinalViewRMs;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.titleTextAppearance;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.background;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.withDividers;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.withoutTopAndBottomMargins;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num3 = this.listItemsTopMargin;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.listItemsMarginStart;
        return iHashCode7 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        return "CommonPleaseNote(title=" + this.title + ", listItemWithOrdinalViewRMs=" + this.listItemWithOrdinalViewRMs + ", titleTextAppearance=" + this.titleTextAppearance + ", background=" + this.background + ", withDividers=" + this.withDividers + ", withoutTopAndBottomMargins=" + this.withoutTopAndBottomMargins + ", listItemsTopMargin=" + this.listItemsTopMargin + ", listItemsMarginStart=" + this.listItemsMarginStart + ')';
    }

    public /* synthetic */ CommonPleaseNote(String str, List list, Integer num, Integer num2, Boolean bool, Boolean bool2, Integer num3, Integer num4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : bool2, (i & 64) != 0 ? null : num3, (i & 128) != 0 ? null : num4);
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<RecyclerViewType> getListItemWithOrdinalViewRMs() {
        return this.listItemWithOrdinalViewRMs;
    }

    public final Integer getTitleTextAppearance() {
        return this.titleTextAppearance;
    }

    public final Integer getBackground() {
        return this.background;
    }

    public final Boolean getWithDividers() {
        return this.withDividers;
    }

    public final Boolean getWithoutTopAndBottomMargins() {
        return this.withoutTopAndBottomMargins;
    }

    public final Integer getListItemsTopMargin() {
        return this.listItemsTopMargin;
    }

    public final Integer getListItemsMarginStart() {
        return this.listItemsMarginStart;
    }

    public CommonPleaseNote(String str, List<? extends RecyclerViewType> list, Integer num, Integer num2, Boolean bool, Boolean bool2, Integer num3, Integer num4) {
        super(null);
        this.title = str;
        this.listItemWithOrdinalViewRMs = list;
        this.titleTextAppearance = num;
        this.background = num2;
        this.withDividers = bool;
        this.withoutTopAndBottomMargins = bool2;
        this.listItemsTopMargin = num3;
        this.listItemsMarginStart = num4;
    }
}
