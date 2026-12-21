package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template441.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0004R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0004R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template441;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "getTitle", "accessibilityTitle", "getAccessibilityTitle", "body", "getBody", "accessibilityBody", "getAccessibilityBody", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "cta", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "getCta", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template203;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template441 extends Template {
    private final String accessibilityBody;
    private final String accessibilityTitle;
    private final String body;
    private final Template203 cta;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template441)) {
            return false;
        }
        Template441 template441 = (Template441) other;
        return Intrinsics.areEqual(this.title, template441.title) && Intrinsics.areEqual(this.accessibilityTitle, template441.accessibilityTitle) && Intrinsics.areEqual(this.body, template441.body) && Intrinsics.areEqual(this.accessibilityBody, template441.accessibilityBody) && Intrinsics.areEqual(this.cta, template441.cta);
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.accessibilityTitle.hashCode()) * 31) + this.body.hashCode()) * 31) + this.accessibilityBody.hashCode()) * 31) + this.cta.hashCode();
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template441(title=" + this.title + ", accessibilityTitle=" + this.accessibilityTitle + ", body=" + this.body + ", accessibilityBody=" + this.accessibilityBody + ", cta=" + this.cta + ')';
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getAccessibilityBody() {
        return this.accessibilityBody;
    }

    public final Template203 getCta() {
        return this.cta;
    }
}
