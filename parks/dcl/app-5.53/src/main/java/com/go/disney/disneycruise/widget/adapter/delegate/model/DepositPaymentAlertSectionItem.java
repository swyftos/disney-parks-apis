package com.go.disney.disneycruise.widget.adapter.delegate.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPaymentAlertSectionItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u000bR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentAlertSectionItem;", "", "", "icon", "note", "altTitle", "", "showTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIcon", "getNote", "getAltTitle", "Z", "getShowTitle", "()Z", "setShowTitle", "(Z)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DepositPaymentAlertSectionItem {
    private final String altTitle;
    private final String icon;
    private final String note;
    private boolean showTitle;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DepositPaymentAlertSectionItem)) {
            return false;
        }
        DepositPaymentAlertSectionItem depositPaymentAlertSectionItem = (DepositPaymentAlertSectionItem) other;
        return Intrinsics.areEqual(this.icon, depositPaymentAlertSectionItem.icon) && Intrinsics.areEqual(this.note, depositPaymentAlertSectionItem.note) && Intrinsics.areEqual(this.altTitle, depositPaymentAlertSectionItem.altTitle) && this.showTitle == depositPaymentAlertSectionItem.showTitle;
    }

    public int hashCode() {
        return (((((this.icon.hashCode() * 31) + this.note.hashCode()) * 31) + this.altTitle.hashCode()) * 31) + Boolean.hashCode(this.showTitle);
    }

    public String toString() {
        return "DepositPaymentAlertSectionItem(icon=" + this.icon + ", note=" + this.note + ", altTitle=" + this.altTitle + ", showTitle=" + this.showTitle + ')';
    }

    public DepositPaymentAlertSectionItem(String str, String str2, String str3, boolean z) {
        Intrinsics.checkNotNullParameter(str, "icon");
        Intrinsics.checkNotNullParameter(str2, "note");
        Intrinsics.checkNotNullParameter(str3, "altTitle");
        this.icon = str;
        this.note = str2;
        this.altTitle = str3;
        this.showTitle = z;
    }

    public final String getAltTitle() {
        return this.altTitle;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getNote() {
        return this.note;
    }

    public final boolean getShowTitle() {
        return this.showTitle;
    }

    public final void setShowTitle(boolean z) {
        this.showTitle = z;
    }
}
