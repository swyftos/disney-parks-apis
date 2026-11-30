package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TitleBodyButtonRM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0019\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001a\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001b\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TitleBodyButtonRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/adapter/TitleBodyButtonModel;", "", "title", "accessibilityTitle", "body", "accessibilityBody", "Lcom/go/disney/disneycruise/common/model/RoundedButtonModel;", "cta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/RoundedButtonModel;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getAccessibilityTitle", "getBody", "getAccessibilityBody", "Lcom/go/disney/disneycruise/common/model/RoundedButtonModel;", "getCta", "()Lcom/go/disney/disneycruise/common/model/RoundedButtonModel;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TitleBodyButtonRM implements RecyclerViewType, TitleBodyButtonModel {
    private final String accessibilityBody;
    private final String accessibilityTitle;
    private final String body;
    private final RoundedButtonModel cta;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitleBodyButtonRM)) {
            return false;
        }
        TitleBodyButtonRM titleBodyButtonRM = (TitleBodyButtonRM) other;
        return Intrinsics.areEqual(this.title, titleBodyButtonRM.title) && Intrinsics.areEqual(this.accessibilityTitle, titleBodyButtonRM.accessibilityTitle) && Intrinsics.areEqual(this.body, titleBodyButtonRM.body) && Intrinsics.areEqual(this.accessibilityBody, titleBodyButtonRM.accessibilityBody) && Intrinsics.areEqual(this.cta, titleBodyButtonRM.cta);
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    /* JADX INFO: renamed from: getViewType */
    public int getRecyclerViewType() {
        return 178;
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.accessibilityTitle.hashCode()) * 31) + this.body.hashCode()) * 31) + this.accessibilityBody.hashCode()) * 31) + this.cta.hashCode();
    }

    public String toString() {
        return "TitleBodyButtonRM(title=" + this.title + ", accessibilityTitle=" + this.accessibilityTitle + ", body=" + this.body + ", accessibilityBody=" + this.accessibilityBody + ", cta=" + this.cta + ')';
    }

    public TitleBodyButtonRM(String title, String accessibilityTitle, String body, String accessibilityBody, RoundedButtonModel cta) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(accessibilityTitle, "accessibilityTitle");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(accessibilityBody, "accessibilityBody");
        Intrinsics.checkNotNullParameter(cta, "cta");
        this.title = title;
        this.accessibilityTitle = accessibilityTitle;
        this.body = body;
        this.accessibilityBody = accessibilityBody;
        this.cta = cta;
    }

    @Override // com.go.disney.disneycruise.common.adapter.TitleBodyButtonModel
    public String getTitle() {
        return this.title;
    }

    @Override // com.go.disney.disneycruise.common.adapter.TitleBodyButtonModel
    public String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    @Override // com.go.disney.disneycruise.common.adapter.TitleBodyButtonModel
    public String getBody() {
        return this.body;
    }

    @Override // com.go.disney.disneycruise.common.adapter.TitleBodyButtonModel
    public String getAccessibilityBody() {
        return this.accessibilityBody;
    }

    @Override // com.go.disney.disneycruise.common.adapter.TitleBodyButtonModel
    public RoundedButtonModel getCta() {
        return this.cta;
    }
}
