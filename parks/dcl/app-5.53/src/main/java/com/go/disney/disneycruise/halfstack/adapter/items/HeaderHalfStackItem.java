package com.go.disney.disneycruise.halfstack.adapter.items;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeaderHalfStackItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\r\u0010\nJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/halfstack/adapter/items/HeaderHalfStackItem;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "", "title", "titleContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getTitleContentDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HeaderHalfStackItem implements RecyclerViewType, Serializable {
    private final String title;
    private final String titleContentDescription;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderHalfStackItem)) {
            return false;
        }
        HeaderHalfStackItem headerHalfStackItem = (HeaderHalfStackItem) other;
        return Intrinsics.areEqual(this.title, headerHalfStackItem.title) && Intrinsics.areEqual(this.titleContentDescription, headerHalfStackItem.titleContentDescription);
    }

    public int getViewType() {
        return 2;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.titleContentDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "HeaderHalfStackItem(title=" + this.title + ", titleContentDescription=" + this.titleContentDescription + ')';
    }

    @JvmOverloads
    public HeaderHalfStackItem(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "title");
        this.title = str;
        this.titleContentDescription = str2;
    }

    public /* synthetic */ HeaderHalfStackItem(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }
}
