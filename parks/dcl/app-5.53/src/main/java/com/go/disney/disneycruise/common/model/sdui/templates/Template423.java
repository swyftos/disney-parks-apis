package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template423.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0011\u0010\u0004R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0004R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0004R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0004R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0004R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001d\u0010\u0004¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template423;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "categoryTag", "Ljava/lang/String;", "getCategoryTag", "accessibilityCategoryTag", "getAccessibilityCategoryTag", "title", "getTitle", "accessibilityTitle", "getAccessibilityTitle", "subtitle", "getSubtitle", "accessibilitySubtitle", "getAccessibilitySubtitle", "body", "getBody", "accessibilityBody", "getAccessibilityBody", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template423 extends Template {
    private final String accessibilityBody;
    private final String accessibilityCategoryTag;
    private final String accessibilitySubtitle;
    private final String accessibilityTitle;
    private final String body;
    private final String categoryTag;
    private final String subtitle;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template423)) {
            return false;
        }
        Template423 template423 = (Template423) other;
        return Intrinsics.areEqual(this.categoryTag, template423.categoryTag) && Intrinsics.areEqual(this.accessibilityCategoryTag, template423.accessibilityCategoryTag) && Intrinsics.areEqual(this.title, template423.title) && Intrinsics.areEqual(this.accessibilityTitle, template423.accessibilityTitle) && Intrinsics.areEqual(this.subtitle, template423.subtitle) && Intrinsics.areEqual(this.accessibilitySubtitle, template423.accessibilitySubtitle) && Intrinsics.areEqual(this.body, template423.body) && Intrinsics.areEqual(this.accessibilityBody, template423.accessibilityBody);
    }

    public int hashCode() {
        String str = this.categoryTag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accessibilityCategoryTag;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accessibilityTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subtitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.accessibilitySubtitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.body;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.accessibilityBody;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template423(categoryTag=" + this.categoryTag + ", accessibilityCategoryTag=" + this.accessibilityCategoryTag + ", title=" + this.title + ", accessibilityTitle=" + this.accessibilityTitle + ", subtitle=" + this.subtitle + ", accessibilitySubtitle=" + this.accessibilitySubtitle + ", body=" + this.body + ", accessibilityBody=" + this.accessibilityBody + ')';
    }

    public final String getCategoryTag() {
        return this.categoryTag;
    }

    public final String getAccessibilityCategoryTag() {
        return this.accessibilityCategoryTag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getAccessibilitySubtitle() {
        return this.accessibilitySubtitle;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getAccessibilityBody() {
        return this.accessibilityBody;
    }
}
