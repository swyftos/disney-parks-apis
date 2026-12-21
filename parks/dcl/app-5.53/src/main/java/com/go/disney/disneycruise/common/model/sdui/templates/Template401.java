package com.go.disney.disneycruise.common.model.sdui.templates;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Template401.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0011\u0010\u0004R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0004R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0004R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0004R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0004R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001d\u0010\u0004¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/common/model/sdui/templates/Template401;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "getTitle", "statusText", "getStatusText", "statusIcon", "getStatusIcon", "statusIconColor", "getStatusIconColor", "description", "getDescription", "accessibilityTitle", "getAccessibilityTitle", "accessibilityStatus", "getAccessibilityStatus", "accessibilityDescription", "getAccessibilityDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Template401 extends Template {
    private final String accessibilityDescription;
    private final String accessibilityStatus;
    private final String accessibilityTitle;
    private final String description;
    private final String statusIcon;
    private final String statusIconColor;
    private final String statusText;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template401)) {
            return false;
        }
        Template401 template401 = (Template401) other;
        return Intrinsics.areEqual(this.title, template401.title) && Intrinsics.areEqual(this.statusText, template401.statusText) && Intrinsics.areEqual(this.statusIcon, template401.statusIcon) && Intrinsics.areEqual(this.statusIconColor, template401.statusIconColor) && Intrinsics.areEqual(this.description, template401.description) && Intrinsics.areEqual(this.accessibilityTitle, template401.accessibilityTitle) && Intrinsics.areEqual(this.accessibilityStatus, template401.accessibilityStatus) && Intrinsics.areEqual(this.accessibilityDescription, template401.accessibilityDescription);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.statusText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.statusIcon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.statusIconColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.description;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.accessibilityTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.accessibilityStatus;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.accessibilityDescription;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    @Override // com.go.disney.disneycruise.common.model.sdui.templates.Template
    public String toString() {
        return "Template401(title=" + this.title + ", statusText=" + this.statusText + ", statusIcon=" + this.statusIcon + ", statusIconColor=" + this.statusIconColor + ", description=" + this.description + ", accessibilityTitle=" + this.accessibilityTitle + ", accessibilityStatus=" + this.accessibilityStatus + ", accessibilityDescription=" + this.accessibilityDescription + ')';
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getStatusText() {
        return this.statusText;
    }

    public final String getStatusIcon() {
        return this.statusIcon;
    }

    public final String getStatusIconColor() {
        return this.statusIconColor;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public final String getAccessibilityStatus() {
        return this.accessibilityStatus;
    }

    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }
}
