package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template440.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0007R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0004R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0004¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template440;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "countdownValue", "I", "getCountdownValue", "countdownTitleAccessibility", "Ljava/lang/String;", "getCountdownTitleAccessibility", "title", "getTitle", "body", "getBody", "accessibilityBody", "getAccessibilityBody", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template440 extends Template {
    private final String accessibilityBody;
    private final String body;
    private final String countdownTitleAccessibility;
    private final int countdownValue;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template440)) {
            return false;
        }
        Template440 template440 = (Template440) other;
        return this.countdownValue == template440.countdownValue && Intrinsics.areEqual(this.countdownTitleAccessibility, template440.countdownTitleAccessibility) && Intrinsics.areEqual(this.title, template440.title) && Intrinsics.areEqual(this.body, template440.body) && Intrinsics.areEqual(this.accessibilityBody, template440.accessibilityBody);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.countdownValue) * 31;
        String str = this.countdownTitleAccessibility;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.title.hashCode()) * 31) + this.body.hashCode()) * 31;
        String str2 = this.accessibilityBody;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template440(countdownValue=" + this.countdownValue + ", countdownTitleAccessibility=" + this.countdownTitleAccessibility + ", title=" + this.title + ", body=" + this.body + ", accessibilityBody=" + this.accessibilityBody + ')';
    }

    public final int getCountdownValue() {
        return this.countdownValue;
    }

    public final String getCountdownTitleAccessibility() {
        return this.countdownTitleAccessibility;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getAccessibilityBody() {
        return this.accessibilityBody;
    }
}
