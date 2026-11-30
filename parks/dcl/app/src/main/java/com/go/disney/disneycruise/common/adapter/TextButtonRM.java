package com.go.disney.disneycruise.common.adapter;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.common.model.TextButtonState;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextButtonRM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001b\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TextButtonRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "Lcom/go/disney/disneycruise/common/model/TextButtonState;", "textButtonState", "", "text", MessagingConstants.ContentCard.UIKeys.ACTION_URL, "contentDescription", "<init>", "(Lcom/go/disney/disneycruise/common/model/TextButtonState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Lcom/go/disney/disneycruise/common/model/TextButtonState;", "getTextButtonState", "()Lcom/go/disney/disneycruise/common/model/TextButtonState;", "Ljava/lang/String;", "getText", "getActionUrl", "getContentDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TextButtonRM implements RecyclerViewType, Serializable {
    private final String actionUrl;
    private final String contentDescription;
    private final String text;
    private final TextButtonState textButtonState;

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    /* JADX INFO: renamed from: getViewType */
    public int getRecyclerViewType() {
        return 133;
    }

    public String toString() {
        return "TextButtonRM(textButtonState=" + this.textButtonState + ", text=" + this.text + ", actionUrl=" + this.actionUrl + ", contentDescription=" + this.contentDescription + ')';
    }

    public TextButtonRM(TextButtonState textButtonState, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(textButtonState, "textButtonState");
        this.textButtonState = textButtonState;
        this.text = str;
        this.actionUrl = str2;
        this.contentDescription = str3;
    }

    public final TextButtonState getTextButtonState() {
        return this.textButtonState;
    }

    public final String getText() {
        return this.text;
    }

    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public boolean equals(Object other) {
        if (other instanceof TextButtonRM) {
            return ((TextButtonRM) other).getRecyclerViewType() == getRecyclerViewType();
        }
        return super.equals(other);
    }

    public int hashCode() {
        return this.textButtonState.hashCode();
    }
}
