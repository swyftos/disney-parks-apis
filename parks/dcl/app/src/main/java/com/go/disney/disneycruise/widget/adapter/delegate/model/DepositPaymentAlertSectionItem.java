package com.go.disney.disneycruise.widget.adapter.delegate.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositPaymentAlertSectionItem.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u000bR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/widget/adapter/delegate/model/DepositPaymentAlertSectionItem;", "", "", "icon", "note", "altTitle", "", "showTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIcon", "getNote", "getAltTitle", "Z", "getShowTitle", "()Z", "setShowTitle", "(Z)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    public DepositPaymentAlertSectionItem(String icon, String note, String altTitle, boolean z) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(altTitle, "altTitle");
        this.icon = icon;
        this.note = note;
        this.altTitle = altTitle;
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
